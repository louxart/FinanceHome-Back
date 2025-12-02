package pe.edu.upc.dfinancehome.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.dfinancehome.entities.Cuota;
import pe.edu.upc.dfinancehome.entities.SimulacionCredito;
import pe.edu.upc.dfinancehome.repositories.CuotaRepository;
import pe.edu.upc.dfinancehome.repositories.SimulacionCreditoRepository;
import pe.edu.upc.dfinancehome.services.SimulacionCreditoService;

import java.util.ArrayList;
import java.util.List;

@Service
public class SimulacionCreditoServiceImpl implements SimulacionCreditoService {

    @Autowired
    private SimulacionCreditoRepository simulacionCreditoRepository;

    @Autowired
    private CuotaRepository cuotaRepository;

    @Override
    public SimulacionCredito registrar(SimulacionCredito simulacion) {

        // 1) Conversión de tasas: TNA -> TEA -> TEM (tus fórmulas 6.6.1 y 6.6.2)
        double tasaAnual = simulacion.getTasaAnual(); // viene en decimal, p.e. 0.12

        double tea; // Tasa Efectiva Anual
        if ("Nominal".equalsIgnoreCase(simulacion.getTipoTasa())) {
            int m = 12; // capitalización mensual
            tea = Math.pow(1 + tasaAnual / m, m) - 1;           // TEA=(1+TNA/m)^m-1
        } else {
            // Se asume que la tasa que ingresa ya es TEA
            tea = tasaAnual;
        }

        // TEM=(1+TEA)^(1/12)-1
        double tem = Math.pow(1 + tea, 1.0 / 12.0) - 1;

        // 2) Datos base del método francés
        double V = simulacion.getMontoCredito();  // capital financiado
        int N = simulacion.getPlazoMeses();      // número de cuotas
        double i = tem;                          // tasa efectiva mensual

        // 3) Cuota fija C con método francés (6.1)
        // C = V * [ i(1+i)^N / ((1+i)^N - 1) ]
        double factor = Math.pow(1 + i, N);
        double C = V * (i * factor) / (factor - 1);

        simulacion.setCuotaMensual(C);

        // 4) Guardar primero la simulación (para tener id)
        SimulacionCredito simulacionGuardada = simulacionCreditoRepository.save(simulacion);

        // 5) Generar cronograma de cuotas (6.3, 6.4, 6.5)
        List<Cuota> cuotas = new ArrayList<>();
        double saldo = V;
        double sumaFlujos = 0.0; // para VAN / TCEA

        for (int k = 1; k <= N; k++) {
            Cuota cuota = new Cuota();
            cuota.setSimulacionCredito(simulacionGuardada);
            cuota.setNumeroCuota(k);

            // Saldo inicial del periodo k
            cuota.setSaldoInicial(saldo);

            // Interés del periodo (6.3) I_k = Saldo_(k-1) * i
            double interesPeriodo = saldo * i;
            cuota.setInteres(interesPeriodo);

            // Amortización (6.4) A_k = C - I_k
            double amortizacionPeriodo = C - interesPeriodo;
            cuota.setAmortizacion(amortizacionPeriodo);

            // Saldo final (6.5) Saldo_k = Saldo_(k-1) - A_k
            double saldoFinal = saldo - amortizacionPeriodo;
            cuota.setSaldoFinal(saldoFinal);

            // Cuota fija (solo capital + interés)
            cuota.setCuotaFija(C);

            // Por ahora dejamos seguro = 0 (puedes luego calcularlo si tienes una regla)
            double seguro = 0.0;
            cuota.setSeguro(seguro);

            // Cuota total (6.11 simplificada: C_total = C + SD + SI + CA)
            double cuotaTotal = C + seguro;
            cuota.setCuotaTotal(cuotaTotal);

            // Acumular para VAN/TIR (flujo desde el punto de vista del banco o del cliente)
            // Aquí usamos FC_t = CuotaTotal (6.12)
            sumaFlujos += cuotaTotal;

            cuotas.add(cuota);

            // Preparar siguiente periodo
            saldo = saldoFinal;
        }

        // Guardar todas las cuotas
        cuotaRepository.saveAll(cuotas);

        // 6) Cálculo de VAN (6.8) – usando COK = TEM (tasa de costo igual a la del crédito)
        // VAN = -Inversión + sum_{t=1..N} FC_t / (1 + COK)^t
        double cok = tem; // tasa de descuento mensual
        double van = -V;
        for (int t = 1; t <= N; t++) {
            double flujoPeriodo = cuotas.get(t - 1).getCuotaTotal();
            van += flujoPeriodo / Math.pow(1 + cok, t);
        }
        simulacionGuardada.setVan(van);

        // 7) Cálculo de TIR (6.9) mediante búsqueda binaria sobre la tasa mensual
        // 0 = -Inversion + sum FC_t / (1 + TIR)^t
        double tirMensual = calcularTIRMensual(V, cuotas);
        double tirAnual = Math.pow(1 + tirMensual, 12) - 1; // anualizamos
        simulacionGuardada.setTir(tirAnual);

        // 8) Cálculo de TCEA (6.10)
        // Como aún no incluimos comisiones ni seguros adicionales,
        // TCEA ~ TIR anual (ambas miden el costo efectivo).
        double tcea = tirAnual;
        simulacionGuardada.setTcea(tcea);

        // Finalmente guardar con VAN, TIR y TCEA ya calculados
        return simulacionCreditoRepository.save(simulacionGuardada);
    }

    @Override
    public SimulacionCredito actualizar(SimulacionCredito simulacion) {
        // Por simplicidad, aquí podrías volver a recalculartodo igual que en registrar
        return simulacionCreditoRepository.save(simulacion);
    }

    @Override
    public void eliminar(int idSimulacion) {
        simulacionCreditoRepository.deleteById(idSimulacion);
    }

    @Override
    public SimulacionCredito obtenerPorId(int idSimulacion) {
        return simulacionCreditoRepository.findById(idSimulacion).orElse(null);
    }

    @Override
    public List<SimulacionCredito> listar() {
        return simulacionCreditoRepository.findAll();
    }

    // ----------------------------------------------------
    // Método auxiliar para calcular la TIR mensual (6.9)
    // ----------------------------------------------------
    private double calcularTIRMensual(double inversion, List<Cuota> cuotas) {
        // flujos: t=0 -> -inversion; t>=1 -> cuotaTotal
        double lower = 0.0;   // 0% mensual
        double upper = 1.0;   // 100% mensual (límite alto teórico)
        double tir = 0.0;

        for (int iter = 0; iter < 100; iter++) {
            double mid = (lower + upper) / 2.0;
            double npv = -inversion;

            int t = 1;
            for (Cuota c : cuotas) {
                double flujo = c.getCuotaTotal();
                npv += flujo / Math.pow(1 + mid, t);
                t++;
            }

            if (npv > 0) {
                // VAN > 0 => la tasa es muy baja, subimos límite inferior
                lower = mid;
            } else {
                // VAN < 0 => la tasa es muy alta, bajamos límite superior
                upper = mid;
            }
            tir = mid;
        }
        return tir;
    }
}

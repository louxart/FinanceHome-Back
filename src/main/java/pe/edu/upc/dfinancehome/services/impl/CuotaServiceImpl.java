package pe.edu.upc.dfinancehome.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.dfinancehome.entities.Cuota;
import pe.edu.upc.dfinancehome.repositories.CuotaRepository;
import pe.edu.upc.dfinancehome.services.CuotaService;

import java.util.List;

@Service
public class CuotaServiceImpl implements CuotaService {

    @Autowired
    private CuotaRepository cuotaRepository;

    @Override
    public Cuota registrar(Cuota cuota) { return cuotaRepository.save(cuota); }

    @Override
    public Cuota actualizar(Cuota cuota) { return cuotaRepository.save(cuota); }

    @Override
    public void eliminar(int idCuota) { cuotaRepository.deleteById(idCuota); }

    @Override
    public Cuota obtenerPorId(int idCuota) {
        return cuotaRepository.findById(idCuota).orElse(null);
    }

    @Override
    public List<Cuota> listar() { return cuotaRepository.findAll(); }

    @Override
    public List<Cuota> listarPorSimulacion(int idSimulacion) {
        return cuotaRepository.findBySimulacionCredito_IdSimulacion(idSimulacion);
    }
}

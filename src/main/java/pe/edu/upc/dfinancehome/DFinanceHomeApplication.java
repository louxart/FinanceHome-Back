package pe.edu.upc.dfinancehome;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import pe.edu.upc.dfinancehome.entities.Cliente;
import pe.edu.upc.dfinancehome.entities.Inmueble;
import pe.edu.upc.dfinancehome.entities.SimulacionCredito;
import pe.edu.upc.dfinancehome.entities.Usuario;
import pe.edu.upc.dfinancehome.repositories.ClienteRepository;
import pe.edu.upc.dfinancehome.repositories.InmuebleRepository;
import pe.edu.upc.dfinancehome.repositories.UsuarioRepository;
import pe.edu.upc.dfinancehome.services.SimulacionCreditoService;

import java.time.LocalDate;

@SpringBootApplication
public class DFinanceHomeApplication {

    public static void main(String[] args) {
        SpringApplication.run(DFinanceHomeApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(UsuarioRepository usuarioRepository,
                               ClienteRepository clienteRepository,
                               InmuebleRepository inmuebleRepository,
                               SimulacionCreditoService simulacionCreditoService) {

        return args -> {

            // Para no duplicar datos en cada arranque
            if (usuarioRepository.count() > 0) {
                return;
            }

            // ------------------------
            // 1. Usuarios de prueba
            // ------------------------
            Usuario u1 = new Usuario();
            u1.setNombre("Asesor 1");
            u1.setEmail("asesor1@demo.com");
            u1.setPasswordHash("123456");

            Usuario u2 = new Usuario();
            u2.setNombre("Asesor 2");
            u2.setEmail("asesor2@demo.com");
            u2.setPasswordHash("123456");

            Usuario u3 = new Usuario();
            u3.setNombre("Asesor 3");
            u3.setEmail("asesor3@demo.com");
            u3.setPasswordHash("123456");

            Usuario u4 = new Usuario();
            u4.setNombre("Asesor 4");
            u4.setEmail("asesor4@demo.com");
            u4.setPasswordHash("123456");

            Usuario u5 = new Usuario();
            u5.setNombre("Asesor 5");
            u5.setEmail("asesor5@demo.com");
            u5.setPasswordHash("123456");

            usuarioRepository.save(u1);
            usuarioRepository.save(u2);
            usuarioRepository.save(u3);
            usuarioRepository.save(u4);
            usuarioRepository.save(u5);

            // ------------------------
            // 2. Clientes de prueba
            // ------------------------
            Cliente c1 = new Cliente();
            c1.setNombreCompleto("Cliente Uno");
            c1.setDni("11111111");
            c1.setCorreo("cliente1@demo.com");
            c1.setIngresoMensual(3500.00);

            Cliente c2 = new Cliente();
            c2.setNombreCompleto("Cliente Dos");
            c2.setDni("22222222");
            c2.setCorreo("cliente2@demo.com");
            c2.setIngresoMensual(4500.00);

            Cliente c3 = new Cliente();
            c3.setNombreCompleto("Cliente Tres");
            c3.setDni("33333333");
            c3.setCorreo("cliente3@demo.com");
            c3.setIngresoMensual(5500.00);

            Cliente c4 = new Cliente();
            c4.setNombreCompleto("Cliente Cuatro");
            c4.setDni("44444444");
            c4.setCorreo("cliente4@demo.com");
            c4.setIngresoMensual(6500.00);

            Cliente c5 = new Cliente();
            c5.setNombreCompleto("Cliente Cinco");
            c5.setDni("55555555");
            c5.setCorreo("cliente5@demo.com");
            c5.setIngresoMensual(7500.00);

            clienteRepository.save(c1);
            clienteRepository.save(c2);
            clienteRepository.save(c3);
            clienteRepository.save(c4);
            clienteRepository.save(c5);

            // ------------------------
            // 3. Inmuebles de prueba
            // ------------------------
            Inmueble i1 = new Inmueble();
            i1.setTitulo("Depto San Miguel");
            i1.setUbicacion("San Miguel, Lima");
            i1.setPrecioVenta(180000.00);
            i1.setAreaConstruida(75.0);
            i1.setHabitaciones(3);

            Inmueble i2 = new Inmueble();
            i2.setTitulo("Casa Los Olivos");
            i2.setUbicacion("Los Olivos, Lima");
            i2.setPrecioVenta(250000.00);
            i2.setAreaConstruida(110.0);
            i2.setHabitaciones(4);

            Inmueble i3 = new Inmueble();
            i3.setTitulo("Depto Miraflores");
            i3.setUbicacion("Miraflores, Lima");
            i3.setPrecioVenta(320000.00);
            i3.setAreaConstruida(90.0);
            i3.setHabitaciones(3);

            Inmueble i4 = new Inmueble();
            i4.setTitulo("Casa Chorrillos");
            i4.setUbicacion("Chorrillos, Lima");
            i4.setPrecioVenta(210000.00);
            i4.setAreaConstruida(100.0);
            i4.setHabitaciones(4);

            Inmueble i5 = new Inmueble();
            i5.setTitulo("Depto La Molina");
            i5.setUbicacion("La Molina, Lima");
            i5.setPrecioVenta(290000.00);
            i5.setAreaConstruida(85.0);
            i5.setHabitaciones(3);

            inmuebleRepository.save(i1);
            inmuebleRepository.save(i2);
            inmuebleRepository.save(i3);
            inmuebleRepository.save(i4);
            inmuebleRepository.save(i5);

            // ------------------------
            // 4. Simulaciones de crédito de prueba
            //    (se generan automáticamente sus cuotas)
            // ------------------------

            // Simulación 1
            SimulacionCredito s1 = new SimulacionCredito();
            s1.setFechaSimulacion(LocalDate.now());
            s1.setMontoCredito(150000.00);
            s1.setCuotaInicial(30000.00);
            s1.setTasaAnual(0.11);           // 11% anual
            s1.setTipoTasa("Nominal");
            s1.setPlazoMeses(240);           // 20 años
            s1.setMoneda("PEN");
            s1.setTipoCambio(1.0);
            s1.setUsuario(u1);
            s1.setCliente(c1);
            s1.setInmueble(i1);
            simulacionCreditoService.registrar(s1);

            // Simulación 2
            SimulacionCredito s2 = new SimulacionCredito();
            s2.setFechaSimulacion(LocalDate.now());
            s2.setMontoCredito(200000.00);
            s2.setCuotaInicial(40000.00);
            s2.setTasaAnual(0.12);
            s2.setTipoTasa("Nominal");
            s2.setPlazoMeses(180);           // 15 años
            s2.setMoneda("PEN");
            s2.setTipoCambio(1.0);
            s2.setUsuario(u2);
            s2.setCliente(c2);
            s2.setInmueble(i2);
            simulacionCreditoService.registrar(s2);

            // Simulación 3
            SimulacionCredito s3 = new SimulacionCredito();
            s3.setFechaSimulacion(LocalDate.now());
            s3.setMontoCredito(250000.00);
            s3.setCuotaInicial(50000.00);
            s3.setTasaAnual(0.105);
            s3.setTipoTasa("Efectiva");
            s3.setPlazoMeses(240);
            s3.setMoneda("PEN");
            s3.setTipoCambio(1.0);
            s3.setUsuario(u3);
            s3.setCliente(c3);
            s3.setInmueble(i3);
            simulacionCreditoService.registrar(s3);

            // Simulación 4
            SimulacionCredito s4 = new SimulacionCredito();
            s4.setFechaSimulacion(LocalDate.now());
            s4.setMontoCredito(180000.00);
            s4.setCuotaInicial(36000.00);
            s4.setTasaAnual(0.115);
            s4.setTipoTasa("Nominal");
            s4.setPlazoMeses(120);           // 10 años
            s4.setMoneda("PEN");
            s4.setTipoCambio(1.0);
            s4.setUsuario(u4);
            s4.setCliente(c4);
            s4.setInmueble(i4);
            simulacionCreditoService.registrar(s4);

            // Simulación 5
            SimulacionCredito s5 = new SimulacionCredito();
            s5.setFechaSimulacion(LocalDate.now());
            s5.setMontoCredito(220000.00);
            s5.setCuotaInicial(44000.00);
            s5.setTasaAnual(0.10);
            s5.setTipoTasa("Efectiva");
            s5.setPlazoMeses(96);            // 8 años
            s5.setMoneda("PEN");
            s5.setTipoCambio(1.0);
            s5.setUsuario(u5);
            s5.setCliente(c5);
            s5.setInmueble(i5);
            simulacionCreditoService.registrar(s5);

            // Con esto tendrás:
            // - 5 usuarios
            // - 5 clientes
            // - 5 inmuebles
            // - 5 simulaciones
            // - muchas cuotas generadas automáticamente
        };
    }
}

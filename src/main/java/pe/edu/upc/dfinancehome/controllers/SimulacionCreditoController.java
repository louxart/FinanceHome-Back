package pe.edu.upc.dfinancehome.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.dfinancehome.entities.SimulacionCredito;
import pe.edu.upc.dfinancehome.services.SimulacionCreditoService;

import java.util.List;

@RestController
@RequestMapping("/simulaciones")
public class SimulacionCreditoController {

    @Autowired
    private SimulacionCreditoService simulacionCreditoService;

    @GetMapping
    public List<SimulacionCredito> listar() {
        return simulacionCreditoService.listar();
    }

    @GetMapping("/{id}")
    public SimulacionCredito obtenerPorId(@PathVariable("id") int id) {
        return simulacionCreditoService.obtenerPorId(id);
    }

    @PostMapping
    public SimulacionCredito registrar(@RequestBody SimulacionCredito simulacion) {
        return simulacionCreditoService.registrar(simulacion);
    }

    @PutMapping("/{id}")
    public SimulacionCredito actualizar(@PathVariable("id") int id,
                                        @RequestBody SimulacionCredito simulacion) {
        simulacion.setIdSimulacion(id);
        return simulacionCreditoService.actualizar(simulacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        simulacionCreditoService.eliminar(id);
    }
}

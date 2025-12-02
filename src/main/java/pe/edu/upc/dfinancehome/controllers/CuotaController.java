package pe.edu.upc.dfinancehome.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.dfinancehome.entities.Cuota;
import pe.edu.upc.dfinancehome.services.CuotaService;

import java.util.List;

@RestController
@RequestMapping("/cuotas")
public class CuotaController {

    @Autowired
    private CuotaService cuotaService;

    @GetMapping
    public List<Cuota> listar() {
        return cuotaService.listar();
    }

    @GetMapping("/{id}")
    public Cuota obtenerPorId(@PathVariable("id") int id) {
        return cuotaService.obtenerPorId(id);
    }

    @PostMapping
    public Cuota registrar(@RequestBody Cuota cuota) {
        return cuotaService.registrar(cuota);
    }

    @PutMapping("/{id}")
    public Cuota actualizar(@PathVariable("id") int id, @RequestBody Cuota cuota) {
        cuota.setIdCuota(id);
        return cuotaService.actualizar(cuota);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        cuotaService.eliminar(id);
    }

    // NUEVO: listar cronograma por simulación
    @GetMapping("/simulacion/{idSimulacion}")
    public List<Cuota> listarPorSimulacion(@PathVariable("idSimulacion") int idSimulacion) {
        return cuotaService.listarPorSimulacion(idSimulacion);
    }
}

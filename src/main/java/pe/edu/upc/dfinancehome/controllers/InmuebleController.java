package pe.edu.upc.dfinancehome.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.dfinancehome.entities.Inmueble;
import pe.edu.upc.dfinancehome.services.InmuebleService;

import java.util.List;

@RestController
@RequestMapping("/inmuebles")
public class InmuebleController {

    @Autowired
    private InmuebleService inmuebleService;

    @GetMapping
    public List<Inmueble> listar() {
        return inmuebleService.listar();
    }

    @GetMapping("/{id}")
    public Inmueble obtenerPorId(@PathVariable("id") int id) {
        return inmuebleService.obtenerPorId(id);
    }

    @PostMapping
    public Inmueble registrar(@RequestBody Inmueble inmueble) {
        return inmuebleService.registrar(inmueble);
    }

    @PutMapping("/{id}")
    public Inmueble actualizar(@PathVariable("id") int id, @RequestBody Inmueble inmueble) {
        inmueble.setIdInmueble(id);
        return inmuebleService.actualizar(inmueble);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        inmuebleService.eliminar(id);
    }
}

package pe.edu.upc.dfinancehome.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.dfinancehome.entities.Cliente;
import pe.edu.upc.dfinancehome.services.ClienteService;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    public Cliente obtenerPorId(@PathVariable("id") int id) {
        return clienteService.obtenerPorId(id);
    }

    @PostMapping
    public Cliente registrar(@RequestBody Cliente cliente) {
        return clienteService.registrar(cliente);
    }

    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable("id") int id, @RequestBody Cliente cliente) {
        cliente.setIdCliente(id);
        return clienteService.actualizar(cliente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        clienteService.eliminar(id);
    }
}

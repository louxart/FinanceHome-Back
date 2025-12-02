package pe.edu.upc.dfinancehome.services;

import pe.edu.upc.dfinancehome.entities.Cliente;

import java.util.List;

public interface ClienteService {

    Cliente registrar(Cliente cliente);

    Cliente actualizar(Cliente cliente);

    void eliminar(int idCliente);

    Cliente obtenerPorId(int idCliente);

    List<Cliente> listar();
}

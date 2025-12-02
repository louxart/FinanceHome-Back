package pe.edu.upc.dfinancehome.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.dfinancehome.entities.Cliente;
import pe.edu.upc.dfinancehome.repositories.ClienteRepository;
import pe.edu.upc.dfinancehome.services.ClienteService;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public Cliente registrar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public void eliminar(int idCliente) {
        clienteRepository.deleteById(idCliente);
    }

    @Override
    public Cliente obtenerPorId(int idCliente) {
        return clienteRepository.findById(idCliente).orElse(null);
    }

    @Override
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }
}

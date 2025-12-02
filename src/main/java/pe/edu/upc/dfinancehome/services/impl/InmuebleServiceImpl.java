package pe.edu.upc.dfinancehome.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.dfinancehome.entities.Inmueble;
import pe.edu.upc.dfinancehome.repositories.InmuebleRepository;
import pe.edu.upc.dfinancehome.services.InmuebleService;

import java.util.List;

@Service
public class InmuebleServiceImpl implements InmuebleService {

    @Autowired
    private InmuebleRepository inmuebleRepository;

    @Override
    public Inmueble registrar(Inmueble inmueble) {
        return inmuebleRepository.save(inmueble);
    }

    @Override
    public Inmueble actualizar(Inmueble inmueble) {
        return inmuebleRepository.save(inmueble);
    }

    @Override
    public void eliminar(int idInmueble) {
        inmuebleRepository.deleteById(idInmueble);
    }

    @Override
    public Inmueble obtenerPorId(int idInmueble) {
        return inmuebleRepository.findById(idInmueble).orElse(null);
    }

    @Override
    public List<Inmueble> listar() {
        return inmuebleRepository.findAll();
    }
}

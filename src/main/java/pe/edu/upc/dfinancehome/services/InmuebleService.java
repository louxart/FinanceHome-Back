package pe.edu.upc.dfinancehome.services;

import pe.edu.upc.dfinancehome.entities.Inmueble;

import java.util.List;

public interface InmuebleService {

    Inmueble registrar(Inmueble inmueble);

    Inmueble actualizar(Inmueble inmueble);

    void eliminar(int idInmueble);

    Inmueble obtenerPorId(int idInmueble);

    List<Inmueble> listar();
}

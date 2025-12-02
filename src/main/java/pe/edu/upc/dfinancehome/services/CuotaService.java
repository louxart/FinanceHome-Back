package pe.edu.upc.dfinancehome.services;

import pe.edu.upc.dfinancehome.entities.Cuota;

import java.util.List;

public interface CuotaService {

    Cuota registrar(Cuota cuota);
    Cuota actualizar(Cuota cuota);
    void eliminar(int idCuota);
    Cuota obtenerPorId(int idCuota);
    List<Cuota> listar();

    List<Cuota> listarPorSimulacion(int idSimulacion); // NUEVO
}

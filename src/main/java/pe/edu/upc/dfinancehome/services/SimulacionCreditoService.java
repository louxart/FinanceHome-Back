package pe.edu.upc.dfinancehome.services;

import pe.edu.upc.dfinancehome.entities.SimulacionCredito;

import java.util.List;

public interface SimulacionCreditoService {

    SimulacionCredito registrar(SimulacionCredito simulacion);

    SimulacionCredito actualizar(SimulacionCredito simulacion);

    void eliminar(int idSimulacion);

    SimulacionCredito obtenerPorId(int idSimulacion);

    List<SimulacionCredito> listar();
}

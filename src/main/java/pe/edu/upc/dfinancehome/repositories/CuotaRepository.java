package pe.edu.upc.dfinancehome.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.dfinancehome.entities.Cuota;

import java.util.List;

public interface CuotaRepository extends JpaRepository<Cuota, Integer> {

    List<Cuota> findBySimulacionCredito_IdSimulacion(int idSimulacion);
}

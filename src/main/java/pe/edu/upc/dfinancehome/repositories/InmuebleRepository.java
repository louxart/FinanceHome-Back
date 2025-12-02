package pe.edu.upc.dfinancehome.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.dfinancehome.entities.Inmueble;

public interface InmuebleRepository extends JpaRepository<Inmueble, Integer> {
}

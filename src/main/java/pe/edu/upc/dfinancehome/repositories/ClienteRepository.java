package pe.edu.upc.dfinancehome.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.dfinancehome.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}

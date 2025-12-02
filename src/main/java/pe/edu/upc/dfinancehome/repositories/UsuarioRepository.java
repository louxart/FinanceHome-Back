// UsuarioRepository.java
package pe.edu.upc.dfinancehome.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.dfinancehome.entities.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByEmail(String email);
}

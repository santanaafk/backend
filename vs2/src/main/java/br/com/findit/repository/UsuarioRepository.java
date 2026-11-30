package br.com.findit.repository;
import br.com.findit.model.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario,Long>{
  Optional<Usuario> findByEmail(String email);
  boolean existsByEmail(String email);
}

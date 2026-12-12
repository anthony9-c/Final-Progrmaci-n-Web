package pe.panaservice.siga.repository;
import pe.panaservice.siga.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface MaterialRepository extends JpaRepository<Material,Long> {
 Optional<Material> findByCodigo(String codigo);
}

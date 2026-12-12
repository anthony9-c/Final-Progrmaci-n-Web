package pe.panaservice.siga.repository;
import pe.panaservice.siga.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MovimientoRepository extends JpaRepository<Movimiento,Long> {
 List<Movimiento> findTop100ByOrderByFechaDesc();
 List<Movimiento> findByMaterialIdOrderByFechaDesc(Long materialId);
}

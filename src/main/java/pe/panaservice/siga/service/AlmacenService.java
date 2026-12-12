package pe.panaservice.siga.service;
import pe.panaservice.siga.model.*;
import pe.panaservice.siga.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.*;
@Service
public class AlmacenService {
 private final MaterialRepository materiales; private final CategoriaRepository categorias; private final MovimientoRepository movimientos;
 public AlmacenService(MaterialRepository m,CategoriaRepository c,MovimientoRepository r){materiales=m;categorias=c;movimientos=r;}
 public List<Material> listarMateriales(){return materiales.findAll();}
 public Optional<Material> buscarMaterial(Long id){return materiales.findById(id);}
 public List<Categoria> listarCategorias(){return categorias.findAll();}
 public List<Movimiento> ultimosMovimientos(){return movimientos.findTop100ByOrderByFechaDesc();}
 public BigDecimal stock(Long materialId){
  BigDecimal total=BigDecimal.ZERO;
  for(Movimiento m:movimientos.findByMaterialIdOrderByFechaDesc(materialId)){
   total = m.getTipo()==Movimiento.Tipo.ENTRADA ? total.add(m.getCantidad()) : total.subtract(m.getCantidad());
  }
  return total;
 }
 public long contarMateriales(){return materiales.count();}
 public long contarStockBajo(){
  return materiales.findAll().stream().filter(m->stock(m.getId()).compareTo(m.getStockMinimo())<=0).count();
 }
 public Material guardar(Material m){return materiales.save(m);}
 public void desactivar(Long id){Material m=materiales.findById(id).orElseThrow();m.setActivo(false);materiales.save(m);}
 @Transactional
 public Movimiento registrarMovimiento(Movimiento mov){
  if(mov.getCantidad()==null || mov.getCantidad().compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
  Material mat=materiales.findById(mov.getMaterial().getId()).orElseThrow();
  if(mov.getTipo()==Movimiento.Tipo.SALIDA && stock(mat.getId()).compareTo(mov.getCantidad())<0)
   throw new IllegalArgumentException("Stock insuficiente. Verifique las existencias.");
  mov.setMaterial(mat);
  return movimientos.save(mov);
 }
}

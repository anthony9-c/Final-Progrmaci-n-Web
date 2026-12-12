package pe.panaservice.siga.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="movimientos")
public class Movimiento {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Material material;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Tipo tipo;
 @Column(nullable=false) private BigDecimal cantidad;
 private String documento;
 private String responsable;
 private String observacion;
 private LocalDateTime fecha=LocalDateTime.now();
 public enum Tipo { ENTRADA, SALIDA }
 public Long getId(){return id;} public Material getMaterial(){return material;} public void setMaterial(Material v){material=v;}
 public Tipo getTipo(){return tipo;} public void setTipo(Tipo v){tipo=v;}
 public BigDecimal getCantidad(){return cantidad;} public void setCantidad(BigDecimal v){cantidad=v;}
 public String getDocumento(){return documento;} public void setDocumento(String v){documento=v;}
 public String getResponsable(){return responsable;} public void setResponsable(String v){responsable=v;}
 public String getObservacion(){return observacion;} public void setObservacion(String v){observacion=v;}
 public LocalDateTime getFecha(){return fecha;}
}

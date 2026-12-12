package pe.panaservice.siga.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="materiales")
public class Material {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false, unique=true, length=50) private String codigo;
 @NotBlank @Column(nullable=false, length=200) private String descripcion;
 @ManyToOne(optional=false) @JoinColumn(name="categoria_id") private Categoria categoria;
 @NotBlank @Column(nullable=false, length=30) private String unidadMedida;
 @Column(length=100) private String ubicacion;
 @NotNull @DecimalMin("0.0") private BigDecimal stockMinimo=BigDecimal.ZERO;
 @NotNull @DecimalMin("0.0") private BigDecimal stockInicial=BigDecimal.ZERO;
 private boolean activo=true;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getCodigo(){return codigo;} public void setCodigo(String v){codigo=v;}
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
 public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria v){categoria=v;}
 public String getUnidadMedida(){return unidadMedida;} public void setUnidadMedida(String v){unidadMedida=v;}
 public String getUbicacion(){return ubicacion;} public void setUbicacion(String v){ubicacion=v;}
 public BigDecimal getStockMinimo(){return stockMinimo;} public void setStockMinimo(BigDecimal v){stockMinimo=v;}
 public BigDecimal getStockInicial(){return stockInicial;} public void setStockInicial(BigDecimal v){stockInicial=v;}
 public boolean isActivo(){return activo;} public void setActivo(boolean v){activo=v;}
}

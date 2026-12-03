package cl.pixelgame.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="producto")
public class Producto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String nombre;
 @Column(length=1000) private String descripcion;
 @Column(nullable=false, precision=12, scale=2) private BigDecimal precio;
 @Column(precision=12, scale=2) private BigDecimal precioAnterior;
 private Integer stock;
 private String imagen;
 private Boolean oferta=false;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="categoria_id") private Categoria categoria;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
 public BigDecimal getPrecio(){return precio;} public void setPrecio(BigDecimal v){precio=v;}
 public BigDecimal getPrecioAnterior(){return precioAnterior;} public void setPrecioAnterior(BigDecimal v){precioAnterior=v;}
 public Integer getStock(){return stock;} public void setStock(Integer v){stock=v;}
 public String getImagen(){return imagen;} public void setImagen(String v){imagen=v;}
 public Boolean getOferta(){return oferta;} public void setOferta(Boolean v){oferta=v;}
 public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria v){categoria=v;}
}

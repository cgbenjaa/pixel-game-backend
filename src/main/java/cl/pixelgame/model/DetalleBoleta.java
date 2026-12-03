package cl.pixelgame.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="detalle_boleta")
public class DetalleBoleta {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="boleta_id") private Boleta boleta;
 @ManyToOne(optional=false) @JoinColumn(name="producto_id") private Producto producto;
 private Integer cantidad;
 @Column(precision=12,scale=2) private BigDecimal precioUnitario;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Boleta getBoleta(){return boleta;} public void setBoleta(Boleta v){boleta=v;}
 public Producto getProducto(){return producto;} public void setProducto(Producto v){producto=v;}
 public Integer getCantidad(){return cantidad;} public void setCantidad(Integer v){cantidad=v;}
 public BigDecimal getPrecioUnitario(){return precioUnitario;} public void setPrecioUnitario(BigDecimal v){precioUnitario=v;}
}

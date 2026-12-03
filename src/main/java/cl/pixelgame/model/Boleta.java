package cl.pixelgame.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity @Table(name="boleta")
public class Boleta {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="usuario_id") private Usuario usuario;
 private LocalDateTime fecha=LocalDateTime.now();
 @Column(precision=12,scale=2) private BigDecimal total;
 @OneToMany(mappedBy="boleta",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER) private List<DetalleBoleta> detalles=new ArrayList<>();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Usuario getUsuario(){return usuario;} public void setUsuario(Usuario v){usuario=v;}
 public LocalDateTime getFecha(){return fecha;} public void setFecha(LocalDateTime v){fecha=v;}
 public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal v){total=v;}
 public List<DetalleBoleta> getDetalles(){return detalles;} public void setDetalles(List<DetalleBoleta> v){detalles=v;}
}

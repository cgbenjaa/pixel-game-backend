package cl.pixelgame.model;
import jakarta.persistence.*;
@Entity @Table(name="usuario")
public class Usuario {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String nombre;
 @Column(unique=true, nullable=false) private String correo;
 @Column(nullable=false) private String password;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Rol rol=Rol.CLIENTE;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 public String getCorreo(){return correo;} public void setCorreo(String v){correo=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public Rol getRol(){return rol;} public void setRol(Rol v){rol=v;}
}

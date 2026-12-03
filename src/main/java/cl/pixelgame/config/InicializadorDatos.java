package cl.pixelgame.config;
import cl.pixelgame.model.*;
import cl.pixelgame.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class InicializadorDatos {
 @Bean CommandLineRunner iniciar(CategoriaRepository categorias,UsuarioRepository usuarios,ProductoRepository productos,PasswordEncoder encoder){return args->{
  String[] nombres={"Acción","RPG","Mundo abierto","Aventura","Plataforma","Deportes"};
  for(String nombre:nombres)if(categorias.findAll().stream().noneMatch(c->c.getNombre().equals(nombre))){Categoria c=new Categoria();c.setNombre(nombre);categorias.save(c);}
  if(productos.count()==0){String[][] juegos={{"Elden Ring","RPG","Explora las Tierras Intermedias y supera grandes desafíos.","19990","24990","12","/imagenes/elden.avif","true"},{"Marvel's Spider-Man","Acción","Recorre la ciudad y vive una aventura como Spider-Man.","24990","24990","8","/imagenes/spiderman.webp","false"},{"Grand Theft Auto V","Mundo abierto","Explora Los Santos en una historia llena de acción.","14990","19990","15","/imagenes/gta.jpg","true"},{"The Legend of Zelda","Aventura","Descubre un mundo de aventura y exploración.","29990","29990","6","/imagenes/zelda.avif","false"},{"Hollow Knight","Plataforma","Viaja por un reino subterráneo dibujado a mano.","8990","11990","20","/imagenes/Hollow_Knight_2026_cover_art.jpg","true"}};
   for(String[] j:juegos){Producto x=new Producto();x.setNombre(j[0]);x.setDescripcion(j[2]);x.setPrecio(new java.math.BigDecimal(j[3]));x.setPrecioAnterior(new java.math.BigDecimal(j[4]));x.setStock(Integer.valueOf(j[5]));x.setImagen(j[6]);x.setOferta(Boolean.valueOf(j[7]));x.setCategoria(categorias.findAll().stream().filter(c->c.getNombre().equals(j[1])).findFirst().orElse(null));productos.save(x);}}
  crearUsuario(usuarios,encoder,"Administrador","admin@pixelgame.cl","Admin1234!",Rol.ADMIN);
  crearUsuario(usuarios,encoder,"Vendedor","vendedor@pixelgame.cl","Vendedor123!",Rol.VENDEDOR);
 };}
 private void crearUsuario(UsuarioRepository usuarios,PasswordEncoder encoder,String nombre,String correo,String clave,Rol rol){if(usuarios.findByCorreo(correo).isEmpty()){Usuario u=new Usuario();u.setNombre(nombre);u.setCorreo(correo);u.setPassword(encoder.encode(clave));u.setRol(rol);usuarios.save(u);}}
}

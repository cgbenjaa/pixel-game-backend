package cl.pixelgame.controller;
import cl.pixelgame.model.*;
import cl.pixelgame.repository.*;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
@RestController @RequestMapping("/api/v1/boletas")
public class BoletaController {
 private final BoletaRepository boletas; private final UsuarioRepository usuarios; private final ProductoRepository productos;
 public BoletaController(BoletaRepository b,UsuarioRepository u,ProductoRepository p){boletas=b;usuarios=u;productos=p;}
 public record Item(Long productoId,Integer cantidad){}
 public record Compra(List<Item> items){}
 public record DetalleSalida(Long productoId,String nombreProducto,Integer cantidad,BigDecimal precioUnitario,BigDecimal subtotal){}
 public record BoletaSalida(Long id,LocalDateTime fecha,BigDecimal total,String correoUsuario,List<DetalleSalida> detalles){}
 private BoletaSalida salida(Boleta b){List<DetalleSalida> ds=b.getDetalles().stream().map(d->new DetalleSalida(d.getProducto().getId(),d.getProducto().getNombre(),d.getCantidad(),d.getPrecioUnitario(),d.getPrecioUnitario().multiply(BigDecimal.valueOf(d.getCantidad())))).toList();return new BoletaSalida(b.getId(),b.getFecha(),b.getTotal(),b.getUsuario().getCorreo(),ds);}
 @PostMapping @Transactional public ResponseEntity<?> crear(@RequestBody Compra compra,Authentication auth){
  if(compra==null||compra.items()==null||compra.items().isEmpty())return ResponseEntity.badRequest().body(Map.of("mensaje","La compra no contiene productos"));
  Usuario usuario=usuarios.findByCorreo(auth.getName()).orElseThrow();Boleta boleta=new Boleta();boleta.setUsuario(usuario);BigDecimal total=BigDecimal.ZERO;
  Map<Long,Integer> cantidades=new LinkedHashMap<>();
  for(Item item:compra.items()){
   if(item.productoId()==null||item.cantidad()==null||item.cantidad()<1)return ResponseEntity.badRequest().body(Map.of("mensaje","Producto o cantidad inválida"));
   cantidades.merge(item.productoId(),item.cantidad(),Integer::sum);
  }
  List<Producto> encontrados=new ArrayList<>();
  for(Map.Entry<Long,Integer> entrada:cantidades.entrySet()){
   Item item=new Item(entrada.getKey(),entrada.getValue());
   if(item.productoId()==null||item.cantidad()==null||item.cantidad()<1)return ResponseEntity.badRequest().body(Map.of("mensaje","Producto o cantidad inválida"));
   Producto producto=productos.findById(item.productoId()).orElse(null);
   if(producto==null)return ResponseEntity.badRequest().body(Map.of("mensaje","Uno de los productos ya no existe"));
   if(producto.getStock()==null||producto.getStock()<item.cantidad())return ResponseEntity.badRequest().body(Map.of("mensaje","Stock insuficiente para "+producto.getNombre()));
   encontrados.add(producto);
  }
  for(int indice=0;indice<cantidades.size();indice++){
   Map.Entry<Long,Integer> entrada=new ArrayList<>(cantidades.entrySet()).get(indice);Item item=new Item(entrada.getKey(),entrada.getValue());Producto producto=encontrados.get(indice);
   producto.setStock(producto.getStock()-item.cantidad());productos.save(producto);
   DetalleBoleta detalle=new DetalleBoleta();detalle.setBoleta(boleta);detalle.setProducto(producto);detalle.setCantidad(item.cantidad());detalle.setPrecioUnitario(producto.getPrecio());boleta.getDetalles().add(detalle);
   total=total.add(producto.getPrecio().multiply(BigDecimal.valueOf(item.cantidad())));
  }
  boleta.setTotal(total);return ResponseEntity.status(HttpStatus.CREATED).body(salida(boletas.save(boleta)));
 }
 @GetMapping @Transactional(readOnly=true) public List<BoletaSalida> listar(Authentication auth){Usuario usuario=usuarios.findByCorreo(auth.getName()).orElseThrow();List<Boleta> lista=(usuario.getRol()==Rol.ADMIN||usuario.getRol()==Rol.VENDEDOR)?boletas.findAll():boletas.findByUsuarioId(usuario.getId());return lista.stream().map(this::salida).toList();}
 @GetMapping("/{id}") @Transactional(readOnly=true) public ResponseEntity<?> detalle(@PathVariable Long id,Authentication auth){Usuario usuario=usuarios.findByCorreo(auth.getName()).orElseThrow();return boletas.findById(id).filter(b->usuario.getRol()==Rol.ADMIN||usuario.getRol()==Rol.VENDEDOR||b.getUsuario().getId().equals(usuario.getId())).<ResponseEntity<?>>map(b->ResponseEntity.ok(salida(b))).orElseGet(()->ResponseEntity.notFound().build());}
}

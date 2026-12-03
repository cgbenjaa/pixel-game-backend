package cl.pixelgame.controller;
import cl.pixelgame.model.*;
import cl.pixelgame.repository.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
@RestController @RequestMapping("/api/v1/productos")
public class ProductoController {
 private final ProductoRepository productos; private final CategoriaRepository categorias;
 public ProductoController(ProductoRepository p,CategoriaRepository c){productos=p;categorias=c;}
 public record ProductoEntrada(String nombre,String categoria,String descripcion,BigDecimal precio,BigDecimal precioAnterior,Integer stock,String imagen,Boolean oferta){}
 public record ProductoSalida(Long id,String nombre,String categoria,String descripcion,BigDecimal precio,BigDecimal precioAnterior,Integer stock,String imagen,Boolean oferta){}
 private ProductoSalida salida(Producto p){return new ProductoSalida(p.getId(),p.getNombre(),p.getCategoria()==null?"Sin categoría":p.getCategoria().getNombre(),p.getDescripcion(),p.getPrecio(),p.getPrecioAnterior()==null?p.getPrecio():p.getPrecioAnterior(),p.getStock(),p.getImagen(),p.getOferta());}
 private Producto convertir(ProductoEntrada d,Producto p){
  p.setNombre(d.nombre().trim());p.setDescripcion(d.descripcion());p.setPrecio(d.precio());p.setPrecioAnterior(d.precioAnterior()==null?d.precio():d.precioAnterior());p.setStock(d.stock());p.setImagen(d.imagen());p.setOferta(Boolean.TRUE.equals(d.oferta()));
  if(d.categoria()!=null&&!d.categoria().isBlank()){Categoria c=categorias.findAll().stream().filter(x->x.getNombre().equalsIgnoreCase(d.categoria())).findFirst().orElseGet(()->{Categoria n=new Categoria();n.setNombre(d.categoria());return categorias.save(n);});p.setCategoria(c);}
  return p;
 }
 private boolean valido(ProductoEntrada d){return d.nombre()!=null&&!d.nombre().isBlank()&&d.precio()!=null&&d.precio().compareTo(BigDecimal.ZERO)>=0&&d.stock()!=null&&d.stock()>=0;}
 @GetMapping public List<ProductoSalida> listar(){return productos.findAll().stream().map(this::salida).collect(Collectors.toList());}
 @GetMapping("/{id}") public ResponseEntity<?> detalle(@PathVariable Long id){return productos.findById(id).<ResponseEntity<?>>map(x->ResponseEntity.ok(salida(x))).orElseGet(()->ResponseEntity.notFound().build());}
 @PostMapping public ResponseEntity<?> crear(@RequestBody ProductoEntrada d){if(!valido(d))return ResponseEntity.badRequest().body(Map.of("mensaje","Nombre, precio y stock son obligatorios y deben ser válidos"));return ResponseEntity.status(HttpStatus.CREATED).body(salida(productos.save(convertir(d,new Producto()))));}
 @PutMapping("/{id}") public ResponseEntity<?> actualizar(@PathVariable Long id,@RequestBody ProductoEntrada d){if(!valido(d))return ResponseEntity.badRequest().body(Map.of("mensaje","Datos de producto inválidos"));return productos.findById(id).<ResponseEntity<?>>map(x->ResponseEntity.ok(salida(productos.save(convertir(d,x))))).orElseGet(()->ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<?> eliminar(@PathVariable Long id){if(!productos.existsById(id))return ResponseEntity.notFound().build();productos.deleteById(id);return ResponseEntity.ok(Map.of("mensaje","Producto eliminado"));}
}

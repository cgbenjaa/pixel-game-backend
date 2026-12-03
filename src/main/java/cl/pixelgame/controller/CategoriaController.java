package cl.pixelgame.controller;
import cl.pixelgame.model.Categoria;
import cl.pixelgame.repository.CategoriaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/categorias")
public class CategoriaController {
 private final CategoriaRepository repo; public CategoriaController(CategoriaRepository r){repo=r;}
 @GetMapping public List<Categoria> listar(){return repo.findAll();}
}

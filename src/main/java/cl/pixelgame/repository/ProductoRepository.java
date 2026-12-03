package cl.pixelgame.repository;
import cl.pixelgame.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoRepository extends JpaRepository<Producto,Long> {}

package cl.pixelgame.repository;
import cl.pixelgame.model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BoletaRepository extends JpaRepository<Boleta,Long> { List<Boleta> findByUsuarioId(Long usuarioId); }

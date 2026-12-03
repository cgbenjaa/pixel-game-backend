package cl.pixelgame.security;
import cl.pixelgame.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
@Service
public class CustomUserDetailsService implements UserDetailsService {
 private final UsuarioRepository usuarios;
 public CustomUserDetailsService(UsuarioRepository usuarios){this.usuarios=usuarios;}
 @Override public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
  var u=usuarios.findByCorreo(correo).orElseThrow(()->new UsernameNotFoundException("Usuario no encontrado"));
  return User.withUsername(u.getCorreo()).password(u.getPassword()).roles(u.getRol().name()).build();
 }
}

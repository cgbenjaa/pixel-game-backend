package cl.pixelgame.controller;
import cl.pixelgame.model.*;
import cl.pixelgame.repository.UsuarioRepository;
import cl.pixelgame.security.JwtService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/v1/auth")
public class AuthController {
 private final UsuarioRepository usuarios; private final PasswordEncoder encoder; private final AuthenticationManager auth; private final JwtService jwt;
 public AuthController(UsuarioRepository u,PasswordEncoder e,AuthenticationManager a,JwtService j){usuarios=u;encoder=e;auth=a;jwt=j;}
 public record Registro(@NotBlank String nombre,@NotBlank @Email String correo,@NotBlank @Size(min=6) String password){}
 public record Login(@NotBlank @Email String correo,@NotBlank String password){}
 @PostMapping("/registro") public ResponseEntity<?> registro(@Valid @RequestBody Registro r){
  if(usuarios.findByCorreo(r.correo()).isPresent())return ResponseEntity.badRequest().body(Map.of("mensaje","El correo ya está registrado"));
  Usuario u=new Usuario();u.setNombre(r.nombre());u.setCorreo(r.correo());u.setPassword(encoder.encode(r.password()));u.setRol(Rol.CLIENTE);usuarios.save(u);
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje","Cuenta creada"));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody Login l){
  try{auth.authenticate(new UsernamePasswordAuthenticationToken(l.correo(),l.password()));}catch(AuthenticationException e){return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("mensaje","Correo o contraseña incorrectos"));}
  Usuario u=usuarios.findByCorreo(l.correo()).orElseThrow();
  return ResponseEntity.ok(Map.of("token",jwt.generar(u.getCorreo(),u.getRol().name()),"correo",u.getCorreo(),"nombre",u.getNombre(),"rol",u.getRol().name()));
 }
}

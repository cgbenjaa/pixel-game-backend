package cl.pixelgame.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
@Service
public class JwtService {
 @Value("${app.jwt.secret}") private String secret;
 @Value("${app.jwt.expiration-ms}") private long expiration;
 private SecretKey key(){return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
 public String generar(String correo, String rol){
  return Jwts.builder().subject(correo).claim("rol",rol).issuedAt(new Date())
   .expiration(new Date(System.currentTimeMillis()+expiration)).signWith(key()).compact();
 }
 public String obtenerCorreo(String token){return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload().getSubject();}
 public boolean valido(String token){try{obtenerCorreo(token);return true;}catch(Exception e){return false;}}
}

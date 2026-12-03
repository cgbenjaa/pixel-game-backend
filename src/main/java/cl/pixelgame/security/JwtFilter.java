package cl.pixelgame.security;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component
public class JwtFilter extends OncePerRequestFilter {
 private final JwtService jwt; private final CustomUserDetailsService users;
 public JwtFilter(JwtService jwt,CustomUserDetailsService users){this.jwt=jwt;this.users=users;}
 @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain) throws ServletException,IOException {
  String header=req.getHeader("Authorization");
  if(header!=null && header.startsWith("Bearer ")){
   String token=header.substring(7);
   if(jwt.valido(token)){
    String correo=jwt.obtenerCorreo(token);
    if(SecurityContextHolder.getContext().getAuthentication()==null){
     UserDetails user=users.loadUserByUsername(correo);
     var auth=new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
     auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));
     SecurityContextHolder.getContext().setAuthentication(auth);
    }
   }
  }
  chain.doFilter(req,res);
 }
}

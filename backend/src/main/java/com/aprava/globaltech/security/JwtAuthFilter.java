package com.aprava.globaltech.security;
import com.aprava.globaltech.repository.AdminRepository;
import jakarta.servlet.*; import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component; import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException; import java.util.List;
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
 private final JwtService jwt; private final AdminRepository admins;
 public JwtAuthFilter(JwtService jwt,AdminRepository admins){this.jwt=jwt;this.admins=admins;}
 @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
  String h=req.getHeader("Authorization");
  if(h!=null&&h.startsWith("Bearer ")&&SecurityContextHolder.getContext().getAuthentication()==null){
   String token=h.substring(7);
   if(jwt.valid(token)){String email=jwt.subject(token);admins.findByEmailIgnoreCase(email).filter(a->a.isEnabled()).ifPresent(a->{
    var auth=new UsernamePasswordAuthenticationToken(a.getEmail(),null,List.of(new SimpleGrantedAuthority("ROLE_"+a.getRole())));
    SecurityContextHolder.getContext().setAuthentication(auth);
   });}
  }
  chain.doFilter(req,res);
 }
}

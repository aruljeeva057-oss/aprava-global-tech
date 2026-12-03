package com.aprava.globaltech.security;
import io.jsonwebtoken.Jwts; import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey; import java.nio.charset.StandardCharsets; import java.util.Date;
import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service;
@Service
public class JwtService {
 private final SecretKey key; private final long expiration;
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expiration){
  byte[] bytes;
  try { bytes=java.util.Base64.getDecoder().decode(secret); } catch(IllegalArgumentException ex){bytes=secret.getBytes(StandardCharsets.UTF_8);}
  if(bytes.length<32) throw new IllegalArgumentException("JWT_SECRET must provide at least 256 bits.");
  this.key=Keys.hmacShaKeyFor(bytes); this.expiration=expiration;
 }
 public String generate(String email,String role){long now=System.currentTimeMillis();return Jwts.builder().subject(email).claim("role",role).issuedAt(new Date(now)).expiration(new Date(now+expiration)).signWith(key).compact();}
 public String subject(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();}
 public boolean valid(String token){try{Jwts.parser().verifyWith(key).build().parseSignedClaims(token);return true;}catch(Exception e){return false;}}
}

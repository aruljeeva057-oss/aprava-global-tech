package com.aprava.globaltech.controller;
import com.aprava.globaltech.dto.LoginRequest; import com.aprava.globaltech.repository.AdminRepository; import com.aprava.globaltech.security.JwtService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AdminRepository admins; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(AdminRepository a,PasswordEncoder e,JwtService j){admins=a;encoder=e;jwt=j;}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req){
  return admins.findByEmailIgnoreCase(req.email()).filter(a->a.isEnabled()&&encoder.matches(req.password(),a.getPasswordHash()))
   .<ResponseEntity<?>>map(a->ResponseEntity.ok(Map.of("token",jwt.generate(a.getEmail(),a.getRole()),"name",a.getName(),"email",a.getEmail())))
   .orElseGet(()->ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","Invalid email or password.")));
 }
}

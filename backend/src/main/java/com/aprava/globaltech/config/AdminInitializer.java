package com.aprava.globaltech.config;
import com.aprava.globaltech.entity.Admin; import com.aprava.globaltech.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Value; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class AdminInitializer {
 @Bean CommandLineRunner initializeAdmin(AdminRepository repo,PasswordEncoder encoder,
  @Value("${app.admin.name}") String name,@Value("${app.admin.email}") String email,@Value("${app.admin.password}") String password){
  return args->{if(password==null||password.isBlank()||password.equals("CHANGE_ME")) throw new IllegalStateException("Set ADMIN_PASSWORD before starting the backend.");
   if(repo.findByEmailIgnoreCase(email).isEmpty()){Admin a=new Admin();a.setName(name);a.setEmail(email.toLowerCase());a.setPasswordHash(encoder.encode(password));a.setRole("ADMIN");a.setEnabled(true);repo.save(a);}
  };
 }
}

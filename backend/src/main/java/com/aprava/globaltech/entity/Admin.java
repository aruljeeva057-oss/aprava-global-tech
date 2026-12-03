package com.aprava.globaltech.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="admins")
public class Admin {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=120) private String name;
 @Column(nullable=false,unique=true,length=180) private String email;
 @Column(name="password_hash",nullable=false) private String passwordHash;
 @Column(nullable=false,length=30) private String role="ADMIN";
 private boolean enabled=true;
 @Column(name="created_at",updatable=false) private Instant createdAt;
 @Column(name="updated_at") private Instant updatedAt;
 @PrePersist void create(){createdAt=Instant.now();updatedAt=createdAt;}
 @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
}

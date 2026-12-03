package com.aprava.globaltech.entity;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="business_services")
public class BusinessService {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=180) private String name;
 @Column(nullable=false,length=50) private String category;
 @Column(columnDefinition="TEXT") private String description;
 private boolean active=true;
 @Column(name="created_at",updatable=false) private Instant createdAt;
 @Column(name="updated_at") private Instant updatedAt;
 @PrePersist void create(){createdAt=Instant.now();updatedAt=createdAt;} @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}

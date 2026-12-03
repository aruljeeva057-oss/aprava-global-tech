package com.aprava.globaltech.entity;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=180) private String name;
 @Column(nullable=false,length=100) private String category;
 @Column(columnDefinition="TEXT") private String description;
 @Column(name="image_url",length=500) private String imageUrl;
 private boolean active=true;
 @Column(name="created_at",updatable=false) private Instant createdAt;
 @Column(name="updated_at") private Instant updatedAt;
 @PrePersist void create(){createdAt=Instant.now();updatedAt=createdAt;} @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}

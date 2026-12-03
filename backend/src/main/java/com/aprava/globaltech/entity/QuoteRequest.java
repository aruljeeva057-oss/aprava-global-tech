package com.aprava.globaltech.entity;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="quote_requests")
public class QuoteRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=120) private String name;
 @Column(nullable=false,length=180) private String email;
 @Column(length=150) private String company;
 @Column(length=100) private String country;
 @Column(nullable=false,length=200) private String product;
 @Column(length=100) private String quantity;
 @Column(nullable=false,columnDefinition="TEXT") private String requirements;
 @Column(nullable=false,length=30) private String status="NEW";
 @Column(name="created_at",updatable=false) private Instant createdAt;
 @Column(name="updated_at") private Instant updatedAt;
 @PrePersist void create(){createdAt=Instant.now();updatedAt=createdAt;} @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getCompany(){return company;} public void setCompany(String v){company=v;}
 public String getCountry(){return country;} public void setCountry(String v){country=v;} public String getProduct(){return product;} public void setProduct(String v){product=v;}
 public String getQuantity(){return quantity;} public void setQuantity(String v){quantity=v;} public String getRequirements(){return requirements;} public void setRequirements(String v){requirements=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;} public Instant getCreatedAt(){return createdAt;}
}

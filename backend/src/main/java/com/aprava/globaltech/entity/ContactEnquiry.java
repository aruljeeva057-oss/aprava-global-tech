package com.aprava.globaltech.entity;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="contact_enquiries")
public class ContactEnquiry {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=120) private String name;
 @Column(nullable=false,length=180) private String email;
 @Column(length=30) private String phone;
 @Column(length=100) private String country;
 @Column(length=150) private String company;
 @Column(nullable=false,length=100) private String service;
 @Column(nullable=false,columnDefinition="TEXT") private String message;
 @Column(nullable=false,length=30) private String status="NEW";
 @Column(name="created_at",updatable=false) private Instant createdAt;
 @Column(name="updated_at") private Instant updatedAt;
 @PrePersist void create(){createdAt=Instant.now();updatedAt=createdAt;} @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getCountry(){return country;} public void setCountry(String v){country=v;} public String getCompany(){return company;} public void setCompany(String v){company=v;}
 public String getService(){return service;} public void setService(String v){service=v;} public String getMessage(){return message;} public void setMessage(String v){message=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;} public Instant getCreatedAt(){return createdAt;}
}

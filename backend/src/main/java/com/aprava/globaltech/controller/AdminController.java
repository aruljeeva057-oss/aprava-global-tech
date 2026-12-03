package com.aprava.globaltech.controller;
import com.aprava.globaltech.dto.*; import com.aprava.globaltech.entity.*; import com.aprava.globaltech.repository.*;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final ContactEnquiryRepository contacts; private final QuoteRequestRepository quotes; private final ProductRepository products; private final BusinessServiceRepository services;
 public AdminController(ContactEnquiryRepository c,QuoteRequestRepository q,ProductRepository p,BusinessServiceRepository s){contacts=c;quotes=q;products=p;services=s;}
 @GetMapping("/dashboard") public Map<String,Long> dashboard(){return Map.of("totalEnquiries",contacts.count(),"newEnquiries",contacts.countByStatus("NEW"),"totalQuotes",quotes.count(),"newQuotes",quotes.countByStatus("NEW"),"totalProducts",products.count());}
 @GetMapping("/enquiries") public List<ContactEnquiry> enquiries(){return contacts.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC,"createdAt"));}
 @PatchMapping("/enquiries/{id}") public ContactEnquiry updateEnquiry(@PathVariable Long id,@Valid @RequestBody StatusRequest r){var e=contacts.findById(id).orElseThrow(()->new NoSuchElementException("Enquiry not found"));e.setStatus(r.status());return contacts.save(e);}
 @DeleteMapping("/enquiries/{id}") public ResponseEntity<Void> deleteEnquiry(@PathVariable Long id){contacts.delete(contacts.findById(id).orElseThrow(()->new NoSuchElementException("Enquiry not found")));return ResponseEntity.noContent().build();}
 @GetMapping("/quotes") public List<QuoteRequest> quotes(){return quotes.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC,"createdAt"));}
 @PatchMapping("/quotes/{id}") public QuoteRequest updateQuote(@PathVariable Long id,@Valid @RequestBody StatusRequest r){var q=quotes.findById(id).orElseThrow(()->new NoSuchElementException("Quote not found"));q.setStatus(r.status());return quotes.save(q);}
 @GetMapping("/products") public List<Product> allProducts(){return products.findAll();}
 @PostMapping("/products") public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest r){Product p=new Product();apply(p,r);return ResponseEntity.status(HttpStatus.CREATED).body(products.save(p));}
 @PutMapping("/products/{id}") public Product updateProduct(@PathVariable Long id,@Valid @RequestBody ProductRequest r){Product p=products.findById(id).orElseThrow(()->new NoSuchElementException("Product not found"));apply(p,r);return products.save(p);}
 @DeleteMapping("/products/{id}") public ResponseEntity<Void> deleteProduct(@PathVariable Long id){products.delete(products.findById(id).orElseThrow(()->new NoSuchElementException("Product not found")));return ResponseEntity.noContent().build();}
 @GetMapping("/services") public List<BusinessService> allServices(){return services.findAll();}
 @PostMapping("/services") public ResponseEntity<BusinessService> createService(@Valid @RequestBody BusinessServiceRequest r){BusinessService s=new BusinessService();apply(s,r);return ResponseEntity.status(HttpStatus.CREATED).body(services.save(s));}
 @PutMapping("/services/{id}") public BusinessService updateService(@PathVariable Long id,@Valid @RequestBody BusinessServiceRequest r){BusinessService s=services.findById(id).orElseThrow(()->new NoSuchElementException("Service not found"));apply(s,r);return services.save(s);}
 @DeleteMapping("/services/{id}") public ResponseEntity<Void> deleteService(@PathVariable Long id){services.delete(services.findById(id).orElseThrow(()->new NoSuchElementException("Service not found")));return ResponseEntity.noContent().build();}
 private void apply(Product p,ProductRequest r){p.setName(r.name());p.setCategory(r.category());p.setDescription(r.description());p.setImageUrl(r.imageUrl());p.setActive(r.active()==null||r.active());}
 private void apply(BusinessService s,BusinessServiceRequest r){s.setName(r.name());s.setCategory(r.category());s.setDescription(r.description());s.setActive(r.active()==null||r.active());}
}

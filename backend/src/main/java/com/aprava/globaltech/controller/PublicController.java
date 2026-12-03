package com.aprava.globaltech.controller;
import com.aprava.globaltech.dto.*; import com.aprava.globaltech.entity.*; import com.aprava.globaltech.repository.*;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController
public class PublicController {
 private final ContactEnquiryRepository contacts; private final QuoteRequestRepository quotes; private final ProductRepository products; private final BusinessServiceRepository services;
 public PublicController(ContactEnquiryRepository c,QuoteRequestRepository q,ProductRepository p,BusinessServiceRepository s){contacts=c;quotes=q;products=p;services=s;}
 @PostMapping("/api/contact") public ResponseEntity<?> contact(@Valid @RequestBody ContactRequest r){
  ContactEnquiry e=new ContactEnquiry();e.setName(r.name().trim());e.setEmail(r.email().trim().toLowerCase());e.setPhone(r.phone());e.setCountry(r.country());e.setCompany(r.company());e.setService(r.service());e.setMessage(r.message().trim());contacts.save(e);
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message","Thank you. Your enquiry has been received."));
 }
 @PostMapping("/api/quotes") public ResponseEntity<?> quote(@Valid @RequestBody QuoteRequestDto r){
  QuoteRequest q=new QuoteRequest();q.setName(r.name().trim());q.setEmail(r.email().trim().toLowerCase());q.setCompany(r.company());q.setCountry(r.country());q.setProduct(r.product());q.setQuantity(r.quantity());q.setRequirements(r.requirements().trim());quotes.save(q);
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message","Thank you. Your quote request has been received."));
 }
 @GetMapping("/api/products") public List<Product> products(){return products.findByActiveTrueOrderByIdDesc();}
 @GetMapping("/api/services") public List<BusinessService> services(){return services.findByActiveTrueOrderByIdAsc();}
}

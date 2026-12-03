package com.aprava.globaltech.repository;
import com.aprava.globaltech.entity.ContactEnquiry; import org.springframework.data.jpa.repository.JpaRepository;
public interface ContactEnquiryRepository extends JpaRepository<ContactEnquiry,Long>{ long countByStatus(String status); }

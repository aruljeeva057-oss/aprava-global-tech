package com.aprava.globaltech.repository;
import com.aprava.globaltech.entity.QuoteRequest; import org.springframework.data.jpa.repository.JpaRepository;
public interface QuoteRequestRepository extends JpaRepository<QuoteRequest,Long>{ long countByStatus(String status); }

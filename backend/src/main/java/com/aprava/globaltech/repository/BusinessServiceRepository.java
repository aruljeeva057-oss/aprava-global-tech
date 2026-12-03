package com.aprava.globaltech.repository;
import com.aprava.globaltech.entity.BusinessService; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface BusinessServiceRepository extends JpaRepository<BusinessService,Long>{ List<BusinessService> findByActiveTrueOrderByIdAsc(); }

package com.aprava.globaltech.dto;
import jakarta.validation.constraints.*;
public record BusinessServiceRequest(@NotBlank @Size(max=180) String name,@NotBlank @Pattern(regexp="EXPORT|IMPORT|TECHNOLOGY") String category,
 @Size(max=5000) String description,Boolean active) {}

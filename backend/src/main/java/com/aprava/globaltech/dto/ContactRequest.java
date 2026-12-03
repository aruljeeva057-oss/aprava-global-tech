package com.aprava.globaltech.dto;
import jakarta.validation.constraints.*;
public record ContactRequest(@NotBlank @Size(max=120) String name,@NotBlank @Email @Size(max=180) String email,
 @Size(max=30) String phone,@Size(max=100) String country,@Size(max=150) String company,
 @NotBlank @Size(max=100) String service,@NotBlank @Size(max=5000) String message) {}

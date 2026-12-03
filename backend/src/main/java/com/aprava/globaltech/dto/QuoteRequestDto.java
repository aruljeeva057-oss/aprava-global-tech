package com.aprava.globaltech.dto;
import jakarta.validation.constraints.*;
public record QuoteRequestDto(@NotBlank @Size(max=120) String name,@NotBlank @Email @Size(max=180) String email,
 @Size(max=150) String company,@Size(max=100) String country,@NotBlank @Size(max=200) String product,
 @Size(max=100) String quantity,@NotBlank @Size(max=5000) String requirements) {}

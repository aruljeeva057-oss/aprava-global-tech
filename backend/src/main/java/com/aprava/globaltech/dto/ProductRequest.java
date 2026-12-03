package com.aprava.globaltech.dto;
import jakarta.validation.constraints.*;
public record ProductRequest(@NotBlank @Size(max=180) String name,@NotBlank @Size(max=100) String category,
 @Size(max=5000) String description,@Size(max=500) String imageUrl,Boolean active) {}

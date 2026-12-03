package com.aprava.globaltech.dto;
import jakarta.validation.constraints.*;
public record LoginRequest(@NotBlank @Email String email,@NotBlank @Size(max=200) String password) {}

package com.aprava.globaltech.dto;
import jakarta.validation.constraints.*;
public record StatusRequest(@NotBlank @Pattern(regexp="NEW|IN_PROGRESS|CONTACTED|COMPLETED|CLOSED") String status) {}

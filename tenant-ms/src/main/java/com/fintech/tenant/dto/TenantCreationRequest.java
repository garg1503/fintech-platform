package com.fintech.tenant.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TenantCreationRequest(
        @NotBlank(message = "Company Name is Required")
        String companyName,

        @NotBlank(message = "Admin email is required")
        @Email(message = "Invalid Email Format")
        String adminEmail,

        @NotNull(message = "total credit limit is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Limit must be greater than zero")
        BigDecimal totalCreditLimit
) {
}

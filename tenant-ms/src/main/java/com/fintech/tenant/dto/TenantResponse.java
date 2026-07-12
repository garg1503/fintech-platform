package com.fintech.tenant.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record TenantResponse(
        UUID id,
        String companyName,
        String adminEmail,
        BigDecimal totalCreditLimit,
        BigDecimal availableCreditLimit,
        String status
) {
}

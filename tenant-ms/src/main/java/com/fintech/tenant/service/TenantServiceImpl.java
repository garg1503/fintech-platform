package com.fintech.tenant.service;

import com.fintech.tenant.dto.TenantCreationRequest;
import com.fintech.tenant.dto.TenantResponse;
import com.fintech.tenant.entity.Tenant;
import com.fintech.tenant.entity.TenantStatus;
import com.fintech.tenant.exception.ResourceNotFoundException;
import com.fintech.tenant.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true) // Optimizes DB read performance
public class TenantServiceImpl implements TenantService{

    private final TenantRepository tenantRepository;

    @Override
    @Transactional // Overrides readOnly to allow writes
    public TenantResponse onboardTenant(TenantCreationRequest request) {
        log.info("Onboarding new tenant: {} with admin: {}", request.companyName(), request.adminEmail());

        // 1. Business Validation
        if(tenantRepository.existsByAdminEmail(request.adminEmail())){
            throw new IllegalArgumentException("A tenant with this admin email already exists.");
        }

        // 2. Map DTO to Entity
        Tenant tenant = Tenant.builder()
                .companyName(request.companyName())
                .adminEmail(request.adminEmail())
                .totalCreditLimit(request.totalCreditLimit())
                .availableCreditLimit(request.totalCreditLimit())
                .status(TenantStatus.ACTIVE)
                .build();

        // 3. Save to DB
        Tenant savedTenant = tenantRepository.save(tenant);

        // 4. Map entity to Response DTO
        return mapToResponse(savedTenant);
    }

    @Override
    @Cacheable(value = "tenants", key = "#id") // Caches the result in Redis with key "tenants::id"
    public TenantResponse getTenantById(UUID id) {

        log.info("Fetching tenant from database for id; {}", id); // if we see this log twice for the same ID, caching is broken !

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Tenant Not Found with Id: "+ id));
        return mapToResponse(tenant);
    }

    // Helper mapper method
    private TenantResponse mapToResponse(Tenant tenant){
        return new TenantResponse(
                tenant.getId(),
                tenant.getCompanyName(),
                tenant.getAdminEmail(),
                tenant.getTotalCreditLimit(),
                tenant.getAvailableCreditLimit(),
                tenant.getStatus().name()
        );
    }
}
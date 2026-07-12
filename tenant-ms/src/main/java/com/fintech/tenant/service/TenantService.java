package com.fintech.tenant.service;

import com.fintech.tenant.dto.TenantCreationRequest;
import com.fintech.tenant.dto.TenantResponse;
import java.util.UUID;

public interface TenantService {
    TenantResponse onboardTenant(TenantCreationRequest request);
    TenantResponse getTenantById(UUID  id);
}

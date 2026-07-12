package com.fintech.tenant.repository;

import com.fintech.tenant.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, UUID> {
    // Spring will automatically generate the SQL to search by email !!
    boolean existsByAdminEmail(String adminEmail);
}

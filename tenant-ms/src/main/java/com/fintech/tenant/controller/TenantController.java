package com.fintech.tenant.controller;

import com.fintech.tenant.dto.TenantCreationRequest;
import com.fintech.tenant.dto.TenantResponse;
import com.fintech.tenant.service.TenantService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;

    @PostMapping
    public ResponseEntity<TenantResponse> onboardTenant(@Valid @RequestBody TenantCreationRequest request, UriComponentsBuilder uriComponentsBuilder){
        TenantResponse response = tenantService.onboardTenant(request);

        URI location = uriComponentsBuilder
                .path("/api/v1/tenants/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenantResponse> getTenantById(@PathVariable UUID id){
        TenantResponse response = tenantService.getTenantById(id);
        return ResponseEntity.ok(response);
    }
}

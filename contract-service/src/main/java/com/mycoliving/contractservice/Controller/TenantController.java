package com.mycoliving.contractservice.Controller;

import com.mycoliving.contractservice.Domain.DTO.tenant.TenantCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.tenant.TenantReadDto;
import com.mycoliving.contractservice.Domain.Entity.Tenant;
import com.mycoliving.contractservice.Mapper.TenantMapper;
import com.mycoliving.contractservice.Service.ITenantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Tenant management
 */
@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final ITenantService tenantService;
    private final TenantMapper tenantMapper;

    @Autowired
    public TenantController(ITenantService tenantService, TenantMapper tenantMapper) {
        this.tenantService = tenantService;
        this.tenantMapper = tenantMapper;
    }

    @GetMapping
    public ResponseEntity<List<TenantReadDto>> getAllTenants() {
        List<Tenant> tenants = tenantService.findAll();
        List<TenantReadDto> dtos = tenants.stream()
                .map(tenantMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenantReadDto> getTenantById(@PathVariable Long id) {
        Tenant tenant = tenantService.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found with id: " + id));
        return ResponseEntity.ok(tenantMapper.toReadDto(tenant));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<TenantReadDto> getTenantByUserId(@PathVariable Long userId) {
        Tenant tenant = tenantService.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Tenant not found for userId: " + userId));
        return ResponseEntity.ok(tenantMapper.toReadDto(tenant));
    }

    @PostMapping
    public ResponseEntity<TenantReadDto> createTenant(@Valid @RequestBody TenantCreateUpdateDto dto) {
        Tenant tenant = tenantMapper.toEntity(dto);
        Tenant created = tenantService.createTenant(tenant);
        return ResponseEntity.status(HttpStatus.CREATED).body(tenantMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TenantReadDto> updateTenant(@PathVariable Long id,
            @Valid @RequestBody TenantCreateUpdateDto dto) {
        Tenant tenant = tenantMapper.toEntity(dto);
        tenant.setId(id);
        Tenant updated = tenantService.updateTenant(tenant);
        return ResponseEntity.ok(tenantMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTenant(@PathVariable Long id) {
        tenantService.deleteTenant(id);
        return ResponseEntity.noContent().build();
    }
}

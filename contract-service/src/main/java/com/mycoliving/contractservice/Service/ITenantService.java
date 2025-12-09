package com.mycoliving.contractservice.Service;

import com.mycoliving.contractservice.Domain.Entity.Tenant;

import java.util.List;
import java.util.Optional;

public interface ITenantService {
    Tenant createTenant(Tenant tenant);

    Optional<Tenant> findById(Long id);

    List<Tenant> findAll();

    Tenant updateTenant(Tenant tenant);

    void deleteTenant(Long id);

    Optional<Tenant> findByUserId(Long userId);
}

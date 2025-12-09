package com.mycoliving.contractservice.Service.Impl;

import com.mycoliving.contractservice.Domain.Entity.Tenant;
import com.mycoliving.contractservice.Repository.TenantRepository;
import com.mycoliving.contractservice.Service.ITenantService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TenantServiceImpl implements ITenantService {

    private final TenantRepository tenantRepository;

    public TenantServiceImpl(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    @Override
    public Tenant createTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tenant> findById(Long id) {
        return tenantRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tenant> findAll() {
        return tenantRepository.findAll();
    }

    @Override
    public Tenant updateTenant(Tenant tenant) {
        Tenant existing = tenantRepository.findById(tenant.getId())
                .orElseThrow(() -> new EntityNotFoundException("Tenant not found: " + tenant.getId()));

        existing.setUserId(tenant.getUserId());
        existing.setOccupation(tenant.getOccupation());
        existing.setMonthlyIncome(tenant.getMonthlyIncome());
        existing.setReferences(tenant.getReferences());

        return tenantRepository.save(existing);
    }

    @Override
    public void deleteTenant(Long id) {
        if (tenantRepository.existsById(id)) {
            tenantRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Tenant not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tenant> findByUserId(Long userId) {
        return tenantRepository.findByUserId(userId);
    }
}

package com.mycoliving.contractservice.Repository;

import com.mycoliving.contractservice.Domain.Entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {

    Optional<Tenant> findByUserId(Long userId);
}

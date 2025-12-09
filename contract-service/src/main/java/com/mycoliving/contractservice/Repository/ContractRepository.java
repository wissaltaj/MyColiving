package com.mycoliving.contractservice.Repository;

import com.mycoliving.contractservice.Domain.Entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {

    List<Contract> findByTenantId(Long tenantId);

    List<Contract> findByPropertyId(Long propertyId);

    List<Contract> findByStatus(String status);
}

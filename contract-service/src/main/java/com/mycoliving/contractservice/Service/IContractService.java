package com.mycoliving.contractservice.Service;

import com.mycoliving.contractservice.Domain.Entity.Contract;

import java.util.List;
import java.util.Optional;

public interface IContractService {
    Contract createContract(Contract contract);

    Optional<Contract> findById(Long id);

    List<Contract> findAll();

    Contract updateContract(Contract contract);

    void deleteContract(Long id);

    List<Contract> findByTenantId(Long tenantId);

    List<Contract> findByPropertyId(Long propertyId);

    List<Contract> findByStatus(String status);
}

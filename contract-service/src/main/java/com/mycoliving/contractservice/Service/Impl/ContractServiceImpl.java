package com.mycoliving.contractservice.Service.Impl;

import com.mycoliving.contractservice.Domain.Entity.Contract;
import com.mycoliving.contractservice.Domain.Entity.Tenant;
import com.mycoliving.contractservice.Repository.ContractRepository;
import com.mycoliving.contractservice.Repository.TenantRepository;
import com.mycoliving.contractservice.Service.IContractService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ContractServiceImpl implements IContractService {

    private final ContractRepository contractRepository;
    private final TenantRepository tenantRepository;

    public ContractServiceImpl(ContractRepository contractRepository, TenantRepository tenantRepository) {
        this.contractRepository = contractRepository;
        this.tenantRepository = tenantRepository;
    }

    @Override
    public Contract createContract(Contract contract) {
        return contractRepository.save(contract);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Contract> findById(Long id) {
        return contractRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contract> findAll() {
        return contractRepository.findAll();
    }

    @Override
    public Contract updateContract(Contract contract) {
        Contract existing = contractRepository.findById(contract.getId())
                .orElseThrow(() -> new EntityNotFoundException("Contract not found: " + contract.getId()));

        existing.setPropertyId(contract.getPropertyId());
        existing.setStartDate(contract.getStartDate());
        existing.setEndDate(contract.getEndDate());
        existing.setMonthlyRent(contract.getMonthlyRent());
        existing.setDepositAmount(contract.getDepositAmount());
        existing.setStatus(contract.getStatus());
        existing.setTerms(contract.getTerms());

        return contractRepository.save(existing);
    }

    @Override
    public void deleteContract(Long id) {
        if (contractRepository.existsById(id)) {
            contractRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Contract not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contract> findByTenantId(Long tenantId) {
        return contractRepository.findByTenantId(tenantId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contract> findByPropertyId(Long propertyId) {
        return contractRepository.findByPropertyId(propertyId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contract> findByStatus(String status) {
        return contractRepository.findByStatus(status);
    }
}

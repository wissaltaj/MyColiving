package com.mycoliving.contractservice.Service.Impl;

import com.mycoliving.contractservice.Domain.Entity.Deposit;
import com.mycoliving.contractservice.Repository.DepositRepository;
import com.mycoliving.contractservice.Service.IDepositService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DepositServiceImpl implements IDepositService {

    private final DepositRepository depositRepository;

    public DepositServiceImpl(DepositRepository depositRepository) {
        this.depositRepository = depositRepository;
    }

    @Override
    public Deposit createDeposit(Deposit deposit) {
        return depositRepository.save(deposit);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Deposit> findById(Long id) {
        return depositRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Deposit> findAll() {
        return depositRepository.findAll();
    }

    @Override
    public Deposit updateDeposit(Deposit deposit) {
        Deposit existing = depositRepository.findById(deposit.getId())
                .orElseThrow(() -> new EntityNotFoundException("Deposit not found: " + deposit.getId()));

        existing.setAmount(deposit.getAmount());
        existing.setPaidDate(deposit.getPaidDate());
        existing.setRefundDate(deposit.getRefundDate());
        existing.setStatus(deposit.getStatus());
        existing.setNotes(deposit.getNotes());

        return depositRepository.save(existing);
    }

    @Override
    public void deleteDeposit(Long id) {
        if (depositRepository.existsById(id)) {
            depositRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Deposit not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Deposit> findByContractId(Long contractId) {
        return depositRepository.findByContractId(contractId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Deposit> findByStatus(String status) {
        return depositRepository.findByStatus(status);
    }
}

package com.mycoliving.contractservice.Service;

import com.mycoliving.contractservice.Domain.Entity.Deposit;

import java.util.List;
import java.util.Optional;

public interface IDepositService {
    Deposit createDeposit(Deposit deposit);

    Optional<Deposit> findById(Long id);

    List<Deposit> findAll();

    Deposit updateDeposit(Deposit deposit);

    void deleteDeposit(Long id);

    Optional<Deposit> findByContractId(Long contractId);

    List<Deposit> findByStatus(String status);
}

package com.mycoliving.contractservice.Service;

import com.mycoliving.contractservice.Domain.Entity.Rent;

import java.util.List;
import java.util.Optional;

public interface IRentService {
    Rent createRent(Rent rent);

    Optional<Rent> findById(Long id);

    List<Rent> findAll();

    Rent updateRent(Rent rent);

    void deleteRent(Long id);

    List<Rent> findByContractId(Long contractId);

    List<Rent> findByStatus(String status);
}

package com.mycoliving.contractservice.Service.Impl;

import com.mycoliving.contractservice.Domain.Entity.Rent;
import com.mycoliving.contractservice.Repository.RentRepository;
import com.mycoliving.contractservice.Service.IRentService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RentServiceImpl implements IRentService {

    private final RentRepository rentRepository;

    public RentServiceImpl(RentRepository rentRepository) {
        this.rentRepository = rentRepository;
    }

    @Override
    public Rent createRent(Rent rent) {
        return rentRepository.save(rent);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Rent> findById(Long id) {
        return rentRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rent> findAll() {
        return rentRepository.findAll();
    }

    @Override
    public Rent updateRent(Rent rent) {
        Rent existing = rentRepository.findById(rent.getId())
                .orElseThrow(() -> new EntityNotFoundException("Rent not found: " + rent.getId()));

        existing.setAmount(rent.getAmount());
        existing.setDueDate(rent.getDueDate());
        existing.setPaidDate(rent.getPaidDate());
        existing.setStatus(rent.getStatus());
        existing.setPaymentMethod(rent.getPaymentMethod());

        return rentRepository.save(existing);
    }

    @Override
    public void deleteRent(Long id) {
        if (rentRepository.existsById(id)) {
            rentRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Rent not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rent> findByContractId(Long contractId) {
        return rentRepository.findByContractId(contractId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rent> findByStatus(String status) {
        return rentRepository.findByStatus(status);
    }
}

package com.mycoliving.contractservice.Repository;

import com.mycoliving.contractservice.Domain.Entity.Rent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RentRepository extends JpaRepository<Rent, Long> {

    List<Rent> findByContractId(Long contractId);

    List<Rent> findByStatus(String status);
}

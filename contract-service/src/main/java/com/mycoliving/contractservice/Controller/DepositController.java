package com.mycoliving.contractservice.Controller;

import com.mycoliving.contractservice.Domain.DTO.deposit.DepositCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.deposit.DepositReadDto;
import com.mycoliving.contractservice.Domain.Entity.Contract;
import com.mycoliving.contractservice.Domain.Entity.Deposit;
import com.mycoliving.contractservice.Mapper.DepositMapper;
import com.mycoliving.contractservice.Service.IContractService;
import com.mycoliving.contractservice.Service.IDepositService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Deposit management
 */
@RestController
@RequestMapping("/api/deposits")
public class DepositController {

    private final IDepositService depositService;
    private final IContractService contractService;
    private final DepositMapper depositMapper;

    @Autowired
    public DepositController(IDepositService depositService, IContractService contractService,
            DepositMapper depositMapper) {
        this.depositService = depositService;
        this.contractService = contractService;
        this.depositMapper = depositMapper;
    }

    @GetMapping
    public ResponseEntity<List<DepositReadDto>> getAllDeposits() {
        List<Deposit> deposits = depositService.findAll();
        List<DepositReadDto> dtos = deposits.stream()
                .map(depositMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepositReadDto> getDepositById(@PathVariable Long id) {
        Deposit deposit = depositService.findById(id)
                .orElseThrow(() -> new RuntimeException("Deposit not found with id: " + id));
        return ResponseEntity.ok(depositMapper.toReadDto(deposit));
    }

    @GetMapping("/contract/{contractId}")
    public ResponseEntity<DepositReadDto> getDepositByContract(@PathVariable Long contractId) {
        Deposit deposit = depositService.findByContractId(contractId)
                .orElseThrow(() -> new RuntimeException("Deposit not found for contractId: " + contractId));
        return ResponseEntity.ok(depositMapper.toReadDto(deposit));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<DepositReadDto>> getDepositsByStatus(@PathVariable String status) {
        List<Deposit> deposits = depositService.findByStatus(status);
        List<DepositReadDto> dtos = deposits.stream()
                .map(depositMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<DepositReadDto> createDeposit(@Valid @RequestBody DepositCreateUpdateDto dto) {
        Deposit deposit = depositMapper.toEntity(dto);

        // Set contract relationship
        Contract contract = contractService.findById(dto.getContractId())
                .orElseThrow(() -> new RuntimeException("Contract not found with id: " + dto.getContractId()));
        deposit.setContract(contract);

        Deposit created = depositService.createDeposit(deposit);
        return ResponseEntity.status(HttpStatus.CREATED).body(depositMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepositReadDto> updateDeposit(@PathVariable Long id,
            @Valid @RequestBody DepositCreateUpdateDto dto) {
        Deposit deposit = depositMapper.toEntity(dto);
        deposit.setId(id);

        // Set contract relationship
        Contract contract = contractService.findById(dto.getContractId())
                .orElseThrow(() -> new RuntimeException("Contract not found with id: " + dto.getContractId()));
        deposit.setContract(contract);

        Deposit updated = depositService.updateDeposit(deposit);
        return ResponseEntity.ok(depositMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeposit(@PathVariable Long id) {
        depositService.deleteDeposit(id);
        return ResponseEntity.noContent().build();
    }
}

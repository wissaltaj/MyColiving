package com.mycoliving.contractservice.Controller;

import com.mycoliving.contractservice.Domain.DTO.contract.ContractCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.contract.ContractReadDto;
import com.mycoliving.contractservice.Domain.Entity.Contract;
import com.mycoliving.contractservice.Domain.Entity.Tenant;
import com.mycoliving.contractservice.Mapper.ContractMapper;
import com.mycoliving.contractservice.Service.IContractService;
import com.mycoliving.contractservice.Service.ITenantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Contract management
 */
@RestController
@RequestMapping("/api/contracts")
public class ContractController {

    private final IContractService contractService;
    private final ITenantService tenantService;
    private final ContractMapper contractMapper;

    @Autowired
    public ContractController(IContractService contractService, ITenantService tenantService,
            ContractMapper contractMapper) {
        this.contractService = contractService;
        this.tenantService = tenantService;
        this.contractMapper = contractMapper;
    }

    @GetMapping
    public ResponseEntity<List<ContractReadDto>> getAllContracts() {
        List<Contract> contracts = contractService.findAll();
        List<ContractReadDto> dtos = contracts.stream()
                .map(contractMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractReadDto> getContractById(@PathVariable Long id) {
        Contract contract = contractService.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract not found with id: " + id));
        return ResponseEntity.ok(contractMapper.toReadDto(contract));
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<ContractReadDto>> getContractsByTenant(@PathVariable Long tenantId) {
        List<Contract> contracts = contractService.findByTenantId(tenantId);
        List<ContractReadDto> dtos = contracts.stream()
                .map(contractMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<ContractReadDto>> getContractsByProperty(@PathVariable Long propertyId) {
        List<Contract> contracts = contractService.findByPropertyId(propertyId);
        List<ContractReadDto> dtos = contracts.stream()
                .map(contractMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ContractReadDto>> getContractsByStatus(@PathVariable String status) {
        List<Contract> contracts = contractService.findByStatus(status);
        List<ContractReadDto> dtos = contracts.stream()
                .map(contractMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<ContractReadDto> createContract(@Valid @RequestBody ContractCreateUpdateDto dto) {
        Contract contract = contractMapper.toEntity(dto);

        // Set tenant relationship
        Tenant tenant = tenantService.findById(dto.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found with id: " + dto.getTenantId()));
        contract.setTenant(tenant);

        Contract created = contractService.createContract(contract);
        return ResponseEntity.status(HttpStatus.CREATED).body(contractMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContractReadDto> updateContract(@PathVariable Long id,
            @Valid @RequestBody ContractCreateUpdateDto dto) {
        Contract contract = contractMapper.toEntity(dto);
        contract.setId(id);

        // Set tenant relationship
        Tenant tenant = tenantService.findById(dto.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found with id: " + dto.getTenantId()));
        contract.setTenant(tenant);

        Contract updated = contractService.updateContract(contract);
        return ResponseEntity.ok(contractMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContract(@PathVariable Long id) {
        contractService.deleteContract(id);
        return ResponseEntity.noContent().build();
    }
}

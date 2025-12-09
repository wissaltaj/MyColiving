package com.mycoliving.contractservice.Controller;

import com.mycoliving.contractservice.Domain.DTO.rent.RentCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.rent.RentReadDto;
import com.mycoliving.contractservice.Domain.Entity.Contract;
import com.mycoliving.contractservice.Domain.Entity.Rent;
import com.mycoliving.contractservice.Mapper.RentMapper;
import com.mycoliving.contractservice.Service.IContractService;
import com.mycoliving.contractservice.Service.IRentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Rent management
 */
@RestController
@RequestMapping("/api/rents")
public class RentController {

    private final IRentService rentService;
    private final IContractService contractService;
    private final RentMapper rentMapper;

    @Autowired
    public RentController(IRentService rentService, IContractService contractService, RentMapper rentMapper) {
        this.rentService = rentService;
        this.contractService = contractService;
        this.rentMapper = rentMapper;
    }

    @GetMapping
    public ResponseEntity<List<RentReadDto>> getAllRents() {
        List<Rent> rents = rentService.findAll();
        List<RentReadDto> dtos = rents.stream()
                .map(rentMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RentReadDto> getRentById(@PathVariable Long id) {
        Rent rent = rentService.findById(id)
                .orElseThrow(() -> new RuntimeException("Rent not found with id: " + id));
        return ResponseEntity.ok(rentMapper.toReadDto(rent));
    }

    @GetMapping("/contract/{contractId}")
    public ResponseEntity<List<RentReadDto>> getRentsByContract(@PathVariable Long contractId) {
        List<Rent> rents = rentService.findByContractId(contractId);
        List<RentReadDto> dtos = rents.stream()
                .map(rentMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<RentReadDto>> getRentsByStatus(@PathVariable String status) {
        List<Rent> rents = rentService.findByStatus(status);
        List<RentReadDto> dtos = rents.stream()
                .map(rentMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<RentReadDto> createRent(@Valid @RequestBody RentCreateUpdateDto dto) {
        Rent rent = rentMapper.toEntity(dto);

        // Set contract relationship
        Contract contract = contractService.findById(dto.getContractId())
                .orElseThrow(() -> new RuntimeException("Contract not found with id: " + dto.getContractId()));
        rent.setContract(contract);

        Rent created = rentService.createRent(rent);
        return ResponseEntity.status(HttpStatus.CREATED).body(rentMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RentReadDto> updateRent(@PathVariable Long id,
            @Valid @RequestBody RentCreateUpdateDto dto) {
        Rent rent = rentMapper.toEntity(dto);
        rent.setId(id);

        // Set contract relationship
        Contract contract = contractService.findById(dto.getContractId())
                .orElseThrow(() -> new RuntimeException("Contract not found with id: " + dto.getContractId()));
        rent.setContract(contract);

        Rent updated = rentService.updateRent(rent);
        return ResponseEntity.ok(rentMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRent(@PathVariable Long id) {
        rentService.deleteRent(id);
        return ResponseEntity.noContent().build();
    }
}

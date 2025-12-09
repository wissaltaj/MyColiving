package com.mycoliving.userservice.Controller;

import com.mycoliving.userservice.Domain.DTO.locataire.LocataireCreateUpdateDto;
import com.mycoliving.userservice.Domain.DTO.locataire.LocataireReadDto;
import com.mycoliving.userservice.Domain.Entity.Locataire;
import com.mycoliving.userservice.Mapper.LocataireMapper;
import com.mycoliving.userservice.Service.IServiceLocataire;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Locataire (Tenant) management
 * Provides CRUD operations for tenants
 */
@RestController
@RequestMapping("/api/locataires")
public class LocataireController {

    private final IServiceLocataire locataireService;
    private final LocataireMapper locataireMapper;

    @Autowired
    public LocataireController(IServiceLocataire locataireService, 
                                LocataireMapper locataireMapper) {
        this.locataireService = locataireService;
        this.locataireMapper = locataireMapper;
    }

    /**
     * Get all locataires
     * @return List of all locataires
     */
    @GetMapping
    public ResponseEntity<List<LocataireReadDto>> getAllLocataires() {
        List<Locataire> locataires = locataireService.getAllLocataires();
        List<LocataireReadDto> dtos = locataires.stream()
                .map(locataireMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Get locataire by ID
     * @param id Locataire ID
     * @return Locataire details
     */
    @GetMapping("/{id}")
    public ResponseEntity<LocataireReadDto> getLocataireById(@PathVariable Long id) {
        Locataire locataire = locataireService.getLocataireById(id);
        return ResponseEntity.ok(locataireMapper.toReadDto(locataire));
    }

    /**
     * Create a new locataire
     * @param dto Locataire creation data
     * @return Created locataire
     */
    @PostMapping
    public ResponseEntity<LocataireReadDto> createLocataire(@Valid @RequestBody LocataireCreateUpdateDto dto) {
        Locataire locataire = locataireMapper.toEntity(dto);
        Locataire created = locataireService.createLocataire(locataire);
        return ResponseEntity.status(HttpStatus.CREATED).body(locataireMapper.toReadDto(created));
    }

    /**
     * Update an existing locataire
     * @param id Locataire ID
     * @param dto Updated locataire data
     * @return Updated locataire
     */
    @PutMapping("/{id}")
    public ResponseEntity<LocataireReadDto> updateLocataire(@PathVariable Long id,
                                                              @Valid @RequestBody LocataireCreateUpdateDto dto) {
        Locataire locataire = locataireMapper.toEntity(dto);
        locataire.setId(id);
        Locataire updated = locataireService.updateLocataire(locataire);
        return ResponseEntity.ok(locataireMapper.toReadDto(updated));
    }

    /**
     * Delete a locataire
     * @param id Locataire ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocataire(@PathVariable Long id) {
        locataireService.deleteLocataire(id);
        return ResponseEntity.noContent().build();
    }
}

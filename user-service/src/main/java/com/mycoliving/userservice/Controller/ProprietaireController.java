package com.mycoliving.userservice.Controller;

import com.mycoliving.userservice.Domain.DTO.proprietaire.ProprietaireCreateUpdateDto;
import com.mycoliving.userservice.Domain.DTO.proprietaire.ProprietaireReadDto;
import com.mycoliving.userservice.Domain.Entity.Proprietaire;
import com.mycoliving.userservice.Mapper.ProprietaireMapper;
import com.mycoliving.userservice.Service.IServiceProprietaire;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Proprietaire (Owner) management
 * Provides CRUD operations for property owners
 */
@RestController
@RequestMapping("/api/proprietaires")
public class ProprietaireController {

    private final IServiceProprietaire proprietaireService;
    private final ProprietaireMapper proprietaireMapper;

    @Autowired
    public ProprietaireController(IServiceProprietaire proprietaireService, 
                                   ProprietaireMapper proprietaireMapper) {
        this.proprietaireService = proprietaireService;
        this.proprietaireMapper = proprietaireMapper;
    }

    /**
     * Get all proprietaires
     * @return List of all proprietaires
     */
    @GetMapping
    public ResponseEntity<List<ProprietaireReadDto>> getAllProprietaires() {
        List<Proprietaire> proprietaires = proprietaireService.getAllProprietaires();
        List<ProprietaireReadDto> dtos = proprietaires.stream()
                .map(proprietaireMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Get proprietaire by ID
     * @param id Proprietaire ID
     * @return Proprietaire details
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProprietaireReadDto> getProprietaireById(@PathVariable Long id) {
        Proprietaire proprietaire = proprietaireService.getProprietaireById(id);
        return ResponseEntity.ok(proprietaireMapper.toReadDto(proprietaire));
    }

    /**
     * Create a new proprietaire
     * @param dto Proprietaire creation data
     * @return Created proprietaire
     */
    @PostMapping
    public ResponseEntity<ProprietaireReadDto> createProprietaire(@Valid @RequestBody ProprietaireCreateUpdateDto dto) {
        Proprietaire proprietaire = proprietaireMapper.toEntity(dto);
        Proprietaire created = proprietaireService.createProprietaire(proprietaire);
        return ResponseEntity.status(HttpStatus.CREATED).body(proprietaireMapper.toReadDto(created));
    }

    /**
     * Update an existing proprietaire
     * @param id Proprietaire ID
     * @param dto Updated proprietaire data
     * @return Updated proprietaire
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProprietaireReadDto> updateProprietaire(@PathVariable Long id,
                                                                    @Valid @RequestBody ProprietaireCreateUpdateDto dto) {
        Proprietaire proprietaire = proprietaireMapper.toEntity(dto);
        proprietaire.setId(id);
        Proprietaire updated = proprietaireService.updateProprietaire(proprietaire);
        return ResponseEntity.ok(proprietaireMapper.toReadDto(updated));
    }

    /**
     * Delete a proprietaire
     * @param id Proprietaire ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProprietaire(@PathVariable Long id) {
        proprietaireService.deleteProprietaire(id);
        return ResponseEntity.noContent().build();
    }
}

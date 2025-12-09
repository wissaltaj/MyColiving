package com.mycoliving.userservice.Controller;

import com.mycoliving.userservice.Domain.DTO.preference.PreferenceReadDto;
import com.mycoliving.userservice.Domain.Entity.Preference;
import com.mycoliving.userservice.Mapper.PreferenceMapper;
import com.mycoliving.userservice.Service.IServicePreference;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Preference management
 * Provides CRUD operations for user preferences
 */
@RestController
@RequestMapping("/api/preferences")
public class PreferenceController {

    private final IServicePreference preferenceService;
    private final PreferenceMapper preferenceMapper;

    @Autowired
    public PreferenceController(IServicePreference preferenceService, PreferenceMapper preferenceMapper) {
        this.preferenceService = preferenceService;
        this.preferenceMapper = preferenceMapper;
    }

    /**
     * Get all preferences
     * @return List of all preferences
     */
    @GetMapping
    public ResponseEntity<List<PreferenceReadDto>> getAllPreferences() {
        List<Preference> preferences = preferenceService.getAllPreferences();
        List<PreferenceReadDto> preferenceDtos = preferences.stream()
                .map(preferenceMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(preferenceDtos);
    }

    /**
     * Get preference by ID
     * @param id Preference ID
     * @return Preference details
     */
    @GetMapping("/{id}")
    public ResponseEntity<PreferenceReadDto> getPreferenceById(@PathVariable Long id) {
        Preference preference = preferenceService.getPreferenceById(id);
        return ResponseEntity.ok(preferenceMapper.toReadDto(preference));
    }

    /**
     * Create a new preference
     * @param preferenceDto Preference creation data
     * @return Created preference
     */
    @PostMapping
    public ResponseEntity<PreferenceReadDto> createPreference(@Valid @RequestBody PreferenceReadDto preferenceDto) {
        Preference preference = preferenceMapper.toEntity(preferenceDto);
        Preference createdPreference = preferenceService.createPreference(preference);
        return ResponseEntity.status(HttpStatus.CREATED).body(preferenceMapper.toReadDto(createdPreference));
    }

    /**
     * Update an existing preference
     * @param id Preference ID
     * @param preferenceDto Updated preference data
     * @return Updated preference
     */
    @PutMapping("/{id}")
    public ResponseEntity<PreferenceReadDto> updatePreference(@PathVariable Long id,
                                                                @Valid @RequestBody PreferenceReadDto preferenceDto) {
        Preference preference = preferenceMapper.toEntity(preferenceDto);
        preference.setId(id);
        Preference updatedPreference = preferenceService.updatePreference(preference);
        return ResponseEntity.ok(preferenceMapper.toReadDto(updatedPreference));
    }

    /**
     * Delete a preference
     * @param id Preference ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePreference(@PathVariable Long id) {
        preferenceService.deletePreference(id);
        return ResponseEntity.noContent().build();
    }
}

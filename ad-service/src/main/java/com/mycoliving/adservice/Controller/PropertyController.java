package com.mycoliving.adservice.Controller;

import com.mycoliving.adservice.Domain.DTO.property.PropertyCreateUpdateDto;
import com.mycoliving.adservice.Domain.DTO.property.PropertyReadDto;
import com.mycoliving.adservice.Domain.Entity.Property;
import com.mycoliving.adservice.Mapper.PropertyMapper;
import com.mycoliving.adservice.Service.IPropertyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Property management
 * Provides CRUD operations for properties
 */
@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final IPropertyService propertyService;
    private final PropertyMapper propertyMapper;

    @Autowired
    public PropertyController(IPropertyService propertyService, PropertyMapper propertyMapper) {
        this.propertyService = propertyService;
        this.propertyMapper = propertyMapper;
    }

    /**
     * Get all properties
     * 
     * @return List of all properties
     */
    @GetMapping
    public ResponseEntity<List<PropertyReadDto>> getAllProperties() {
        List<Property> properties = propertyService.findAll();
        List<PropertyReadDto> dtos = properties.stream()
                .map(propertyMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Get property by ID
     * 
     * @param id Property ID
     * @return Property details
     */
    @GetMapping("/{id}")
    public ResponseEntity<PropertyReadDto> getPropertyById(@PathVariable Long id) {
        Property property = propertyService.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found with id: " + id));
        return ResponseEntity.ok(propertyMapper.toReadDto(property));
    }

    /**
     * Create a new property
     * 
     * @param dto Property creation data
     * @return Created property
     */
    @PostMapping
    public ResponseEntity<PropertyReadDto> createProperty(@Valid @RequestBody PropertyCreateUpdateDto dto) {
        Property property = propertyMapper.toEntity(dto);
        Property created = propertyService.createProperty(property);
        return ResponseEntity.status(HttpStatus.CREATED).body(propertyMapper.toReadDto(created));
    }

    /**
     * Update an existing property
     * 
     * @param id  Property ID
     * @param dto Updated property data
     * @return Updated property
     */
    @PutMapping("/{id}")
    public ResponseEntity<PropertyReadDto> updateProperty(@PathVariable Long id,
            @Valid @RequestBody PropertyCreateUpdateDto dto) {
        Property property = propertyMapper.toEntity(dto);
        property.setId(id);
        Property updated = propertyService.updateProperty(property);
        return ResponseEntity.ok(propertyMapper.toReadDto(updated));
    }

    /**
     * Delete a property
     * 
     * @param id Property ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
}

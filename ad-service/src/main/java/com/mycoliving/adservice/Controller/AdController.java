package com.mycoliving.adservice.Controller;

import com.mycoliving.adservice.Domain.DTO.ad.AdCreateUpdateDto;
import com.mycoliving.adservice.Domain.DTO.ad.AdReadDto;
import com.mycoliving.adservice.Domain.Entity.Ad;
import com.mycoliving.adservice.Mapper.AdMapper;
import com.mycoliving.adservice.Service.IAdService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Ad management
 * Provides CRUD operations and ad-specific endpoints
 */
@RestController
@RequestMapping("/api/ads")
public class AdController {

    private final IAdService adService;
    private final AdMapper adMapper;

    @Autowired
    public AdController(IAdService adService, AdMapper adMapper) {
        this.adService = adService;
        this.adMapper = adMapper;
    }

    /**
     * Get all ads
     * 
     * @return List of all ads
     */
    @GetMapping
    public ResponseEntity<List<AdReadDto>> getAllAds() {
        List<Ad> ads = adService.findAll();
        List<AdReadDto> dtos = ads.stream()
                .map(adMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Get ad by ID
     * 
     * @param id Ad ID
     * @return Ad details
     */
    @GetMapping("/{id}")
    public ResponseEntity<AdReadDto> getAdById(@PathVariable Long id) {
        Ad ad = adService.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found with id: " + id));
        return ResponseEntity.ok(adMapper.toReadDto(ad));
    }

    /**
     * Get published ads only
     * 
     * @return List of published ads
     */
    @GetMapping("/published")
    public ResponseEntity<List<AdReadDto>> getPublishedAds() {
        List<Ad> ads = adService.findPublished();
        List<AdReadDto> dtos = ads.stream()
                .map(adMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Search ads by city
     * 
     * @param city City name
     * @return List of ads in the specified city
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<List<AdReadDto>> getAdsByCity(@PathVariable String city) {
        List<Ad> ads = adService.searchByVille(city);
        List<AdReadDto> dtos = ads.stream()
                .map(adMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Create a new ad
     * 
     * @param dto Ad creation data
     * @return Created ad
     */
    @PostMapping
    public ResponseEntity<AdReadDto> createAd(@Valid @RequestBody AdCreateUpdateDto dto) {
        Ad ad = adMapper.toEntity(dto);
        Ad created = adService.createAd(ad);
        return ResponseEntity.status(HttpStatus.CREATED).body(adMapper.toReadDto(created));
    }

    /**
     * Update an existing ad
     * 
     * @param id  Ad ID
     * @param dto Updated ad data
     * @return Updated ad
     */
    @PutMapping("/{id}")
    public ResponseEntity<AdReadDto> updateAd(@PathVariable Long id,
            @Valid @RequestBody AdCreateUpdateDto dto) {
        Ad ad = adMapper.toEntity(dto);
        ad.setId(id);
        Ad updated = adService.updateAd(ad);
        return ResponseEntity.ok(adMapper.toReadDto(updated));
    }

    /**
     * Toggle publish status of an ad
     * 
     * @param id Ad ID
     * @return Updated ad
     */
    @PatchMapping("/{id}/publish")
    public ResponseEntity<AdReadDto> togglePublishStatus(@PathVariable Long id) {
        Ad ad = adService.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found with id: " + id));
        ad.setPublished(!ad.getPublished());
        Ad updated = adService.updateAd(ad);
        return ResponseEntity.ok(adMapper.toReadDto(updated));
    }

    /**
     * Delete an ad
     * 
     * @param id Ad ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAd(@PathVariable Long id) {
        adService.deleteAd(id);
        return ResponseEntity.noContent().build();
    }
}

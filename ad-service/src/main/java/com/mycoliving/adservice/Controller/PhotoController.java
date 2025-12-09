package com.mycoliving.adservice.Controller;

import com.mycoliving.adservice.Domain.DTO.photo.PhotoCreateUpdateDto;
import com.mycoliving.adservice.Domain.DTO.photo.PhotoReadDto;
import com.mycoliving.adservice.Domain.Entity.Photo;
import com.mycoliving.adservice.Mapper.PhotoMapper;
import com.mycoliving.adservice.Service.IPhotoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Photo management
 * Provides CRUD operations for ad photos
 */
@RestController
@RequestMapping("/api/photos")
public class PhotoController {

    private final IPhotoService photoService;
    private final PhotoMapper photoMapper;

    @Autowired
    public PhotoController(IPhotoService photoService, PhotoMapper photoMapper) {
        this.photoService = photoService;
        this.photoMapper = photoMapper;
    }

    /**
     * Get all photos
     * 
     * @return List of all photos
     */
    @GetMapping
    public ResponseEntity<List<PhotoReadDto>> getAllPhotos() {
        List<Photo> photos = photoService.findAll();
        List<PhotoReadDto> dtos = photos.stream()
                .map(photoMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Get photo by ID
     * 
     * @param id Photo ID
     * @return Photo details
     */
    @GetMapping("/{id}")
    public ResponseEntity<PhotoReadDto> getPhotoById(@PathVariable Long id) {
        Photo photo = photoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Photo not found with id: " + id));
        return ResponseEntity.ok(photoMapper.toReadDto(photo));
    }

    /**
     * Get photos by ad ID
     * 
     * @param adId Ad ID
     * @return List of photos for the ad
     */
    @GetMapping("/ad/{adId}")
    public ResponseEntity<List<PhotoReadDto>> getPhotosByAdId(@PathVariable Long adId) {
        List<Photo> photos = photoService.findByAdId(adId);
        List<PhotoReadDto> dtos = photos.stream()
                .map(photoMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Create a new photo
     * 
     * @param dto Photo creation data
     * @return Created photo
     */
    @PostMapping
    public ResponseEntity<PhotoReadDto> createPhoto(@Valid @RequestBody PhotoCreateUpdateDto dto) {
        Photo photo = photoMapper.toEntity(dto);
        Photo created = photoService.createPhoto(photo);
        return ResponseEntity.status(HttpStatus.CREATED).body(photoMapper.toReadDto(created));
    }

    /**
     * Delete a photo
     * 
     * @param id Photo ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePhoto(@PathVariable Long id) {
        photoService.deletePhoto(id);
        return ResponseEntity.noContent().build();
    }
}

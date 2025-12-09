package com.mycoliving.matchingservice.Controller;

import com.mycoliving.matchingservice.Domain.DTO.application.ApplicationCreateUpdateDto;
import com.mycoliving.matchingservice.Domain.DTO.application.ApplicationReadDto;
import com.mycoliving.matchingservice.Domain.Entity.Application;
import com.mycoliving.matchingservice.Mapper.ApplicationMapper;
import com.mycoliving.matchingservice.Service.IApplicationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Application management
 */
@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final IApplicationService applicationService;
    private final ApplicationMapper applicationMapper;

    @Autowired
    public ApplicationController(IApplicationService applicationService, ApplicationMapper applicationMapper) {
        this.applicationService = applicationService;
        this.applicationMapper = applicationMapper;
    }

    @GetMapping
    public ResponseEntity<List<ApplicationReadDto>> getAllApplications() {
        List<Application> applications = applicationService.findAll();
        List<ApplicationReadDto> dtos = applications.stream()
                .map(applicationMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationReadDto> getApplicationById(@PathVariable Long id) {
        Application application = applicationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + id));
        return ResponseEntity.ok(applicationMapper.toReadDto(application));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ApplicationReadDto>> getApplicationsByUser(@PathVariable Long userId) {
        List<Application> applications = applicationService.findByUserId(userId);
        List<ApplicationReadDto> dtos = applications.stream()
                .map(applicationMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/ad/{adId}")
    public ResponseEntity<List<ApplicationReadDto>> getApplicationsByAd(@PathVariable Long adId) {
        List<Application> applications = applicationService.findByAdId(adId);
        List<ApplicationReadDto> dtos = applications.stream()
                .map(applicationMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ApplicationReadDto>> getApplicationsByStatus(@PathVariable String status) {
        List<Application> applications = applicationService.findByStatus(status);
        List<ApplicationReadDto> dtos = applications.stream()
                .map(applicationMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<ApplicationReadDto> createApplication(@Valid @RequestBody ApplicationCreateUpdateDto dto) {
        Application application = applicationMapper.toEntity(dto);
        Application created = applicationService.createApplication(application);
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationReadDto> updateApplication(@PathVariable Long id,
            @Valid @RequestBody ApplicationCreateUpdateDto dto) {
        Application application = applicationMapper.toEntity(dto);
        application.setId(id);
        Application updated = applicationService.updateApplication(application);
        return ResponseEntity.ok(applicationMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        applicationService.deleteApplication(id);
        return ResponseEntity.noContent().build();
    }
}

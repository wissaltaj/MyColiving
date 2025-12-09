package com.mycoliving.userservice.Controller;

import com.mycoliving.userservice.Domain.DTO.profile.ProfileReadDto;
import com.mycoliving.userservice.Domain.Entity.Profile;
import com.mycoliving.userservice.Mapper.ProfileMapper;
import com.mycoliving.userservice.Service.IServiceProfile;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Profile management
 * Provides CRUD operations for user profiles
 */
@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private final IServiceProfile profileService;
    private final ProfileMapper profileMapper;

    @Autowired
    public ProfileController(IServiceProfile profileService, ProfileMapper profileMapper) {
        this.profileService = profileService;
        this.profileMapper = profileMapper;
    }

    /**
     * Get all profiles
     * @return List of all profiles
     */
    @GetMapping
    public ResponseEntity<List<ProfileReadDto>> getAllProfiles() {
        List<Profile> profiles = profileService.getAllProfiles();
        List<ProfileReadDto> profileDtos = profiles.stream()
                .map(profileMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(profileDtos);
    }

    /**
     * Get profile by ID
     * @param id Profile ID
     * @return Profile details
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProfileReadDto> getProfileById(@PathVariable Long id) {
        Profile profile = profileService.getProfileById(id);
        return ResponseEntity.ok(profileMapper.toReadDto(profile));
    }

    /**
     * Create a new profile
     * @param profileDto Profile creation data
     * @return Created profile
     */
    @PostMapping
    public ResponseEntity<ProfileReadDto> createProfile(@Valid @RequestBody ProfileReadDto profileDto) {
        Profile profile = profileMapper.toEntity(profileDto);
        Profile createdProfile = profileService.createProfile(profile);
        return ResponseEntity.status(HttpStatus.CREATED).body(profileMapper.toReadDto(createdProfile));
    }

    /**
     * Update an existing profile
     * @param id Profile ID
     * @param profileDto Updated profile data
     * @return Updated profile
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProfileReadDto> updateProfile(@PathVariable Long id,
                                                          @Valid @RequestBody ProfileReadDto profileDto) {
        Profile profile = profileMapper.toEntity(profileDto);
        profile.setId(id);
        Profile updatedProfile = profileService.updateProfile(profile);
        return ResponseEntity.ok(profileMapper.toReadDto(updatedProfile));
    }

    /**
     * Delete a profile
     * @param id Profile ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {
        profileService.deleteProfile(id);
        return ResponseEntity.noContent().build();
    }
}

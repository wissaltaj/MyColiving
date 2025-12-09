package com.mycoliving.userservice.Controller;

import com.mycoliving.userservice.Domain.DTO.role.RoleReadDto;
import com.mycoliving.userservice.Domain.Entity.Role;
import com.mycoliving.userservice.Mapper.RoleMapper;
import com.mycoliving.userservice.Service.IServiceRole;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Role management
 * Provides CRUD operations for roles
 */
@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final IServiceRole roleService;
    private final RoleMapper roleMapper;

    @Autowired
    public RoleController(IServiceRole roleService, RoleMapper roleMapper) {
        this.roleService = roleService;
        this.roleMapper = roleMapper;
    }

    /**
     * Get all roles
     * @return List of all roles
     */
    @GetMapping
    public ResponseEntity<List<RoleReadDto>> getAllRoles() {
        List<Role> roles = roleService.getAllRoles();
        List<RoleReadDto> roleDtos = roles.stream()
                .map(roleMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(roleDtos);
    }

    /**
     * Get role by ID
     * @param id Role ID
     * @return Role details
     */
    @GetMapping("/{id}")
    public ResponseEntity<RoleReadDto> getRoleById(@PathVariable Long id) {
        Role role = roleService.getRoleById(id);
        return ResponseEntity.ok(roleMapper.toReadDto(role));
    }

    /**
     * Create a new role
     * @param roleDto Role creation data
     * @return Created role
     */
    @PostMapping
    public ResponseEntity<RoleReadDto> createRole(@Valid @RequestBody RoleReadDto roleDto) {
        Role role = roleMapper.toEntity(roleDto);
        Role createdRole = roleService.createRole(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(roleMapper.toReadDto(createdRole));
    }

    /**
     * Update an existing role
     * @param id Role ID
     * @param roleDto Updated role data
     * @return Updated role
     */
    @PutMapping("/{id}")
    public ResponseEntity<RoleReadDto> updateRole(@PathVariable Long id,
                                                    @Valid @RequestBody RoleReadDto roleDto) {
        Role role = roleMapper.toEntity(roleDto);
        role.setId(id);
        Role updatedRole = roleService.updateRole(role);
        return ResponseEntity.ok(roleMapper.toReadDto(updatedRole));
    }

    /**
     * Delete a role
     * @param id Role ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }
}

package com.mycoliving.userservice.Controller;

import com.mycoliving.userservice.Domain.DTO.user.UserCreateUpdateDto;
import com.mycoliving.userservice.Domain.DTO.user.UserReadDto;
import com.mycoliving.userservice.Domain.Entity.User;
import com.mycoliving.userservice.Mapper.UserMapper;
import com.mycoliving.userservice.Service.IServiceUser;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for User management
 * Provides CRUD operations and user-specific endpoints
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final IServiceUser userService;
    private final UserMapper userMapper;

    @Autowired
    public UserController(IServiceUser userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    /**
     * Get all users
     * @return List of all users
     */
    @GetMapping
    public ResponseEntity<List<UserReadDto>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserReadDto> userDtos = users.stream()
                .map(userMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(userDtos);
    }

    /**
     * Get user by ID
     * @param id User ID
     * @return User details
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserReadDto> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(userMapper.toReadDto(user));
    }

    /**
     * Get user by email
     * @param email User email
     * @return User details
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<UserReadDto> getUserByEmail(@PathVariable String email) {
        User user = userService.findByEmail(email);
        return ResponseEntity.ok(userMapper.toReadDto(user));
    }

    /**
     * Create a new user
     * @param userDto User creation data
     * @return Created user
     */
    @PostMapping
    public ResponseEntity<UserReadDto> createUser(@Valid @RequestBody UserCreateUpdateDto userDto) {
        User user = userMapper.toEntity(userDto);
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toReadDto(createdUser));
    }

    /**
     * Update an existing user
     * @param id User ID
     * @param userDto Updated user data
     * @return Updated user
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserReadDto> updateUser(@PathVariable Long id,
                                                    @Valid @RequestBody UserCreateUpdateDto userDto) {
        User user = userMapper.toEntity(userDto);
        user.setId(id);
        User updatedUser = userService.updateUser(user);
        return ResponseEntity.ok(userMapper.toReadDto(updatedUser));
    }

    /**
     * Delete a user
     * @param id User ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Add a role to a user
     * @param userId User ID
     * @param roleId Role ID
     * @return Updated user
     */
    @PostMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<UserReadDto> addRole(@PathVariable Long userId,
                                                 @PathVariable Long roleId) {
        User user = userService.addRole(userId, roleId);
        return ResponseEntity.ok(userMapper.toReadDto(user));
    }

    /**
     * Remove a role from a user
     * @param userId User ID
     * @param roleId Role ID
     * @return Updated user
     */
    @DeleteMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<UserReadDto> removeRole(@PathVariable Long userId,
                                                    @PathVariable Long roleId) {
        User user = userService.removeRole(userId, roleId);
        return ResponseEntity.ok(userMapper.toReadDto(user));
    }
}

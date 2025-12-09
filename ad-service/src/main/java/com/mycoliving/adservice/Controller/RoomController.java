package com.mycoliving.adservice.Controller;

import com.mycoliving.adservice.Domain.DTO.room.RoomCreateUpdateDto;
import com.mycoliving.adservice.Domain.DTO.room.RoomReadDto;
import com.mycoliving.adservice.Domain.Entity.Room;
import com.mycoliving.adservice.Mapper.RoomMapper;
import com.mycoliving.adservice.Service.IRoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Room management
 * Provides CRUD operations for rooms
 */
@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final IRoomService roomService;
    private final RoomMapper roomMapper;

    @Autowired
    public RoomController(IRoomService roomService, RoomMapper roomMapper) {
        this.roomService = roomService;
        this.roomMapper = roomMapper;
    }

    /**
     * Get all rooms
     * 
     * @return List of all rooms
     */
    @GetMapping
    public ResponseEntity<List<RoomReadDto>> getAllRooms() {
        List<Room> rooms = roomService.findAll();
        List<RoomReadDto> dtos = rooms.stream()
                .map(roomMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    /**
     * Get room by ID
     * 
     * @param id Room ID
     * @return Room details
     */
    @GetMapping("/{id}")
    public ResponseEntity<RoomReadDto> getRoomById(@PathVariable Long id) {
        Room room = roomService.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + id));
        return ResponseEntity.ok(roomMapper.toReadDto(room));
    }

    /**
     * Create a new room
     * 
     * @param dto Room creation data
     * @return Created room
     */
    @PostMapping
    public ResponseEntity<RoomReadDto> createRoom(@Valid @RequestBody RoomCreateUpdateDto dto) {
        Room room = roomMapper.toEntity(dto);
        Room created = roomService.createRoom(room);
        return ResponseEntity.status(HttpStatus.CREATED).body(roomMapper.toReadDto(created));
    }

    /**
     * Update an existing room
     * 
     * @param id  Room ID
     * @param dto Updated room data
     * @return Updated room
     */
    @PutMapping("/{id}")
    public ResponseEntity<RoomReadDto> updateRoom(@PathVariable Long id,
            @Valid @RequestBody RoomCreateUpdateDto dto) {
        Room room = roomMapper.toEntity(dto);
        room.setId(id);
        Room updated = roomService.updateRoom(room);
        return ResponseEntity.ok(roomMapper.toReadDto(updated));
    }

    /**
     * Delete a room
     * 
     * @param id Room ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }
}

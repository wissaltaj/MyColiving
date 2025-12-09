package com.mycoliving.communityservice.Controller;

import com.mycoliving.communityservice.Domain.DTO.event.EventCreateUpdateDto;
import com.mycoliving.communityservice.Domain.DTO.event.EventReadDto;
import com.mycoliving.communityservice.Domain.Entity.Event;
import com.mycoliving.communityservice.Mapper.EventMapper;
import com.mycoliving.communityservice.Service.IEventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final IEventService eventService;
    private final EventMapper eventMapper;

    @Autowired
    public EventController(IEventService eventService, EventMapper eventMapper) {
        this.eventService = eventService;
        this.eventMapper = eventMapper;
    }

    @GetMapping
    public ResponseEntity<List<EventReadDto>> getAllEvents() {
        List<Event> events = eventService.findAll();
        List<EventReadDto> dtos = events.stream()
                .map(eventMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventReadDto> getEventById(@PathVariable Long id) {
        Event event = eventService.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
        return ResponseEntity.ok(eventMapper.toReadDto(event));
    }

    @GetMapping("/organizer/{organizerId}")
    public ResponseEntity<List<EventReadDto>> getEventsByOrganizer(@PathVariable Long organizerId) {
        List<Event> events = eventService.findByOrganizerId(organizerId);
        List<EventReadDto> dtos = events.stream()
                .map(eventMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<EventReadDto>> getUpcomingEvents() {
        List<Event> events = eventService.findUpcomingEvents(LocalDateTime.now());
        List<EventReadDto> dtos = events.stream()
                .map(eventMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<EventReadDto> createEvent(@Valid @RequestBody EventCreateUpdateDto dto) {
        Event event = eventMapper.toEntity(dto);
        Event created = eventService.createEvent(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventReadDto> updateEvent(@PathVariable Long id,
            @Valid @RequestBody EventCreateUpdateDto dto) {
        Event event = eventMapper.toEntity(dto);
        event.setId(id);
        Event updated = eventService.updateEvent(event);
        return ResponseEntity.ok(eventMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
}

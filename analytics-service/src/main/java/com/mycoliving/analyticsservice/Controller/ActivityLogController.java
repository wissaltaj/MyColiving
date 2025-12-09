package com.mycoliving.analyticsservice.Controller;

import com.mycoliving.analyticsservice.Domain.DTO.activitylog.ActivityLogCreateUpdateDto;
import com.mycoliving.analyticsservice.Domain.DTO.activitylog.ActivityLogReadDto;
import com.mycoliving.analyticsservice.Domain.Entity.ActivityLog;
import com.mycoliving.analyticsservice.Mapper.ActivityLogMapper;
import com.mycoliving.analyticsservice.Service.IActivityLogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/activity-logs")
public class ActivityLogController {

    private final IActivityLogService activityLogService;
    private final ActivityLogMapper activityLogMapper;

    @Autowired
    public ActivityLogController(IActivityLogService activityLogService, ActivityLogMapper activityLogMapper) {
        this.activityLogService = activityLogService;
        this.activityLogMapper = activityLogMapper;
    }

    @GetMapping
    public ResponseEntity<List<ActivityLogReadDto>> getAllActivityLogs() {
        List<ActivityLog> logs = activityLogService.findAll();
        List<ActivityLogReadDto> dtos = logs.stream()
                .map(activityLogMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActivityLogReadDto> getActivityLogById(@PathVariable Long id) {
        ActivityLog log = activityLogService.findById(id)
                .orElseThrow(() -> new RuntimeException("ActivityLog not found with id: " + id));
        return ResponseEntity.ok(activityLogMapper.toReadDto(log));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ActivityLogReadDto>> getActivityLogsByUser(@PathVariable Long userId) {
        List<ActivityLog> logs = activityLogService.findByUserId(userId);
        List<ActivityLogReadDto> dtos = logs.stream()
                .map(activityLogMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/action/{actionType}")
    public ResponseEntity<List<ActivityLogReadDto>> getActivityLogsByActionType(@PathVariable String actionType) {
        List<ActivityLog> logs = activityLogService.findByActionType(actionType);
        List<ActivityLogReadDto> dtos = logs.stream()
                .map(activityLogMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/resource/{resourceType}/{resourceId}")
    public ResponseEntity<List<ActivityLogReadDto>> getActivityLogsByResource(
            @PathVariable String resourceType,
            @PathVariable Long resourceId) {
        List<ActivityLog> logs = activityLogService.findByResourceTypeAndResourceId(resourceType, resourceId);
        List<ActivityLogReadDto> dtos = logs.stream()
                .map(activityLogMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<ActivityLogReadDto> createActivityLog(@Valid @RequestBody ActivityLogCreateUpdateDto dto) {
        ActivityLog log = activityLogMapper.toEntity(dto);
        ActivityLog created = activityLogService.createActivityLog(log);
        return ResponseEntity.status(HttpStatus.CREATED).body(activityLogMapper.toReadDto(created));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActivityLog(@PathVariable Long id) {
        activityLogService.deleteActivityLog(id);
        return ResponseEntity.noContent().build();
    }
}

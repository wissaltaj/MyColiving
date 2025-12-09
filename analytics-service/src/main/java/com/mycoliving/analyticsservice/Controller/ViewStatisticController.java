package com.mycoliving.analyticsservice.Controller;

import com.mycoliving.analyticsservice.Domain.DTO.viewstatistic.ViewStatisticCreateUpdateDto;
import com.mycoliving.analyticsservice.Domain.DTO.viewstatistic.ViewStatisticReadDto;
import com.mycoliving.analyticsservice.Domain.Entity.ViewStatistic;
import com.mycoliving.analyticsservice.Mapper.ViewStatisticMapper;
import com.mycoliving.analyticsservice.Service.IViewStatisticService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/view-statistics")
public class ViewStatisticController {

    private final IViewStatisticService viewStatisticService;
    private final ViewStatisticMapper viewStatisticMapper;

    @Autowired
    public ViewStatisticController(IViewStatisticService viewStatisticService,
            ViewStatisticMapper viewStatisticMapper) {
        this.viewStatisticService = viewStatisticService;
        this.viewStatisticMapper = viewStatisticMapper;
    }

    @GetMapping
    public ResponseEntity<List<ViewStatisticReadDto>> getAllViewStatistics() {
        List<ViewStatistic> statistics = viewStatisticService.findAll();
        List<ViewStatisticReadDto> dtos = statistics.stream()
                .map(viewStatisticMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ViewStatisticReadDto> getViewStatisticById(@PathVariable Long id) {
        ViewStatistic statistic = viewStatisticService.findById(id)
                .orElseThrow(() -> new RuntimeException("ViewStatistic not found with id: " + id));
        return ResponseEntity.ok(viewStatisticMapper.toReadDto(statistic));
    }

    @GetMapping("/resource/{resourceType}/{resourceId}")
    public ResponseEntity<ViewStatisticReadDto> getViewStatisticByResource(
            @PathVariable String resourceType,
            @PathVariable Long resourceId) {
        ViewStatistic statistic = viewStatisticService.findByResourceTypeAndResourceId(resourceType, resourceId)
                .orElseThrow(() -> new RuntimeException(
                        "ViewStatistic not found for resource: " + resourceType + "/" + resourceId));
        return ResponseEntity.ok(viewStatisticMapper.toReadDto(statistic));
    }

    @GetMapping("/type/{resourceType}")
    public ResponseEntity<List<ViewStatisticReadDto>> getViewStatisticsByType(@PathVariable String resourceType) {
        List<ViewStatistic> statistics = viewStatisticService.findByResourceType(resourceType);
        List<ViewStatisticReadDto> dtos = statistics.stream()
                .map(viewStatisticMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<ViewStatisticReadDto> createViewStatistic(
            @Valid @RequestBody ViewStatisticCreateUpdateDto dto) {
        ViewStatistic statistic = viewStatisticMapper.toEntity(dto);
        ViewStatistic created = viewStatisticService.createViewStatistic(statistic);
        return ResponseEntity.status(HttpStatus.CREATED).body(viewStatisticMapper.toReadDto(created));
    }

    @PostMapping("/increment/{resourceType}/{resourceId}")
    public ResponseEntity<Void> incrementView(@PathVariable String resourceType, @PathVariable Long resourceId) {
        viewStatisticService.incrementView(resourceType, resourceId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ViewStatisticReadDto> updateViewStatistic(@PathVariable Long id,
            @Valid @RequestBody ViewStatisticCreateUpdateDto dto) {
        ViewStatistic statistic = viewStatisticMapper.toEntity(dto);
        statistic.setId(id);
        ViewStatistic updated = viewStatisticService.updateViewStatistic(statistic);
        return ResponseEntity.ok(viewStatisticMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteViewStatistic(@PathVariable Long id) {
        viewStatisticService.deleteViewStatistic(id);
        return ResponseEntity.noContent().build();
    }
}

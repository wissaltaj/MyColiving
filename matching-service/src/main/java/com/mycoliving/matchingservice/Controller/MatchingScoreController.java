package com.mycoliving.matchingservice.Controller;

import com.mycoliving.matchingservice.Domain.DTO.matchingscore.MatchingScoreCreateUpdateDto;
import com.mycoliving.matchingservice.Domain.DTO.matchingscore.MatchingScoreReadDto;
import com.mycoliving.matchingservice.Domain.Entity.MatchingScore;
import com.mycoliving.matchingservice.Mapper.MatchingScoreMapper;
import com.mycoliving.matchingservice.Service.IMatchingScoreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for MatchingScore management
 */
@RestController
@RequestMapping("/api/matching-scores")
public class MatchingScoreController {

    private final IMatchingScoreService matchingScoreService;
    private final MatchingScoreMapper matchingScoreMapper;

    @Autowired
    public MatchingScoreController(IMatchingScoreService matchingScoreService,
            MatchingScoreMapper matchingScoreMapper) {
        this.matchingScoreService = matchingScoreService;
        this.matchingScoreMapper = matchingScoreMapper;
    }

    @GetMapping
    public ResponseEntity<List<MatchingScoreReadDto>> getAllMatchingScores() {
        List<MatchingScore> scores = matchingScoreService.findAll();
        List<MatchingScoreReadDto> dtos = scores.stream()
                .map(matchingScoreMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatchingScoreReadDto> getMatchingScoreById(@PathVariable Long id) {
        MatchingScore score = matchingScoreService.findById(id)
                .orElseThrow(() -> new RuntimeException("MatchingScore not found with id: " + id));
        return ResponseEntity.ok(matchingScoreMapper.toReadDto(score));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<MatchingScoreReadDto>> getMatchingScoresByUser(@PathVariable Long userId) {
        List<MatchingScore> scores = matchingScoreService.findByUserId(userId);
        List<MatchingScoreReadDto> dtos = scores.stream()
                .map(matchingScoreMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/user/{userId}/top-matches")
    public ResponseEntity<List<MatchingScoreReadDto>> getTopMatchesForUser(@PathVariable Long userId) {
        List<MatchingScore> scores = matchingScoreService.findTopMatchesForUser(userId);
        List<MatchingScoreReadDto> dtos = scores.stream()
                .map(matchingScoreMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/ad/{adId}")
    public ResponseEntity<List<MatchingScoreReadDto>> getMatchingScoresByAd(@PathVariable Long adId) {
        List<MatchingScore> scores = matchingScoreService.findByAdId(adId);
        List<MatchingScoreReadDto> dtos = scores.stream()
                .map(matchingScoreMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<MatchingScoreReadDto> createMatchingScore(
            @Valid @RequestBody MatchingScoreCreateUpdateDto dto) {
        MatchingScore score = matchingScoreMapper.toEntity(dto);
        MatchingScore created = matchingScoreService.createMatchingScore(score);
        return ResponseEntity.status(HttpStatus.CREATED).body(matchingScoreMapper.toReadDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatchingScoreReadDto> updateMatchingScore(@PathVariable Long id,
            @Valid @RequestBody MatchingScoreCreateUpdateDto dto) {
        MatchingScore score = matchingScoreMapper.toEntity(dto);
        score.setId(id);
        MatchingScore updated = matchingScoreService.updateMatchingScore(score);
        return ResponseEntity.ok(matchingScoreMapper.toReadDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatchingScore(@PathVariable Long id) {
        matchingScoreService.deleteMatchingScore(id);
        return ResponseEntity.noContent().build();
    }
}

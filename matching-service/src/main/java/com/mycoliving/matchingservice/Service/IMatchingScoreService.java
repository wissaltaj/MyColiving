package com.mycoliving.matchingservice.Service;

import com.mycoliving.matchingservice.Domain.Entity.MatchingScore;

import java.util.List;
import java.util.Optional;

public interface IMatchingScoreService {
    MatchingScore createMatchingScore(MatchingScore matchingScore);

    Optional<MatchingScore> findById(Long id);

    List<MatchingScore> findAll();

    MatchingScore updateMatchingScore(MatchingScore matchingScore);

    void deleteMatchingScore(Long id);

    List<MatchingScore> findByUserId(Long userId);

    List<MatchingScore> findByAdId(Long adId);

    List<MatchingScore> findTopMatchesForUser(Long userId);
}

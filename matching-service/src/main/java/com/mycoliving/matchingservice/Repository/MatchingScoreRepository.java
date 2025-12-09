package com.mycoliving.matchingservice.Repository;

import com.mycoliving.matchingservice.Domain.Entity.MatchingScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchingScoreRepository extends JpaRepository<MatchingScore, Long> {

    List<MatchingScore> findByUserId(Long userId);

    List<MatchingScore> findByAdId(Long adId);

    List<MatchingScore> findByUserIdOrderByScoreDesc(Long userId);
}

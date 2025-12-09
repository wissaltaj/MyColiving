package com.mycoliving.matchingservice.Service.Impl;

import com.mycoliving.matchingservice.Domain.Entity.MatchingScore;
import com.mycoliving.matchingservice.Repository.MatchingScoreRepository;
import com.mycoliving.matchingservice.Service.IMatchingScoreService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MatchingScoreServiceImpl implements IMatchingScoreService {

    private final MatchingScoreRepository matchingScoreRepository;

    public MatchingScoreServiceImpl(MatchingScoreRepository matchingScoreRepository) {
        this.matchingScoreRepository = matchingScoreRepository;
    }

    @Override
    public MatchingScore createMatchingScore(MatchingScore matchingScore) {
        return matchingScoreRepository.save(matchingScore);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MatchingScore> findById(Long id) {
        return matchingScoreRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatchingScore> findAll() {
        return matchingScoreRepository.findAll();
    }

    @Override
    public MatchingScore updateMatchingScore(MatchingScore matchingScore) {
        MatchingScore existing = matchingScoreRepository.findById(matchingScore.getId())
                .orElseThrow(() -> new EntityNotFoundException("MatchingScore not found: " + matchingScore.getId()));

        existing.setUserId(matchingScore.getUserId());
        existing.setAdId(matchingScore.getAdId());
        existing.setScore(matchingScore.getScore());
        existing.setDetails(matchingScore.getDetails());

        return matchingScoreRepository.save(existing);
    }

    @Override
    public void deleteMatchingScore(Long id) {
        if (matchingScoreRepository.existsById(id)) {
            matchingScoreRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("MatchingScore not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatchingScore> findByUserId(Long userId) {
        return matchingScoreRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatchingScore> findByAdId(Long adId) {
        return matchingScoreRepository.findByAdId(adId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatchingScore> findTopMatchesForUser(Long userId) {
        return matchingScoreRepository.findByUserIdOrderByScoreDesc(userId);
    }
}

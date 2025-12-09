package com.mycoliving.analyticsservice.Service.Impl;

import com.mycoliving.analyticsservice.Domain.Entity.ViewStatistic;
import com.mycoliving.analyticsservice.Repository.ViewStatisticRepository;
import com.mycoliving.analyticsservice.Service.IViewStatisticService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ViewStatisticServiceImpl implements IViewStatisticService {

    private final ViewStatisticRepository viewStatisticRepository;

    public ViewStatisticServiceImpl(ViewStatisticRepository viewStatisticRepository) {
        this.viewStatisticRepository = viewStatisticRepository;
    }

    @Override
    public ViewStatistic createViewStatistic(ViewStatistic viewStatistic) {
        return viewStatisticRepository.save(viewStatistic);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ViewStatistic> findById(Long id) {
        return viewStatisticRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ViewStatistic> findAll() {
        return viewStatisticRepository.findAll();
    }

    @Override
    public ViewStatistic updateViewStatistic(ViewStatistic viewStatistic) {
        ViewStatistic existing = viewStatisticRepository.findById(viewStatistic.getId())
                .orElseThrow(() -> new EntityNotFoundException("ViewStatistic not found: " + viewStatistic.getId()));

        existing.setViewCount(viewStatistic.getViewCount());
        existing.setUniqueViewersCount(viewStatistic.getUniqueViewersCount());

        return viewStatisticRepository.save(existing);
    }

    @Override
    public void deleteViewStatistic(Long id) {
        if (viewStatisticRepository.existsById(id)) {
            viewStatisticRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("ViewStatistic not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ViewStatistic> findByResourceTypeAndResourceId(String resourceType, Long resourceId) {
        return viewStatisticRepository.findByResourceTypeAndResourceId(resourceType, resourceId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ViewStatistic> findByResourceType(String resourceType) {
        return viewStatisticRepository.findByResourceType(resourceType);
    }

    @Override
    public void incrementView(String resourceType, Long resourceId) {
        Optional<ViewStatistic> existing = viewStatisticRepository.findByResourceTypeAndResourceId(resourceType,
                resourceId);

        if (existing.isPresent()) {
            ViewStatistic statistic = existing.get();
            statistic.incrementViewCount();
            viewStatisticRepository.save(statistic);
        } else {
            ViewStatistic newStatistic = new ViewStatistic(resourceType, resourceId);
            newStatistic.incrementViewCount();
            viewStatisticRepository.save(newStatistic);
        }
    }
}

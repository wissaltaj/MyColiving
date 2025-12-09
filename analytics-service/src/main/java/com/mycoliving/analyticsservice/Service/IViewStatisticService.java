package com.mycoliving.analyticsservice.Service;

import com.mycoliving.analyticsservice.Domain.Entity.ViewStatistic;

import java.util.List;
import java.util.Optional;

public interface IViewStatisticService {
    ViewStatistic createViewStatistic(ViewStatistic viewStatistic);

    Optional<ViewStatistic> findById(Long id);

    List<ViewStatistic> findAll();

    ViewStatistic updateViewStatistic(ViewStatistic viewStatistic);

    void deleteViewStatistic(Long id);

    Optional<ViewStatistic> findByResourceTypeAndResourceId(String resourceType, Long resourceId);

    List<ViewStatistic> findByResourceType(String resourceType);

    void incrementView(String resourceType, Long resourceId);
}

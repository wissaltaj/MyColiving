package com.mycoliving.analyticsservice.Repository;

import com.mycoliving.analyticsservice.Domain.Entity.ViewStatistic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ViewStatisticRepository extends JpaRepository<ViewStatistic, Long> {
    Optional<ViewStatistic> findByResourceTypeAndResourceId(String resourceType, Long resourceId);

    List<ViewStatistic> findByResourceType(String resourceType);
}

package com.mycoliving.analyticsservice.Repository;

import com.mycoliving.analyticsservice.Domain.Entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    List<ActivityLog> findByUserId(Long userId);

    List<ActivityLog> findByActionType(String actionType);

    List<ActivityLog> findByResourceTypeAndResourceId(String resourceType, Long resourceId);
}

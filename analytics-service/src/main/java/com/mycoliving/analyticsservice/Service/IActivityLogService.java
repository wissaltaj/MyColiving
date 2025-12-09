package com.mycoliving.analyticsservice.Service;

import com.mycoliving.analyticsservice.Domain.Entity.ActivityLog;

import java.util.List;
import java.util.Optional;

public interface IActivityLogService {
    ActivityLog createActivityLog(ActivityLog activityLog);

    Optional<ActivityLog> findById(Long id);

    List<ActivityLog> findAll();

    void deleteActivityLog(Long id);

    List<ActivityLog> findByUserId(Long userId);

    List<ActivityLog> findByActionType(String actionType);

    List<ActivityLog> findByResourceTypeAndResourceId(String resourceType, Long resourceId);
}

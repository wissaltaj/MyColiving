package com.mycoliving.analyticsservice.Service.Impl;

import com.mycoliving.analyticsservice.Domain.Entity.ActivityLog;
import com.mycoliving.analyticsservice.Repository.ActivityLogRepository;
import com.mycoliving.analyticsservice.Service.IActivityLogService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ActivityLogServiceImpl implements IActivityLogService {

    private final ActivityLogRepository activityLogRepository;

    public ActivityLogServiceImpl(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    @Override
    public ActivityLog createActivityLog(ActivityLog activityLog) {
        return activityLogRepository.save(activityLog);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ActivityLog> findById(Long id) {
        return activityLogRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActivityLog> findAll() {
        return activityLogRepository.findAll();
    }

    @Override
    public void deleteActivityLog(Long id) {
        if (activityLogRepository.existsById(id)) {
            activityLogRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("ActivityLog not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActivityLog> findByUserId(Long userId) {
        return activityLogRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActivityLog> findByActionType(String actionType) {
        return activityLogRepository.findByActionType(actionType);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActivityLog> findByResourceTypeAndResourceId(String resourceType, Long resourceId) {
        return activityLogRepository.findByResourceTypeAndResourceId(resourceType, resourceId);
    }
}

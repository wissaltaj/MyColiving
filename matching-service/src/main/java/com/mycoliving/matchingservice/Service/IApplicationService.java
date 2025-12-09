package com.mycoliving.matchingservice.Service;

import com.mycoliving.matchingservice.Domain.Entity.Application;

import java.util.List;
import java.util.Optional;

public interface IApplicationService {
    Application createApplication(Application application);

    Optional<Application> findById(Long id);

    List<Application> findAll();

    Application updateApplication(Application application);

    void deleteApplication(Long id);

    List<Application> findByUserId(Long userId);

    List<Application> findByAdId(Long adId);

    List<Application> findByStatus(String status);
}

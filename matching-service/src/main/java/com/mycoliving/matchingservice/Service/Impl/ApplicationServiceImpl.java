package com.mycoliving.matchingservice.Service.Impl;

import com.mycoliving.matchingservice.Domain.Entity.Application;
import com.mycoliving.matchingservice.Repository.ApplicationRepository;
import com.mycoliving.matchingservice.Service.IApplicationService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ApplicationServiceImpl implements IApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @Override
    public Application createApplication(Application application) {
        return applicationRepository.save(application);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Application> findById(Long id) {
        return applicationRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> findAll() {
        return applicationRepository.findAll();
    }

    @Override
    public Application updateApplication(Application application) {
        Application existing = applicationRepository.findById(application.getId())
                .orElseThrow(() -> new EntityNotFoundException("Application not found: " + application.getId()));

        existing.setUserId(application.getUserId());
        existing.setAdId(application.getAdId());
        existing.setStatus(application.getStatus());
        existing.setMessage(application.getMessage());

        return applicationRepository.save(existing);
    }

    @Override
    public void deleteApplication(Long id) {
        if (applicationRepository.existsById(id)) {
            applicationRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Application not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> findByUserId(Long userId) {
        return applicationRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> findByAdId(Long adId) {
        return applicationRepository.findByAdId(adId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> findByStatus(String status) {
        return applicationRepository.findByStatus(status);
    }
}

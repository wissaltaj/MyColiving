package com.mycoliving.matchingservice.Repository;

import com.mycoliving.matchingservice.Domain.Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUserId(Long userId);

    List<Application> findByAdId(Long adId);

    List<Application> findByStatus(String status);
}

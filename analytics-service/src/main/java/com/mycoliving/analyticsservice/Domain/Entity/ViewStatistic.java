package com.mycoliving.analyticsservice.Domain.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

/**
 * ViewStatistic entity - tracks view statistics for resources
 */
@Entity
@Table(name = "view_statistics")
public class ViewStatistic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String resourceType; // AD, PROPERTY, PROFILE, etc.

    @Column(nullable = false)
    private Long resourceId;

    @Column(nullable = false)
    private Long viewCount = 0L;

    @Column
    private Long uniqueViewersCount = 0L;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;

    public ViewStatistic() {
    }

    public ViewStatistic(String resourceType, Long resourceId) {
        this.resourceType = resourceType;
        this.resourceId = resourceId;
        this.viewCount = 0L;
        this.uniqueViewersCount = 0L;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public Long getResourceId() {
        return resourceId;
    }

    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }

    public Long getViewCount() {
        return viewCount;
    }

    public void setViewCount(Long viewCount) {
        this.viewCount = viewCount;
    }

    public Long getUniqueViewersCount() {
        return uniqueViewersCount;
    }

    public void setUniqueViewersCount(Long uniqueViewersCount) {
        this.uniqueViewersCount = uniqueViewersCount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void incrementViewCount() {
        this.viewCount++;
    }

    public void incrementUniqueViewers() {
        this.uniqueViewersCount++;
    }
}

package com.mycoliving.analyticsservice.Domain.DTO.viewstatistic;

import java.time.Instant;

public class ViewStatisticReadDto {
    private Long id;
    private String resourceType;
    private Long resourceId;
    private Long viewCount;
    private Long uniqueViewersCount;
    private Instant createdAt;
    private Instant updatedAt;

    public ViewStatisticReadDto() {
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
}

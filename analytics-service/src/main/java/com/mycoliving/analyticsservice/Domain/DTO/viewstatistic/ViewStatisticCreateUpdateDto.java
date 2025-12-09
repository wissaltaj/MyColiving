package com.mycoliving.analyticsservice.Domain.DTO.viewstatistic;

public class ViewStatisticCreateUpdateDto {
    private String resourceType;
    private Long resourceId;
    private Long viewCount;
    private Long uniqueViewersCount;

    public ViewStatisticCreateUpdateDto() {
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
}

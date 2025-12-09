package com.mycoliving.contractservice.Domain.DTO.tenant;

import java.time.Instant;

public class TenantReadDto {
    private Long id;
    private Long userId;
    private String occupation;
    private String monthlyIncome;
    private String references;
    private Instant createdAt;
    private Instant updatedAt;

    public TenantReadDto() {
    }

    public TenantReadDto(Long id, Long userId, String occupation, String monthlyIncome,
            String references, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.occupation = occupation;
        this.monthlyIncome = monthlyIncome;
        this.references = references;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(String monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public String getReferences() {
        return references;
    }

    public void setReferences(String references) {
        this.references = references;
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

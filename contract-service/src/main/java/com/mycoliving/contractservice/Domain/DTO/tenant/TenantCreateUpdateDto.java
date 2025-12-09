package com.mycoliving.contractservice.Domain.DTO.tenant;

public class TenantCreateUpdateDto {
    private Long userId;
    private String occupation;
    private String monthlyIncome;
    private String references;

    public TenantCreateUpdateDto() {
    }

    public TenantCreateUpdateDto(Long userId, String occupation, String monthlyIncome, String references) {
        this.userId = userId;
        this.occupation = occupation;
        this.monthlyIncome = monthlyIncome;
        this.references = references;
    }

    // Getters and Setters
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
}

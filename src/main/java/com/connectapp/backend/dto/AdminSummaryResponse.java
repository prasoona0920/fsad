package com.connectapp.backend.dto;

public class AdminSummaryResponse {

    private long totalDonors;
    private long totalRecipients;
    private long activeRequests;
    private long completedDeliveries;

    public AdminSummaryResponse(long totalDonors, long totalRecipients, long activeRequests, long completedDeliveries) {
        this.totalDonors = totalDonors;
        this.totalRecipients = totalRecipients;
        this.activeRequests = activeRequests;
        this.completedDeliveries = completedDeliveries;
    }

    public long getTotalDonors() {
        return totalDonors;
    }

    public long getTotalRecipients() {
        return totalRecipients;
    }

    public long getActiveRequests() {
        return activeRequests;
    }

    public long getCompletedDeliveries() {
        return completedDeliveries;
    }
}

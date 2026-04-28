package com.connectapp.backend.dto;

public class LogisticsMatchResponse {

    private final Long requestId;
    private final String requestTitle;
    private final String requestDescription;
    private final String requestCategory;
    private final Integer requestQuantity;
    private final String requestLocation;
    private final String requestPriority;
    private final String recipientName;
    private final Long donationId;
    private final String donationTitle;
    private final String donationCategory;
    private final Integer donationQuantity;
    private final String donationLocation;
    private final String donorName;
    private final String recommendation;

    public LogisticsMatchResponse(
            Long requestId,
            String requestTitle,
            String requestDescription,
            String requestCategory,
            Integer requestQuantity,
            String requestLocation,
            String requestPriority,
            String recipientName,
            Long donationId,
            String donationTitle,
            String donationCategory,
            Integer donationQuantity,
            String donationLocation,
            String donorName,
            String recommendation) {
        this.requestId = requestId;
        this.requestTitle = requestTitle;
        this.requestDescription = requestDescription;
        this.requestCategory = requestCategory;
        this.requestQuantity = requestQuantity;
        this.requestLocation = requestLocation;
        this.requestPriority = requestPriority;
        this.recipientName = recipientName;
        this.donationId = donationId;
        this.donationTitle = donationTitle;
        this.donationCategory = donationCategory;
        this.donationQuantity = donationQuantity;
        this.donationLocation = donationLocation;
        this.donorName = donorName;
        this.recommendation = recommendation;
    }

    public Long getRequestId() {
        return requestId;
    }

    public String getRequestTitle() {
        return requestTitle;
    }

    public String getRequestDescription() {
        return requestDescription;
    }

    public String getRequestCategory() {
        return requestCategory;
    }

    public Integer getRequestQuantity() {
        return requestQuantity;
    }

    public String getRequestLocation() {
        return requestLocation;
    }

    public String getRequestPriority() {
        return requestPriority;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public Long getDonationId() {
        return donationId;
    }

    public String getDonationTitle() {
        return donationTitle;
    }

    public String getDonationCategory() {
        return donationCategory;
    }

    public Integer getDonationQuantity() {
        return donationQuantity;
    }

    public String getDonationLocation() {
        return donationLocation;
    }

    public String getDonorName() {
        return donorName;
    }

    public String getRecommendation() {
        return recommendation;
    }
}

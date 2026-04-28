package com.connectapp.backend.dto;

import com.connectapp.backend.model.ShipmentStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ShipmentRequest {

    @NotBlank
    private String title;

    private String location;

    @NotNull
    private ShipmentStatus status;

    private String logisticsContact;

    @NotBlank
    private String createdByEmail;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public ShipmentStatus getStatus() {
        return status;
    }

    public void setStatus(ShipmentStatus status) {
        this.status = status;
    }

    public String getLogisticsContact() {
        return logisticsContact;
    }

    public void setLogisticsContact(String logisticsContact) {
        this.logisticsContact = logisticsContact;
    }

    public String getCreatedByEmail() {
        return createdByEmail;
    }

    public void setCreatedByEmail(String createdByEmail) {
        this.createdByEmail = createdByEmail;
    }
}

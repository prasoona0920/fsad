package com.connectapp.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectapp.backend.dto.DonationRequest;
import com.connectapp.backend.model.Donation;
import com.connectapp.backend.service.DonationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/donations")
public class DonationController {

    private final DonationService donationService;

    public DonationController(DonationService donationService) {
        this.donationService = donationService;
    }

    @GetMapping
    public List<Donation> getAllDonations() {
        return donationService.getAllDonations();
    }

    @GetMapping("/user/{email}")
    public List<Donation> getByUser(@PathVariable String email) {
        return donationService.getDonationsByUser(email);
    }

    @PostMapping
    public Donation createDonation(@Valid @RequestBody DonationRequest request) {
        return donationService.createDonation(request);
    }
}

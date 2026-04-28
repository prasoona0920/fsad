package com.connectapp.backend.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.connectapp.backend.dto.DonationRequest;
import com.connectapp.backend.model.Donation;
import com.connectapp.backend.model.PriorityLevel;
import com.connectapp.backend.repository.DonationRepository;
import com.connectapp.backend.service.EmailService;

@Service
public class DonationService {

    private final DonationRepository donationRepository;
    private final EmailService emailService;

    public DonationService(DonationRepository donationRepository, EmailService emailService) {
        this.donationRepository = donationRepository;
        this.emailService = emailService;
    }

    public List<Donation> getAllDonations() {
        return donationRepository.findAll().stream()
                .sorted(Comparator.comparing(Donation::getCreatedAt).reversed())
                .toList();
    }

    public List<Donation> getDonationsByUser(String email) {
        return donationRepository.findByCreatedByEmailOrderByCreatedAtDesc(email.trim().toLowerCase());
    }

    public Donation createDonation(DonationRequest request) {
        Donation donation = new Donation();
        donation.setTitle(request.getTitle().trim());
        donation.setCategory(request.getCategory());
        donation.setQuantity(request.getQuantity());
        donation.setLocation(request.getLocation());
        donation.setPriority(request.getPriority() != null ? request.getPriority() : PriorityLevel.MEDIUM);
        donation.setDonorName(request.getDonorName().trim());
        donation.setCreatedByEmail(request.getCreatedByEmail().trim().toLowerCase());
        Donation savedDonation = donationRepository.save(donation);
        emailService.sendDonationConfirmation(savedDonation.getCreatedByEmail(), savedDonation);
        return savedDonation;
    }
}

package com.connectapp.backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.connectapp.backend.model.Donation;

public interface DonationRepository extends JpaRepository<Donation, Long> {

    List<Donation> findByCreatedByEmailOrderByCreatedAtDesc(String createdByEmail);

    void deleteByCreatedByEmailAndTitle(String createdByEmail, String title);
}

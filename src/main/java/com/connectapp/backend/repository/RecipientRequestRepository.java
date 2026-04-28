package com.connectapp.backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.connectapp.backend.model.RecipientRequest;
import com.connectapp.backend.model.RequestStatus;

public interface RecipientRequestRepository extends JpaRepository<RecipientRequest, Long> {

    List<RecipientRequest> findByCreatedByEmailOrderByCreatedAtDesc(String createdByEmail);

    long countByStatus(RequestStatus status);

    void deleteByCreatedByEmailAndTitle(String createdByEmail, String title);
}

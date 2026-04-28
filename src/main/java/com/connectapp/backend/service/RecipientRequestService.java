package com.connectapp.backend.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.connectapp.backend.dto.RecipientRequestPayload;
import com.connectapp.backend.model.RecipientRequest;
import com.connectapp.backend.repository.RecipientRequestRepository;

@Service
public class RecipientRequestService {

    private final RecipientRequestRepository recipientRequestRepository;

    public RecipientRequestService(RecipientRequestRepository recipientRequestRepository) {
        this.recipientRequestRepository = recipientRequestRepository;
    }

    public List<RecipientRequest> getAllRequests() {
        return recipientRequestRepository.findAll().stream()
                .sorted(Comparator.comparing(RecipientRequest::getCreatedAt).reversed())
                .toList();
    }

    public List<RecipientRequest> getRequestsByUser(String email) {
        return recipientRequestRepository.findByCreatedByEmailOrderByCreatedAtDesc(email.trim().toLowerCase());
    }

    public RecipientRequest createRequest(RecipientRequestPayload requestPayload) {
        RecipientRequest request = new RecipientRequest();
        request.setTitle(requestPayload.getTitle().trim());
        request.setDescription(requestPayload.getDescription());
        request.setCategory(requestPayload.getCategory());
        request.setQuantity(requestPayload.getQuantity());
        request.setLocation(requestPayload.getLocation());
        request.setPriority(requestPayload.getPriority());
        request.setRecipientName(requestPayload.getRecipientName().trim());
        request.setCreatedByEmail(requestPayload.getCreatedByEmail().trim().toLowerCase());
        return recipientRequestRepository.save(request);
    }
}

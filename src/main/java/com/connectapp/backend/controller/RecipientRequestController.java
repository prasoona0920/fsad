package com.connectapp.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectapp.backend.dto.RecipientRequestPayload;
import com.connectapp.backend.model.RecipientRequest;
import com.connectapp.backend.service.RecipientRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/requests")
public class RecipientRequestController {

    private final RecipientRequestService recipientRequestService;

    public RecipientRequestController(RecipientRequestService recipientRequestService) {
        this.recipientRequestService = recipientRequestService;
    }

    @GetMapping
    public List<RecipientRequest> getAllRequests() {
        return recipientRequestService.getAllRequests();
    }

    @GetMapping("/user/{email}")
    public List<RecipientRequest> getByUser(@PathVariable String email) {
        return recipientRequestService.getRequestsByUser(email);
    }

    @PostMapping
    public RecipientRequest createRequest(@Valid @RequestBody RecipientRequestPayload request) {
        return recipientRequestService.createRequest(request);
    }
}

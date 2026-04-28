package com.connectapp.backend.service;

import org.springframework.stereotype.Service;

import com.connectapp.backend.dto.AdminSummaryResponse;
import com.connectapp.backend.model.RequestStatus;
import com.connectapp.backend.model.Role;
import com.connectapp.backend.model.ShipmentStatus;
import com.connectapp.backend.repository.RecipientRequestRepository;
import com.connectapp.backend.repository.ShipmentRepository;
import com.connectapp.backend.repository.UserRepository;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final RecipientRequestRepository recipientRequestRepository;
    private final ShipmentRepository shipmentRepository;

    public AdminService(
            UserRepository userRepository,
            RecipientRequestRepository recipientRequestRepository,
            ShipmentRepository shipmentRepository) {
        this.userRepository = userRepository;
        this.recipientRequestRepository = recipientRequestRepository;
        this.shipmentRepository = shipmentRepository;
    }

    public AdminSummaryResponse getSummary() {
        return new AdminSummaryResponse(
                userRepository.countByRole(Role.DONOR),
                userRepository.countByRole(Role.RECIPIENT),
                recipientRequestRepository.countByStatus(RequestStatus.OPEN),
                shipmentRepository.countByStatus(ShipmentStatus.DELIVERED));
    }
}

package com.connectapp.backend.service;

import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

import com.connectapp.backend.dto.ShipmentRequest;
import com.connectapp.backend.model.Shipment;
import com.connectapp.backend.repository.ShipmentRepository;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll().stream()
                .sorted(Comparator.comparing(Shipment::getCreatedAt).reversed())
                .toList();
    }

    public List<Shipment> getShipmentsByUser(String email) {
        return shipmentRepository.findByCreatedByEmailOrderByCreatedAtDesc(email.trim().toLowerCase());
    }

    public Shipment createShipment(ShipmentRequest request) {
        Shipment shipment = new Shipment();
        shipment.setTitle(request.getTitle().trim());
        shipment.setLocation(request.getLocation());
        shipment.setStatus(request.getStatus());
        shipment.setLogisticsContact(request.getLogisticsContact());
        shipment.setCreatedByEmail(request.getCreatedByEmail().trim().toLowerCase());
        return shipmentRepository.save(shipment);
    }
}

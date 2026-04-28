package com.connectapp.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectapp.backend.dto.ShipmentRequest;
import com.connectapp.backend.model.Shipment;
import com.connectapp.backend.service.ShipmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentService.getAllShipments();
    }

    @GetMapping("/user/{email}")
    public List<Shipment> getByUser(@PathVariable String email) {
        return shipmentService.getShipmentsByUser(email);
    }

    @PostMapping
    public Shipment createShipment(@Valid @RequestBody ShipmentRequest request) {
        return shipmentService.createShipment(request);
    }
}

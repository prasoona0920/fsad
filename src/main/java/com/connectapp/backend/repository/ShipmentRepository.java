package com.connectapp.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.connectapp.backend.model.Shipment;
import com.connectapp.backend.model.ShipmentStatus;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {

    List<Shipment> findByCreatedByEmailOrderByCreatedAtDesc(String createdByEmail);

    long countByStatus(ShipmentStatus status);

    void deleteByCreatedByEmailAndTitle(String createdByEmail, String title);
}

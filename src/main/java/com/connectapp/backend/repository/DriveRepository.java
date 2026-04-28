package com.connectapp.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.connectapp.backend.model.Drive;

public interface DriveRepository extends JpaRepository<Drive, Long> {
    void deleteByCreatedByEmailAndTitle(String createdByEmail, String title);
}

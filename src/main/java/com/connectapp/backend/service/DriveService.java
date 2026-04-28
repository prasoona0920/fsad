package com.connectapp.backend.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.connectapp.backend.dto.DriveRequest;
import com.connectapp.backend.model.Drive;
import com.connectapp.backend.repository.DriveRepository;

@Service
public class DriveService {

    private final DriveRepository driveRepository;

    public DriveService(DriveRepository driveRepository) {
        this.driveRepository = driveRepository;
    }

    public List<Drive> getAllDrives() {
        return driveRepository.findAll().stream()
                .sorted(Comparator.comparing(Drive::getCreatedAt).reversed())
                .toList();
    }

    public Drive createDrive(DriveRequest request) {
        Drive drive = new Drive();
        drive.setTitle(request.getTitle().trim());
        drive.setDescription(request.getDescription());
        drive.setCategory(request.getCategory());
        drive.setLocation(request.getLocation());
        drive.setPriority(request.getPriority());
        drive.setCreatedByEmail(request.getCreatedByEmail().trim().toLowerCase());
        return driveRepository.save(drive);
    }
}

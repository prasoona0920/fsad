package com.connectapp.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectapp.backend.dto.DriveRequest;
import com.connectapp.backend.model.Drive;
import com.connectapp.backend.service.DriveService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/drives")
public class DriveController {

    private final DriveService driveService;

    public DriveController(DriveService driveService) {
        this.driveService = driveService;
    }

    @GetMapping
    public List<Drive> getAllDrives() {
        return driveService.getAllDrives();
    }

    @PostMapping
    public Drive createDrive(@Valid @RequestBody DriveRequest request) {
        return driveService.createDrive(request);
    }
}

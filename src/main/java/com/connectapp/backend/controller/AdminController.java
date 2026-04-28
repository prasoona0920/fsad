package com.connectapp.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectapp.backend.dto.AdminSummaryResponse;
import com.connectapp.backend.service.AdminService;

@RestController
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/api/admin-summary")
    public AdminSummaryResponse getSummary() {
        return adminService.getSummary();
    }
}

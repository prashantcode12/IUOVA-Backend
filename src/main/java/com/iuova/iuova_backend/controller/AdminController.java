package com.iuova.iuova_backend.controller;

import com.iuova.iuova_backend.model.dto.response.*;
import com.iuova.iuova_backend.service.AdminService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public List<AdminUserResponse> getUsers() {
        return adminService.getUsers();
    }

    @GetMapping("/vendors")
    public List<AdminVendorResponse> getVendors() {
        return adminService.getVendors();
    }

    @PutMapping("/vendors/{id}/approve")
    public void approveVendor(@PathVariable Long id) {
        adminService.approveVendor(id);
    }

    @GetMapping("/rfqs")
    public List<AdminRFQResponse> getRFQs() {
        return adminService.getRFQs();
    }

    @GetMapping("/orders")
    public List<AdminOrderResponse> getOrders() {
        return adminService.getOrders();
    }

}
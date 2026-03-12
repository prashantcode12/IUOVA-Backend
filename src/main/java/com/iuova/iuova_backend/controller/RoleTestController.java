package com.iuova.iuova_backend.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleTestController {

    @PreAuthorize("hasRole('CLIENT')")
    @GetMapping("/api/client/test")
    public String clientOnly() {
        return "Client Access Granted";
    }

    @PreAuthorize("hasRole('VENDOR')")
    @GetMapping("/api/vendor/test")
    public String vendorOnly() {
        return "Vendor Access Granted";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/admin/test")
    public String adminOnly() {
        return "Admin Access Granted";
    }
}
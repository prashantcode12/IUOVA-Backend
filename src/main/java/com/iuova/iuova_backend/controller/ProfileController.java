package com.iuova.iuova_backend.controller;

import com.iuova.iuova_backend.model.dto.request.ClientProfileUpdateRequest;
import com.iuova.iuova_backend.model.dto.request.VendorProfileUpdateRequest;
import com.iuova.iuova_backend.model.dto.response.ClientProfileResponse;
import com.iuova.iuova_backend.model.dto.response.VendorProfileResponse;
import com.iuova.iuova_backend.service.ProfileService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @PutMapping("/client")
    public ClientProfileResponse updateClient(
            @RequestBody ClientProfileUpdateRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return profileService.updateClientProfile(email, request);
    }

    @PutMapping("/vendor")
    public VendorProfileResponse updateVendor(
            @RequestBody VendorProfileUpdateRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return profileService.updateVendorProfile(email, request);
    }

    @GetMapping("/client")
    public ClientProfileResponse getClientProfile() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return profileService.getClientProfile(email);
    }

    @GetMapping("/vendor")
    public VendorProfileResponse getVendorProfile() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return profileService.getVendorProfile(email);
    }
}
package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.exception.ResourceNotFoundException;
import com.iuova.iuova_backend.model.dto.request.ClientProfileUpdateRequest;
import com.iuova.iuova_backend.model.dto.request.VendorProfileUpdateRequest;
import com.iuova.iuova_backend.model.dto.response.ClientProfileResponse;
import com.iuova.iuova_backend.model.dto.response.VendorProfileResponse;
import com.iuova.iuova_backend.model.entity.ClientProfile;
import com.iuova.iuova_backend.model.entity.User;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import com.iuova.iuova_backend.repository.ClientProfileRepository;
import com.iuova.iuova_backend.repository.UserRepository;
import com.iuova.iuova_backend.repository.VendorProfileRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    private final UserRepository userRepository;
    private final ClientProfileRepository clientProfileRepository;
    private final VendorProfileRepository vendorProfileRepository;

    public ProfileService(UserRepository userRepository,
                          ClientProfileRepository clientProfileRepository,
                          VendorProfileRepository vendorProfileRepository) {

        this.userRepository = userRepository;
        this.clientProfileRepository = clientProfileRepository;
        this.vendorProfileRepository = vendorProfileRepository;
    }

    public ClientProfileResponse updateClientProfile(String email,
                                                     ClientProfileUpdateRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        ClientProfile profile = clientProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Client profile not found"));

        profile.setCompanyName(request.getCompanyName());
        profile.setContactPerson(request.getContactPerson());
        profile.setDesignation(request.getDesignation());
        profile.setPhone(request.getPhone());
        profile.setIndustry(request.getIndustry());
        profile.setAddress(request.getAddress());

        ClientProfile saved = clientProfileRepository.save(profile);

        return new ClientProfileResponse(
                saved.getCompanyName(),
                saved.getContactPerson(),
                saved.getDesignation(),
                saved.getPhone(),
                saved.getIndustry(),
                saved.getAddress()
        );
    }

    public VendorProfileResponse updateVendorProfile(String email,
                                                     VendorProfileUpdateRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VendorProfile profile = vendorProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Vendor profile not found"));

        profile.setCompanyName(request.getCompanyName());
        profile.setCategory(request.getCategory());
        profile.setLocation(request.getLocation());
        profile.setContactPerson(request.getContactPerson());
        profile.setContactPhone(request.getContactPhone());

        VendorProfile saved = vendorProfileRepository.save(profile);

        return new VendorProfileResponse(
                saved.getId(),
                saved.getCompanyName(),
                saved.getCategory(),
                saved.getLocation(),
                saved.getContactPerson(),
                saved.getContactPhone()
        );
    }

    public ClientProfileResponse getClientProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        ClientProfile profile = clientProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Client profile not found"));

        return new ClientProfileResponse(
                profile.getCompanyName(),
                profile.getContactPerson(),
                profile.getDesignation(),
                profile.getPhone(),
                profile.getIndustry(),
                profile.getAddress()
        );
    }

    public VendorProfileResponse getVendorProfile(String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        VendorProfile profile = vendorProfileRepository
                .findByUser(user)
                .orElseThrow(() -> new RuntimeException("Vendor profile not found"));

        return new VendorProfileResponse(
                profile.getId(),
                profile.getCompanyName(),
                profile.getCategory(),
                profile.getLocation(),
                profile.getContactPerson(),
                profile.getContactPhone()
        );
    }
}
package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.model.dto.response.VendorResponse;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import com.iuova.iuova_backend.repository.VendorProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarketplaceService {

    private final VendorProfileRepository vendorProfileRepository;

    public MarketplaceService(VendorProfileRepository vendorProfileRepository) {
        this.vendorProfileRepository = vendorProfileRepository;
    }

    public List<VendorResponse> getVendors(String category, String location) {

        List<VendorProfile> vendors;

        if (category != null && location != null) {
            vendors = vendorProfileRepository
                    .findByVerifiedTrueAndCategoryAndLocation(category, location);
        } else if (category != null) {
            vendors = vendorProfileRepository
                    .findByVerifiedTrueAndCategory(category);
        } else if (location != null) {
            vendors = vendorProfileRepository
                    .findByVerifiedTrueAndLocation(location);
        } else {
            vendors = vendorProfileRepository.findByVerifiedTrue();
        }

        return vendors.stream()
                .map(v -> VendorResponse.builder()
                        .id(v.getId())
                        .companyName(v.getCompanyName())
                        .category(v.getCategory())
                        .location(v.getLocation())
                        .contactPerson(v.getContactPerson())
                        .build())
                .toList();
    }

    public VendorResponse getVendorById(Long id) {

        VendorProfile vendor = vendorProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        return VendorResponse.builder()
                .id(vendor.getId())
                .companyName(vendor.getCompanyName())
                .category(vendor.getCategory())
                .location(vendor.getLocation())
                .contactPerson(vendor.getContactPerson())
                .contactPhone(vendor.getContactPhone())
                .build();
    }
}
package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.model.dto.response.*;
import com.iuova.iuova_backend.model.entity.*;
import com.iuova.iuova_backend.repository.*;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final VendorProfileRepository vendorProfileRepository;
    private final RequestRepository requestRepository;
    private final OrderRepository orderRepository;

    // ================= USERS =================

    public List<AdminUserResponse> getUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> new AdminUserResponse(
                        user.getId(),
                        user.getEmail(),
                        user.getUserType().name(),
                        user.getStatus().name(),
                        Boolean.TRUE.equals(user.getEmailVerified())
                ))
                .toList();
    }

    // ================= VENDORS =================

    public List<AdminVendorResponse> getVendors() {

        return vendorProfileRepository.findAll()
                .stream()
                .map(v -> new AdminVendorResponse(
                        v.getId(),
                        v.getCompanyName(),
                        v.getCategory(),
                        v.getLocation(),
                        v.getContactPerson(),
                        v.getVerified()
                ))
                .toList();
    }

    public void approveVendor(Long id) {

        VendorProfile vendor = vendorProfileRepository.findById(id)
                .orElseThrow();

        vendor.setVerified(true);

        vendorProfileRepository.save(vendor);
    }

    // ================= RFQs =================

    public List<AdminRFQResponse> getRFQs() {

        return requestRepository.findAll()
                .stream()
                .map(r -> new AdminRFQResponse(
                        r.getId(),
                        r.getTitle(),
                        r.getClient().getUser().getEmail(),
                        r.getCategory(),
                        r.getQuantity()
                ))
                .toList();
    }

    // ================= ORDERS =================

    public List<AdminOrderResponse> getOrders() {

        return orderRepository.findAll()
                .stream()
                .map(o -> new AdminOrderResponse(
                        o.getId(),
                        o.getQuotation().getRequest().getTitle(),
                        o.getVendor().getCompanyName(),
                        o.getClient().getUser().getEmail(),
                        o.getStatus().name()
                ))
                .toList();
    }
}
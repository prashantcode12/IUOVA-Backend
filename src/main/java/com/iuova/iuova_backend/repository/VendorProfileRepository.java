package com.iuova.iuova_backend.repository;

import com.iuova.iuova_backend.model.entity.User;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface VendorProfileRepository extends JpaRepository<VendorProfile, Long> {

    Optional<VendorProfile> findByUser(User user);
    List<VendorProfile> findByVerifiedTrue();

    List<VendorProfile> findByVerifiedTrueAndCategory(String category);

    List<VendorProfile> findByVerifiedTrueAndLocation(String location);

    List<VendorProfile> findByVerifiedTrueAndCategoryAndLocation(String category, String location);
}
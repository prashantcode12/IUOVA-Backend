package com.iuova.iuova_backend.repository;

import com.iuova.iuova_backend.model.entity.Request;
import com.iuova.iuova_backend.model.entity.RequestVendorMatch;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestVendorMatchRepository extends JpaRepository<RequestVendorMatch, Long> {

    List<RequestVendorMatch> findByVendor(VendorProfile vendor);

    List<RequestVendorMatch> findByRequest(Request request);
}
package com.iuova.iuova_backend.repository;

import com.iuova.iuova_backend.model.entity.Quotation;
import com.iuova.iuova_backend.model.entity.Request;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuotationRepository extends JpaRepository<Quotation, Long> {

    List<Quotation> findByRequest(Request request);

    List<Quotation> findByVendor(VendorProfile vendor);
}
package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.model.entity.Request;
import com.iuova.iuova_backend.model.entity.RequestVendorMatch;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import com.iuova.iuova_backend.repository.RequestVendorMatchRepository;
import com.iuova.iuova_backend.repository.VendorProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchingService {

    private final VendorProfileRepository vendorProfileRepository;
    private final RequestVendorMatchRepository matchRepository;

    public MatchingService(VendorProfileRepository vendorProfileRepository,
                           RequestVendorMatchRepository matchRepository) {
        this.vendorProfileRepository = vendorProfileRepository;
        this.matchRepository = matchRepository;
    }

    public void matchVendorsForRequest(Request request) {

        List<VendorProfile> vendors =
                vendorProfileRepository.findByVerifiedTrueAndCategory(
                        request.getCategory()
                );

        for (VendorProfile vendor : vendors) {

            RequestVendorMatch match = RequestVendorMatch.builder()
                    .request(request)
                    .vendor(vendor)
                    .viewedByVendor(false)
                    .build();

            matchRepository.save(match);
        }
    }
}
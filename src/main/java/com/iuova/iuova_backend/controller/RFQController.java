package com.iuova.iuova_backend.controller;

import com.iuova.iuova_backend.model.dto.request.RFQCreateRequest;
import com.iuova.iuova_backend.model.dto.response.IncomingRFQResponse;
import com.iuova.iuova_backend.model.dto.response.RFQResponse;
import com.iuova.iuova_backend.service.RFQService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rfq")
public class RFQController {

    private final RFQService rfqService;

    public RFQController(RFQService rfqService) {
        this.rfqService = rfqService;
    }

    @PostMapping
    public RFQResponse createRFQ(@RequestBody RFQCreateRequest dto) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return rfqService.createRFQ(email, dto);
    }

    @GetMapping("/my")
    public List<RFQResponse> getMyRFQs() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return rfqService.getMyRFQs(email);
    }

    @GetMapping("/incoming")
    public List<IncomingRFQResponse> getIncomingRFQs() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return rfqService.getVendorMatches(email);
    }
}
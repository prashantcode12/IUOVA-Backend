package com.iuova.iuova_backend.controller;

import com.iuova.iuova_backend.model.dto.response.VendorResponse;
import com.iuova.iuova_backend.service.MarketplaceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marketplace")
public class MarketplaceController {

    private final MarketplaceService marketplaceService;

    public MarketplaceController(MarketplaceService marketplaceService) {
        this.marketplaceService = marketplaceService;
    }

    @GetMapping("/vendors")
    public List<VendorResponse> getVendors(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String location
    ) {

        return marketplaceService.getVendors(category, location);
    }

    // NEW ENDPOINT
    @GetMapping("/vendors/{id}")
    public VendorResponse getVendorById(@PathVariable Long id) {

        return marketplaceService.getVendorById(id);

    }
}
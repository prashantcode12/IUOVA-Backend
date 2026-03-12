package com.iuova.iuova_backend.controller;

import com.iuova.iuova_backend.model.dto.request.QuoteCreateRequest;
import com.iuova.iuova_backend.model.dto.response.OrderResponse;
import com.iuova.iuova_backend.model.dto.response.QuoteResponse;
import com.iuova.iuova_backend.service.QuoteService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PreAuthorize("hasRole('VENDOR')")
    @PostMapping
    public QuoteResponse submitQuote(@Valid @RequestBody QuoteCreateRequest dto) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return quoteService.submitQuote(email, dto);
    }

    @PreAuthorize("hasRole('CLIENT')")
    @GetMapping("/rfq/{requestId}")
    public List<QuoteResponse> getQuotes(@PathVariable Long requestId) {

        return quoteService.getQuotesForRequest(requestId);
    }

    @PreAuthorize("hasRole('CLIENT')")
    @PostMapping("/{quoteId}/accept")
    public OrderResponse acceptQuote(@PathVariable Long quoteId) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return quoteService.acceptQuote(quoteId, email);
    }

    @PreAuthorize("hasRole('VENDOR')")
    @GetMapping("/vendor")
    public List<QuoteResponse> getVendorQuotes() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return quoteService.getVendorQuotes(email);
    }
}
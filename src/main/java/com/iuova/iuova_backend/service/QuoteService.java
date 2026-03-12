package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.exception.ResourceNotFoundException;
import com.iuova.iuova_backend.exception.UnauthorizedException;
import com.iuova.iuova_backend.mapper.OrderMapper;
import com.iuova.iuova_backend.model.dto.request.QuoteCreateRequest;
import com.iuova.iuova_backend.model.dto.response.OrderResponse;
import com.iuova.iuova_backend.model.dto.response.QuoteResponse;
import com.iuova.iuova_backend.model.entity.*;
import com.iuova.iuova_backend.model.enums.OrderStatus;
import com.iuova.iuova_backend.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuoteService {

    private final QuotationRepository quotationRepository;
    private final RequestRepository requestRepository;
    private final UserRepository userRepository;
    private final VendorProfileRepository vendorRepository;
    private final OrderRepository orderRepository;

    public QuoteService(QuotationRepository quotationRepository,
                        RequestRepository requestRepository,
                        UserRepository userRepository,
                        VendorProfileRepository vendorRepository,
                        OrderRepository orderRepository) {

        this.quotationRepository = quotationRepository;
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
        this.vendorRepository = vendorRepository;
        this.orderRepository = orderRepository;
    }

    public QuoteResponse submitQuote(String email, QuoteCreateRequest dto) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VendorProfile vendor = vendorRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Vendor profile not found"));

        Request request = requestRepository.findById(dto.getRequestId())
                .orElseThrow(() -> new RuntimeException("RFQ not found"));

        Quotation quotation = Quotation.builder()
                .unitPrice(dto.getUnitPrice())
                .quantity(dto.getQuantity())
                .leadTimeDays(dto.getLeadTimeDays())
                .notes(dto.getNotes())
                .request(request)
                .vendor(vendor)
                .accepted(false)
                .build();

        Quotation saved = quotationRepository.save(quotation);

        return new QuoteResponse(
                saved.getId(),
                saved.getUnitPrice(),
                saved.getQuantity(),
                saved.getLeadTimeDays(),
                saved.getNotes(),
                request.getId(),
                request.getTitle(),
                vendor.getId(),
                vendor.getCompanyName(),
                saved.getAccepted()
        );
    }

    public List<QuoteResponse> getQuotesForRequest(Long requestId) {

        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("RFQ not found"));

        List<Quotation> quotations = quotationRepository.findByRequest(request);

        return quotations.stream()
                .map(q -> new QuoteResponse(
                        q.getId(),
                        q.getUnitPrice(),
                        q.getQuantity(),
                        q.getLeadTimeDays(),
                        q.getNotes(),
                        q.getRequest().getId(),
                        q.getRequest().getTitle(),
                        q.getVendor().getId(),
                        q.getVendor().getCompanyName(),
                        q.getAccepted()
                ))
                .toList();
    }

    public List<QuoteResponse> getVendorQuotes(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VendorProfile vendor = vendorRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Vendor profile not found"));

        List<Quotation> quotations = quotationRepository.findByVendor(vendor);

        return quotations.stream()
                .map(q -> new QuoteResponse(
                        q.getId(),
                        q.getUnitPrice(),
                        q.getQuantity(),
                        q.getLeadTimeDays(),
                        q.getNotes(),
                        q.getRequest().getId(),
                        q.getRequest().getTitle(),
                        vendor.getId(),
                        vendor.getCompanyName(),
                        q.getAccepted()
                ))
                .toList();
    }

    public OrderResponse acceptQuote(Long quoteId, String email) {

        Quotation quotation = quotationRepository.findById(quoteId)
                .orElseThrow(() -> new ResourceNotFoundException("Quote not found"));

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        ClientProfile client = quotation.getRequest().getClient();

        if (!client.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("You are not allowed to accept this quote");
        }

        quotation.setAccepted(true);
        quotationRepository.save(quotation);

        Order order = Order.builder()
                .quotation(quotation)
                .client(client)
                .vendor(quotation.getVendor())
                .totalAmount(quotation.getUnitPrice() * quotation.getQuantity())
                .status(OrderStatus.CREATED)
                .build();

        Order saved = orderRepository.save(order);

        return OrderMapper.toResponse(saved);
    }
}
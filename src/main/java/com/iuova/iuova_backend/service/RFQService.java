package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.exception.ResourceNotFoundException;
import com.iuova.iuova_backend.model.dto.request.RFQCreateRequest;
import com.iuova.iuova_backend.model.dto.response.RFQResponse;
import com.iuova.iuova_backend.model.dto.response.IncomingRFQResponse;
import com.iuova.iuova_backend.model.entity.*;
import com.iuova.iuova_backend.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RFQService {

    private final RequestRepository requestRepository;
    private final UserRepository userRepository;
    private final ClientProfileRepository clientProfileRepository;
    private final VendorProfileRepository vendorProfileRepository;
    private final RequestVendorMatchRepository matchRepository;
    private final MatchingService matchingService;

    public RFQService(RequestRepository requestRepository,
                      UserRepository userRepository,
                      ClientProfileRepository clientProfileRepository,
                      VendorProfileRepository vendorProfileRepository,
                      RequestVendorMatchRepository matchRepository,
                      MatchingService matchingService) {

        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
        this.clientProfileRepository = clientProfileRepository;
        this.vendorProfileRepository = vendorProfileRepository;
        this.matchRepository = matchRepository;
        this.matchingService = matchingService;
    }

    public RFQResponse createRFQ(String email, RFQCreateRequest dto) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        ClientProfile client = clientProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Client profile not found"));

        Request request = Request.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .material(dto.getMaterial())
                .quantity(dto.getQuantity())
                .timeline(dto.getTimeline())
                .client(client)
                .build();

        Request saved = requestRepository.save(request);

        matchingService.matchVendorsForRequest(saved);

        return new RFQResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.getCategory(),
                saved.getMaterial(),
                saved.getQuantity(),
                saved.getTimeline(),
                client.getCompanyName()
        );
    }

    public List<RFQResponse> getMyRFQs(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        ClientProfile client = clientProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Client profile not found"));

        List<Request> requests = requestRepository.findByClient(client);

        return requests.stream()
                .map(r -> new RFQResponse(
                        r.getId(),
                        r.getTitle(),
                        r.getDescription(),
                        r.getCategory(),
                        r.getMaterial(),
                        r.getQuantity(),
                        r.getTimeline(),
                        client.getCompanyName()
                ))
                .toList();
    }

    public List<IncomingRFQResponse> getVendorMatches(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VendorProfile vendor = vendorProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Vendor profile not found"));

        List<RequestVendorMatch> matches = matchRepository.findByVendor(vendor);

        return matches.stream()
                .map(m -> new IncomingRFQResponse(
                        m.getRequest().getId(),
                        m.getRequest().getTitle(),
                        m.getRequest().getDescription(),
                        m.getRequest().getCategory(),
                        m.getRequest().getMaterial(),
                        m.getRequest().getQuantity(),
                        m.getRequest().getTimeline(),
                        m.getViewedByVendor()
                ))
                .toList();
    }
}
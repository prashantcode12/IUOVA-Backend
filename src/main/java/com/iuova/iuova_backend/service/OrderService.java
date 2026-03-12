package com.iuova.iuova_backend.service;

import com.iuova.iuova_backend.exception.ResourceNotFoundException;
import com.iuova.iuova_backend.model.dto.response.OrderResponse;
import com.iuova.iuova_backend.model.entity.*;
import com.iuova.iuova_backend.model.enums.OrderStatus;
import com.iuova.iuova_backend.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final QuotationRepository quotationRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ClientProfileRepository clientProfileRepository;
    private final VendorProfileRepository vendorProfileRepository;

    public OrderService(QuotationRepository quotationRepository,
                        OrderRepository orderRepository,
                        UserRepository userRepository,
                        ClientProfileRepository clientProfileRepository,
                        VendorProfileRepository vendorProfileRepository) {

        this.quotationRepository = quotationRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.clientProfileRepository = clientProfileRepository;
        this.vendorProfileRepository = vendorProfileRepository;
    }

//    public OrderResponse acceptQuote(String email, Long quotationId) {
//
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        ClientProfile client = clientProfileRepository.findByUser(user)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        Quotation quotation = quotationRepository.findById(quotationId)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//        if (!quotation.getRequest().getClient().getId().equals(client.getId())) {
//            throw new RuntimeException("Unauthorized");
//        }
//
//        List<Quotation> allQuotes = quotationRepository.findByRequest(quotation.getRequest());
//
//        for (Quotation q : allQuotes) {
//            q.setAccepted(q.getId().equals(quotationId));
//            quotationRepository.save(q);
//        }
//
//        Double total = quotation.getUnitPrice() * quotation.getQuantity();
//
//        Order order = Order.builder()
//                .quotation(quotation)
//                .client(client)
//                .vendor(quotation.getVendor())
//                .totalAmount(total)
//                .status(OrderStatus.CREATED)
//                .build();
//
//        Order saved = orderRepository.save(order);
//
//        return mapOrderToResponse(saved);
//    }

    public List<OrderResponse> getClientOrders(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        ClientProfile client = clientProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Client profile not found"));

        List<Order> orders = orderRepository.findByClient(client);

        return orders.stream()
                .map(this::mapOrderToResponse)
                .toList();
    }

    public List<OrderResponse> getVendorOrders(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VendorProfile vendor = vendorProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Vendor profile not found"));

        List<Order> orders = orderRepository.findByVendor(vendor);

        return orders.stream()
                .map(this::mapOrderToResponse)
                .toList();
    }

    public OrderResponse updateOrderStatus(Long orderId, String status, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VendorProfile vendor = vendorProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Vendor profile not found"));

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Ensure vendor owns this order
        if (!order.getVendor().getId().equals(vendor.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        // ❗ BLOCK changes after delivered
        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new RuntimeException("Order already completed");
        }

        OrderStatus currentStatus = order.getStatus();
        OrderStatus newStatus = OrderStatus.valueOf(status);

        // Validate transition
        if (!isValidTransition(currentStatus, newStatus)) {
            throw new RuntimeException("Invalid status transition");
        }

        order.setStatus(newStatus);

        Order saved = orderRepository.save(order);

        return mapOrderToResponse(saved);
    }

    private OrderResponse mapOrderToResponse(Order order) {

        return new OrderResponse(
                order.getId(),
                order.getQuotation().getRequest().getTitle(),
                order.getVendor().getCompanyName(),
                order.getQuotation().getUnitPrice(),
                order.getQuotation().getQuantity(),
                order.getTotalAmount(),
                order.getStatus().name(),
                order.getCreatedAt()
        );
    }

    private boolean isValidTransition(OrderStatus current, OrderStatus next) {

        switch (current) {

            case CREATED:
                return next == OrderStatus.PROCESSING;

            case PROCESSING:
                return next == OrderStatus.IN_PRODUCTION;

            case IN_PRODUCTION:
                return next == OrderStatus.SHIPPED;

            case SHIPPED:
                return next == OrderStatus.DELIVERED;

            default:
                return false;
        }
    }
}
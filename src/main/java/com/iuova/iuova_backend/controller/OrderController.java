package com.iuova.iuova_backend.controller;

import com.iuova.iuova_backend.model.dto.response.OrderResponse;
import com.iuova.iuova_backend.service.OrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PreAuthorize("hasRole('CLIENT')")
    @GetMapping("/client")
    public List<OrderResponse> getClientOrders() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return orderService.getClientOrders(email);
    }

    @PreAuthorize("hasRole('VENDOR')")
    @GetMapping("/vendor")
    public List<OrderResponse> getVendorOrders() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return orderService.getVendorOrders(email);
    }

    @PreAuthorize("hasRole('VENDOR')")
    @PutMapping("/{orderId}/status")
    public OrderResponse updateStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return orderService.updateOrderStatus(orderId, status, email);
    }
}
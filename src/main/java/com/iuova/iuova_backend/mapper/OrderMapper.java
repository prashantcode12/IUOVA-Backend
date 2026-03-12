package com.iuova.iuova_backend.mapper;

import com.iuova.iuova_backend.model.dto.response.OrderResponse;
import com.iuova.iuova_backend.model.entity.Order;

public class OrderMapper {

    public static OrderResponse toResponse(Order order) {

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
}
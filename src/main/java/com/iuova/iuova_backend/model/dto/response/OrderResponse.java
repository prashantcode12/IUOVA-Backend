package com.iuova.iuova_backend.model.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class OrderResponse {

    private Long id;

    private String rfqTitle;
    private String vendorCompany;

    private Double unitPrice;
    private Integer quantity;
    private Double totalAmount;

    private String status;

    private LocalDateTime createdAt;
}
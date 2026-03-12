package com.iuova.iuova_backend.model.dto.response;

import lombok.*;

@Data
@AllArgsConstructor
public class QuoteResponse {

    private Long id;

    private Double unitPrice;
    private Integer quantity;
    private Integer leadTimeDays;
    private String notes;

    private Long requestId;
    private String requestTitle;

    private Long vendorId;
    private String vendorCompany;

    private Boolean accepted;
}
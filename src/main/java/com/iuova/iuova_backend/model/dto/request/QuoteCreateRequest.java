package com.iuova.iuova_backend.model.dto.request;

import lombok.Data;

import jakarta.validation.constraints.*;

@Data
public class QuoteCreateRequest {

    @NotNull
    private Long requestId;

    @NotNull
    @Positive
    private Double unitPrice;

    @NotNull
    @Positive
    private Integer quantity;

    @NotNull
    @Positive
    private Integer leadTimeDays;

    private String notes;
}
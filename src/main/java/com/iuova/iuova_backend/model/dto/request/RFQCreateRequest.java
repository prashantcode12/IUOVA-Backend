package com.iuova.iuova_backend.model.dto.request;

import lombok.Data;

@Data
public class RFQCreateRequest {

    private String title;
    private String description;
    private String category;
    private String material;
    private Integer quantity;
    private String timeline;
}
package com.iuova.iuova_backend.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RFQResponse {

    private Long id;

    private String title;
    private String description;

    private String category;
    private String material;

    private Integer quantity;

    private String timeline;

    private String clientCompany;
}
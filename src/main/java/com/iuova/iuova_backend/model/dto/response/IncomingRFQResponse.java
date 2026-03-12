package com.iuova.iuova_backend.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IncomingRFQResponse {

    private Long requestId;

    private String title;
    private String description;

    private String category;
    private String material;

    private Integer quantity;

    private String timeline;

    private Boolean viewed;
}
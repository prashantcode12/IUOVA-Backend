package com.iuova.iuova_backend.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminRFQResponse {

    private Long id;
    private String title;
    private String clientEmail;
    private String category;
    private Integer quantity;

}
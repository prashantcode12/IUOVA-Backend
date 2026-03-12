package com.iuova.iuova_backend.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminOrderResponse {

    private Long id;
    private String rfqTitle;
    private String vendorCompany;
    private String clientEmail;
    private String status;

}
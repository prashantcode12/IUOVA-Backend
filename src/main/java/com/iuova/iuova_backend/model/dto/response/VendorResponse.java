package com.iuova.iuova_backend.model.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VendorResponse {

    private Long id;
    private String companyName;
    private String category;
    private String location;
    private String contactPerson;
    private String contactPhone;
}
package com.iuova.iuova_backend.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VendorProfileResponse {

    private Long id;

    private String companyName;

    private String category;

    private String location;

    private String contactPerson;

    private String contactPhone;
}
package com.iuova.iuova_backend.model.dto.request;

import lombok.Data;

@Data
public class VendorProfileUpdateRequest {

    private String companyName;
    private String category;
    private String location;
    private String contactPerson;
    private String contactPhone;
}
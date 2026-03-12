package com.iuova.iuova_backend.model.dto.request;

import lombok.Data;

@Data
public class ClientProfileUpdateRequest {

    private String companyName;
    private String contactPerson;
    private String designation;
    private String phone;
    private String industry;
    private String address;
}
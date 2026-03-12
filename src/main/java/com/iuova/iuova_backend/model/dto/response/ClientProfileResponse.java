package com.iuova.iuova_backend.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClientProfileResponse {

    private String companyName;
    private String contactPerson;
    private String designation;
    private String phone;
    private String industry;
    private String address;
}
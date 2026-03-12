package com.iuova.iuova_backend.model.dto.request;

import com.iuova.iuova_backend.model.enums.UserType;
import lombok.Data;

@Data
public class RegisterRequest {

    private String email;
    private String password;
    private UserType userType;
    private String companyName;
    private String category;
    private String location;
    private String contactPerson;
    private String contactPhone;
}
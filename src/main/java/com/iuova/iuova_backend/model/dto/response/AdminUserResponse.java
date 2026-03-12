package com.iuova.iuova_backend.model.dto.response;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminUserResponse {

    private Long id;

    private String email;

    private String userType;

    private String status;

    private Boolean emailVerified;

}
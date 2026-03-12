package com.iuova.iuova_backend.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vendor_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    private String companyName;
    private String category;
    private String location;
    private String contactPerson;
    private String contactPhone;

    @Column(nullable = false)
    private Boolean verified = false;
}
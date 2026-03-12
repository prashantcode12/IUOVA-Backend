package com.iuova.iuova_backend.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "request_vendor_matches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestVendorMatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "request_id")
    private Request request;

    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private VendorProfile vendor;

    private Boolean viewedByVendor = false;
}
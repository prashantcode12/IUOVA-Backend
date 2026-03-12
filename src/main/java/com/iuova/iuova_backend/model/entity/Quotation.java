package com.iuova.iuova_backend.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "quotations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quotation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double unitPrice;

    private Integer quantity;

    private Integer leadTimeDays;

    private String notes;

    @ManyToOne
    @JoinColumn(name = "request_id")
    private Request request;

    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private VendorProfile vendor;

    private Boolean accepted = false;

    private LocalDateTime createdAt = LocalDateTime.now();
}
package com.iuova.iuova_backend.model.entity;

import com.iuova.iuova_backend.model.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "quotation_id")
    private Quotation quotation;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientProfile client;

    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private VendorProfile vendor;

    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;    // CREATED, IN_PROGRESS, COMPLETED, CANCELLED

    private LocalDateTime createdAt = LocalDateTime.now();
}
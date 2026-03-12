package com.iuova.iuova_backend.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String category;
    private String material;

    private Integer quantity;

    private String timeline;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientProfile client;

    private LocalDateTime createdAt = LocalDateTime.now();
}
package com.example.pbl5.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invoice_id")
    private Integer invoiceId;

    @OneToOne
    @JoinColumn(name = "booking_id", unique = true)
    private Booking booking;

    @Column(name = "total_amount")
    private Double totalAmount;

    private String paymentMethod;
    private String paymentStatus;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

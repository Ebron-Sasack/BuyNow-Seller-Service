package com.buynow.seller_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "seller_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String businessName;

    @Column(nullable = false, unique = true)
    private String gstNumber;

    @Column(nullable = false, unique = true)
    private String panNumber;

    @Column(nullable = false)
    private String businessAddress;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String documentUrl;

    private String rejectionReason;

    private LocalDateTime submittedAt;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id")
    private Seller seller;

    @PrePersist
    public void prePersist() {
        submittedAt = LocalDateTime.now();
    }
}

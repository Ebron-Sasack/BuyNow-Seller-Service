package com.buynow.seller_service.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerApplicationResponse {

    private Long id;

    private String businessName;

    private String gstNumber;

    private String panNumber;

    private String businessAddress;

    private String phone;

    private String documentUrl;

    private String rejectionReason;
}
package com.buynow.seller_service.dto.response;

import com.buynow.seller_service.enums.SellerStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerResponse {

    private Long id;

    private Long userId;

    private SellerStatus status;

    private Boolean active;

    private LocalDateTime approvedAt;

    private LocalDateTime createdAt;
}
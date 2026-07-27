package com.buynow.seller_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RejectSellerRequest {

    @NotBlank(message = "Rejection reason is required")
    private String rejectionReason;
}
package com.buynow.seller_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplySellerRequest {

    @NotBlank(message = "Business name is required")
    private String businessName;

    @NotBlank(message = "GST number is required")
    private String gstNumber;

    @NotBlank(message = "PAN number is required")
    private String panNumber;

    @NotBlank(message = "Business address is required")
    private String businessAddress;

    @NotBlank(message = "Phone number is required")
    private String phone;

    @NotBlank(message = "Document URL is required")
    private String documentUrl;
}
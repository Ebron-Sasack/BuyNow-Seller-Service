package com.buynow.seller_service.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreResponse {

    private Long id;

    private String storeName;

    private String description;

    private String logo;

    private String banner;

    private String email;

    private String phone;

    private String address;
}
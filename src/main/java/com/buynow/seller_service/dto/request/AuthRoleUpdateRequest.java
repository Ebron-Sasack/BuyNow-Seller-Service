package com.buynow.seller_service.dto.request;

import com.buynow.seller_service.enums.RoleType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthRoleUpdateRequest {

    private RoleType role;
}
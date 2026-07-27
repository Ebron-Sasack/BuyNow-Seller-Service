package com.buynow.seller_service.feign;

import com.buynow.seller_service.configuration.FeignConfig;
import com.buynow.seller_service.payload.ApiResponse;
import com.buynow.seller_service.dto.request.AuthRoleUpdateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "AUTH-SERVICE",
        configuration = FeignConfig.class
)
public interface AuthFeignClient {

    @PutMapping("/api/v1/auth/users/{userId}/role")
    ApiResponse<Void> updateRole(
            @PathVariable Long userId,
            @RequestBody AuthRoleUpdateRequest request
    );
}
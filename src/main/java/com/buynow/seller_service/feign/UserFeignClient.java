package com.buynow.seller_service.feign;

import com.buynow.seller_service.payload.ApiResponse;
import com.buynow.seller_service.dto.response.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "USER-SERVICE")
public interface UserFeignClient {

    @GetMapping("/api/v1/users/{id}")
    ApiResponse<UserResponse> getUserById(
            @PathVariable Long id
    );
}
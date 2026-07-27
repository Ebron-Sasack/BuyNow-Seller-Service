package com.buynow.seller_service.controller;

import com.buynow.seller_service.dto.request.UpdateStoreRequest;
import com.buynow.seller_service.dto.response.StoreResponse;
import com.buynow.seller_service.payload.ApiResponse;
import com.buynow.seller_service.service.StoreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/stores")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @GetMapping("/{sellerId}")
    public ResponseEntity<ApiResponse<StoreResponse>> getStore(
            @PathVariable Long sellerId) {
        StoreResponse store = storeService.getStore(sellerId);
        return ResponseEntity.ok(new ApiResponse<>("Store fetched successfully.",store));
    }

    @PutMapping("/{sellerId}")
    public ResponseEntity<ApiResponse<StoreResponse>> updateStore(
            @PathVariable Long sellerId,
            @Valid @RequestBody UpdateStoreRequest request) {

        StoreResponse store = storeService.updateStore(sellerId, request);
        return ResponseEntity.ok(new ApiResponse<>("Store updated successfully.",store));
    }
}
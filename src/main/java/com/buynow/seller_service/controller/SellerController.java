package com.buynow.seller_service.controller;

import com.buynow.seller_service.dto.request.ApplySellerRequest;
import com.buynow.seller_service.dto.request.RejectSellerRequest;
import com.buynow.seller_service.dto.response.SellerApplicationResponse;
import com.buynow.seller_service.dto.response.SellerResponse;
import com.buynow.seller_service.payload.ApiResponse;
import com.buynow.seller_service.service.SellerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/sellers")
@RequiredArgsConstructor
public class SellerController {

    private final SellerService sellerService;

    @PostMapping("/apply/{userId}")
    public ResponseEntity<ApiResponse<SellerResponse>> applySeller(
            @PathVariable Long userId,
            @Valid @RequestBody ApplySellerRequest request) {

        SellerResponse seller = sellerService.applySeller(userId, request);

        return ResponseEntity.ok(
                new ApiResponse<>("Seller application submitted successfully.", seller));
    }

    @PutMapping("/{sellerId}/approve")
    public ResponseEntity<ApiResponse<SellerResponse>> approveSeller(
            @PathVariable Long sellerId) {

        SellerResponse seller =
                sellerService.approveSeller(sellerId);

        return ResponseEntity.ok(
                new ApiResponse<>("Seller approved successfully.", seller));
    }

    @PutMapping("/{sellerId}/reject")
    public ResponseEntity<ApiResponse<SellerResponse>> rejectSeller(
            @PathVariable Long sellerId,
            @Valid @RequestBody RejectSellerRequest request) {

        SellerResponse seller = sellerService.rejectSeller(sellerId, request);

        return ResponseEntity.ok(
                new ApiResponse<>("Seller rejected successfully.", seller));
    }

    @GetMapping("/{sellerId}")
    public ResponseEntity<ApiResponse<SellerResponse>> getSeller(
            @PathVariable Long sellerId) {

        SellerResponse seller = sellerService.getSeller(sellerId);

        return ResponseEntity.ok(
                new ApiResponse<>("Seller fetched successfully.", seller));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<SellerResponse>> getSellerByUserId(
            @PathVariable Long userId) {

        SellerResponse seller = sellerService.getSellerByUserId(userId);

        return ResponseEntity.ok(
                new ApiResponse<>("Seller fetched successfully.", seller));
    }

    @GetMapping("/{sellerId}/application")
    public ResponseEntity<ApiResponse<SellerApplicationResponse>> getApplication(
            @PathVariable Long sellerId) {

        SellerApplicationResponse application = sellerService.getApplication(sellerId);

        return ResponseEntity.ok(
                new ApiResponse<>("Application fetched successfully.", application));
    }

    @GetMapping("/pending")
    public ResponseEntity<ApiResponse<List<SellerResponse>>> getPendingApplications() {

        List<SellerResponse> sellers = sellerService.getAllPendingApplications();

        return ResponseEntity.ok(
                new ApiResponse<>("Pending sellers fetched successfully.", sellers));
    }

    @GetMapping("/approved")
    public ResponseEntity<ApiResponse<List<SellerResponse>>> getApprovedSellers() {

        List<SellerResponse> sellers = sellerService.getAllApprovedSellers();

        return ResponseEntity.ok(
                new ApiResponse<>("Approved sellers fetched successfully.", sellers));
    }

    @GetMapping("/rejected")
    public ResponseEntity<ApiResponse<List<SellerResponse>>> getRejectedSellers() {

        List<SellerResponse> sellers = sellerService.getAllRejectedSellers();

        return ResponseEntity.ok(
                new ApiResponse<>("Rejected sellers fetched successfully.", sellers));
    }
}
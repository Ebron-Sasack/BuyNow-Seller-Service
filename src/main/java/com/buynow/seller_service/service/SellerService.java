package com.buynow.seller_service.service;

import com.buynow.seller_service.dto.request.ApplySellerRequest;
import com.buynow.seller_service.dto.request.RejectSellerRequest;
import com.buynow.seller_service.dto.response.SellerApplicationResponse;
import com.buynow.seller_service.dto.response.SellerResponse;

import java.util.List;

public interface SellerService {

    SellerResponse applySeller(Long userId, ApplySellerRequest request);

    SellerResponse approveSeller(Long sellerId);

    SellerResponse rejectSeller(Long sellerId, RejectSellerRequest request);

    SellerResponse getSeller(Long sellerId);

    SellerResponse getSellerByUserId(Long userId);

    SellerApplicationResponse getApplication(Long sellerId);

    List<SellerResponse> getAllPendingApplications();

    List<SellerResponse> getAllApprovedSellers();

    List<SellerResponse> getAllRejectedSellers();
}
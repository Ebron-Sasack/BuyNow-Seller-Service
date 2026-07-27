package com.buynow.seller_service.service;

import com.buynow.seller_service.dto.request.UpdateStoreRequest;
import com.buynow.seller_service.dto.response.StoreResponse;

public interface StoreService {

    StoreResponse getStore(Long sellerId);

    StoreResponse updateStore(Long sellerId, UpdateStoreRequest request);
}
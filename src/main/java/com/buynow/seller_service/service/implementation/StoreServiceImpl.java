package com.buynow.seller_service.service.implementation;

import com.buynow.seller_service.dto.request.UpdateStoreRequest;
import com.buynow.seller_service.dto.response.StoreResponse;
import com.buynow.seller_service.entity.Seller;
import com.buynow.seller_service.enums.SellerStatus;
import com.buynow.seller_service.entity.Store;
import com.buynow.seller_service.exception.ResourceNotFoundException;
import com.buynow.seller_service.repository.SellerRepository;
import com.buynow.seller_service.repository.StoreRepository;
import com.buynow.seller_service.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;
    private final SellerRepository sellerRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional(readOnly = true)
    public StoreResponse getStore(Long sellerId) {

        Store store = storeRepository.findBySellerId(sellerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Store not found."));

        return modelMapper.map(store, StoreResponse.class);
    }

    @Override
    public StoreResponse updateStore(Long sellerId, UpdateStoreRequest request) {

        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seller not found."));

        if (seller.getStatus() != SellerStatus.APPROVED) {
            throw new IllegalStateException("Seller is not approved.");
        }

        Store store = storeRepository.findBySellerId(sellerId)
                .orElseGet(() -> Store.builder()
                        .seller(seller)
                        .build());

        store.setStoreName(request.getStoreName());
        store.setDescription(request.getDescription());
        store.setLogo(request.getLogo());
        store.setBanner(request.getBanner());
        store.setEmail(request.getEmail());
        store.setPhone(request.getPhone());
        store.setAddress(request.getAddress());

        Store savedStore = storeRepository.save(store);

        return modelMapper.map(savedStore, StoreResponse.class);
    }
}
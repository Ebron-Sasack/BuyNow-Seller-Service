package com.buynow.seller_service.repository;

import com.buynow.seller_service.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StoreRepository extends JpaRepository<Store, Long> {

    Optional<Store> findBySellerId(Long sellerId);

    boolean existsByStoreName(String storeName);

}

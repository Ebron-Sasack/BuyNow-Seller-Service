package com.buynow.seller_service.repository;

import com.buynow.seller_service.entity.SellerApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SellerApplicationRepository extends JpaRepository<SellerApplication, Long> {

    Optional<SellerApplication> findBySellerId(Long sellerId);

    boolean existsByGstNumber(String gstNumber);

    boolean existsByPanNumber(String panNumber);

}
package com.buynow.seller_service.repository;

import com.buynow.seller_service.entity.Seller;
import com.buynow.seller_service.enums.SellerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    Optional<Seller> findByUserId(Long userId);

    boolean existsByUserId(Long userId);

    List<Seller> findByStatus(SellerStatus status);

}

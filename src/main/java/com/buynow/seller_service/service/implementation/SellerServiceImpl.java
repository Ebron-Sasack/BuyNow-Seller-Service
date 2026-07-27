package com.buynow.seller_service.service.implementation;

import com.buynow.seller_service.dto.request.*;
import com.buynow.seller_service.dto.response.*;
import com.buynow.seller_service.entity.*;
import com.buynow.seller_service.enums.RoleType;
import com.buynow.seller_service.enums.SellerStatus;
import com.buynow.seller_service.exception.AlreadyExistsException;
import com.buynow.seller_service.exception.ResourceNotFoundException;
import com.buynow.seller_service.feign.AuthFeignClient;
import com.buynow.seller_service.repository.SellerApplicationRepository;
import com.buynow.seller_service.repository.SellerRepository;
import com.buynow.seller_service.repository.StoreRepository;
import com.buynow.seller_service.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final SellerApplicationRepository applicationRepository;
    private final StoreRepository storeRepository;
    private final AuthFeignClient authFeignClient;
    private final ModelMapper modelMapper;

    @Override
    public SellerResponse applySeller(Long userId, ApplySellerRequest request) {

        if (sellerRepository.existsByUserId(userId)) {
            throw new AlreadyExistsException("Seller application already exists.");
        }

        Seller seller = Seller.builder()
                .userId(userId)
                .status(SellerStatus.PENDING)
                .active(false)
                .createdAt(LocalDateTime.now())
                .build();

        seller = sellerRepository.save(seller);

        SellerApplication application = SellerApplication.builder()
                .seller(seller)
                .businessName(request.getBusinessName())
                .gstNumber(request.getGstNumber())
                .panNumber(request.getPanNumber())
                .businessAddress(request.getBusinessAddress())
                .phone(request.getPhone())
                .documentUrl(request.getDocumentUrl())
                .build();

        applicationRepository.save(application);

        return modelMapper.map(seller, SellerResponse.class);
    }

    @Override
    public SellerResponse approveSeller(Long sellerId) {

        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seller not found"));

        if (seller.getStatus() == SellerStatus.APPROVED) {
            throw new AlreadyExistsException("Seller is already approved.");
        }

        seller.setStatus(SellerStatus.APPROVED);
        seller.setActive(true);
        seller.setApprovedAt(LocalDateTime.now());

        sellerRepository.save(seller);

        authFeignClient.updateRole(
                seller.getUserId(),
                AuthRoleUpdateRequest.builder()
                        .role(RoleType.SELLER)
                        .build()
        );

        return modelMapper.map(seller, SellerResponse.class);
    }

    @Override
    public SellerResponse rejectSeller(Long sellerId,
                                       RejectSellerRequest request) {

        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seller not found."));

        seller.setStatus(SellerStatus.REJECTED);

        SellerApplication application =
                applicationRepository.findBySellerId(sellerId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Application not found."));

        application.setRejectionReason(request.getRejectionReason());

        applicationRepository.save(application);

        sellerRepository.save(seller);

        return modelMapper.map(seller, SellerResponse.class);
    }

    @Override
    public SellerResponse getSeller(Long sellerId) {

        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seller not found."));

        return modelMapper.map(seller, SellerResponse.class);
    }

    @Override
    public SellerResponse getSellerByUserId(Long userId) {

        Seller seller = sellerRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Seller not found."));

        return modelMapper.map(seller, SellerResponse.class);
    }

    @Override
    public SellerApplicationResponse getApplication(Long sellerId) {

        SellerApplication application =
                applicationRepository.findBySellerId(sellerId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Application not found."));

        return modelMapper.map(application,
                SellerApplicationResponse.class);
    }

    @Override
    public List<SellerResponse> getAllPendingApplications() {

        return sellerRepository.findByStatus(SellerStatus.PENDING)
                .stream()
                .map(seller ->
                        modelMapper.map(seller, SellerResponse.class))
                .toList();
    }

    @Override
    public List<SellerResponse> getAllApprovedSellers() {

        return sellerRepository.findByStatus(SellerStatus.APPROVED)
                .stream()
                .map(seller ->
                        modelMapper.map(seller, SellerResponse.class))
                .toList();
    }

    @Override
    public List<SellerResponse> getAllRejectedSellers() {

        return sellerRepository.findByStatus(SellerStatus.REJECTED)
                .stream()
                .map(seller ->
                        modelMapper.map(seller, SellerResponse.class))
                .toList();
    }
}
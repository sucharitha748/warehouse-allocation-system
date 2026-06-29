package com.warehouse.service;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.warehouse.dto.AllocationRequest;
import com.warehouse.dto.AllocationResponse;

public interface AllocationService {

    AllocationResponse allocateProduct(AllocationRequest request);

    Page<AllocationResponse> getAllAllocations(Pageable pageable);

    Page<AllocationResponse> searchByProduct(Long productId, Pageable pageable);

    Page<AllocationResponse> searchByWarehouse(Long warehouseId, Pageable pageable);

    Page<AllocationResponse> searchByDate(
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable);

}
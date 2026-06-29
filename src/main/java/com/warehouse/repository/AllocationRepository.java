package com.warehouse.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.entity.Allocation;
import com.warehouse.entity.Product;
import com.warehouse.entity.Warehouse;

public interface AllocationRepository extends JpaRepository<Allocation, Long>{

    Page<Allocation> findByProduct(Product product, Pageable pageable);

    Page<Allocation> findByWarehouse(Warehouse warehouse, Pageable pageable);

    Page<Allocation> findByAllocatedAtBetween(
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable);

}
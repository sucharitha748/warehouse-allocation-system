package com.warehouse.service.impl;

import java.time.LocalDateTime;
import java.util.Comparator;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.warehouse.dto.AllocationRequest;
import com.warehouse.dto.AllocationResponse;
import com.warehouse.entity.Allocation;
import com.warehouse.entity.AllocationStatus;
import com.warehouse.entity.Product;
import com.warehouse.entity.Warehouse;
import com.warehouse.entity.WarehouseInventory;
import com.warehouse.exception.InsufficientStockException;
import com.warehouse.exception.ResourceNotFoundException;
import com.warehouse.repository.AllocationRepository;
import com.warehouse.repository.ProductRepository;
import com.warehouse.repository.WarehouseInventoryRepository;
import com.warehouse.repository.WarehouseRepository;
import com.warehouse.service.AllocationService;

@Service
@Transactional
public class AllocationServiceImpl implements AllocationService {

    private final AllocationRepository allocationRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final WarehouseInventoryRepository inventoryRepository;

    public AllocationServiceImpl(
            AllocationRepository allocationRepository,
            ProductRepository productRepository,
            WarehouseRepository warehouseRepository,
            WarehouseInventoryRepository inventoryRepository) {

        this.allocationRepository = allocationRepository;
        this.productRepository = productRepository;
        this.warehouseRepository = warehouseRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public AllocationResponse allocateProduct(AllocationRequest request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        WarehouseInventory inventory = inventoryRepository
                .findByProductOrderByAvailableQuantityDesc(product)
                .stream()
                .filter(i -> i.getWarehouse().getActive())
                .filter(i -> !i.getWarehouse().getDeleted())
                .filter(i -> i.getAvailableQuantity() >= request.getQuantity())
                .max(Comparator.comparing(WarehouseInventory::getAvailableQuantity))
                .orElseThrow(() ->
                        new InsufficientStockException("Insufficient stock"));

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity()
                        - request.getQuantity());

        inventoryRepository.save(inventory);

        Allocation allocation = new Allocation();

        allocation.setWarehouse(inventory.getWarehouse());
        allocation.setProduct(product);
        allocation.setQuantity(request.getQuantity());
        allocation.setAllocatedAt(LocalDateTime.now());
        allocation.setStatus(AllocationStatus.ALLOCATED);

        Allocation saved = allocationRepository.save(allocation);

        return convertToResponse(saved);
    }
    @Override
    public Page<AllocationResponse> getAllAllocations(Pageable pageable) {

        return allocationRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    @Override
    public Page<AllocationResponse> searchByProduct(Long productId,
            Pageable pageable) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        return allocationRepository.findByProduct(product, pageable)
                .map(this::convertToResponse);
    }

    @Override
    public Page<AllocationResponse> searchByWarehouse(Long warehouseId,
            Pageable pageable) {

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found"));

        return allocationRepository.findByWarehouse(warehouse, pageable)
                .map(this::convertToResponse);
    }

    @Override
    public Page<AllocationResponse> searchByDate(
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable) {

        return allocationRepository
                .findByAllocatedAtBetween(
                        startDate,
                        endDate,
                        pageable)
                .map(this::convertToResponse);
    }
    private AllocationResponse convertToResponse(
            Allocation allocation) {

        AllocationResponse response =
                new AllocationResponse();

        response.setAllocationId(
                allocation.getId());

        response.setWarehouseId(
                allocation.getWarehouse().getId());

        response.setWarehouseName(
                allocation.getWarehouse().getName());

        response.setProductId(
                allocation.getProduct().getId());

        response.setProductName(
                allocation.getProduct().getName());

        response.setQuantity(
                allocation.getQuantity());

        response.setAllocatedAt(
                allocation.getAllocatedAt());

        response.setStatus(
                allocation.getStatus());

        return response;
    }

}
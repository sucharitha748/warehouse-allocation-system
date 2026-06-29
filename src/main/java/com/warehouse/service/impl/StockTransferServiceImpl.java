package com.warehouse.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.warehouse.dto.StockTransferRequest;
import com.warehouse.dto.StockTransferResponse;
import com.warehouse.entity.Product;
import com.warehouse.entity.StockTransfer;
import com.warehouse.entity.Warehouse;
import com.warehouse.entity.WarehouseInventory;
import com.warehouse.exception.InsufficientStockException;
import com.warehouse.exception.ResourceNotFoundException;
import com.warehouse.repository.ProductRepository;
import com.warehouse.repository.StockTransferRepository;
import com.warehouse.repository.WarehouseInventoryRepository;
import com.warehouse.repository.WarehouseRepository;
import com.warehouse.service.StockTransferService;

@Service
@Transactional
public class StockTransferServiceImpl implements StockTransferService {

    private final StockTransferRepository stockTransferRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;
    private final WarehouseInventoryRepository inventoryRepository;

    public StockTransferServiceImpl(
            StockTransferRepository stockTransferRepository,
            WarehouseRepository warehouseRepository,
            ProductRepository productRepository,
            WarehouseInventoryRepository inventoryRepository) {

        this.stockTransferRepository = stockTransferRepository;
        this.warehouseRepository = warehouseRepository;
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public StockTransferResponse transferStock(StockTransferRequest request) {

        Warehouse sourceWarehouse = warehouseRepository
                .findById(request.getSourceWarehouseId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Source warehouse not found"));

        Warehouse targetWarehouse = warehouseRepository
                .findById(request.getTargetWarehouseId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Target warehouse not found"));

        Product product = productRepository
                .findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        WarehouseInventory sourceInventory = inventoryRepository
                .findByWarehouseAndProduct(sourceWarehouse, product)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Source inventory not found"));

        if (sourceInventory.getAvailableQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Not enough stock available.");
        }

        WarehouseInventory targetInventory = inventoryRepository
                .findByWarehouseAndProduct(targetWarehouse, product)
                .orElse(null);

        sourceInventory.setAvailableQuantity(
                sourceInventory.getAvailableQuantity() - request.getQuantity());

        inventoryRepository.save(sourceInventory);

        if (targetInventory == null) {

            targetInventory = new WarehouseInventory();
            targetInventory.setWarehouse(targetWarehouse);
            targetInventory.setProduct(product);
            targetInventory.setAvailableQuantity(request.getQuantity());

        } else {

            targetInventory.setAvailableQuantity(
                    targetInventory.getAvailableQuantity()
                            + request.getQuantity());

        }

        inventoryRepository.save(targetInventory);

        StockTransfer transfer = new StockTransfer();

        transfer.setSourceWarehouse(sourceWarehouse);
        transfer.setTargetWarehouse(targetWarehouse);
        transfer.setProduct(product);
        transfer.setQuantity(request.getQuantity());
        transfer.setTransferDate(LocalDateTime.now());

        StockTransfer saved = stockTransferRepository.save(transfer);

        return convertToResponse(saved);
    }

    @Override
    public List<StockTransferResponse> getAllTransfers() {

        return stockTransferRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StockTransferResponse getTransferById(Long id) {

        StockTransfer transfer = stockTransferRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transfer not found"));

        return convertToResponse(transfer);
    }

    private StockTransferResponse convertToResponse(
            StockTransfer transfer) {

        StockTransferResponse response = new StockTransferResponse();

        response.setTransferId(transfer.getId());
        response.setSourceWarehouseId(
                transfer.getSourceWarehouse().getId());

        response.setTargetWarehouseId(
                transfer.getTargetWarehouse().getId());

        response.setProductId(
                transfer.getProduct().getId());

        response.setQuantity(
                transfer.getQuantity());

        response.setTransferDate(
                transfer.getTransferDate());

        return response;
    }

}
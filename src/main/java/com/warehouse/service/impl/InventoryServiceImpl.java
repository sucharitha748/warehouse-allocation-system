package com.warehouse.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.warehouse.dto.InventoryRequest;
import com.warehouse.dto.InventoryResponse;
import com.warehouse.entity.Product;
import com.warehouse.entity.Warehouse;
import com.warehouse.entity.WarehouseInventory;
import com.warehouse.exception.ResourceNotFoundException;
import com.warehouse.repository.ProductRepository;
import com.warehouse.repository.WarehouseInventoryRepository;
import com.warehouse.repository.WarehouseRepository;
import com.warehouse.service.InventoryService;

@Service
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final WarehouseInventoryRepository inventoryRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;

    public InventoryServiceImpl(
            WarehouseInventoryRepository inventoryRepository,
            WarehouseRepository warehouseRepository,
            ProductRepository productRepository) {

        this.inventoryRepository = inventoryRepository;
        this.warehouseRepository = warehouseRepository;
        this.productRepository = productRepository;
    }

    @Override
    public InventoryResponse addInventory(InventoryRequest request) {

        Warehouse warehouse = warehouseRepository.findById(request.getWarehouseId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        WarehouseInventory inventory = inventoryRepository
                .findByWarehouseAndProduct(warehouse, product)
                .orElse(null);

        if (inventory == null) {

            inventory = new WarehouseInventory();
            inventory.setWarehouse(warehouse);
            inventory.setProduct(product);
            inventory.setAvailableQuantity(request.getAvailableQuantity());

        } else {

            inventory.setAvailableQuantity(
                    inventory.getAvailableQuantity()
                    + request.getAvailableQuantity());

        }

        WarehouseInventory saved = inventoryRepository.save(inventory);

        return convertToResponse(saved);
    }

    @Override
    public InventoryResponse updateInventory(Long id,
            InventoryRequest request) {

        WarehouseInventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));

        Warehouse warehouse = warehouseRepository.findById(request.getWarehouseId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        inventory.setWarehouse(warehouse);
        inventory.setProduct(product);
        inventory.setAvailableQuantity(request.getAvailableQuantity());

        WarehouseInventory updated = inventoryRepository.save(inventory);

        return convertToResponse(updated);
    }

    @Override
    public InventoryResponse getInventoryById(Long id) {

        WarehouseInventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));

        return convertToResponse(inventory);
    }

    @Override
    public List<InventoryResponse> getAllInventories() {

        return inventoryRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteInventory(Long id) {

        WarehouseInventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));

        inventoryRepository.delete(inventory);
    }

    private InventoryResponse convertToResponse(
            WarehouseInventory inventory) {

        InventoryResponse response = new InventoryResponse();

        response.setId(inventory.getId());

        response.setWarehouseId(
                inventory.getWarehouse().getId());

        response.setWarehouseName(
                inventory.getWarehouse().getName());

        response.setProductId(
                inventory.getProduct().getId());

        response.setProductName(
                inventory.getProduct().getName());

        response.setAvailableQuantity(
                inventory.getAvailableQuantity());

        return response;
    }
}
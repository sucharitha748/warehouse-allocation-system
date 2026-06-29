package com.warehouse.service;

import java.util.List;

import com.warehouse.dto.InventoryRequest;
import com.warehouse.dto.InventoryResponse;

public interface InventoryService {

    InventoryResponse addInventory(InventoryRequest request);

    InventoryResponse updateInventory(Long id, InventoryRequest request);

    InventoryResponse getInventoryById(Long id);

    List<InventoryResponse> getAllInventories();

    void deleteInventory(Long id);

}
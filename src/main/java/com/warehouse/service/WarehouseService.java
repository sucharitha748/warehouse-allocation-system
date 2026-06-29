package com.warehouse.service;

import java.util.List;

import com.warehouse.dto.WarehouseRequest;
import com.warehouse.dto.WarehouseResponse;

public interface WarehouseService {

    WarehouseResponse createWarehouse(WarehouseRequest request);

    WarehouseResponse updateWarehouse(Long id, WarehouseRequest request);

    WarehouseResponse getWarehouseById(Long id);

    List<WarehouseResponse> getAllWarehouses();

    WarehouseResponse activateWarehouse(Long id);

    WarehouseResponse deactivateWarehouse(Long id);

    void deleteWarehouse(Long id);

}
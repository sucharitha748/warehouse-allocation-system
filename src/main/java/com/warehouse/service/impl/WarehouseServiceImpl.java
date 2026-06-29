package com.warehouse.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.warehouse.dto.WarehouseRequest;
import com.warehouse.dto.WarehouseResponse;
import com.warehouse.entity.Warehouse;
import com.warehouse.exception.DuplicateResourceException;
import com.warehouse.exception.ResourceNotFoundException;
import com.warehouse.repository.WarehouseRepository;
import com.warehouse.service.WarehouseService;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseServiceImpl(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    @Override
    public WarehouseResponse createWarehouse(WarehouseRequest request) {

        if (warehouseRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Warehouse already exists.");
        }

        Warehouse warehouse = new Warehouse();

        warehouse.setName(request.getName());
        warehouse.setLocation(request.getLocation());
        warehouse.setCapacity(request.getCapacity());
        warehouse.setActive(true);
        warehouse.setDeleted(false);

        Warehouse savedWarehouse = warehouseRepository.save(warehouse);

        return convertToResponse(savedWarehouse);
    }

    @Override
    public WarehouseResponse updateWarehouse(Long id, WarehouseRequest request) {

        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        warehouse.setName(request.getName());
        warehouse.setLocation(request.getLocation());
        warehouse.setCapacity(request.getCapacity());

        Warehouse updatedWarehouse = warehouseRepository.save(warehouse);

        return convertToResponse(updatedWarehouse);
    }

    @Override
    public WarehouseResponse getWarehouseById(Long id) {

        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        return convertToResponse(warehouse);
    }

    @Override
    public List<WarehouseResponse> getAllWarehouses() {

        return warehouseRepository.findByDeletedFalse()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public WarehouseResponse activateWarehouse(Long id) {

        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        warehouse.setActive(true);

        return convertToResponse(warehouseRepository.save(warehouse));
    }

    @Override
    public WarehouseResponse deactivateWarehouse(Long id) {

        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        warehouse.setActive(false);

        return convertToResponse(warehouseRepository.save(warehouse));
    }

    @Override
    public void deleteWarehouse(Long id) {

        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        warehouse.setDeleted(true);

        warehouseRepository.save(warehouse);
    }

    private WarehouseResponse convertToResponse(Warehouse warehouse) {

        WarehouseResponse response = new WarehouseResponse();

        response.setId(warehouse.getId());
        response.setName(warehouse.getName());
        response.setLocation(warehouse.getLocation());
        response.setCapacity(warehouse.getCapacity());
        response.setActive(warehouse.getActive());
        response.setDeleted(warehouse.getDeleted());
        response.setCreatedAt(warehouse.getCreatedAt());

        return response;
    }
}
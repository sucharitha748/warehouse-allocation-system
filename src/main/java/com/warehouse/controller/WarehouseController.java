package com.warehouse.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.warehouse.dto.WarehouseRequest;
import com.warehouse.dto.WarehouseResponse;
import com.warehouse.service.WarehouseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/warehouses")
@Validated
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @PostMapping
    public ResponseEntity<WarehouseResponse> createWarehouse(
            @Valid @RequestBody WarehouseRequest request) {

        return new ResponseEntity<>(
                warehouseService.createWarehouse(request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<WarehouseResponse>> getAllWarehouses() {

        return ResponseEntity.ok(
                warehouseService.getAllWarehouses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseResponse> getWarehouseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                warehouseService.getWarehouseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseResponse> updateWarehouse(
            @PathVariable Long id,
            @Valid @RequestBody WarehouseRequest request) {

        return ResponseEntity.ok(
                warehouseService.updateWarehouse(id, request));
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<WarehouseResponse> activateWarehouse(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                warehouseService.activateWarehouse(id));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<WarehouseResponse> deactivateWarehouse(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                warehouseService.deactivateWarehouse(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWarehouse(
            @PathVariable Long id) {

        warehouseService.deleteWarehouse(id);

        return ResponseEntity.ok("Warehouse deleted successfully.");
    }

}
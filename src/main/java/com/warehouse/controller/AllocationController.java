package com.warehouse.controller;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.warehouse.dto.AllocationRequest;
import com.warehouse.dto.AllocationResponse;
import com.warehouse.service.AllocationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {

    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @PostMapping
    public ResponseEntity<AllocationResponse> allocateProduct(
            @Valid @RequestBody AllocationRequest request) {

        return new ResponseEntity<>(
                allocationService.allocateProduct(request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<AllocationResponse>> getAllAllocations(
            Pageable pageable) {

        return ResponseEntity.ok(
                allocationService.getAllAllocations(pageable));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<Page<AllocationResponse>> searchByProduct(
            @PathVariable Long productId,
            Pageable pageable) {

        return ResponseEntity.ok(
                allocationService.searchByProduct(productId, pageable));
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<Page<AllocationResponse>> searchByWarehouse(
            @PathVariable Long warehouseId,
            Pageable pageable) {

        return ResponseEntity.ok(
                allocationService.searchByWarehouse(warehouseId, pageable));
    }

    @GetMapping("/date")
    public ResponseEntity<Page<AllocationResponse>> searchByDate(

            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate,
            Pageable pageable) {

        return ResponseEntity.ok(
                allocationService.searchByDate(
                        startDate,
                        endDate,
                        pageable));
    }

}
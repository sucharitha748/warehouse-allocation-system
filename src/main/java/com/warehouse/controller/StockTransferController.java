package com.warehouse.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.warehouse.dto.StockTransferRequest;
import com.warehouse.dto.StockTransferResponse;
import com.warehouse.service.StockTransferService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transfers")
public class StockTransferController {

    private final StockTransferService stockTransferService;

    public StockTransferController(
            StockTransferService stockTransferService) {

        this.stockTransferService = stockTransferService;
    }

    @PostMapping
    public ResponseEntity<StockTransferResponse> transferStock(
            @Valid @RequestBody StockTransferRequest request) {

        return new ResponseEntity<>(
                stockTransferService.transferStock(request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StockTransferResponse>> getAllTransfers() {

        return ResponseEntity.ok(
                stockTransferService.getAllTransfers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockTransferResponse> getTransferById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                stockTransferService.getTransferById(id));
    }

}

package com.warehouse.service;

import java.util.List;

import com.warehouse.dto.StockTransferRequest;
import com.warehouse.dto.StockTransferResponse;

public interface StockTransferService {

    StockTransferResponse transferStock(StockTransferRequest request);

    List<StockTransferResponse> getAllTransfers();

    StockTransferResponse getTransferById(Long id);

}
package com.warehouse.dto;

import java.time.LocalDateTime;

public class StockTransferResponse {

    private Long transferId;
    private Long sourceWarehouseId;
    private Long targetWarehouseId;
    private Long productId;
    private Integer quantity;
    private LocalDateTime transferDate;

    public StockTransferResponse() {
    }

    public StockTransferResponse(Long transferId,
            Long sourceWarehouseId,
            Long targetWarehouseId,
            Long productId,
            Integer quantity,
            LocalDateTime transferDate) {

        this.transferId = transferId;
        this.sourceWarehouseId = sourceWarehouseId;
        this.targetWarehouseId = targetWarehouseId;
        this.productId = productId;
        this.quantity = quantity;
        this.transferDate = transferDate;
    }

    public Long getTransferId() {
        return transferId;
    }

    public void setTransferId(Long transferId) {
        this.transferId = transferId;
    }

    public Long getSourceWarehouseId() {
        return sourceWarehouseId;
    }

    public void setSourceWarehouseId(Long sourceWarehouseId) {
        this.sourceWarehouseId = sourceWarehouseId;
    }

    public Long getTargetWarehouseId() {
        return targetWarehouseId;
    }

    public void setTargetWarehouseId(Long targetWarehouseId) {
        this.targetWarehouseId = targetWarehouseId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(LocalDateTime transferDate) {
        this.transferDate = transferDate;
    }

}
package com.warehouse.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class InventoryRequest {

    @NotNull
    private Long warehouseId;

    @NotNull
    private Long productId;

    @NotNull
    @Min(0)
    private Integer availableQuantity;

    public InventoryRequest() {
    }

    public InventoryRequest(Long warehouseId, Long productId, Integer availableQuantity) {
        this.warehouseId = warehouseId;
        this.productId = productId;
        this.availableQuantity = availableQuantity;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(Integer availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

}
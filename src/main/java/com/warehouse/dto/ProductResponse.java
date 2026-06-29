package com.warehouse.dto;

public class ProductResponse {

    private Long id;
    private String name;
    private String sku;
    private Integer totalStock;

    public ProductResponse() {
    }

    public ProductResponse(Long id, String name, String sku, Integer totalStock) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.totalStock = totalStock;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Integer getTotalStock() {
        return totalStock;
    }

    public void setTotalStock(Integer totalStock) {
        this.totalStock = totalStock;
    }

}
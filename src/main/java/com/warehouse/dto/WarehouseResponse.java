package com.warehouse.dto;

import java.time.LocalDateTime;

public class WarehouseResponse {

    private Long id;
    private String name;
    private String location;
    private Integer capacity;
    private Boolean active;
    private Boolean deleted;
    private LocalDateTime createdAt;

    public WarehouseResponse() {
    }

    public WarehouseResponse(Long id, String name, String location,
                             Integer capacity, Boolean active,
                             Boolean deleted, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.active = active;
        this.deleted = deleted;
        this.createdAt = createdAt;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
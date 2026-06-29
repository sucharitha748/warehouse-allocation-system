package com.warehouse.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long>{

    List<Warehouse> findByDeletedFalse();

    List<Warehouse> findByActiveTrueAndDeletedFalse();

    boolean existsByName(String name);

}
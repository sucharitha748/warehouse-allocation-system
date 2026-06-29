package com.warehouse.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.entity.Product;
import com.warehouse.entity.Warehouse;
import com.warehouse.entity.WarehouseInventory;

public interface WarehouseInventoryRepository extends JpaRepository<WarehouseInventory, Long>{

    Optional<WarehouseInventory> findByWarehouseAndProduct(Warehouse warehouse,
                                                           Product product);

    List<WarehouseInventory> findByWarehouse(Warehouse warehouse);

    List<WarehouseInventory> findByProduct(Product product);

    List<WarehouseInventory> findByProductOrderByAvailableQuantityDesc(Product product);

}
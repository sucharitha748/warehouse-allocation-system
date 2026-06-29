package com.warehouse.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.entity.StockTransfer;
import com.warehouse.entity.Warehouse;

public interface StockTransferRepository extends JpaRepository<StockTransfer, Long>{

    List<StockTransfer> findBySourceWarehouse(Warehouse warehouse);

    List<StockTransfer> findByTargetWarehouse(Warehouse warehouse);

}
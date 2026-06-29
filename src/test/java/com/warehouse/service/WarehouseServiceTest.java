package com.warehouse.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.warehouse.dto.WarehouseRequest;
import com.warehouse.dto.WarehouseResponse;
import com.warehouse.entity.Warehouse;
import com.warehouse.repository.WarehouseRepository;
import com.warehouse.service.impl.WarehouseServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class WarehouseServiceTest {

    @Mock
    private WarehouseRepository warehouseRepository;

    @InjectMocks
    private WarehouseServiceImpl warehouseService;

    @Test
    void testCreateWarehouse() {

        WarehouseRequest request = new WarehouseRequest();
        request.setName("Hyderabad");
        request.setLocation("Hyderabad");
        request.setCapacity(500);

        Warehouse warehouse = new Warehouse();
        warehouse.setId(1L);
        warehouse.setName("Hyderabad");
        warehouse.setLocation("Hyderabad");
        warehouse.setCapacity(500);
        warehouse.setActive(true);
        warehouse.setDeleted(false);

        when(warehouseRepository.existsByName("Hyderabad")).thenReturn(false);
        when(warehouseRepository.save(org.mockito.ArgumentMatchers.any(Warehouse.class)))
                .thenReturn(warehouse);

        WarehouseResponse response = warehouseService.createWarehouse(request);

        assertEquals("Hyderabad", response.getName());
        assertEquals(500, response.getCapacity());
    }

}
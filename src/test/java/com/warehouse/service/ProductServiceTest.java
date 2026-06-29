package com.warehouse.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.warehouse.dto.ProductRequest;
import com.warehouse.dto.ProductResponse;
import com.warehouse.entity.Product;
import com.warehouse.repository.ProductRepository;
import com.warehouse.service.impl.ProductServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void testCreateProduct() {

        ProductRequest request = new ProductRequest();
        request.setName("Laptop");
        request.setSku("LAP101");
        request.setTotalStock(100);

        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setSku("LAP101");
        product.setTotalStock(100);

        when(productRepository.existsBySku("LAP101")).thenReturn(false);
        when(productRepository.save(ArgumentMatchers.any(Product.class)))
                .thenReturn(product);

        ProductResponse response = productService.createProduct(request);

        assertEquals("Laptop", response.getName());
        assertEquals(100, response.getTotalStock());
    }

}
package com.ex.bai5.service;

import com.ex.bai5.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {

        productService = new ProductService();

        productService.addProduct(
                new Product(
                        null,
                        "Laptop",
                        2000.0,
                        10
                )
        );
    }

    @Test
    void getAll_HasData() {

        List<Product> products = productService.getAll();

        assertThat(products).isNotEmpty();
    }

    @Test
    void getById_Found() {

        Product product = productService.getById(1L);

        assertThat(product.getName())
                .isEqualTo("Laptop");
    }

    @Test
    void getById_NotFound() {

        assertThatThrownBy(() ->
                productService.getById(99L))
                .isInstanceOf(RuntimeException.class);
    }

    @Test
    void addProduct_Success() {

        Product product = new Product(
                null,
                "Mouse",
                300.0,
                5
        );

        Product saved = productService.addProduct(product);

        assertThat(saved.getId()).isNotNull();
    }

    @Test
    void deleteProduct_Success() {

        productService.deleteProduct(1L);

        assertThat(productService.getAll())
                .isEmpty();
    }
}

package com.ex.bai5.service;

import com.ex.bai5.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    private Long currentId = 1L;

    public List<Product> getAll() {
        return products;
    }

    public Product getById(Long id) {

        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy sản phẩm"));
    }

    public Product addProduct(Product product) {

        product.setId(currentId++);

        products.add(product);

        return product;
    }

    public void deleteProduct(Long id) {

        Product product = getById(id);

        products.remove(product);
    }
}

package com.example.productmanagement.model.service.impl;

import com.example.productmanagement.model.entity.Product;
import com.example.productmanagement.model.service.IProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService implements IProductService {
    List<Product> products = new ArrayList<Product>(
            List.of(
                    new Product(1, "pro1", 10),
                    new Product(2, "pro2", 20),
                    new Product(3, "pro3", 30)
            )
    );

    @Override
    public List<Product> getAllProducts() {
        return products;
    }
}

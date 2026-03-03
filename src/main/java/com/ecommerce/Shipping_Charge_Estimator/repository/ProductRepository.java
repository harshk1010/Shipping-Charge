package com.ecommerce.Shipping_Charge_Estimator.repository;

import com.ecommerce.Shipping_Charge_Estimator.model.Product;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class ProductRepository {

    private final Map<Long, Product> products = new HashMap<>();

    public ProductRepository() {
        products.put(500L,
                new Product(500L, "Rice Bag 10kg", 10.0));
    }

    public Product findById(Long id) { return products.get(id); }
}

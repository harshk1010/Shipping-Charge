package com.ecommerce.Shipping_Charge_Estimator.service;

import com.ecommerce.Shipping_Charge_Estimator.model.*;
import com.ecommerce.Shipping_Charge_Estimator.repository.*;
import com.ecommerce.Shipping_Charge_Estimator.strategy.TransportStrategy;
import com.ecommerce.Shipping_Charge_Estimator.strategy.TransportStrategyFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    private final WarehouseRepository warehouseRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;

    @Autowired
    private TransportStrategyFactory factory;

    public ShippingService(WarehouseRepository w, CustomerRepository c, ProductRepository p) {
        this.warehouseRepo = w;
        this.customerRepo = c;
        this.productRepo = p;
    }

    private double haversine(Location a, Location b) {
        double R = 6371;
        double dLat = Math.toRadians(b.getLat() - a.getLat());
        double dLng = Math.toRadians(b.getLng() - a.getLng());

        double r = Math.sin(dLat/2) * Math.sin(dLat/2) +
                Math.cos(Math.toRadians(a.getLat())) *
                        Math.cos(Math.toRadians(b.getLat())) *
                        Math.sin(dLng/2) * Math.sin(dLng/2);

        return R * 2 * Math.asin(Math.sqrt(r));
    }

    public double calculate(Long warehouseId, Long customerId, Long productId, String speed) {

        Warehouse warehouse = warehouseRepo.findById(warehouseId);
        Customer customer = customerRepo.findById(customerId);
        Product product = productRepo.findById(productId);

        double distance = haversine(warehouse.getLocation(), customer.getLocation());

        // ⭐ Use Strategy Pattern instead of if-else
        TransportStrategy strategy = factory.getStrategy(distance);

        double rate = strategy.getRate();
        double weight = product.getWeightKg();

        double baseCharge = distance * rate * weight + 10;

        if (speed.equalsIgnoreCase("express")) {
            baseCharge += weight * 1.2;
        }

        return Math.round(baseCharge * 100.0) / 100.0;
    }
}
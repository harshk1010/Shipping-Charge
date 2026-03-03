package com.ecommerce.Shipping_Charge_Estimator.service;


import com.ecommerce.Shipping_Charge_Estimator.model.*;
import com.ecommerce.Shipping_Charge_Estimator.repository.*;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepo;
    private final SellerRepository sellerRepo;

    public WarehouseService(WarehouseRepository w, SellerRepository s) {
        this.warehouseRepo = w;
        this.sellerRepo = s;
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

    @Cacheable("nearestWarehouse")
    public Warehouse findNearest(Long sellerId) {
        Seller seller = sellerRepo.findById(sellerId);
        if (seller == null)
            throw new RuntimeException("Seller not found");

        Location sellerLoc = seller.getLocation();

        return warehouseRepo.findAll()
                .stream()
                .min((a, b) ->
                        Double.compare(
                                haversine(sellerLoc, a.getLocation()),
                                haversine(sellerLoc, b.getLocation())
                        ))
                .orElseThrow(() -> new RuntimeException("No warehouse found"));
    }
}
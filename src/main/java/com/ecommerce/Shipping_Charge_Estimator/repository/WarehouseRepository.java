package com.ecommerce.Shipping_Charge_Estimator.repository;

import com.ecommerce.Shipping_Charge_Estimator.model.Location;
import com.ecommerce.Shipping_Charge_Estimator.model.Warehouse;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class WarehouseRepository {

    private final Map<Long, Warehouse> warehouses = new HashMap<>();

    public WarehouseRepository() {
        warehouses.put(1L, new Warehouse(1L, "BLR_Warehouse", new Location(12.99999, 37.923273)));
        warehouses.put(2L, new Warehouse(2L, "MUMB_Warehouse", new Location(11.99999, 27.923273)));
    }

    public List<Warehouse> findAll() {
        return new ArrayList<>(warehouses.values());
    }

    public Warehouse findById(Long id) {
        return warehouses.get(id);
    }
}

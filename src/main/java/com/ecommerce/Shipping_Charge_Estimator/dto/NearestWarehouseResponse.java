package com.ecommerce.Shipping_Charge_Estimator.dto;

import com.ecommerce.Shipping_Charge_Estimator.model.Location;

public class NearestWarehouseResponse {
    public Long warehouseId;
    public Location location;

    public NearestWarehouseResponse(Long id, Location loc) {
        this.warehouseId = id;
        this.location = loc;
    }
}

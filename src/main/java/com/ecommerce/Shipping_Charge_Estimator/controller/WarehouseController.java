package com.ecommerce.Shipping_Charge_Estimator.controller;

import com.ecommerce.Shipping_Charge_Estimator.dto.*;
import com.ecommerce.Shipping_Charge_Estimator.model.Warehouse;
import com.ecommerce.Shipping_Charge_Estimator.service.WarehouseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/warehouse")
public class WarehouseController {

    private final WarehouseService service;

    public WarehouseController(WarehouseService s) {
        this.service = s;
    }

    @GetMapping("/nearest")
    public NearestWarehouseResponse getNearest(
            @RequestParam Long sellerId,
            @RequestParam Long productId
    ) {
        Warehouse w = service.findNearest(sellerId);
        return new NearestWarehouseResponse(w.getId(), w.getLocation());
    }
}

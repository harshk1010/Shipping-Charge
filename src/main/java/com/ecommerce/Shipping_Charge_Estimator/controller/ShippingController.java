package com.ecommerce.Shipping_Charge_Estimator.controller;

import com.ecommerce.Shipping_Charge_Estimator.dto.*;
import com.ecommerce.Shipping_Charge_Estimator.model.Warehouse;
import com.ecommerce.Shipping_Charge_Estimator.service.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class ShippingController {

    private final ShippingService shippingService;
    private final WarehouseService warehouseService;

    public ShippingController(ShippingService s, WarehouseService w) {
        this.shippingService = s;
        this.warehouseService = w;
    }

    @GetMapping("/shipping-charge")
    public ShippingChargeResponse calculate(
            @RequestParam Long warehouseId,
            @RequestParam Long customerId,
            @RequestParam Long productId,
            @RequestParam String deliverySpeed
    ) {
        double charge = shippingService.calculate(
                warehouseId, customerId, productId, deliverySpeed);
        return new ShippingChargeResponse(charge);
    }

    @PostMapping("/shipping-charge/calculate")
    public Object calculateFull(@RequestBody ShippingCalcRequest req) {

        Warehouse w = warehouseService.findNearest(req.sellerId);

        double charge = shippingService.calculate(
                w.getId(), req.customerId, req.productId, req.deliverySpeed
        );

        return Map.of(
                "shippingCharge", charge,
                "nearestWarehouse", new NearestWarehouseResponse(w.getId(), w.getLocation())
        );
    }
}
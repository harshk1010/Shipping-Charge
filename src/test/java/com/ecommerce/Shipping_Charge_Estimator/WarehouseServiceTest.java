package com.ecommerce.Shipping_Charge_Estimator;

import com.ecommerce.Shipping_Charge_Estimator.model.Warehouse;
import com.ecommerce.Shipping_Charge_Estimator.service.WarehouseService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class WarehouseServiceTest {

    @Autowired
    WarehouseService warehouseService;

    @Test
    void testNearestWarehouse() {
        Warehouse w = warehouseService.findNearest(123L);
        Assertions.assertNotNull(w);
    }
}

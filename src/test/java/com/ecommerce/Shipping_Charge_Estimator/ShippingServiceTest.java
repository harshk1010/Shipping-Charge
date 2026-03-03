package com.ecommerce.Shipping_Charge_Estimator;

import com.ecommerce.Shipping_Charge_Estimator.service.ShippingService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ShippingServiceTest {

    @Autowired
    ShippingService shippingService;

    @Test
    void testStandardShipping() {
        double price = shippingService.calculate(1L, 456L, 500L, "standard");
        Assertions.assertTrue(price > 0);
    }

    @Test
    void testExpressShipping() {
        double price = shippingService.calculate(1L, 456L, 500L, "express");
        Assertions.assertTrue(price > 10);
    }
}

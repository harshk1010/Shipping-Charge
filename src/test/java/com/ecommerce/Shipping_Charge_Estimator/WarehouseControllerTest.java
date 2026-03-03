package com.ecommerce.Shipping_Charge_Estimator;

import com.ecommerce.Shipping_Charge_Estimator.controller.WarehouseController;
import com.ecommerce.Shipping_Charge_Estimator.model.Location;
import com.ecommerce.Shipping_Charge_Estimator.model.Warehouse;
import com.ecommerce.Shipping_Charge_Estimator.service.WarehouseService;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(WarehouseController.class)
class WarehouseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WarehouseService warehouseService;

    @Test
    void testNearestAPI() throws Exception {

        Mockito.when(warehouseService.findNearest(123L))
                .thenReturn(new Warehouse(1L, "BLR_Warehouse",
                        new Location(12.9999, 37.923273)));

        mockMvc.perform(get("/api/v1/warehouse/nearest?sellerId=123&productId=500"))
                .andExpect(status().isOk());
    }
}
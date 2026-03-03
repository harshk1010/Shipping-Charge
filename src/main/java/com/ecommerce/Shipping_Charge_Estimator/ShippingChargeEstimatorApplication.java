package com.ecommerce.Shipping_Charge_Estimator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class ShippingChargeEstimatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShippingChargeEstimatorApplication.class, args);
	}

}

package com.ecommerce.Shipping_Charge_Estimator.strategy;

public interface TransportStrategy {
    double getRate();
    String getMode();
}

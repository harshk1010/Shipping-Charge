package com.ecommerce.Shipping_Charge_Estimator.strategy;

public class MiniVanStrategy implements TransportStrategy {
    public double getRate() { return 3; }
    public String getMode() { return "Mini-Van"; }
}

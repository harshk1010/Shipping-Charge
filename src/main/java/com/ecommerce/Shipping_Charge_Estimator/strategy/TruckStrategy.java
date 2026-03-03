package com.ecommerce.Shipping_Charge_Estimator.strategy;

public class TruckStrategy implements TransportStrategy {
    public double getRate() { return 2; }
    public String getMode() { return "Truck"; }
}

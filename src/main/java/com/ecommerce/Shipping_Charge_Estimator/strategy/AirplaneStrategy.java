package com.ecommerce.Shipping_Charge_Estimator.strategy;

public class AirplaneStrategy implements TransportStrategy {
    public double getRate() { return 1; }
    public String getMode() { return "Aeroplane"; }
}
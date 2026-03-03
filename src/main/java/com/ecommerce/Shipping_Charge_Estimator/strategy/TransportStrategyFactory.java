package com.ecommerce.Shipping_Charge_Estimator.strategy;

import org.springframework.stereotype.Component;

@Component
public class TransportStrategyFactory {

    public TransportStrategy getStrategy(double distance) {
        if (distance > 500) return new AirplaneStrategy();
        if (distance > 100) return new TruckStrategy();
        return new MiniVanStrategy();
    }
}
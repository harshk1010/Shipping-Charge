package com.ecommerce.Shipping_Charge_Estimator.dto;

public class ShippingChargeResponse {
    public double shippingCharge;

    public ShippingChargeResponse(double amount) {
        this.shippingCharge = amount;
    }
}

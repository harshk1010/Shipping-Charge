package com.ecommerce.Shipping_Charge_Estimator.model;

public class Product {

    private Long id;
    private String name;
    private double weightKg;

    public Product(Long id, String name, double weightKg) {
        this.id = id;
        this.name = name;
        this.weightKg = weightKg;
    }

    public Long getId() { return id; }
    public double getWeightKg() { return weightKg; }

}

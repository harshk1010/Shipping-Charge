package com.ecommerce.Shipping_Charge_Estimator.model;

public class Warehouse {

    private Long id;
    private String name;
    private Location location;

    public Warehouse(Long id, String name, Location location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public Long getId() { return id; }
    public Location getLocation() { return location; }

}

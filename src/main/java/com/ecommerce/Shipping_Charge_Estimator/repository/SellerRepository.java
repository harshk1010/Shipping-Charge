package com.ecommerce.Shipping_Charge_Estimator.repository;

import com.ecommerce.Shipping_Charge_Estimator.model.Location;
import com.ecommerce.Shipping_Charge_Estimator.model.Seller;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class SellerRepository {

    private final Map<Long, Seller> sellers = new HashMap<>();

    public SellerRepository() {
        sellers.put(123L,
                new Seller(123L,
                        "Nestle Seller",
                        new Location(10.232, 20.445495)
                ));
    }

    public Seller findById(Long id) { return sellers.get(id); }
}

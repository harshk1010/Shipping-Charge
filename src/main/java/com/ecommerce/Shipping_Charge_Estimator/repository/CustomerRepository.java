package com.ecommerce.Shipping_Charge_Estimator.repository;

import com.ecommerce.Shipping_Charge_Estimator.model.Customer;
import com.ecommerce.Shipping_Charge_Estimator.model.Location;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class CustomerRepository {

    private final Map<Long, Customer> customers = new HashMap<>();

    public CustomerRepository() {
        customers.put(456L,
                new Customer(456L,
                        "Shree Kirana Store",
                        new Location(17.232, 33.445495)
                ));
    }

    public Customer findById(Long id) { return customers.get(id); }
}

#  Shipping Charge Estimator – Spring Boot Project

A backend application that calculates shipping charges in a B2B e-commerce marketplace.  
Built using **Spring Boot 3**, following clean layered architecture with **Strategy Pattern**, **Caching**, **Swagger**, and **JUnit + Mockito testing**.

---

##  Problem Overview

A Kirana store orders a product → The seller drops it at the **nearest warehouse** → Warehouse ships it to the customer.

Shipping charges depend on:

- Distance (warehouse → customer)
- Transport mode (MiniVan / Truck / Aeroplane)
- Product weight
- Delivery speed (Standard / Express)

---

##  Transport Mode Rules

| Distance     | Mode        | Rate (per km per kg) |
|--------------|-------------|------------------------|
| 0–100 km     | Mini Van    | ₹3                     |
| 100–500 km   | Truck       | ₹2                     |
| 500+ km      | Aeroplane   | ₹1                     |

---

##  Delivery Speed Rules

| Type      | Extra Charge     |
|-----------|------------------|
| Standard  | ₹10              |
| Express   | ₹10 + ₹1.2/kg    |

---

##  Features Implemented

- ✔ API: Nearest warehouse for a seller
- ✔ API: Shipping charge calculation
- ✔ API: Combined shipping estimation
- ✔ Haversine distance formula
- ✔ **Strategy Pattern** for transport mode selection
- ✔ **Global Exception Handling**
- ✔ **Caching** using Spring Cache
- ✔ **Swagger Documentation**
- ✔ **JUnit + Mockito Tests**
- ✔ **In-memory repository** for entities
- ✔ Clean, modular, and extensible architecture

---

# Project Structure


```text
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── ecommerce/
│   │           └── Shipping_Charge_Estimator/
│   │               ├── controller/      # REST API endpoints (Web layer)
│   │               ├── service/         # Business logic and coordination
│   │               ├── repository/      # In-memory data access logic
│   │               ├── model/           # Core domain entities
│   │               ├── dto/             # Request/Response Data Transfer Objects
│   │               ├── strategy/        # Strategy Pattern implementations (Transport modes)
│   │               └── exception/       # Global exception handling and custom errors
│   └── resources/
│       └── application.properties       # App configuration (Port, Caching, etc.)
└── test/
    └── java/
        └── com/
            └── ecommerce/
                └── Shipping_Charge_Estimator/
                    ├── ShippingChargeEstimatorApplicationTests.java
                    ├── ShippingServiceTest.java
                    ├── WarehouseController.java
                    ├── WarehouseService.java

```
### **Component Overview**
* **Controller:** Handles incoming HTTP requests and maps them to service methods.
* **Service:** Contains the heavy lifting, such as calculating distances using the **Haversine formula**.
* **Strategy:** Specifically houses the `TransportStrategy` interface and its implementations (`MiniVan`, `Truck`, `Aeroplane`).
* **DTO:** Ensures that internal database models aren't exposed directly to the API consumer.

---

##  How to Run

### 1. Clone the Repository

git clone <your-repo-url>
cd Shipping-Charge-Estimator

### 2. Build the Project

mvn clean install

### 3. Run the Application

mvn spring-boot:run

App starts at:

 http://localhost:8080

---

##  API Endpoints

---

### 1️⃣ Get Nearest Warehouse

**GET**
```http
/api/v1/warehouse/nearest?sellerId={sellerId}&productId={productId}
```
### Sample Response

```json
{
  "warehouseId": 1,
  "location": {
    "lat": 12.99999,
    "lng": 37.923273
  }
}
```
### 2️⃣ Calculate Shipping Charge

**GET**
```http
/api/v1/shipping-charge?warehouseId={id}&customerId={id}&productId={id}&deliverySpeed=standard
```
Sample Response
```
json
{
  "shippingCharge": 150.00
}
```
### 3️⃣ Combined Shipping API

**POST**
```http
/api/v1/shipping-charge/calculate
```

### Body
```
{
  "sellerId": 123,
  "customerId": 456,
  "productId": 500,
  "deliverySpeed": "express"
}
```
### Response
```
{
  "shippingCharge": 180.00,
  "nearestWarehouse": {
    "warehouseId": 1,
    "location": {
      "lat": 12.99999,
      "lng": 37.923273
    }
  }
}
```

##  Strategy Pattern

This project uses the **Strategy Pattern** to choose the transport mode:

- MiniVanStrategy
- TruckStrategy
- AirplaneStrategy
- TransportStrategyFactory

This pattern removes if–else chains and makes the code extensible.

---

##  Caching

Enabled using:
```java
@EnableCaching
```
### Cached methods:
```
@Cacheable("nearestWarehouse")
@Cacheable("shippingCharge")
```
##  Swagger API Documentation

Access Swagger UI at:

 http://localhost:8080/swagger-ui.html

---

##  Testing

Includes:

- WarehouseServiceTest
- ShippingServiceTest
- WarehouseControllerTest
- ShippingControllerTest

Tools used:

- JUnit 5
- Mockito
- MockMvc
- @WebMvcTest
- @SpringBootTest

---

##  Tech Stack

- Java 21
- Spring Boot 3.2.5
- Spring MVC
- Spring Cache
- Swagger UI
- Mockito & JUnit
- Maven  

---

##  Conclusion

This project successfully implements all the required functionalities for a B2B marketplace shipping charge estimator.  
It includes robust API design, clean layered architecture, Strategy Pattern for extensibility, and optimized performance using caching.  
The solution is fully documented through Swagger and thoroughly tested with JUnit + Mockito.

---
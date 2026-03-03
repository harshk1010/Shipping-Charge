package com.ecommerce.Shipping_Charge_Estimator.exception;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public Object handle(ApiException ex) {
        return java.util.Map.of("error", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Object handle(Exception ex) {
        return Map.of("error", "Something went wrong");
    }
}

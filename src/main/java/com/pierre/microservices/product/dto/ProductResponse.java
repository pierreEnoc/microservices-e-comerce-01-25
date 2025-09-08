package com.pierre.microservices.product.dto;

import java.math.BigDecimal;
import java.util.Base64;

public record ProductResponse (
    String id,
    String name,
    String description,
    BigDecimal price
){}

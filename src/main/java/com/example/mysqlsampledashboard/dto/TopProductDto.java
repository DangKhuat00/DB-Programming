package com.example.mysqlsampledashboard.dto;

import java.math.BigDecimal;

public record TopProductDto(
        String productCode,
        String productName,
        Long quantitySold,
        BigDecimal totalRevenue
) {
}

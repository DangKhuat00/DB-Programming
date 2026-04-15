package com.example.mysqlsampledashboard.dto;

import java.math.BigDecimal;

public record RevenueByMonthDto(
        String month,
        BigDecimal totalRevenue
) {
}

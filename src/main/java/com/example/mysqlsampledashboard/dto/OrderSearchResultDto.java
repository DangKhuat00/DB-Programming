package com.example.mysqlsampledashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OrderSearchResultDto(
        Integer orderNumber,
        LocalDate orderDate,
        LocalDate requiredDate,
        LocalDate shippedDate,
        String status,
        String customerName,
        BigDecimal orderTotal
) {
}

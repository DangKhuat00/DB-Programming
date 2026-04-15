package com.example.mysqlsampledashboard.dto;

import java.math.BigDecimal;

public record TopCustomerDto(
        Integer customerNumber,
        String customerName,
        BigDecimal totalPaid,
        Integer paymentCount
) {
}

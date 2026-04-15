package com.example.mysqlsampledashboard.dto;

import java.math.BigDecimal;

public record CustomerSearchResultDto(
        Integer customerNumber,
        String customerName,
        String phone,
        String city,
        String country,
        BigDecimal creditLimit
) {
}

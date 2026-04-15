package com.example.mysqlsampledashboard.dto;

public record OrderStatusDistributionDto(
        String status,
        Long totalOrders
) {
}

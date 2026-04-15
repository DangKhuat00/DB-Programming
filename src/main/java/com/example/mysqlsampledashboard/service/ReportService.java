package com.example.mysqlsampledashboard.service;

import com.example.mysqlsampledashboard.dto.CustomerSearchResultDto;
import com.example.mysqlsampledashboard.dto.OrderStatusDistributionDto;
import com.example.mysqlsampledashboard.dto.OrderSearchResultDto;
import com.example.mysqlsampledashboard.dto.RevenueByMonthDto;
import com.example.mysqlsampledashboard.dto.TopCustomerDto;
import com.example.mysqlsampledashboard.dto.TopProductDto;
import com.example.mysqlsampledashboard.repository.ReportRepository;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@Validated
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public Map<String, Object> getSummary() {
        return reportRepository.getSummary();
    }

    public List<RevenueByMonthDto> getRevenueByMonth(LocalDate fromDate, LocalDate toDate) {
        return reportRepository.getRevenueByMonth(fromDate, toDate);
    }

    public List<TopCustomerDto> getTopCustomers(LocalDate fromDate, LocalDate toDate, @Min(1) @Max(100) int limit) {
        return reportRepository.getTopCustomers(fromDate, toDate, limit);
    }

    public List<TopProductDto> getTopProducts(LocalDate fromDate, LocalDate toDate, @Min(1) @Max(100) int limit) {
        return reportRepository.getTopProducts(fromDate, toDate, limit);
    }

    public List<OrderStatusDistributionDto> getOrderStatusDistribution(LocalDate fromDate, LocalDate toDate) {
        return reportRepository.getOrderStatusDistribution(fromDate, toDate);
    }

    public List<OrderSearchResultDto> searchOrders(String keyword, @Min(1) @Max(200) int limit) {
        return reportRepository.searchOrders(keyword.trim(), limit);
    }

    public List<CustomerSearchResultDto> searchCustomers(String keyword, @Min(1) @Max(200) int limit) {
        return reportRepository.searchCustomers(keyword.trim(), limit);
    }
}

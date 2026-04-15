package com.example.mysqlsampledashboard.controller;

import com.example.mysqlsampledashboard.dto.CustomerSearchResultDto;
import com.example.mysqlsampledashboard.dto.OrderStatusDistributionDto;
import com.example.mysqlsampledashboard.dto.OrderSearchResultDto;
import com.example.mysqlsampledashboard.dto.RevenueByMonthDto;
import com.example.mysqlsampledashboard.dto.TopCustomerDto;
import com.example.mysqlsampledashboard.dto.TopProductDto;
import com.example.mysqlsampledashboard.service.ReportService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@Validated
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> summary() {
        return ResponseEntity.ok(reportService.getSummary());
    }

    @GetMapping("/revenue-by-month")
    public ResponseEntity<List<RevenueByMonthDto>> revenueByMonth(
            @RequestParam(value = "from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(value = "to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
    ) {
        LocalDate fromDate = from != null ? from : LocalDate.of(2003, 1, 1);
        LocalDate toDate = to != null ? to : LocalDate.of(2005, 12, 31);
        return ResponseEntity.ok(reportService.getRevenueByMonth(fromDate, toDate));
    }

    @GetMapping("/top-customers")
    public ResponseEntity<List<TopCustomerDto>> topCustomers(
            @RequestParam(value = "from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(value = "to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(value = "limit", defaultValue = "10") @Min(1) @Max(100) int limit
    ) {
        LocalDate fromDate = from != null ? from : LocalDate.of(2003, 1, 1);
        LocalDate toDate = to != null ? to : LocalDate.of(2005, 12, 31);
        return ResponseEntity.ok(reportService.getTopCustomers(fromDate, toDate, limit));
    }

    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductDto>> topProducts(
            @RequestParam(value = "from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(value = "to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(value = "limit", defaultValue = "10") @Min(1) @Max(100) int limit
    ) {
        LocalDate fromDate = from != null ? from : LocalDate.of(2003, 1, 1);
        LocalDate toDate = to != null ? to : LocalDate.of(2005, 12, 31);
        return ResponseEntity.ok(reportService.getTopProducts(fromDate, toDate, limit));
    }

    @GetMapping("/order-status-distribution")
    public ResponseEntity<List<OrderStatusDistributionDto>> orderStatusDistribution(
            @RequestParam(value = "from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(value = "to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
    ) {
        LocalDate fromDate = from != null ? from : LocalDate.of(2003, 1, 1);
        LocalDate toDate = to != null ? to : LocalDate.of(2005, 12, 31);
        return ResponseEntity.ok(reportService.getOrderStatusDistribution(fromDate, toDate));
    }

    @GetMapping("/search/orders")
    public ResponseEntity<List<OrderSearchResultDto>> searchOrders(
            @RequestParam("q") String keyword,
            @RequestParam(value = "limit", defaultValue = "20") @Min(1) @Max(200) int limit
    ) {
        return ResponseEntity.ok(reportService.searchOrders(keyword, limit));
    }

    @GetMapping("/search/customers")
    public ResponseEntity<List<CustomerSearchResultDto>> searchCustomers(
            @RequestParam("q") String keyword,
            @RequestParam(value = "limit", defaultValue = "20") @Min(1) @Max(200) int limit
    ) {
        return ResponseEntity.ok(reportService.searchCustomers(keyword, limit));
    }
}

package com.example.mysqlsampledashboard.repository;

import com.example.mysqlsampledashboard.dto.CustomerSearchResultDto;
import com.example.mysqlsampledashboard.dto.OrderStatusDistributionDto;
import com.example.mysqlsampledashboard.dto.OrderSearchResultDto;
import com.example.mysqlsampledashboard.dto.RevenueByMonthDto;
import com.example.mysqlsampledashboard.dto.TopCustomerDto;
import com.example.mysqlsampledashboard.dto.TopProductDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Repository
public class ReportRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReportRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Map<String, Object> getSummary() {
        Integer totalCustomers = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM customers", Integer.class);
        Integer totalOrders = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM orders", Integer.class);
        Integer totalProducts = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM products", Integer.class);
        BigDecimal totalRevenue = jdbcTemplate.queryForObject(
                "SELECT COALESCE(SUM(amount), 0) FROM payments",
                BigDecimal.class
        );

        return Map.of(
                "totalCustomers", totalCustomers,
                "totalOrders", totalOrders,
                "totalProducts", totalProducts,
                "totalRevenue", totalRevenue
        );
    }

    public List<RevenueByMonthDto> getRevenueByMonth(LocalDate fromDate, LocalDate toDate) {
        String sql = """
                SELECT DATE_FORMAT(paymentDate, '%Y-%m') AS month,
                       ROUND(SUM(amount), 2) AS totalRevenue
                FROM payments
                WHERE paymentDate BETWEEN ? AND ?
                GROUP BY DATE_FORMAT(paymentDate, '%Y-%m')
                ORDER BY month
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new RevenueByMonthDto(
                        rs.getString("month"),
                        rs.getBigDecimal("totalRevenue")
                ),
                Date.valueOf(fromDate),
                Date.valueOf(toDate)
        );
    }

    public List<TopCustomerDto> getTopCustomers(LocalDate fromDate, LocalDate toDate, int limit) {
        String sql = """
                SELECT c.customerNumber,
                       c.customerName,
                       ROUND(SUM(p.amount), 2) AS totalPaid,
                       COUNT(*) AS paymentCount
                FROM customers c
                JOIN payments p ON p.customerNumber = c.customerNumber
                WHERE p.paymentDate BETWEEN ? AND ?
                GROUP BY c.customerNumber, c.customerName
                ORDER BY totalPaid DESC
                LIMIT ?
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new TopCustomerDto(
                        rs.getInt("customerNumber"),
                        rs.getString("customerName"),
                        rs.getBigDecimal("totalPaid"),
                        rs.getInt("paymentCount")
                ),
                Date.valueOf(fromDate),
                Date.valueOf(toDate),
                limit
        );
    }

    public List<TopProductDto> getTopProducts(LocalDate fromDate, LocalDate toDate, int limit) {
        String sql = """
                SELECT p.productCode,
                       p.productName,
                       SUM(od.quantityOrdered) AS quantitySold,
                       ROUND(SUM(od.quantityOrdered * od.priceEach), 2) AS totalRevenue
                FROM orderdetails od
                JOIN products p ON p.productCode = od.productCode
                JOIN orders o ON o.orderNumber = od.orderNumber
                WHERE o.orderDate BETWEEN ? AND ?
                GROUP BY p.productCode, p.productName
                ORDER BY totalRevenue DESC
                LIMIT ?
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new TopProductDto(
                        rs.getString("productCode"),
                        rs.getString("productName"),
                        rs.getLong("quantitySold"),
                        rs.getBigDecimal("totalRevenue")
                ),
                Date.valueOf(fromDate),
                Date.valueOf(toDate),
                limit
        );
    }

    public List<OrderStatusDistributionDto> getOrderStatusDistribution(LocalDate fromDate, LocalDate toDate) {
        String sql = """
                SELECT o.status,
                       COUNT(*) AS totalOrders
                FROM orders o
                WHERE o.orderDate BETWEEN ? AND ?
                GROUP BY o.status
                ORDER BY totalOrders DESC
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new OrderStatusDistributionDto(
                        rs.getString("status"),
                        rs.getLong("totalOrders")
                ),
                Date.valueOf(fromDate),
                Date.valueOf(toDate)
        );
    }

    public List<OrderSearchResultDto> searchOrders(String keyword, int limit) {
        String likeValue = "%" + keyword + "%";
        String sql = """
                SELECT o.orderNumber,
                       o.orderDate,
                       o.requiredDate,
                       o.shippedDate,
                       o.status,
                       c.customerName,
                       ROUND(SUM(od.quantityOrdered * od.priceEach), 2) AS orderTotal
                FROM orders o
                JOIN customers c ON c.customerNumber = o.customerNumber
                JOIN orderdetails od ON od.orderNumber = o.orderNumber
                WHERE c.customerName LIKE ?
                   OR CAST(o.orderNumber AS CHAR) LIKE ?
                   OR o.status LIKE ?
                GROUP BY o.orderNumber, o.orderDate, o.requiredDate, o.shippedDate, o.status, c.customerName
                ORDER BY o.orderDate DESC
                LIMIT ?
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new OrderSearchResultDto(
                        rs.getInt("orderNumber"),
                        rs.getDate("orderDate").toLocalDate(),
                        rs.getDate("requiredDate").toLocalDate(),
                        rs.getDate("shippedDate") != null ? rs.getDate("shippedDate").toLocalDate() : null,
                        rs.getString("status"),
                        rs.getString("customerName"),
                        rs.getBigDecimal("orderTotal")
                ),
                likeValue,
                likeValue,
                likeValue,
                limit
        );
    }

    public List<CustomerSearchResultDto> searchCustomers(String keyword, int limit) {
        String likeValue = "%" + keyword + "%";
        String sql = """
                SELECT customerNumber,
                       customerName,
                       phone,
                       city,
                       country,
                       creditLimit
                FROM customers
                WHERE customerName LIKE ?
                   OR contactLastName LIKE ?
                   OR contactFirstName LIKE ?
                ORDER BY customerName
                LIMIT ?
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new CustomerSearchResultDto(
                        rs.getInt("customerNumber"),
                        rs.getString("customerName"),
                        rs.getString("phone"),
                        rs.getString("city"),
                        rs.getString("country"),
                        rs.getBigDecimal("creditLimit")
                ),
                likeValue,
                likeValue,
                likeValue,
                limit
        );
    }
}

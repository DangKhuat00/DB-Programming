# Website thong ke va bao cao voi mysqlsampledatabase (Java + RESTful API)

Du an nay su dung Java Spring Boot de tao website dashboard co cac chuc nang:

- Thong ke tong quan (tong khach hang, tong don hang, tong san pham, tong doanh thu)
- Bao cao doanh thu theo thang
- Bao cao top khach hang theo tong thanh toan
- Bao cao top san pham theo doanh thu
- Tim kiem don hang theo ma don/trang thai/ten khach hang
- Tim kiem khach hang theo ten

## 1) Chuan bi database

Import file SQL vao MySQL:

```sql
SOURCE mysqlsampledatabase.sql;
```

Dam bao database co ten: `mysqlsampledatabase`.

## 2) Cau hinh ket noi

Mo file `src/main/resources/application.properties` va sua thong tin:

- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`

## 3) Chay ung dung

```bash
mvn spring-boot:run
```

Mo trinh duyet tai:

```text
http://localhost:8080
```

## 4) API RESTful chinh

- `GET /api/reports/summary`
- `GET /api/reports/revenue-by-month?from=2003-01-01&to=2005-12-31`
- `GET /api/reports/top-customers?from=2003-01-01&to=2005-12-31&limit=10`
- `GET /api/reports/top-products?from=2003-01-01&to=2005-12-31&limit=10`
- `GET /api/reports/search/orders?q=shipped&limit=20`
- `GET /api/reports/search/customers?q=Mini&limit=20`

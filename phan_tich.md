# Phan tich bai 5

## So do phan lop xu ly

```text
Client
  -> TransactionController
       - Nhan HTTP request
       - Chuyen du lieu request vao Service
       - Khong tu kiem tra rule rui ro
  -> TransactionGuardAspect
       - Ghi log tap trung truoc/sau giao dich
       - Chan amount am
       - Chan dia chi vi nhan co do dai duoi 5 ky tu
       - Chan giao dich > 10,000 USD bang HighRiskException
  -> TransactionService
       - Chi giu logic cot loi: cap nhat giao dich
  -> GlobalExceptionHandler
       - Gom moi loi ve JSON HTTP 400
```

## Phan cong trach nhiem

- Controller: nhan request va tra response thanh cong.
- AOP: xu ly tac vu phu gom log, validate dau vao va chan giao dich rui ro cao.
- Service: chi thuc hien cap nhat giao dich, khong chua `if` validate, khong ghi log, khong try-catch.
- GlobalExceptionHandler: chuan hoa loi thanh JSON, khong de lo stack trace cho client.

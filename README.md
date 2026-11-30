# Java JUnit Coverage Demo

Ứng dụng Java này tính tổng các số nguyên dương chẵn trong một mảng. Phương thức xử lý sử dụng vòng lặp `for` và nhánh điều kiện `if`.

## Yêu cầu

- JDK 17 trở lên
- Maven

## Chạy ứng dụng

Trong VS Code, mở `src/main/java/com.example/NumberProcessor.java` và chọn **Run** phía trên phương thức `main`.

Với dữ liệu mẫu hiện tại, kết quả in ra là:

```text
Tổng các số dương chẵn: 8
```

## Chạy kiểm thử

Tại thư mục dự án, chạy:

```shell
mvn test
```

Các kiểm thử dùng JUnit 5:

- `NumberProcessorStatementCoverageTest` kiểm tra phương thức xử lý các câu lệnh với dữ liệu có số dương chẵn, số âm, số lẻ và số 0.
- `NumberProcessorPathCoverageTest` kiểm tra mảng rỗng, các nhánh bỏ qua số không dương/số lẻ, nhánh cộng số chẵn dương và nhiều lần lặp.

Vì vòng lặp có thể lặp tùy ý nhiều lần nên không thể liệt kê hữu hạn mọi đường đi thực thi. Bộ kiểm thử bao phủ các đường đi cơ sở và trường hợp biên của vòng lặp.

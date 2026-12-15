# Kiểm thử Book với JUnit Jupiter

Module Maven `Stage1` dùng JDK 25, JUnit Jupiter `5.11.4` và Maven Surefire `3.5.4`. Chạy từ thư mục gốc của repository.

```sh
mvn test
```

[`BookJupiterTest`](../../../../../test/java/month2_oop_errors/week1/tuesday/BookJupiterTest.java) kiểm tra khởi tạo hợp lệ và giá trị getter sau khi chuẩn hóa. Một `@ParameterizedTest` lấy bốn bộ dữ liệu từ `@MethodSource` và dùng `assertThrows` để kiểm tra ID trống, tiêu đề trống, ISBN trống và số bản bằng `-1`.

## Đỏ → xanh

Trong `gettersReturnTrimmedValues`, đối tượng được tạo với tiêu đề `" Java "`. Lượt chạy đỏ dùng giá trị mong đợi sai. Hai đoạn đầu ra dưới đây được trích từ các lượt chạy Maven trong terminal.

```java
() -> assertEquals("Python", book.getTitle()),
```

```text
$ mvn -B -ntp test
org.opentest4j.AssertionFailedError: expected: <Python> but was: <Java>
[ERROR] Tests run: 6, Failures: 1, Errors: 0, Skipped: 0
[INFO] BUILD FAILURE
```

Sửa giá trị mong đợi thành `"Java"` theo quy tắc `trim()` của hàm dựng.

```java
() -> assertEquals("Java", book.getTitle()),
```

```text
$ mvn test
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

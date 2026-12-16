# Kết quả nộp A1 tuần 5

Chạy ngày `2026-12-16` bằng JDK 25 (`javac 25.0.2`) và Maven (`mvn test`, JUnit Jupiter `5.11.4`, Maven Surefire `3.5.4`).

## Điểm chạy chung (`FoundationModule`)

Mã thoát `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.review.A1.FoundationModule
```

```text
=== A1.1: Book và constructor validation (2 đối số) ===
Khởi tạo chuẩn: Book[id=B1, title=Java, isbn=null, copies=0]
Chuẩn hóa trim(): Book[id=B1, title=Core Java, isbn=null, copies=0]
PASS: Từ chối id trống -> Từ chối đúng (id không được để trống.)
PASS: Từ chối title null -> Từ chối đúng (title không được để trống.)
=== A1.2: Thiết lập Maven và JUnit (Chu trình Đỏ -> Xanh) ===
FAIL: Bước Đỏ (kỳ vọng sai như BookJupiterTest ban đầu) -> expected=<B1, Python> nhưng thực tế=<B1, Java>
PASS: Bước Xanh (khớp quy tắc trim của hàm dựng) -> Khớp kỳ vọng: Book[id=B1, title=Java, isbn=null, copies=0]
=== Mở rộng 1: Book(id, title, isbn, copies) và bảo toàn bất biến ===
Khởi tạo biên copies=0: Book[id=B2, title=Core Java, isbn=9780134685991, copies=0]
Khởi tạo tồn kho hợp lệ: Book[id=B3, title=Effective Java, isbn=9780134685991, copies=3]
Đổi tiêu đề hợp lệ -> accepted=true, state=B3 - Effective Java 3rd
Đổi tiêu đề trống -> accepted=false, lý do=title không được để trống., giữ nguyên=B3 - Effective Java 3rd
Từ chối (ISBN trống): ISBN không được để trống.
Từ chối (Số bản âm (-1)): Số bản không được âm.
=== Mở rộng 2: Ma trận kiểm thử tham số hóa (Book & JUnit) ===
PASS: Hợp lệ có trim và copies=0 -> Book[id=B1, title=Java, isbn=9780134685991, copies=0]
PASS: Hợp lệ biên Integer.MAX_VALUE -> Book[id=B2, title=Clean Code, isbn=9780134685991, copies=2147483647]
PASS: ID null -> Từ chối đúng (id không được để trống.)
PASS: ID khoảng trắng -> Từ chối đúng (id không được để trống.)
PASS: Tiêu đề rỗng -> Từ chối đúng (title không được để trống.)
PASS: Tiêu đề tab/xuống dòng -> Từ chối đúng (title không được để trống.)
PASS: ISBN null -> Từ chối đúng (ISBN không được để trống.)
PASS: ISBN khoảng trắng -> Từ chối đúng (ISBN không được để trống.)
PASS: Số bản bằng -1 -> Từ chối đúng (Số bản không được âm.)
PASS: Số bản Integer.MIN_VALUE -> Từ chối đúng (Số bản không được âm.)
Tổng kết ma trận tham số hóa: 10/10 ca đạt
```

---

## Hai bài mở rộng chạy riêng

### Mở rộng 1 — `BookInventoryExtension` (`Book(id, title, isbn, copies)` và bảo toàn bất biến)

Mã thoát `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.review.A1.BookInventoryExtension
```

```text
=== Mở rộng 1: Book(id, title, isbn, copies) và bảo toàn bất biến ===
Khởi tạo biên copies=0: Book[id=B2, title=Core Java, isbn=9780134685991, copies=0]
Khởi tạo tồn kho hợp lệ: Book[id=B3, title=Effective Java, isbn=9780134685991, copies=3]
Đổi tiêu đề hợp lệ -> accepted=true, state=B3 - Effective Java 3rd
Đổi tiêu đề trống -> accepted=false, lý do=title không được để trống., giữ nguyên=B3 - Effective Java 3rd
Từ chối (ISBN trống): ISBN không được để trống.
Từ chối (Số bản âm (-1)): Số bản không được âm.
```

### Mở rộng 2 — `ParameterizedValidationExtension` (Ma trận kiểm thử tham số hóa)

Mã thoát `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.review.A1.ParameterizedValidationExtension
```

```text
=== Mở rộng 2: Ma trận kiểm thử tham số hóa (Book & JUnit) ===
PASS: Hợp lệ có trim và copies=0 -> Book[id=B1, title=Java, isbn=9780134685991, copies=0]
PASS: Hợp lệ biên Integer.MAX_VALUE -> Book[id=B2, title=Clean Code, isbn=9780134685991, copies=2147483647]
PASS: ID null -> Từ chối đúng (id không được để trống.)
PASS: ID khoảng trắng -> Từ chối đúng (id không được để trống.)
PASS: Tiêu đề rỗng -> Từ chối đúng (title không được để trống.)
PASS: Tiêu đề tab/xuống dòng -> Từ chối đúng (title không được để trống.)
PASS: ISBN null -> Từ chối đúng (ISBN không được để trống.)
PASS: ISBN khoảng trắng -> Từ chối đúng (ISBN không được để trống.)
PASS: Số bản bằng -1 -> Từ chối đúng (Số bản không được âm.)
PASS: Số bản Integer.MIN_VALUE -> Từ chối đúng (Số bản không được âm.)
Tổng kết ma trận tham số hóa: 10/10 ca đạt
```

---

## Kiểm thử tự động Maven + JUnit Jupiter và `BookTest`

### 1. Bộ kiểm thử A1 tuần 5 qua Maven (`FoundationModuleTest`, `BookParameterizedExtensionTest`, `BookJupiterTest`)

Mã thoát `0`.

```sh
mvn -B -ntp -pl Stage1 -Dtest=FoundationModuleTest,BookParameterizedExtensionTest,BookJupiterTest test
```

```text
[INFO] Running month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.055 s -- in month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Running month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.014 s -- in month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Running month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Tests run: 24, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.049 s -- in month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

### 2. Toàn bộ bộ kiểm thử `Stage1` (`mvn test`)

Mã thoát `0`.

```sh
mvn test
```

```text
[INFO] Running month2_oop_errors.week5.friday.BookInvariantTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.056 s -- in month2_oop_errors.week5.friday.BookInvariantTest
[INFO] Running month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.015 s -- in month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Running month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.012 s -- in month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Running month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Tests run: 24, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.044 s -- in month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Running month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.003 s -- in month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Running month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.013 s -- in month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Running month2_oop_errors.week5.wednesday.LoanTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.006 s -- in month2_oop_errors.week5.wednesday.LoanTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 68, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

### 3. `month2_oop_errors.week5.monday.BookTest`

Mã thoát `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes:Stage1/target/test-classes month2_oop_errors.week5.monday.BookTest
```

```text
PASS: BookTest
```

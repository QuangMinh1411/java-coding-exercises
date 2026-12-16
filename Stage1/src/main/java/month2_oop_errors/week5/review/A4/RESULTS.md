# Kết quả nộp A4 tuần 5

Chạy ngày `2026-12-16` bằng JDK 25 (`javac 25.0.2`) và Maven (`mvn test`, JUnit Jupiter `5.11.4`, Maven Surefire `3.5.4`).

---

## 1. Kiểm thử mốc dự án A4 (`LibraryMilestoneUseCasesTest` và `LibraryUseCasesTest`)

Mã thoát: `0`. Cả `13/13` ca của `LibraryMilestoneUseCasesTest` (vượt mức tối thiểu 8 test, gồm 2 ca lỗi D6) và `11/11` ca của `LibraryUseCasesTest` đều đạt, không có test bị bỏ qua hoặc placeholder.

```sh
mvn -B -ntp -pl Stage1 -Dtest=LibraryMilestoneUseCasesTest,LibraryUseCasesTest test
```

```text
[INFO] Running month2_oop_errors.week5.review.A4.LibraryMilestoneUseCasesTest
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.057 s -- in month2_oop_errors.week5.review.A4.LibraryMilestoneUseCasesTest
[INFO] Running month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.012 s -- in month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 24, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

---

## 2. Toàn bộ bộ kiểm thử `Stage1` (`mvn test`)

Mã thoát: `0`.

```sh
mvn test
```

```text
[INFO] Running month2_oop_errors.week5.friday.BookInvariantTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.057 s -- in month2_oop_errors.week5.friday.BookInvariantTest
[INFO] Running month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.015 s -- in month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Running month2_oop_errors.week5.review.A4.LibraryMilestoneUseCasesTest
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.014 s -- in month2_oop_errors.week5.review.A4.LibraryMilestoneUseCasesTest
[INFO] Running month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.008 s -- in month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
[INFO] Running month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.044 s -- in month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Running month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.009 s -- in month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Running month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Tests run: 24, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.024 s -- in month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Running month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.002 s -- in month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Running month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.008 s -- in month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Running month2_oop_errors.week5.wednesday.LoanTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.003 s -- in month2_oop_errors.week5.wednesday.LoanTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 105, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

---

## 3. Demo mốc dự án (`LibraryMilestoneDemo`) và demo Saturday gốc (`LibraryDemo`)

Mã thoát: `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.review.A4.LibraryMilestoneDemo
```

```text
=== A4 tuần 5: Mốc dự án thư viện trong bộ nhớ ===
UC1 Thêm sách: B1 - Core Java (copies=2)
UC2 Đăng ký thành viên: M1 - An
UC3 Tìm sách "B1": Core Java | Tìm "b1": null
D6 Lỗi 1 (copies=-1): Số bản không được âm. | findById("B3")=null
D6 Phục hồi 1: đã thêm B3 (copies=1)
D6 Lỗi 2 (memberId=" \t "): id không được để trống.
D6 Phục hồi 2: đã đăng ký M2 và từ chối đăng ký trùng M2=true
```

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.saturday.LibraryDemo
```

```text
Đã thêm sách B1
Đã đăng ký thành viên M1
Tìm thấy B1 - Core Java
```

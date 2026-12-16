# Kết quả nộp A2 tuần 5

Chạy ngày `2026-12-16` bằng JDK 25 (`javac 25.0.2`) và Maven (`mvn test`, JUnit Jupiter `5.11.4`, Maven Surefire `3.5.4`).

## Điểm chạy chung (`BoundaryVariantsModule`)

Mã thoát `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.review.A2.BoundaryVariantsModule
```

```text
=== Thứ Tư: Member, Loan, biến thể LocalDate & Phản ví dụ 1 ===
Loan 1: member=M01, book=B01, returned=true
Loan 2: member=M02, book=B02, returned=false
Biên năm nhuận 2024-02-28 -> 2024-04-01: đúng=33 ngày | phản ví dụ dayOfMonth=-27
Biến thể calculateDueDate(2026-12-29, 7) -> 2027-01-05
Biên đúng hạn (2027-01-05): overdue=false, overdueDays=0
Quá hạn (2027-01-08): overdue=true, overdueDays=3
Từ chối hạn trả trước ngày mượn: Hạn trả không được trước ngày mượn.
=== Thứ Năm: LibraryService, biến thể List & Phản ví dụ 2, 3 ===
Thêm lô hợp lệ: 2 cuốn -> findById("B1")=Lập trình Java
Biên phân biệt hoa/thường ở LibraryService.findById("b1"): null
Biến thể findByIdCaseInsensitive("  b1  "): Lập trình Java
Biến thể findByTitleKeyword(" java "): 2 sách khớp
Phản ví dụ == với new String("B1"): đúng=B1 | sai=null
Biến thể thêm nguyên tử từ chối lô lỗi: Mã sách đã tồn tại trong thư viện: B1 | findById("B4")=null
Phản ví dụ thêm nửa chừng lỗi rồi rò rỉ B4: findById("B4")=B4
```

---

## Demo Thứ Tư gốc (`LoanDemo`)

Mã thoát `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.wednesday.LoanDemo
```

```text
An - B01 - đã trả
Bình - B02 - đang mượn
Thời hạn mượn từ 2026-12-29 đến 2027-01-05 là 7 ngày.
```

---

## Kiểm thử tự động Maven + JUnit Jupiter

### 1. Bộ kiểm thử A2 tuần 5 (`BoundaryVariantsTest`, `LoanTest`, `LibraryServiceTest`)

Mã thoát `0`.

```sh
mvn -B -ntp -pl Stage1 -Dtest=BoundaryVariantsTest,LoanTest,LibraryServiceTest test
```

```text
[INFO] Running month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.099 s -- in month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Running month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.004 s -- in month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Running month2_oop_errors.week5.wednesday.LoanTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.006 s -- in month2_oop_errors.week5.wednesday.LoanTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 29, Failures: 0, Errors: 0, Skipped: 0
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
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.016 s -- in month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Running month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.041 s -- in month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Running month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.013 s -- in month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Running month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Tests run: 24, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.026 s -- in month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Running month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.002 s -- in month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Running month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.006 s -- in month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Running month2_oop_errors.week5.wednesday.LoanTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.004 s -- in month2_oop_errors.week5.wednesday.LoanTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 86, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

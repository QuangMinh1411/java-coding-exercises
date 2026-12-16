# Kết quả A3 tuần 5

Chạy ngày `2026-12-16` bằng JDK 25 (`javac 25.0.2`) và Maven (`mvn test`, JUnit Jupiter `5.11.4`, Maven Surefire `3.5.4`).

---

## 1. Phiên bản lỗi (`-Dbook.regression.useBrokenSetter=true`)

Mã thoát: `1` (`BUILD FAILURE`). Regression test bắt đúng **5/6 ca thất bại** (`validTitleUpdateTrimsWhitespaceAndKeepsId` và cả 4 ca tham số hóa của `invalidTitleIsRejectedAndKeepsPreviousState`).

```sh
mvn -B -ntp -pl Stage1 -Dtest=BookInvariantRegressionTest -Dbook.regression.useBrokenSetter=true test
```

```text
[INFO] Running month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
[ERROR] Tests run: 6, Failures: 5, Errors: 0, Skipped: 0, Time elapsed: 0.070 s <<< FAILURE! -- in month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
...
[ERROR] Failures: 
[ERROR]   BookInvariantRegressionTest.invalidTitleIsRejectedAndKeepsPreviousState:52->assertRejectedTitleKeepsPreviousState:72 Multiple Failures (2 failures)
	org.opentest4j.AssertionFailedError: Expected java.lang.IllegalArgumentException to be thrown, but nothing was thrown.
	org.opentest4j.AssertionFailedError: expected: <Core Java> but was: <null>
[ERROR]   BookInvariantRegressionTest.invalidTitleIsRejectedAndKeepsPreviousState:52->assertRejectedTitleKeepsPreviousState:72 Multiple Failures (2 failures)
	org.opentest4j.AssertionFailedError: Expected java.lang.IllegalArgumentException to be thrown, but nothing was thrown.
	org.opentest4j.AssertionFailedError: expected: <Core Java> but was: <>
[ERROR]   BookInvariantRegressionTest.invalidTitleIsRejectedAndKeepsPreviousState:52->assertRejectedTitleKeepsPreviousState:72 Multiple Failures (2 failures)
	org.opentest4j.AssertionFailedError: Expected java.lang.IllegalArgumentException to be thrown, but nothing was thrown.
	org.opentest4j.AssertionFailedError: expected: <Core Java> but was: < >
[ERROR]   BookInvariantRegressionTest.invalidTitleIsRejectedAndKeepsPreviousState:52->assertRejectedTitleKeepsPreviousState:72 Multiple Failures (2 failures)
	org.opentest4j.AssertionFailedError: Expected java.lang.IllegalArgumentException to be thrown, but nothing was thrown.
	org.opentest4j.AssertionFailedError: expected: <Core Java> but was: <	
>
[ERROR]   BookInvariantRegressionTest.validTitleUpdateTrimsWhitespaceAndKeepsId:39->assertValidTitleTrimmed:62 Multiple Failures (1 failure)
	org.opentest4j.AssertionFailedError: expected: <Core Java> but was: < Core Java >
[INFO] 
[ERROR] Tests run: 6, Failures: 5, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
```

---

## 2. Bản sửa (`Book.java`) qua cùng regression test

Mã thoát: `0` (`BUILD SUCCESS`).

```sh
mvn -B -ntp -pl Stage1 -Dtest=BookInvariantRegressionTest test
```

```text
[INFO] Running month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.057 s -- in month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

---

## 3. Đối chiếu trực tiếp (`BookInvariantDossier` và `BookInvariantDemo`)

Mã thoát: `0`, `stderr` rỗng.

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.review.A3.BookInvariantDossier
```

```text
=== A3: Đối chiếu BookBeforeFix (lỗi) và Book (đã sửa) ===
Đầu vào ' Core Java ' | Bản lỗi: ' Core Java ' | Bản sửa: chấp nhận -> 'Core Java'
Đầu vào <null> | Bản lỗi: <null> | Bản sửa: từ chối (title không được để trống.), giữ nguyên -> 'Java'
Đầu vào '' | Bản lỗi: '' | Bản sửa: từ chối (title không được để trống.), giữ nguyên -> 'Java'
Đầu vào ' ' | Bản lỗi: ' ' | Bản sửa: từ chối (title không được để trống.), giữ nguyên -> 'Java'
Đầu vào '\t\n' | Bản lỗi: '\t\n' | Bản sửa: từ chối (title không được để trống.), giữ nguyên -> 'Java'
```

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.friday.BookInvariantDemo
```

```text
Trước khi thử đổi tiêu đề: B1 - Core Java
Từ chối cập nhật. title không được để trống.
Sau khi thử đổi tiêu đề: B1 - Core Java
```

---

## 4. Toàn bộ bộ kiểm thử `Stage1` (`mvn test`)

Mã thoát: `0`.

```text
[INFO] Running month2_oop_errors.week5.friday.BookInvariantTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.061 s -- in month2_oop_errors.week5.friday.BookInvariantTest
[INFO] Running month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.017 s -- in month2_oop_errors.week5.tuesday.BookJupiterTest
[INFO] Running month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.011 s -- in month2_oop_errors.week5.review.A3.BookInvariantRegressionTest
[INFO] Running month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.044 s -- in month2_oop_errors.week5.review.A2.BoundaryVariantsTest
[INFO] Running month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.015 s -- in month2_oop_errors.week5.review.A1.FoundationModuleTest
[INFO] Running month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Tests run: 24, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.031 s -- in month2_oop_errors.week5.review.A1.BookParameterizedExtensionTest
[INFO] Running month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.004 s -- in month2_oop_errors.week5.thursday.LibraryServiceTest
[INFO] Running month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.010 s -- in month2_oop_errors.week5.saturday.LibraryUseCasesTest
[INFO] Running month2_oop_errors.week5.wednesday.LoanTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.004 s -- in month2_oop_errors.week5.wednesday.LoanTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 92, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

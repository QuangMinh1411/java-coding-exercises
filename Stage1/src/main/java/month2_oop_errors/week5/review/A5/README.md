# A5 tuần 5 – Tự kiểm tra và giải thích

Hai phần nộp buổi D7 (thứ Tư) dưới đây dùng hai bài
[Member & Loan](../../wednesday/Loan.java) ([Member.java](../../wednesday/Member.java)) và
[Tính số ngày mượn `LocalDate`](../../wednesday/Loan.java#L38-L46) ([LoanDemo.java](../../wednesday/LoanDemo.java)) trong tuần 5.

## Bài 1 – Bảo vệ bất biến, JUnit và tách model khỏi dịch vụ

- **Bảo vệ bất biến của object:** giữ trường `private` (và `final` cho định danh bất biến như `Book.id`, `Member.id`, `Loan.bookId`, `Loan.memberId`); dùng chung một hàm kiểm tra hợp lệ cho cả hàm dựng và setter (`Book.requireText`) và chỉ gán trường sau khi kiểm tra đạt để giữ nguyên trạng thái cũ khi ném `IllegalArgumentException`; chỉ xuất bản sao chỉ đọc (`List.copyOf`) thay vì làm rò rỉ collection nội bộ (`LibraryService.booksSnapshot()`).
- **Viết unit test JUnit:** cấu hình `junit-jupiter` (`5.11.4`) và `maven-surefire-plugin` (`3.5.4`) trong [Stage1/pom.xml](../../../../../../../pom.xml), chạy tự động qua `mvn test`; dùng `@Test` (`assertAll`, `assertThrows`, `assertSame`, `assertNull`) kết hợp `@ParameterizedTest` (`@MethodSource`, `@CsvSource`, `@NullAndEmptySource`, `@ValueSource`) cho ca chuẩn, ca biên và hồi quy Đỏ → Xanh.
- **Tách model khỏi dịch vụ:**
  - **Model** (`Book`, `Member`, `Loan`) chỉ giữ trạng thái thực thể, quy tắc tự kiểm tra cục bộ và tính toán thuần miền (`Loan.calculateLoanDays`), không giữ kho toàn cục hay I/O console.
  - **Dịch vụ** ([LibraryService.java](../../thursday/LibraryService.java)) quản lý tập hợp (`books`, `members`), kiểm tra trùng `id` và tách namespace giữa sách và thành viên; phần in console nằm riêng ở `LoanDemo`, `LibraryDemo`, `FoundationModule`.

## Bài 2 – Tự kiểm tra và ôn lỗi

- **Một lựa chọn:** ở hai bài D7, để `Loan` lưu `bookId`/`memberId` dạng `final String` bất biến và tính hạn mượn qua `ChronoUnit.DAYS.between(borrowedOn, dueOn)` (từ chối `null` và `dueOn.isBefore(borrowedOn)`) thay vì trừ `getDayOfMonth()` hoặc giữ tham chiếu trực tiếp sang danh sách của dịch vụ; nhờ đó `Loan` độc lập với `LibraryService`, xử lý đúng năm nhuận/qua năm và giữ `returned` riêng cho từng phiếu.
- **Một lỗi đã sửa:** ở bài bảo vệ bất biến `Book` ([BookBeforeFix.java](../A3/BookBeforeFix.java)), `setTitle(String)` gán thẳng `this.title = title` không qua `requireText`, làm hỏng bất biến khi nhận `null`/rỗng/trắng và bỏ sót `trim()`; đã sửa trong [Book.java](../../monday/Book.java#L37-L39) bằng `this.title = requireText(title, "title");`.
- **Kết quả test (`mvn test` đạt `105/105`, mã thoát `0`, `0` skipped):**
  - **Hai bài D7 (thứ Tư):** [LoanTest](../../../../../../test/java/month2_oop_errors/week5/wednesday/LoanTest.java) đạt **7/7** ca (năm nhuận `2024-02-28` → `2024-04-01` = `33`, cùng ngày `0`, từ chối `dueOn < borrowedOn` và `null`, `markReturned()` độc lập, từ chối `id` rỗng/trắng/null); `LoanDemo` thoát mã `0`.
  - **Chuỗi A1–A4 tuần 5:**
    - [A1](../A1/RESULTS.md): `FoundationModuleTest` **6/6**, `BookParameterizedExtensionTest` **24/24**, `BookJupiterTest` **6/6**, `BookTest` `PASS`.
    - [A2](../A2/RESULTS.md): `BoundaryVariantsTest` **18/18** (gồm 3 phản ví dụ), `LibraryServiceTest` **4/4**, `LoanTest` **7/7**.
    - [A3](../A3/RESULTS.md): `BookInvariantRegressionTest` bắt **5/6** ca lỗi khi bật `-Dbook.regression.useBrokenSetter=true` (mã thoát `1`), đạt **6/6** trên bản sửa (mã thoát `0`); `BookInvariantTest` **10/10**.
    - [A4](../A4/RESULTS.md): `LibraryMilestoneUseCasesTest` **13/13** (gồm 2 ca lỗi D6), `LibraryUseCasesTest` **11/11**, không có test placeholder.
- **Một bài cần làm lại:** che mẫu tự viết lại `Loan` (kèm `calculateLoanDays`) và `Book.setTitle`, rồi viết bộ `@ParameterizedTest` JUnit kiểm chứng cả biên năm nhuận (`2024-02-28` → `2024-04-01`), `dueOn < borrowedOn` và bảo toàn trạng thái khi `setTitle` từ chối đầu vào trắng. Chưa đánh dấu đã làm lại.

Hồ sơ A5 tuần 5 hoàn tất (5/5 hồ sơ A1–A5 tuần 5 đã có bằng chứng kiểm chứng).

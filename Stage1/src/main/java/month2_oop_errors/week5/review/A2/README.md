# A2 tuần 5 – Biến thể và ca biên

[BoundaryVariantsModule.java](BoundaryVariantsModule.java) ghép hai bài nền tảng:
- **Thứ Tư – Member và Loan:** [Member.java](../../wednesday/Member.java), [Loan.java](../../wednesday/Loan.java) và [LoanDemo.java](../../wednesday/LoanDemo.java)
- **Thứ Năm – LibraryService thêm và tìm sách:** [LibraryService.java](../../thursday/LibraryService.java)

Cùng các biến thể **Bài 2** của hai ngày và các phản ví dụ đối chiếu:
- **Bài 2 Thứ Tư (`LoanPeriodVariants`):** [LoanPeriodVariants.java](LoanPeriodVariants.java) — tính ngày hạn trả (`calculateDueDate`), kiểm tra quá hạn (`isOverdue`), tính số ngày quá hạn (`calculateOverdueDays`) trên `LocalDate`, giữ phản ví dụ hiệu `getDayOfMonth()`.
- **Bài 2 Thứ Năm (`LibraryQueryVariants`):** [LibraryQueryVariants.java](LibraryQueryVariants.java) — tìm mã không phân biệt hoa/thường (`findByIdCaseInsensitive`), lọc theo từ khóa tiêu đề trả bản sao bất biến `List.copyOf` (`findByTitleKeyword`), thêm hàng loạt nguyên tử (`addBooksAtomically`), giữ hai phản ví dụ (`==` thay cho `.equals()`, và thêm lô nửa chừng làm rò rỉ dữ liệu).

---

## Code và hợp đồng

| Bài / thành phần | Phương thức | Miền đầu vào, kết quả và tác dụng phụ |
| --- | --- | --- |
| Thứ Tư – `Member` & `Loan` | `LoanPeriodVariants.createLoanForMember(bookId, member, markReturnedImmediately)` | `member != null`, `bookId` không rỗng/trắng; tạo `Loan(bookId, member.getId())` và giữ trạng thái `returned` độc lập từng phiếu; gọi `markReturned()` nhiều lần vẫn giữ `true` |
| Thứ Tư – Khoảng ngày mượn | `Loan.calculateLoanDays(borrowedOn, dueOn)` | `borrowedOn`, `dueOn` khác `null`, `!dueOn.isBefore(borrowedOn)`; trả số ngày `>= 0` (cùng ngày = `0`, qua tháng năm nhuận chính xác); vi phạm ném `IllegalArgumentException` |
| **Bài 2 Thứ Tư** (Hạn trả) | `LoanPeriodVariants.calculateDueDate(borrowedOn, loanDays)` | `borrowedOn != null`, `loanDays >= 0`, không vượt `LocalDate.MAX`; `loanDays == 0` trả chính `borrowedOn`; sai miền ném `IllegalArgumentException` |
| **Bài 2 Thứ Tư** (Quá hạn) | `LoanPeriodVariants.isOverdue(dueOn, checkDate)` & `calculateOverdueDays(dueOn, checkDate)` | Cả hai mốc khác `null`; đúng ngày hạn (`checkDate.equals(dueOn)`) hoặc trước hạn cho `isOverdue == false` và `overdueDays == 0`; quá hạn cho `true` và số ngày dương |
| Thứ Năm – `LibraryService` | `addBook`, `registerMember`, `findById` | `addBook(null)` hoặc trùng `id` ném `IllegalArgumentException` và giữ nguyên kho; `findById` khớp chính xác có phân biệt hoa/thường (`"b1"` khác `"B1"`), trả `null` nếu không thấy hoặc truyền `null`; mã `Book` và `Member` tách biệt |
| **Bài 2 Thứ Năm** (Tìm gần đúng & lọc) | `LibraryQueryVariants.findByIdCaseInsensitive`, `findByTitleKeyword`, `immutableSnapshot` | `books != null` (không chứa `null`); `findByIdCaseInsensitive` trim và không phân biệt hoa/thường (`null`/trắng trả `Optional.empty()`); `findByTitleKeyword` từ chối `keyword` trống/null và trả `List.copyOf` bất biến |
| **Bài 2 Thứ Năm** (Thêm lô nguyên tử) | `LibraryQueryVariants.addBooksAtomically(library, batch)` | `library != null`, `batch != null`; chấp nhận `batch` rỗng (trả `0`); kiểm tra toàn bộ `batch` (`null`, trùng nội bộ lô, trùng trong `library`) trước khi gọi `addBook`; lỗi thì giữ nguyên hoàn toàn `library` |
| Điểm chạy chung A2 | `BoundaryVariantsModule.main(String[] args)` | Không dùng `args`, không đọc bàn phím; chạy lần lượt phần Thứ Tư, Thứ Năm và đối chiếu các phản ví dụ |

- [LoanPeriodVariants.java](LoanPeriodVariants.java): hoàn tất `Member`/`Loan`, biến thể `LocalDate` và Phản ví dụ 1.
- [LibraryQueryVariants.java](LibraryQueryVariants.java): biến thể `List<Book>`, thêm nguyên tử và Phản ví dụ 2, 3.
- [BoundaryVariantsModule.java](BoundaryVariantsModule.java): điểm chạy chung A2.
- [BoundaryVariantsTest.java](../../../../../../test/java/month2_oop_errors/week5/review/A2/BoundaryVariantsTest.java): `18` ca JUnit Jupiter kiểm chứng biến thể, ca biên và cả 3 phản ví dụ.

---

## Ca biên và kết quả mong đợi

| Nhóm | Ca biên tiêu biểu | Mong đợi |
| --- | --- | --- |
| `Member` & `Loan` | `markReturned()` gọi 2 lần trên `loan1` trong khi giữ `loan2`; `member == null` | `loan1.isReturned() == true`, `loan2.isReturned() == false`; `member == null` ném `IllegalArgumentException` |
| `Loan.calculateLoanDays` | Cùng ngày (`0`), năm nhuận `2024-02-28 -> 2024-02-29` (`1`), `2024-02-28 -> 2024-04-01` (`33`), không nhuận `2025-02-28 -> 2025-03-01` (`1`), qua năm `2026-12-29 -> 2027-01-05` (`7`) | Đúng số ngày dương lịch; `dueOn < borrowedOn` hoặc `null` ném `IllegalArgumentException` |
| Hạn trả & quá hạn (Bài 2 Thứ Tư) | `loanDays = 0`, `loanDays = -1`, `LocalDate.MAX + 1`, `checkDate` trước/bằng/sau `dueOn` | `0` giữ nguyên ngày mượn; `-1` và vượt `LocalDate.MAX` bị từ chối; đúng hạn `overdue = false`, `overdueDays = 0`; trễ 4 ngày `overdue = true`, `overdueDays = 4` |
| `LibraryService` & `List<Book>` (Bài 2 Thứ Năm) | `findById("b1")`, `findById(null)`, `findByIdCaseInsensitive("  b1 ")`, `findByTitleKeyword("  JAVA ")`, sửa `List` trả về | `findById("b1") == null`, `findByIdCaseInsensitive` tìm thấy `B1`, `findByTitleKeyword` trả `[B1, B3]` bất biến (gọi `add`/`clear` ném `UnsupportedOperationException`) |
| Thêm lô nguyên tử (Bài 2 Thứ Năm) | Lô rỗng `[]`, lô lỗi `[B2, B1]` (khi `B1` đã có), tự trùng `[B2, B2]`, chứa `null` | `[]` trả `0`; mọi lô lỗi đều ném `IllegalArgumentException` và `library.findById("B2") == null` |

---

## Các phản ví dụ được giữ lại

| Quy tắc sai | Đầu vào | Kết quả sai | Kết quả đúng | Cách sửa |
| --- | --- | --- | --- | --- |
| Tính số ngày mượn bằng `dueOn.getDayOfMonth() - borrowedOn.getDayOfMonth()` | `2024-02-28` → `2024-04-01`, `2026-12-29` → `2027-01-05` | `-27`, `-24` | `33`, `7` | Dùng `Loan.calculateLoanDays` (`ChronoUnit.DAYS.between`) |
| So sánh mã sách trong `findById` bằng `==` thay cho `.equals()` | `new String("B1")` khi kho đã có `"B1"` | `null` | `Book("B1", ...)` | Luôn dùng `book.getId().equals(id)` (hoặc `equalsIgnoreCase` cho biến thể) |
| Thêm hàng loạt bằng vòng lặp gọi thẳng `library.addBook` không tiền kiểm | `library` đã có `B1`, thêm lô `[B4, B1]` | `B4` bị thêm rò rỉ vào kho trước khi lỗi tại `B1` | Ném `IllegalArgumentException` và `findById("B4") == null` | Tiền kiểm toàn bộ lô (`null`, trùng trong lô, trùng kho) trước khi gọi `addBook` |

---

## Biên dịch và chạy

Chạy từ thư mục gốc dự án (`java-coding-exercises`) bằng JDK 25 (`javac 25.0.2`) và Maven:

```sh
# 1. Biên dịch và chạy toàn bộ bộ kiểm thử Stage1
mvn test

# 2. Chạy riêng bộ kiểm thử JUnit của A2 tuần 5 cùng LoanTest và LibraryServiceTest
mvn -B -ntp -pl Stage1 -Dtest=BoundaryVariantsTest,LoanTest,LibraryServiceTest test

# 3. Chạy điểm chạy chung A2 và demo Wednesday gốc
java -cp Stage1/target/classes month2_oop_errors.week5.review.A2.BoundaryVariantsModule
java -cp Stage1/target/classes month2_oop_errors.week5.wednesday.LoanDemo
```

---

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu `stdout` thực tế của `BoundaryVariantsModule`, `LoanDemo` và kết quả chạy các bộ kiểm thử Maven/JUnit (`BoundaryVariantsTest` `18/18`, `LoanTest` `7/7`, `LibraryServiceTest` `4/4`, toàn bộ `Stage1` `86/86`).

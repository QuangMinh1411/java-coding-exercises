# A1 tuần 5 – Module nền tảng

[FoundationModule.java](FoundationModule.java) ghép hai bài nền tảng Tuần 5:
- **A1.1 – Book và constructor validation:** [Book.java](../../monday/Book.java) (`Book(String id, String title)`) và kiểm thử thủ công [BookTest.java](../../../../../../test/java/month2_oop_errors/week5/monday/BookTest.java)
- **A1.2 – Thiết lập Maven và JUnit:** [pom.xml](../../../../../../../../pom.xml), [Stage1/pom.xml](../../../../../../../pom.xml), [tuesday/README.md](../../tuesday/README.md) và [BookJupiterTest.java](../../../../../../test/java/month2_oop_errors/week5/tuesday/BookJupiterTest.java)

Cùng hai bài mở rộng tương ứng:
- **Mở rộng 1 – Mở rộng tồn kho `Book(id, title, isbn, copies)` và bảo toàn bất biến `setTitle`:** [BookInventoryExtension.java](BookInventoryExtension.java)
- **Mở rộng 2 – Kiểm thử tham số hóa & ma trận biên đầu vào với JUnit Jupiter:** [ParameterizedValidationExtension.java](ParameterizedValidationExtension.java) và [BookParameterizedExtensionTest.java](../../../../../../test/java/month2_oop_errors/week5/review/A1/BookParameterizedExtensionTest.java)

Mọi phương thức hợp đồng thuần túy không đọc bàn phím, kiểm tra đầu vào rõ ràng và ủy quyền trực tiếp cho `Book` để giữ một nguồn kiểm tra hợp lệ duy nhất. `BookInventoryExtension` và `ParameterizedValidationExtension` đều có `main` để chạy độc lập bên cạnh điểm chạy chung `FoundationModule`.

---

## Hợp đồng lớp và phương thức

| Lớp / phương thức | Miền đầu vào | Kết quả, lỗi và tác dụng phụ |
| --- | --- | --- |
| `Book(String id, String title)` | `id`, `title` khác `null` và không toàn khoảng trắng | Chuẩn hóa `trim()` cho `id`, `title`; gán `isbn = null`, `copies = 0`; vi phạm ném `IllegalArgumentException` nêu tên trường |
| `Book(String id, String title, String isbn, int copies)` | `id`, `title`, `isbn` khác `null`/rỗng; `copies >= 0` | Chuẩn hóa `trim()` 3 chuỗi; lưu `copies`; vi phạm ném `IllegalArgumentException` (`id`, `title`, `ISBN`, hoặc `Số bản`) |
| `Book.setTitle(String title)` | `title` khác `null` và không toàn khoảng trắng | Cập nhật `title` sau `trim()`; nếu ném `IllegalArgumentException`, `id` và `title` trước đó giữ nguyên |
| `ContractCheckResult(String scenario, boolean passed, String detail)` | `scenario` không rỗng/trắng; `detail != null` | Record bất biến lưu kết quả kiểm chứng hợp đồng; `formatLine()` trả `"PASS\|FAIL: <scenario> -> <detail>"` |
| `FoundationModule.createBasicBook(String id, String title)` | Như `Book(id, title)` | Ủy quyền tạo `Book` 2 đối số với `isbn == null`, `copies == 0` |
| `FoundationModule.verifyTrimmedBasicContract(scenario, rawId, rawTitle, expectedId, expectedTitle)` | `scenario` không rỗng; `expectedId != null`, `expectedTitle != null`; `rawId`, `rawTitle` hợp lệ | Mô phỏng bước kiểm chứng Đỏ → Xanh của JUnit (`passed == true` khi getter sau `trim()` khớp kỳ vọng) |
| `FoundationModule.verifyRejectedBasicBook(scenario, id, title, expectedErrorKeyword)` | `scenario`, `expectedErrorKeyword` không rỗng | Trả `ContractCheckResult` với `passed == true` nếu `Book(id, title)` ném `IllegalArgumentException` chứa từ khóa |
| `BookInventoryExtension.createInventoryBook(id, title, isbn, copies)` | Như `Book(id, title, isbn, copies)` | Mở rộng 1: tạo bản ghi tồn kho đã chuẩn hóa `trim()`, chấp nhận biên `copies == 0` |
| `BookInventoryExtension.updateTitlePreservingInvariant(Book book, String newTitle)` | `book != null`, `newTitle` không rỗng/trắng | Cập nhật tiêu đề và trả về chính `book`; từ chối vẫn bảo toàn `id` và `title` cũ |
| `BookInventoryExtension.tryUpdateTitle(Book book, String newTitle)` | `book != null` | Trả `TitleUpdateReport(accepted, id, title, detail)` cho biết cập nhật được chấp nhận hay giữ nguyên trạng thái |
| `ParameterizedValidationExtension.defaultValidationCases()` | Không nhận tham số | Mở rộng 2: trả danh sách bất biến 10 `BookValidationCase` (chuẩn hóa, biên `0`/`MAX_VALUE`, `null`/trắng/`-1`/`MIN_VALUE`) |
| `ParameterizedValidationExtension.evaluateCase(BookValidationCase)` | `testCase != null` | Đánh giá thuần túy 1 ca trên `Book` 4 đối số, trả `ContractCheckResult` |
| `ParameterizedValidationExtension.evaluateAll(List<BookValidationCase>)` | `cases != null`, không rỗng, không chứa `null` | Trả `List<ContractCheckResult>` chỉ đọc theo thứ tự đầu vào, không sửa `cases` |
| `FoundationModule.main(String[] args)` | Không dùng `args`, không đọc bàn phím | Chạy lần lượt 4 phần demo: A1.1, A1.2, Mở rộng 1, Mở rộng 2 |

---

## Code nộp

- [Book.java](../../monday/Book.java): lớp miền `Book` với hai hàm dựng kiểm tra hợp lệ và `setTitle` bảo toàn bất biến.
- [ContractCheckResult.java](ContractCheckResult.java): record kết quả kiểm chứng hợp đồng.
- [BookInventoryExtension.java](BookInventoryExtension.java): **Mở rộng 1** — hợp đồng khởi tạo 4 đối số (`isbn`, `copies`) và bảo toàn bất biến khi đổi tiêu đề.
- [ParameterizedValidationExtension.java](ParameterizedValidationExtension.java): **Mở rộng 2** — mô hình hóa và đánh giá ma trận ca biên/lỗi tham số hóa.
- [FoundationModule.java](FoundationModule.java): module nền tảng ghép hai bài gốc và hai bài mở rộng thành một điểm chạy chung.
- [BookJupiterTest.java](../../../../../../test/java/month2_oop_errors/week5/tuesday/BookJupiterTest.java): kiểm thử JUnit Jupiter gốc (`6` ca).
- [FoundationModuleTest.java](../../../../../../test/java/month2_oop_errors/week5/review/A1/FoundationModuleTest.java): kiểm thử JUnit Jupiter cho hợp đồng ghép và bất biến (`6` ca).
- [BookParameterizedExtensionTest.java](../../../../../../test/java/month2_oop_errors/week5/review/A1/BookParameterizedExtensionTest.java): kiểm thử JUnit Jupiter `@ParameterizedTest` (`@CsvSource`, `@MethodSource`, `@ValueSource`, `@NullAndEmptySource`) cho hai phần mở rộng (`24` ca).

---

## Biên dịch và chạy

Chạy từ thư mục gốc dự án (`java-coding-exercises`) bằng JDK 25 (`javac 25.0.2`) và Maven:

```sh
# 1. Biên dịch và chạy toàn bộ bộ kiểm thử Maven + JUnit Jupiter
mvn test

# 2. Chạy riêng các bộ kiểm thử JUnit của A1 tuần 5
mvn -B -ntp -pl Stage1 -Dtest=FoundationModuleTest,BookParameterizedExtensionTest,BookJupiterTest test

# 3. Chạy điểm chạy ghép A1 và hai bài mở rộng độc lập (sau khi mvn test đã biên dịch)
java -cp Stage1/target/classes month2_oop_errors.week5.review.A1.FoundationModule
java -cp Stage1/target/classes month2_oop_errors.week5.review.A1.BookInventoryExtension
java -cp Stage1/target/classes month2_oop_errors.week5.review.A1.ParameterizedValidationExtension

# 4. Chạy lại bộ kiểm thử main truyền thống của Monday
java -cp Stage1/target/classes:Stage1/target/test-classes month2_oop_errors.week5.monday.BookTest
```

---

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu nguyên văn đầu ra thực tế của `FoundationModule`, hai bài mở rộng chạy độc lập, `BookTest` và kết quả `mvn test`.

| Bài mở rộng | Ca chạy chính | Kết quả mong đợi và thực nhận |
| --- | --- | --- |
| **Mở rộng 1** (`BookInventoryExtension`) | `copies=0` có trim (`" B2 "`, `"  Core Java  "`, `" 9780134685991 "`), `copies=3`, đổi tiêu đề `"  Effective Java 3rd  "` rồi `" \t "`, từ chối `ISBN` trống và `copies=-1` | Khởi tạo chuẩn hóa đúng; cập nhật hợp lệ thành công; cập nhật trắng bị từ chối nhưng vẫn giữ nguyên `B3 - Effective Java 3rd`; `ISBN` trống và `copies=-1` bị từ chối với `IllegalArgumentException` |
| **Mở rộng 2** (`ParameterizedValidationExtension` & `BookParameterizedExtensionTest`) | 10 ca ma trận (chuẩn hóa `trim()`, `copies=0`, `Integer.MAX_VALUE`, `null`/rỗng/trắng/tab-newline cho `id`/`title`/`ISBN`, `copies=-1`, `Integer.MIN_VALUE`) và 24 ca `@ParameterizedTest` trên JUnit Jupiter | `10/10` ca ma trận đạt trong chương trình chạy độc lập và `24/24` ca đạt trong `BookParameterizedExtensionTest` qua `mvn test` |

A1 tuần 5 hoàn tất trên phạm vi hai bài nền tảng (“Book và constructor validation”, “Thiết lập Maven và JUnit”) và hai bài mở rộng tương ứng.

# A4 tuần 5 – Mốc dự án “Hệ thống quản lý thư viện trong bộ nhớ”

Hồ sơ mốc dự án A4 tuần 5 (tổng hợp [saturday/README.md](../../saturday/README.md) vào package `month2_oop_errors.week5.review.A4`): thiết kế `Book` / `Member` / `Loan` / `LibraryService` cùng **5 use case**, cài đặt **3 use case đầu** (`Thêm sách`, `Đăng ký thành viên`, `Tìm sách`), ghi **2 use case còn lại** (`Mượn sách`, `Trả sách`) vào **backlog**, bổ sung **2 ca đầu vào lỗi của Bài 2 buổi D6 (thứ Ba)** và kiểm chứng bằng **13 ca kiểm thử JUnit Jupiter đang xanh** (vượt mức tối thiểu 8 test, không dùng test placeholder tự động pass).

---

## 1. Sơ đồ lớp (`Book`, `Member`, `Loan`, `LibraryService`)

```mermaid
classDiagram
    class Book {
        -String id
        -String title
        -String isbn
        -int copies
        +Book(String id, String title)
        +Book(String id, String title, String isbn, int copies)
        +getId() String
        +getTitle() String
        +setTitle(String title) void
        +getIsbn() String
        +getCopies() int
    }
    class Member {
        -String id
        -String name
        +Member(String id, String name)
        +getId() String
        +getName() String
    }
    class Loan {
        -String bookId
        -String memberId
        -boolean returned
        +Loan(String bookId, String memberId)
        +getBookId() String
        +getMemberId() String
        +isReturned() boolean
        +markReturned() void
        +calculateLoanDays(LocalDate borrowedOn, LocalDate dueOn) long
    }
    class LibraryService {
        -List~Book~ books
        -List~Member~ members
        +addBook(Book book) void
        +registerMember(Member member) void
        +findById(String id) Book
    }
    LibraryService "1" o-- "0..*" Book : lưu sách
    LibraryService "1" o-- "0..*" Member : lưu thành viên
    Loan ..> Book : bookId
    Loan ..> Member : memberId
    LibraryService ..> Loan : backlog mượn và trả
```

- [Book.java](../../monday/Book.java): kiểm tra `id`, `title`, `isbn` không rỗng/trắng (sau `trim()`), `copies >= 0` và `setTitle` bảo toàn bất biến khi từ chối.
- [Member.java](../../wednesday/Member.java): kiểm tra `id` khác `null` và không toàn khoảng trắng.
- [Loan.java](../../wednesday/Loan.java): kiểm tra `bookId`, `memberId`, theo dõi trạng thái `returned` và tính số ngày mượn qua `calculateLoanDays`.
- [LibraryService.java](../../thursday/LibraryService.java): triển khai 3 use case đầu (`addBook`, `registerMember`, `findById`) trong hai danh sách độc lập.

---

## 2. Sơ đồ và mô tả 5 use case

```mermaid
flowchart LR
    librarian[Thủ thư]
    reader[Bạn đọc]
    subgraph library[Hệ thống thư viện trong bộ nhớ]
        add(["UC1: Thêm sách (Đã cài)"])
        register(["UC2: Đăng ký thành viên (Đã cài)"])
        find(["UC3: Tìm sách theo mã (Đã cài)"])
        borrow(["UC4: Mượn sách (Backlog)"])
        returnBook(["UC5: Trả sách (Backlog)"])
    end
    librarian --- add
    librarian --- register
    librarian --- find
    reader --- find
    reader --- borrow
    reader --- returnBook
```

| Use case | Trạng thái | Tác nhân | Luồng chính | Kết quả khi yêu cầu không thành công |
| --- | --- | --- | --- | --- |
| **1. Thêm sách** (`addBook`) | **Đã cài** | Thủ thư | Khởi tạo `Book` hợp lệ và gọi `LibraryService.addBook(book)`. Dịch vụ kiểm tra `book != null` và `findById(book.getId()) == null` rồi thêm vào kho. | Sách `null`, tham số `Book` sai (`copies < 0`, trường trống) hoặc mã đã tồn tại ném `IllegalArgumentException`; danh sách sách giữ nguyên. |
| **2. Đăng ký thành viên** (`registerMember`) | **Đã cài** | Thủ thư | Khởi tạo `Member` hợp lệ và gọi `LibraryService.registerMember(member)`. Dịch vụ kiểm tra `member != null` và mã chưa tồn tại trong danh sách thành viên rồi lưu. | Thành viên `null`, mã rỗng/khoảng trắng hoặc mã đã đăng ký ném `IllegalArgumentException`; danh sách thành viên giữ nguyên. Mã thành viên độc lập với mã sách. |
| **3. Tìm sách** (`findById`) | **Đã cài** | Thủ thư, Bạn đọc | Gửi chuỗi `id` cho `LibraryService.findById(id)`. Dịch vụ duyệt danh sách và trả về `Book` khớp chính xác từng ký tự (có phân biệt hoa/thường). | Trả về `null` khi kho rỗng, `id == null`, hoặc không khớp chính xác (ví dụ `"b1"` không khớp `"B1"`). |
| **4. Mượn sách** | **Backlog** | Bạn đọc | Kiểm tra mã sách, mã thành viên tồn tại và còn ít nhất 1 bản khả dụng (`copies - số phiếu đang mở > 0`), sau đó tạo `Loan` đang mở. | Từ chối nếu sách/thành viên chưa đăng ký hoặc đã hết bản khả dụng. |
| **5. Trả sách** | **Backlog** | Bạn đọc | Tìm khoản `Loan` đang mở khớp `(bookId, memberId)` và gọi `markReturned()` để giải phóng 1 bản khả dụng. | Từ chối nếu không có khoản mượn còn mở hoặc khoản tương ứng đã được trả trước đó. |

---

## 3. Backlog

- **UC4 – Mượn sách:** bổ sung danh sách `loans` trong `LibraryService`, tính số bản khả dụng theo tồn kho `Book.getCopies()` trừ số `Loan` chưa trả, viết kiểm thử cho mượn thành công, mã sách/thành viên không tồn tại và hết bản khả dụng.
- **UC5 – Trả sách:** bổ sung thao tác xác nhận trả sách theo `(bookId, memberId)`, đánh dấu `markReturned()`, viết kiểm thử trả thành công, chưa mượn và trả trùng hai lần.
- **Chính sách kiểm thử:** không viết test placeholder tự động pass (như `assertTrue(true)`) cho 2 use case backlog.

---

## 4. Hai ca đầu vào lỗi bổ sung từ Bài 2 buổi D6 (thứ Ba)

Cả hai ca đầu vào lỗi D6 đều được cài kiểm thử hồi quy thật trong [LibraryMilestoneUseCasesTest.java](../../../../../../test/java/month2_oop_errors/week5/review/A4/LibraryMilestoneUseCasesTest.java) (và [LibraryUseCasesTest.java](../../../../../../test/java/month2_oop_errors/week5/saturday/LibraryUseCasesTest.java)) và chạy minh họa trong [LibraryMilestoneDemo.java](LibraryMilestoneDemo.java):

| Ca D6 bổ sung | Đầu vào lỗi | Hành vi mong đợi & kiểm chứng thực tế | Phục hồi sau lỗi |
| --- | --- | --- | --- |
| **D6 Lỗi 1** – Thêm sách với số bản âm | `new Book("B1", "Core Java", "9780134685991", -1)` truyền vào `addBook` | Ném `IllegalArgumentException("Số bản không được âm.")`; `library.findById("B1")` trả về `null` (kho không bị ô nhiễm) | Thêm lại `new Book("B1", "Core Java", "9780134685991", 1)` thành công và tra cứu trả đúng `Book` vừa thêm |
| **D6 Lỗi 2** – Đăng ký thành viên mã toàn khoảng trắng và tab | `new Member(" \t ", "An")` truyền vào `registerMember` | Ném `IllegalArgumentException("id không được để trống.")`; danh sách thành viên giữ nguyên | Đăng ký `new Member("M1", "An")` thành công và lần đăng ký trùng `M1` tiếp theo bị từ chối đúng hợp đồng |

---

## 5. Kiểm thử và chạy bằng Maven (`mvn test`)

Chạy từ thư mục gốc dự án (`java-coding-exercises`) với JDK 25 (`javac 25.0.2`), JUnit Jupiter `5.11.4` và Maven Surefire `3.5.4`:

```sh
# 1. Chạy toàn bộ bộ kiểm thử Maven (105/105 ca đạt)
mvn test

# 2. Chạy riêng bộ kiểm thử mốc A4 và bộ Saturday (24/24 ca đạt)
mvn -B -ntp -pl Stage1 -Dtest=LibraryMilestoneUseCasesTest,LibraryUseCasesTest test

# 3. Chạy demo mốc dự án A4 (3 use case + 2 ca lỗi/phục hồi D6) và demo Saturday gốc
java -cp Stage1/target/classes month2_oop_errors.week5.review.A4.LibraryMilestoneDemo
java -cp Stage1/target/classes month2_oop_errors.week5.saturday.LibraryDemo
```

---

## 6. Kiểm tra tiêu chí hoàn thành A4

| Tiêu chí | Bằng chứng trong hồ sơ | Kết quả |
| --- | --- | --- |
| Sơ đồ lớp `Book`/`Member`/`Loan`/`LibraryService` & 5 use case | Hai sơ đồ Mermaid tại Mục 1 và Mục 2 | Đạt |
| Cài 3 use case đầu; ghi mượn/trả vào backlog | `LibraryService` + `LibraryMilestoneDemo`; Mục 3 Backlog | Đạt |
| Mô tả 5 luồng | Bảng 5 luồng (tác nhân, luồng chính, xử lý thất bại) tại Mục 2 | Đạt |
| Tối thiểu 8 test đang xanh, không có test placeholder | `LibraryMilestoneUseCasesTest`: **13/13** ca thật đạt; `LibraryUseCasesTest`: **11/11** ca thật đạt | Đạt |
| README có `mvn test` | Mục 5 hướng dẫn `mvn test` và kiểm chứng thực tế tại [RESULTS.md](RESULTS.md) | Đạt |
| Bổ sung 2 ca lỗi và README từ Bài 2 buổi D6 (thứ Ba) | Mục 4, `d6ErrorCase1*` và `d6ErrorCase2*` trong `LibraryMilestoneUseCasesTest` | Đạt |

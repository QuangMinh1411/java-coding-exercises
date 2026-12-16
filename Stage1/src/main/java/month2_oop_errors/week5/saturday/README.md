# Ứng dụng quản lý thư viện trong bộ nhớ

## Sơ đồ lớp

```mermaid
classDiagram
    class Book {
        -String id
        -String title
        -String isbn
        -int copies
        +getId() String
        +getTitle() String
        +setTitle(String title)
    }
    class Member {
        -String id
        -String name
        +getId() String
        +getName() String
    }
    class Loan {
        -String bookId
        -String memberId
        -boolean returned
        +isReturned() boolean
        +markReturned()
    }
    class LibraryService {
        -List~Book~ books
        -List~Member~ members
        +addBook(Book book)
        +registerMember(Member member)
        +findById(String id) Book
    }
    LibraryService "1" o-- "0..*" Book : lưu sách
    LibraryService "1" o-- "0..*" Member : lưu thành viên
    Loan ..> Book : bookId
    Loan ..> Member : memberId
    LibraryService ..> Loan : mượn và trả trong backlog
```

[LibraryService](../thursday/LibraryService.java) lưu sách và thành viên trong hai danh sách của từng instance. [Book](../monday/Book.java) giữ mã sách cố định và kiểm tra tiêu đề khi cập nhật. [Member](../wednesday/Member.java) giữ mã và tên thành viên. [Loan](../wednesday/Loan.java) giữ hai mã tham chiếu và trạng thái của từng khoản mượn.

## Sơ đồ use case

```mermaid
flowchart LR
    librarian[Thủ thư]
    reader[Bạn đọc]
    subgraph library[Hệ thống thư viện]
        add([Thêm sách])
        register([Đăng ký thành viên])
        find([Tìm sách])
        borrow([Mượn sách · backlog])
        returnBook([Trả sách · backlog])
    end
    librarian --- add
    librarian --- register
    librarian --- find
    reader --- find
    reader --- borrow
    reader --- returnBook
```

| Use case | Luồng chính | Kết quả khi yêu cầu không thành công |
|---|---|---|
| Thêm sách | Thủ thư tạo `Book` và gọi `addBook`. Dịch vụ kiểm tra mã rồi thêm sách vào danh sách. | Sách `null` hoặc mã đã tồn tại gây `IllegalArgumentException`. Danh sách giữ nguyên. |
| Đăng ký thành viên | Thủ thư tạo `Member` và gọi `registerMember`. Dịch vụ kiểm tra mã trong danh sách thành viên rồi lưu thành viên. | Thành viên `null` hoặc mã thành viên đã tồn tại gây `IllegalArgumentException`. Danh sách giữ nguyên. |
| Tìm sách | Người dùng gửi mã cho `findById`. Dịch vụ duyệt danh sách và trả về đối tượng sách có mã khớp chính xác, có phân biệt chữ hoa và chữ thường. | Trả về `null` khi mã không khớp hoặc kho rỗng. |
| Mượn sách | Bạn đọc gửi mã sách và mã thành viên. Dịch vụ sẽ kiểm tra cả hai mã và tình trạng còn bản, rồi ghi khoản `Loan` đang mượn. | Từ chối nếu sách hoặc thành viên chưa tồn tại, hoặc sách hết bản có thể mượn. |
| Trả sách | Bạn đọc gửi mã sách và mã thành viên. Dịch vụ sẽ tìm khoản mượn còn mở và đánh dấu đã trả. | Từ chối nếu không có khoản mượn còn mở, kể cả khi khoản mượn tương ứng đã được trả. |

## Backlog

- **Mượn sách.** Lưu danh sách khoản mượn và xác định số bản khả dụng dựa trên tồn kho và các khoản đang mượn. Kiểm thử mượn thành công, mã không hợp lệ và hết bản.
- **Trả sách.** Cập nhật khoản mượn còn mở để giải phóng một bản khả dụng. Kiểm thử trả thành công, khoản mượn không tồn tại và trả hai lần.

## Chạy kiểm thử và demo

Từ thư mục gốc của dự án, dùng JDK 25 và Maven.

```sh
mvn test
```

Chạy riêng bộ kiểm thử cho ba luồng đã triển khai.

```sh
mvn -pl Stage1 -Dtest=LibraryUseCasesTest test
```

Sau khi biên dịch bằng một trong hai lệnh trên, chạy [LibraryDemo](LibraryDemo.java).

```sh
java -cp Stage1/target/classes month2_oop_errors.week5.saturday.LibraryDemo
```

## Kiểm tra mốc tuần 5

Đã chạy lại `mvn test` ngày 15/12/2026. Cả **11/11 ca** của [LibraryUseCasesTest](../../../../../test/java/month2_oop_errors/week5/saturday/LibraryUseCasesTest.java) và **38/38 ca** Maven đều đạt, với 0 ca bị bỏ qua. Demo cũng chạy thành công ba luồng thêm sách, đăng ký thành viên và tìm sách.

| Đầu vào lỗi bổ sung | Kết quả kiểm thử |
|---|---|
| Thêm sách `B1` có số bản bằng `-1` | Ném `IllegalArgumentException`, tra cứu `B1` trả về `null`, sau đó thêm lại `B1` với số bản bằng `1` thành công. |
| Đăng ký thành viên với mã chỉ chứa dấu cách và tab | Ném `IllegalArgumentException`, sau đó đăng ký `M1` thành công. Lần đăng ký trùng `M1` bị từ chối. |

Tuần 5 là mốc đầu chặng OOP, sau [mốc kết thúc Chặng 1 ở tuần 4](../../../month1_syntax_brainstorm/week4/a4/README.md). Phần chốt mini project và rubric thuộc mốc cuối chặng. Mượn và trả sách hiện nằm trong backlog ở trên.

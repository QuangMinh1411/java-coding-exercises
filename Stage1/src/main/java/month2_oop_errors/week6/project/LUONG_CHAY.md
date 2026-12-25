# Luồng chạy của ứng dụng quản lý thư viện

## 1. Tổng quan

Ứng dụng **quản lý thư viện trên console** được tổ chức theo mô hình MVC. Người dùng có thể thêm sách, đăng ký thành viên, mượn và trả sách, tính phí trả muộn và quản lý thông báo.

- **Điểm khởi chạy** nằm ở [LibraryApp.java:main()](LibraryApp.java#L14).
- **Nhập và xuất** qua `System.in` và `System.out`.
- **Lưu trữ** trong RAM. Mỗi phiên bắt đầu với dữ liệu trống và dữ liệu mất khi thoát.
- **Chính sách phí mặc định** là Ân hạn, miễn 3 ngày đầu.

## 2. Bản đồ file

| File | Nhiệm vụ |
|---|---|
| [LibraryApp.java](LibraryApp.java) | Khởi tạo và kết nối các thành phần, chạy ứng dụng. |
| [controller/LibraryController.java](controller/LibraryController.java) | Điều phối menu, gọi nghiệp vụ và xử lý ngoại lệ. |
| [view/ConsoleView.java](view/ConsoleView.java) | Nhận dữ liệu bàn phím, kiểm tra định dạng và in kết quả. |
| [model/LibraryService.java](model/LibraryService.java) | Lưu trữ dữ liệu và xử lý nghiệp vụ chính. |
| [model/Book.java](model/Book.java) | Đại diện một bản sách gồm mã và tên. |
| [model/Member.java](model/Member.java) | Đại diện thành viên gồm mã và tên. |
| [model/Loan.java](model/Loan.java) | Liên kết sách với người mượn và lưu trạng thái đã trả. |
| [model/ReturnReceipt.java](model/ReturnReceipt.java) | Chứa phiếu mượn và phí trả muộn. |
| [model/Sender.java](model/Sender.java) | Định nghĩa hành vi gửi thông báo. |
| [model/Text.java](model/Text.java) | Kiểm tra chuỗi bắt buộc và loại bỏ khoảng trắng hai đầu. |
| [model/fee/FeePolicy.java](model/fee/FeePolicy.java) | Quy định phương thức tính phí và kiểm tra số ngày. |
| [model/fee/StandardFeePolicy.java](model/fee/StandardFeePolicy.java) | Tính phí 2 đơn vị mỗi ngày trễ. |
| [model/fee/GraceFeePolicy.java](model/fee/GraceFeePolicy.java) | Miễn 3 ngày đầu, sau đó tính 2 đơn vị mỗi ngày. |
| [model/fee/ChildrenFeePolicy.java](model/fee/ChildrenFeePolicy.java) | Miễn toàn bộ phí. |
| [model/fee/FeeAmountFormatter.java](model/fee/FeeAmountFormatter.java) | Định dạng số tiền kèm chữ `đơn vị`. |
| [model/fee/FeeReceiptFormatter.java](model/fee/FeeReceiptFormatter.java) | Tạo chuỗi hiển thị phí trả muộn. |
| [README.md](README.md) | Hướng dẫn chạy và thử nghiệm ứng dụng. |

## 3. Luồng chạy từ đầu đến cuối

### Bước 1 — Khởi động

`LibraryApp.java:main()` khởi tạo View → Service → Controller rồi gọi `run()`.

```java
var view = new ConsoleView(new Scanner(System.in), System.out);
var library = new LibraryService(new GraceFeePolicy(), view::show);
new LibraryController(library, view).run();
```

**Dòng `var library = new LibraryService(new GraceFeePolicy(), view::show);`** tạo một đối tượng `LibraryService` với hai đối số.

- **`var library`** khai báo biến cục bộ. Trình biên dịch suy ra kiểu `LibraryService` từ biểu thức `new LibraryService(...)`.
- **`new GraceFeePolicy()`** tạo chính sách phí ban đầu. Chính sách Ân hạn miễn 3 ngày trễ đầu tiên và tính 2 đơn vị mỗi ngày sau đó. Ví dụ, trễ 5 ngày thì phí là 4 đơn vị.
- **`view::show`** truyền tham chiếu đến phương thức `show()` của đối tượng `view` đã tạo ở dòng trước. Constructor nhận đối số này dưới kiểu `Sender`. Cách viết tương đương là `message -> view.show(message)`.

Khi khởi tạo, `LibraryService` lưu tham chiếu vào trường `sender`. Sau đó, khi mượn sách thành công, `notifyMembers()` lưu thông báo rồi gọi `sender.send(text)`. Lời gọi này chạy `view.show(text)` để in thông báo ra console.

### Bước 2 — Hiển thị menu và nhận lựa chọn

`LibraryController.java:run()` → `LibraryService.java:feePolicyName()` → `ConsoleView.java:readChoice()` → `ConsoleView.java:read()`.

Chương trình thông báo dữ liệu chỉ được lưu trong phiên, in menu kèm chính sách phí hiện tại và dùng `Scanner.nextLine()` để đọc lựa chọn. Nếu người dùng chọn `0`, vòng lặp kết thúc. Các lựa chọn khác được chuyển đến `execute()`.

### Bước 3 — Điều phối chức năng

`LibraryController.java:execute()` dùng `switch` để gọi hàm tương ứng.

| Chọn | Chức năng | Hàm được gọi |
|---|---|---|
| 1 | Thêm sách | `Book.java:Book()` → `LibraryService.java:addBook()` → `ConsoleView.java:show()` |
| 2 | Đăng ký thành viên | `Member.java:Member()` → `LibraryService.java:registerMember()` → `ConsoleView.java:show()` |
| 3 | Mượn sách | `LibraryService.java:borrow()` |
| 4 | Trả sách | `LibraryService.java:returnBook()` |
| 5 | Xem sách | `LibraryService.java:books()` → `ConsoleView.java:showBooks()`, dùng `LibraryService.java:isBorrowed()` để xác định trạng thái |
| 6 | Xem thành viên | `LibraryService.java:members()` → `ConsoleView.java:showMembers()` |
| 7 | Xem phiếu đang mở | `LibraryService.java:activeLoans()` → `ConsoleView.java:showLoans()` |
| 8 | Tính thử phí | `LibraryService.java:previewLateFee()` → `ConsoleView.java:show()` |
| 9 | Đổi chính sách | `LibraryController.java:changePolicy()` → `LibraryService.java:setFeePolicy()` → `ConsoleView.java:show()` |
| 10 | Gửi thông báo | `LibraryService.java:notifyMembers()` |
| 11 | Xem thông báo | `LibraryService.java:messages()` → `ConsoleView.java:showMessages()` |

### Bước 4 — Đọc và ghi dữ liệu

`LibraryService.java` giữ dữ liệu nghiệp vụ trong bốn cấu trúc sau.

| Biến | Kiểu lưu trữ | Nội dung |
|---|---|---|
| `books` | `LinkedHashMap` | Mã sách → sách |
| `members` | `LinkedHashMap` | Mã thành viên → thành viên |
| `activeLoans` | `LinkedHashMap` | Mã sách → phiếu đang mượn |
| `messages` | `ArrayList` | Lịch sử thông báo |

#### Ví dụ mượn sách

Chọn `3`, nhập `B1` và `M1`. Trong ví dụ này, sách và thành viên đã được thêm, sách đang có sẵn.

1. `ConsoleView.java:read()` đọc lần lượt hai mã.
2. `LibraryService.java:borrow()` gọi `LibraryService.java:requireBook()` để tìm sách rồi tra thành viên trong `members`.
3. `LibraryService.java:isBorrowed()` kiểm tra mã sách trong `activeLoans`.
4. `LibraryService.java:borrow()` tạo `Loan` và ghi vào `activeLoans` theo mã sách.
5. `LibraryService.java:notifyMembers()` ghi thông báo vào `messages` rồi gọi `sender.send()`.
6. `ConsoleView.java:show()` in kết quả ra màn hình.

```text
Đã ghi nhận M1 mượn B1.
```

#### Ví dụ trả sách

Chọn `4`, nhập `B1` và số ngày trễ là `5`. Chính sách phí vẫn là Ân hạn.

1. `ConsoleView.java:read()` và `ConsoleView.java:readDaysLate()` nhận mã sách và số ngày trễ.
2. `LibraryService.java:returnBook()` tìm sách và phiếu đang mở.
3. `LibraryService.java:calculateLateFee()` gọi `GraceFeePolicy.java:calculateFee()`, tính được `(5 - 3) × 2 = 4`.
4. `LibraryService.java:returnBook()` xóa phiếu khỏi `activeLoans`.
5. `Loan.java:markReturned()` đặt `returned = true`.
6. `FeeReceiptFormatter.java:format()` gọi `FeeAmountFormatter.java:format()` để định dạng phí.
7. `LibraryService.java:notifyMembers()` ghi thông báo rồi gọi `ConsoleView.java:show()` qua `sender.send()`. Sau đó `LibraryService.java:returnBook()` trả về `ReturnReceipt`.

```text
Đã nhận trả B1 từ M1. Phí trả muộn: 4 đơn vị.
```

### Bước 5 — Quay lại menu hoặc kết thúc

`LibraryController.java:run()` tiếp tục vòng lặp `while (true)`. Khi người dùng chọn `0` hoặc hết dữ liệu nhập (EOF), chương trình thoát vòng lặp và gọi `ConsoleView.java:show()`.

```text
Đã thoát thư viện.
```

## 4. Sơ đồ luồng Mermaid

```mermaid
flowchart TD
    A["Khởi động LibraryApp.main"] --> B["Khởi tạo View, Service và Controller"]
    B --> C["Controller.run hiển thị menu"]
    C --> D["ConsoleView đọc lựa chọn"]
    D --> E{"Chọn 0 hoặc hết dữ liệu?"}
    E -->|"Có"| F["Thông báo thoát và kết thúc"]
    E -->|"Không"| G["Controller.execute chọn chức năng"]
    G --> H["Nhập thêm dữ liệu nếu cần"]
    H -->|"Hết dữ liệu"| F
    H --> I["Service kiểm tra và xử lý nghiệp vụ"]
    I -->|"Hợp lệ"| J["Đọc hoặc ghi dữ liệu trong RAM"]
    I -->|"Có lỗi"| K["Controller xử lý ngoại lệ"]
    J --> L["View hiển thị kết quả"]
    K --> L
    L --> C
```

## 5. Xử lý lỗi và điểm dễ nhầm

### Xử lý lỗi

| Tình huống | Nơi xử lý | Kết quả |
|---|---|---|
| Nhập chuỗi trống | `ConsoleView.java:read()` | Yêu cầu nhập lại. |
| Ngày trễ âm, sai định dạng hoặc vượt phạm vi `int` | `ConsoleView.java:readDaysLate()` | Yêu cầu nhập lại. |
| Chọn sai menu | `LibraryController.java:execute()` | Báo lựa chọn không hợp lệ. |
| Chọn sai chính sách | `LibraryController.java:changePolicy()` | Ném `IllegalArgumentException`. |
| Trùng mã sách hoặc thành viên | `LibraryService.java:addBook()` hoặc `LibraryService.java:registerMember()` | Ném `IllegalArgumentException`. |
| Không tìm thấy sách hoặc thành viên | `LibraryService.java:requireBook()` hoặc `LibraryService.java:borrow()` | Ném `IllegalArgumentException`. |
| Mượn sách đang được mượn hoặc trả sách không có phiếu mở | `LibraryService.java:borrow()` hoặc `LibraryService.java:returnBook()` | Ném `IllegalStateException`. |
| Tính phí bị tràn số | `Math.multiplyExact()` trong chính sách Tiêu chuẩn hoặc Ân hạn | Ném `ArithmeticException`, phiếu vẫn mở. |
| Hết dữ liệu nhập | `LibraryController.java:run()` | Bắt `NoSuchElementException` và thoát, kể cả lúc đang nhập dở. |
| Thiếu file dữ liệu | Không áp dụng | Ứng dụng không đọc hoặc ghi file dữ liệu. |

`LibraryController.java:run()` bắt các ngoại lệ nghiệp vụ và tràn số, báo lỗi rồi quay về menu.

### Hai điểm dễ nhầm

**1. `view::show` hoạt động thế nào?**

```java
new LibraryService(new GraceFeePolicy(), view::show);
```

`view::show` là tham chiếu phương thức được truyền vào dưới dạng `Sender`. Khi Service gọi `sender.send(text)`, phương thức thực sự chạy là `ConsoleView.show(text)`. Ứng dụng lưu thông báo trong RAM và in ra console, không gửi qua mạng.

**2. Khi nào chương trình tính phí và đóng phiếu?**

Chương trình dùng chính sách hiện hành tại thời điểm tính phí, kể cả với phiếu đã mượn trước khi đổi chính sách. Mục `8` chỉ tính thử. Ở mục `4`, `returnBook()` tính phí thành công rồi mới đóng phiếu. Nếu tính phí thất bại, phiếu vẫn mở và lịch sử thông báo giữ nguyên.

**Tóm tắt luồng chính** — `LibraryApp` khởi tạo → `Controller` điều phối → `View` nhận dữ liệu → `Service` xử lý và lưu trữ → `View` hiển thị → quay lại menu.

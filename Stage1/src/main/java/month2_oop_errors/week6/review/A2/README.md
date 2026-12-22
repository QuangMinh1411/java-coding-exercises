# Ghi chú A2 — Kế thừa, composition và mượn/trả sách

## 1. Tổng quan, entry point và vai trò các class

**Logic thực tế:** A2 minh họa hai nội dung: so sánh cách định dạng biên nhận bằng kế thừa (inheritance) với kết hợp đối tượng (composition), và quản lý mượn/trả theo mã bản sách.

**Điểm vào (entry point):** `A2Demo.main(String[] args)`, dòng 20–57. Dữ liệu được viết sẵn trong chương trình; không có nhập bàn phím.

Quy ước dẫn chiếu: đường dẫn dưới đây tính từ `Stage1/src/main/java/month2_oop_errors/`; `A2/` viết tắt cho `week6/review/A2/`.

| Class/interface | Vai trò và hàm chính | Dẫn chiếu |
|---|---|---|
| `A2Demo` | `main()` khởi tạo đối tượng, chạy minh họa, bắt các ngoại lệ dự kiến. Constructor `private` ngăn tạo đối tượng demo từ bên ngoài. | `A2/A2Demo.java:16–57` |
| `FeeAmountFormatter` | `format(int)` đổi số phí thành chuỗi `"<phí> đơn vị"`. | `week6/wednesday/FeeAmountFormatter.java:3–6` |
| `InheritedFeeReceiptFormatter` | Kế thừa `FeeAmountFormatter`; ghi đè (override) `format(int)`, gọi `super.format()` rồi thêm nhãn. | `A2/InheritedFeeReceiptFormatter.java:6–10` |
| `FeeReceiptFormatter` | Constructor nhận và lưu `FeeAmountFormatter`; `format(int)` gọi đối tượng này rồi thêm nhãn. | `week6/wednesday/FeeReceiptFormatter.java:5–13` |
| `OverloadedFeeReceiptFormatter` | Phản ví dụ: khai báo `format(Integer)`, tạo nạp chồng (overload), không ghi đè `format(int)`. | `A2/counterexamples/OverloadedFeeReceiptFormatter.java:10–12` |
| `FeePolicy` | Giao diện (interface) quy định `calculateFee(int daysLate)`. | `week6/tuesday/FeePolicy.java:4–11` |
| `StandardFeePolicy`, `GraceFeePolicy` | Triển khai `FeePolicy`: Standard tính `2 × daysLate`; Grace tính `2 × max(0, daysLate − 3)`. Cả hai từ chối ngày âm và kiểm tra tràn số. | `week6/tuesday/StandardFeePolicy.java:4–10`; `GraceFeePolicy.java:4–11` |
| `LibraryFeeService` | Constructor nhận `FeePolicy`; `calculateLateFee()` chuyển tiếp việc tính phí cho policy. | `week6/wednesday/LibraryFeeService.java:7–15` |
| `LibraryService` tuần 6 | Chứa danh mục và `activeLoans`. `addBook()`/`registerMember()` chuyển tiếp đăng ký; `borrow()` mở lượt mượn; `returnBook()` đóng lượt; `requireBook()` kiểm tra sách tồn tại. | `week6/thursday/LibraryService.java:11–60` |
| `LibraryService` tuần 5 | Lưu sách/thành viên bằng danh sách; đăng ký, chống trùng mã, tìm bằng `findById()`/`findMemberById()`. `booksSnapshot()` trả bản sao danh sách chỉ đọc, không được A2 gọi. | `week5/thursday/LibraryService.java:9–69` |
| `Book`, `Member`, `Loan` | `Book` chứa dữ liệu sách; `Member` chứa dữ liệu thành viên; `Loan` chứa mã sách, mã người mượn và trạng thái trả. `markReturned()` đặt trạng thái, các getter đọc dữ liệu. | `week5/monday/Book.java:3–55`; `week5/wednesday/Member.java:3–21`; `Loan.java:6–35` |

`Loan.calculateLoanDays()` tính khoảng cách giữa hai ngày và kiểm tra ngày hợp lệ, nhưng **không được gọi trong A2** (`Loan.java:38–45`). Phần mượn/trả cũng chưa tự động tính phí.

## 2. Luồng chạy, dry-run và tình huống lỗi

### Luồng chạy trong `main()`

1. Tạo hai formatter: bản kế thừa và bản composition (`A2Demo.java:21–22`).
2. Lần lượt dùng Standard và Grace để tính phí trễ **5 ngày**, rồi in kết quả qua cả hai formatter (`:23–27`).
3. Chạy phản ví dụ overload và đối chiếu với override đúng (`:29–31`).
4. Tạo thư viện, đăng ký B1/B2 cùng ISBN nhưng khác mã, đăng ký M1/M2; cho M1 mượn B1, M2 mượn B2 (`:33–41`).
5. Thử mượn trùng B1 và bắt lỗi; trả B1, thử trả lần hai và bắt lỗi; cuối cùng cho M2 mượn lại B1 rồi trả cả B1/B2 (`:42–56`).

### Dry-run với dữ liệu hợp lệ

Đây là dữ liệu truyền vào các hàm, không phải dữ liệu nhập từ bàn phím.

**Tính phí với `daysLate = 5`:**

| Policy | Phép tính | Kết quả của cả hai formatter |
|---|---|---|
| Standard | `5 × 2 = 10` | `Phí trả muộn: 10 đơn vị` |
| Grace | `(5 − 3) × 2 = 4` | `Phí trả muộn: 4 đơn vị` |

Căn cứ: `A2Demo.java:23–26`, `StandardFeePolicy.calculateFee():6–10`, `GraceFeePolicy.calculateFee():6–11`.

**Theo dõi trạng thái mượn/trả:**

| Thao tác | `activeLoans` sau thao tác | Kết quả |
|---|---|---|
| Đăng ký dữ liệu | `{}` | B1, B2 và M1, M2 đã tồn tại |
| `borrow("B1", "M1")` | `{B1 → Loan(M1)}` | Tạo một `Loan`, mặc định `returned = false` |
| `borrow("B2", "M2")` | `{B1 → Loan(M1), B2 → Loan(M2)}` | Cùng ISBN vẫn mượn đồng thời được |
| `returnBook("B1")` | `{B2 → Loan(M2)}` | Trả về phiếu của M1 với `returned = true` |
| `borrow("B1", "M2")` | `{B1 → Loan mới(M2), B2 → Loan(M2)}` | Tạo phiếu mới; phiếu cũ vẫn thuộc M1 |

Căn cứ: `LibraryService` tuần 6, `borrow():30–38`, `returnBook():47–54`; `Loan.java:7–20,34–35`.

### Tình huống lỗi: mượn B1 khi B1 đang được mượn

Tại `A2Demo.java:43`, chương trình gọi `borrow("B1", "M2")` sau khi M1 đã mượn B1:

1. `requireBook("B1")` xác nhận sách tồn tại.
2. Kiểm tra M2 đã đăng ký.
3. `activeLoans.containsKey("B1")` là `true`.
4. Ném `IllegalStateException` **trước khi** thực hiện `put()`; B1 vẫn thuộc lượt mượn của M1.
5. `catch` ở `A2Demo.java:44–45` in `Mượn trùng B1: IllegalStateException`; chương trình tiếp tục.

Ngoài ra, trả B1 lần hai cũng gây `IllegalStateException` vì không còn lượt mượn đang mở (`A2Demo.java:49–52`; `LibraryService.java:49–51`).

## 3. Hai sơ đồ Mermaid

### Luồng kiểm tra trong `borrow()`

Sơ đồ có 10 node; thứ tự kiểm tra bám theo `LibraryService.java:30–38,57–60`.

```mermaid
flowchart TD
    BatDau["Gọi borrow với mã sách và mã thành viên"]
    TimSach{"Sách có tồn tại?"}
    LoiSach["Ném IllegalArgumentException: không tìm thấy sách"]
    TimThanhVien{"Thành viên có tồn tại?"}
    LoiThanhVien["Ném IllegalArgumentException: không tìm thấy thành viên"]
    KiemTraMuon{"Bản sách đang được mượn?"}
    LoiTrangThai["Ném IllegalStateException: sách đang được mượn"]
    TaoPhieu["Tạo Loan mới"]
    LuuPhieu["Lưu vào activeLoans theo bookId"]
    KetThuc["Kết thúc hàm, trả void"]

    BatDau --> TimSach
    TimSach -->|"Không"| LoiSach
    TimSach -->|"Có"| TimThanhVien
    TimThanhVien -->|"Không"| LoiThanhVien
    TimThanhVien -->|"Có"| KiemTraMuon
    KiemTraMuon -->|"Có"| LoiTrangThai
    KiemTraMuon -->|"Không"| TaoPhieu
    TaoPhieu --> LuuPhieu
    LuuPhieu --> KetThuc
```

### Tương tác khi mượn B1

Giả định B1 và M2 đã đăng ký. `alt/else` biểu diễn hai trạng thái có thể gặp tại thời điểm gọi.

```mermaid
sequenceDiagram
    autonumber
    participant Main as "Hàm main"
    participant ThuVien as "LibraryService tuần 6"
    participant DanhMuc as "Danh mục tuần 5"
    participant LuotMuon as "Map lượt mượn đang mở"
    participant Phieu as "Phiếu Loan mới"

    Main->>ThuVien: "borrow(B1, M2): yêu cầu mượn"
    ThuVien->>DanhMuc: "findById(B1): tìm sách"
    DanhMuc-->>ThuVien: "Trả về sách B1"
    ThuVien->>DanhMuc: "findMemberById(M2): tìm thành viên"
    DanhMuc-->>ThuVien: "Trả về thành viên M2"
    ThuVien->>LuotMuon: "containsKey(B1): kiểm tra lượt đang mở"
    LuotMuon-->>ThuVien: "Trả về trạng thái có hoặc không"

    alt "B1 đang được mượn"
        ThuVien-->>Main: "Ném IllegalStateException"
        Note over Main: "Bắt lỗi và in thông báo"
    else "B1 đang có sẵn"
        ThuVien->>Phieu: "new Loan(B1, M2): tạo phiếu"
        ThuVien->>LuotMuon: "put(B1, loan): lưu phiếu mới"
        ThuVien-->>Main: "Hoàn tất, không trả giá trị"
    end
```

## 4. Quan hệ class và cách khởi tạo object ở `main`

### Kế thừa và composition

- **Kế thừa (inheritance):** `InheritedFeeReceiptFormatter extends FeeAmountFormatter`. Lớp con ghi đè đúng `format(int)` và dùng `super.format(fee)` để gọi bản lớp cha (`InheritedFeeReceiptFormatter.java:6–10`).
- **Composition:** `FeeReceiptFormatter` **chứa tham chiếu** `amountFormatter` và gọi `amountFormatter.format(fee)`. Class này không kế thừa `FeeAmountFormatter` (`FeeReceiptFormatter.java:5–13`).
- **Composition:** `LibraryFeeService` chứa `FeePolicy`; Standard/Grace **triển khai (implements)** interface này (`LibraryFeeService.java:8–15`; hai policy, dòng 4).
- **Composition:** `LibraryService` tuần 6 tự tạo và chứa `LibraryService` tuần 5 cùng map lượt mượn. Hai class trùng tên ở hai package **không kế thừa nhau** (`week6/thursday/LibraryService.java:12–14`).
- `Loan` lưu `bookId` và `memberId` kiểu `String`, không giữ trực tiếp đối tượng `Book` hay `Member` (`Loan.java:7–8`).

### Đọc các lệnh tạo đối tượng

Các lệnh sau trích từ `A2Demo.main()`:

```java
var inherited = new InheritedFeeReceiptFormatter();           // dòng 21
var composed = new FeeReceiptFormatter(new FeeAmountFormatter()); // dòng 22

FeeAmountFormatter wrong = new OverloadedFeeReceiptFormatter(); // dòng 29
LibraryService library = new LibraryService();                 // dòng 33
```

- Dòng 21 tạo đối tượng lớp con. Đối tượng này dùng chức năng lớp cha qua kế thừa; mã không tạo một formatter riêng để truyền vào.
- Dòng 22 tạo `FeeAmountFormatter` trước, rồi truyền đối tượng đó vào constructor của `FeeReceiptFormatter`: hai đối tượng phối hợp bằng composition.
- Dòng 23 tạo hai policy trong một mảng; dòng 24 tạo một `LibraryFeeService` cho mỗi vòng lặp và truyền policy hiện tại vào constructor.
- Dòng 29: biến có **kiểu khai báo (declared type)** `FeeAmountFormatter`, còn đối tượng có **kiểu thực tế (runtime type)** `OverloadedFeeReceiptFormatter`.
- Dòng 34–37 tạo hai `Book`, hai `Member`, rồi truyền vào hàm đăng ký. Các `Loan` được tạo bên trong `borrow()`, không được tạo trực tiếp ở `main()`.

### Bẫy overload

`wrong.format(4)` in `4 đơn vị`, thiếu nhãn (`A2Demo.java:29–30`).

Nguyên nhân: lớp con khai báo `format(Integer)`, khác chữ ký `format(int)`. Lời gọi trên được chọn là `format(int)` và lớp con không ghi đè hàm này, nên chạy bản kế thừa từ `FeeAmountFormatter`.

Ngược lại, `inherited.format(4)` in `Phí trả muộn: 4 đơn vị` vì lớp con ghi đè đúng `format(int)` (`A2Demo.java:31`).

## 5. Điểm cần nhớ và phần mở rộng

**Logic thực tế trong project:**

- Khóa quản lý lượt mượn là `bookId`, không phải ISBN. Mỗi mã chỉ có tối đa một lượt đang mở; `Book.copies` không được dùng trong logic `borrow()` (`LibraryService.java:14,30–38`).
- Trả sách xóa lượt khỏi map, đánh dấu phiếu đã trả rồi trả về chính phiếu đó. Mượn lại tạo đối tượng `Loan` mới (`:38,47–54`).
- Formatter chỉ tạo chuỗi; policy mới tính phí. `LibraryService.returnBook()` chưa gọi `LibraryFeeService`.
- Constructor của `FeeReceiptFormatter` và `LibraryFeeService` từ chối dependency `null` bằng `Objects.requireNonNull()` (dòng 9 và dòng 11 tương ứng).

**[Kiến thức bổ sung]**

- Truyền đối tượng phụ thuộc qua constructor gọi là tiêm phụ thuộc qua hàm dựng (constructor dependency injection). Nó giúp thay cách tính phí hoặc định dạng mà ít phải sửa lớp sử dụng.
- `@Override` giúp trình biên dịch kiểm tra việc ghi đè. Thêm annotation này vào `format(Integer)` của phản ví dụ sẽ báo lỗi.
- `var` là suy luận kiểu biến cục bộ (local variable type inference); biến vẫn có kiểu xác định khi biên dịch.
- “Chứa và sử dụng đối tượng” ở đây được gọi là composition theo cách trình bày của bài. Chỉ việc giữ một tham chiếu chưa đủ kết luận quan hệ sở hữu vòng đời chặt chẽ theo UML.

**[Suy đoán]**

Nếu bài được mở rộng thành ứng dụng thư viện có lưu trữ lâu dài, có thể cần cơ sở dữ liệu và lịch sử mượn/trả. Đây là hướng phát triển giả định; phần mã đang xét chưa triển khai những chức năng đó.

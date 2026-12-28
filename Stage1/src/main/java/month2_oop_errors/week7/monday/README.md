# Monday — Exception nghiệp vụ khi trả sách

`LibraryService` của bài này tái sử dụng `Book`, `Member`, `Loan` từ tuần 5.
Tham khảo: [Chương 13](chapter_13_risky_behavior_exception_handling.md) và
[Exceptions 80/20](Java_Exceptions_80_20.md).

## Hợp đồng trả sách

- `returnBook(bookId)` trả về `Loan` đã đánh dấu trả nếu có khoản mượn đang mở.
- Nếu không có khoản mượn, ném `LoanNotFoundException` chứa `bookId` và `loanId`
  bất biến, đọc bằng `getBookId()` và `getLoanId()`. Áp dụng cả khi sách chưa có
  trong kho hoặc đã trả rồi.
- Không trả `null`, không in hay báo thành công khi thất bại, không thay đổi khoản
  mượn khác. Caller chỉ báo thành công sau khi `returnBook` hoàn tất bình thường.
- ID null/rỗng là đầu vào không hợp lệ, được báo bằng `IllegalArgumentException`.

Mô hình `Loan` hiện không có `loanId`; mỗi bản sách có tối đa một khoản mượn đang
mở nên dùng `bookId` để định danh. Vì `returnBook(bookId)` không biết mã khoản mượn,
`getLoanId()` trả về `null` trong trường hợp này (service vẫn ném exception, không
trả về `null`). Nếu bên gọi biết cả hai mã, dùng
`new LoanNotFoundException("B9", "L9")`; thông báo sẽ là
`Không có khoản mượn đang mở cho sách: B9; mã khoản mượn: L9`.

## Vì sao chọn unchecked?

`LoanNotFoundException extends RuntimeException`: yêu cầu trả sách chỉ hợp lệ khi
có khoản mượn đang mở. Trong bài console này, tầng giao diện có thể bắt lỗi nghiệp
vụ để thông báo và cho nhập lại; các tầng trung gian không cần bị buộc thêm
`catch`/`throws` chỉ để truyền lỗi lên. Unchecked vẫn phải được ghi rõ trong hợp
đồng `returnBook`, và không có nghĩa được nuốt lỗi hoặc đổi thành kết quả thành công.
Đây là lựa chọn cho bài này, không phải mọi exception nghiệp vụ đều phải unchecked.

Ví dụ thư viện mới chưa có khoản mượn:

```java
LibraryService service = new LibraryService();
try {
    service.returnBook("B9");
    System.out.println("Trả sách thành công"); // Không được thực thi.
} catch (LoanNotFoundException e) {
    System.out.println(e.getBookId()); // B9
    System.out.println(e.getMessage()); // Không có khoản mượn đang mở cho sách: B9
}
```

## Kiểm tra

Chạy từ thư mục gốc repository:

```sh
mvn -pl Stage1 '-Dtest=month2_oop_errors.week7.monday.*Test' test
```

Test kiểm tra B9 chưa có trong kho, B9 có trong kho nhưng chưa mượn, lỗi không làm
mất khoản mượn khác, trả thành công, trả lặp, mượn lại sau khi trả và ID không hợp lệ.
Kiểm tra chính xác kiểu `LoanNotFoundException`, kế thừa `RuntimeException`, thông
báo đầy đủ và các trường ID khi biết hoặc chưa biết `loanId`.

# Tuesday — Console phục hồi sau lỗi dự kiến

Tham khảo [Exceptions 80/20](../monday/Java_Exceptions_80_20.md) và
[Chapter 13](../monday/chapter_13_risky_behavior_exception_handling.md).

`LibraryConsole` tái sử dụng `LibraryService` và `LoanNotFoundException` của thứ Hai:

- Console đọc trọn dòng rồi dùng `Integer.parseInt`; chỉ bắt
  `NumberFormatException` ngay tại đoạn parse lựa chọn.
- Console kiểm tra mã sách rỗng trước khi gọi service. Service vẫn tự kiểm tra
  đầu vào cho các caller khác và ném `LoanNotFoundException` khi chưa có khoản mượn.
- Chỉ bắt `LoanNotFoundException` quanh thao tác trả sách, hiển thị `getMessage()`.
  Không bắt `Exception`/`RuntimeException` chung; lỗi ngoài dự kiến truyền lên caller.
- Sau lỗi dự kiến, vòng lặp hiển thị menu tiếp. Chỉ in thành công sau khi service
  hoàn tất. Không in stacktrace cho lỗi nhập liệu hoặc nghiệp vụ dự kiến.
- Hết input ở menu hoặc lúc nhập mã sách thì thoát. Console không đóng các luồng
  do caller cung cấp, tránh đóng `System.in` ngoài ý muốn.

Chạy từ thư mục gốc:

```sh
mvn -pl Stage1 compile
java -cp Stage1/target/classes month2_oop_errors.week7.tuesday.LibraryConsole
```

Dữ liệu mẫu: B1 đang được M1 mượn, B9 chưa mượn. Menu: `1` trả sách, `0` thoát.
Nhập lần lượt `abc → 1 → B9 → 1 → B1 → 0` (mỗi mục một dòng):

```text
Nhập sai: vui lòng nhập số nguyên cho lựa chọn.
Lỗi nghiệp vụ: Không có khoản mượn đang mở cho sách: B9
Trả sách thành công: B1
Đã thoát thư viện.
```

Các dòng menu/lời nhắc được lược bớt trong kết quả trên. Kiểm tra tự động:

```sh
mvn -pl Stage1 '-Dtest=month2_oop_errors.week7.*.*Test' test
```

Test kiểm tra thứ tự lỗi nhập → lỗi nghiệp vụ → trả thành công, kiểu và thông báo
exception từ service, lựa chọn sai miền/số tràn/mã rỗng, EOF và việc lỗi lập trình
không bị console nuốt mất. Test thứ Hai tiếp tục kiểm tra các trường bookId/loanId.

## Ba kịch bản nhập sai rồi nhập đúng

Khởi động lại chương trình trước mỗi kịch bản để B1 vẫn đang được mượn.
Mỗi mục trong chuỗi nhập là một dòng; `[trống]` nghĩa là nhấn Enter không nhập mã.

| Kịch bản | Chuỗi nhập | Thông báo lỗi mong đợi |
|---|---|---|
| Nhập chữ thay số | `abc → 1 → B1 → 0` | `Nhập sai: vui lòng nhập số nguyên cho lựa chọn.` |
| Bỏ trống mã sách | `1 → [trống] → 1 → B1 → 0` | `Nhập sai: mã sách không được để trống.` |
| Trả sách chưa mượn | `1 → B9 → 1 → B1 → 0` | `Lỗi nghiệp vụ: Không có khoản mượn đang mở cho sách: B9` |

Cả ba kịch bản phải hiển thị lại menu sau lỗi, nhận lựa chọn `1` tiếp theo,
in `Trả sách thành công: B1`, rồi nhận `0` và in `Đã thoát thư viện.`.
Không có stacktrace hoặc thông báo trả B9 thành công.

Test tham số hóa `consoleKeepsWorkingAfterInvalidInput` chạy độc lập cả ba kịch bản,
kiểm tra thứ tự lỗi → menu mới → thành công → thoát và xác nhận khoản mượn B1
đã được đóng. Kịch bản mã trống dùng khoảng trắng để kiểm tra cả bước `trim()`.

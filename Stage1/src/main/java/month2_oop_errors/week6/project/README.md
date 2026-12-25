# Library console · Tuần 6

Chạy [LibraryApp.main](LibraryApp.java) trong IntelliJ IDEA hoặc dùng JDK 25 và Maven từ thư mục gốc của repository.

```sh
mvn -pl Stage1 compile
java -cp Stage1/target/classes month2_oop_errors.week6.project.LibraryApp
```

Mỗi phiên bắt đầu với kho sách và danh sách thành viên trống. Sách, thành viên, phiếu mượn và thông báo chỉ tồn tại trong bộ nhớ. Chọn **0** để thoát.

## Thử luồng B1/M1 của Saturday

Nhập từng giá trị trong cột thứ hai trên một dòng riêng.

| Chọn | Dữ liệu nhập lần lượt | Kết quả |
| --- | --- | --- |
| 1 | `B1`, `Core Java` | Thêm một bản sách |
| 2 | `M1`, `An` | Đăng ký thành viên |
| 3 | `B1`, `M1` | Mở phiếu và ghi thông báo thứ nhất |
| 3 | `B1`, `M1` | Báo sách đang được mượn |
| 5, 6, 7 | Mỗi lần chọn một mục | Xem kho sách, thành viên và phiếu đang mở |
| 8 | `5` | Tính thử phí 4 đơn vị, phiếu vẫn mở |
| 4 | `B1`, `5` | Đóng phiếu, ghi biên nhận 4 đơn vị |
| 4 | `B1`, `0` | Từ chối trả lần hai |
| 11 | | Đúng hai thông báo mượn và trả |
| 3 | `B1`, `M1` | Mở phiếu mới |

Mỗi mã sách đại diện cho một bản vật lý. Hai bản cùng tên phải dùng hai mã khác nhau. Mã phân biệt chữ hoa và chữ thường. Mục **10** ghi thông báo do người dùng nhập và in ra console, không gửi qua mạng.

## Chính sách phí

Mục **9** đổi chính sách cho các lần tính thử và trả sách tiếp theo, kể cả phiếu đang mở. Mặc định là **Ân hạn**. Nhập số ngày trễ đã biết, dùng `0` khi trả đúng hạn.

| Chọn | Chính sách | Cách tính | Trễ 5 ngày |
| --- | --- | --- | ---: |
| 1 | Tiêu chuẩn | 2 đơn vị mỗi ngày | 10 |
| 2 | Ân hạn | Miễn 3 ngày đầu, sau đó 2 đơn vị mỗi ngày | 4 |
| 3 | Trẻ em | Miễn toàn bộ | 0 |

Nếu phí vượt phạm vi `int`, phiếu vẫn mở và lịch sử thông báo giữ nguyên.

## Đọc mã theo MVC

- **Model** — [LibraryService](model/LibraryService.java) quản lý sách, thành viên và phiếu. Các trường dữ liệu được đóng gói theo [Objects and Classes](../objects_and_classes.md). Mỗi phiếu liên kết một `Book` và một `Member`.
- **View** — [ConsoleView](view/ConsoleView.java) đọc từng dòng, kiểm tra định dạng và hiển thị kết quả. [LibraryApp](LibraryApp.java) truyền `view::show` cho [Sender](model/Sender.java) theo bài Monday.
- **Controller** — [LibraryController](controller/LibraryController.java) xử lý lựa chọn, gọi model và đưa lỗi về menu.
- **Đa hình và composition** — Ba lớp của Tuesday ghi đè `calculateFee` qua [FeePolicy](model/fee/FeePolicy.java), minh họa cơ chế chọn phương thức lúc chạy của Friday. [FeeReceiptFormatter](model/fee/FeeReceiptFormatter.java) dùng `FeeAmountFormatter` như bài Wednesday. Xem thêm [Interfaces](../Interfaces_java_se_specification.md).
- **Mượn và trả** — Quy tắc một phiếu mở trên mỗi mã sách theo Thursday. Luồng Saturday tính phí trước khi đóng phiếu và chỉ thông báo sau khi mượn hoặc trả thành công.

Mã trong package `project` độc lập với các package bài tập. Chạy riêng các test nghiệp vụ và menu bằng lệnh sau.

```sh
mvn -pl Stage1 '-Dtest=month2_oop_errors.week6.project.*Test' test
```

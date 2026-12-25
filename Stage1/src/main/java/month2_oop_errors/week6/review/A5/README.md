# A5 tuần 6 — Tự kiểm tra và giải thích

## Hai bài D7 (thứ Tư)

1. **Tính phí qua interface.** `LibraryFeeService` nhận `FeePolicy` qua constructor và giao phép tính cho policy. Cùng 5 ngày trễ, Standard tính 10 đơn vị, Grace tính 4. [Bài tính phí](../../wednesday/README.md)
2. **Định dạng biên nhận bằng composition.** `FeeReceiptFormatter` dùng `FeeAmountFormatter` để định dạng số tiền rồi thêm nhãn `Phí trả muộn`. Hai lớp có trách nhiệm riêng. [Bài định dạng biên nhận](../../wednesday/README.md#định-dạng-biên-nhận-phí-bằng-composition)

## Tự kiểm tra

- **Một lựa chọn.** A4 nhận `FeePolicy` và `Sender` qua constructor. Test chọn `RecordingSender` để so sánh thông báo; luồng trả tính phí trước khi đóng khoản mượn và chỉ gửi sau khi đóng thành công. [Mốc A4](../A4/README.md)
- **Một lỗi đã sửa.** Trong A3, `(String) x` khiến trình biên dịch chọn `describe(String)`. Bỏ ép kiểu để `describe(x)` chọn `describe(Object)`, đúng với kiểu khai báo của `x`. [Hồ sơ debug A3](../A3/README.md)
- **Kết quả test.** Hai bài D7 đạt 6/6 ca. A4 đạt 5/5 ca, xác nhận mượn lặp và trả lặp giữ nguyên trạng thái khoản mượn và thông báo. Chạy `mvn -B -ntp -pl Stage1 test` đạt 224/224 ca.
- **Một bài cần làm lại.** Tự viết lại `FeeReceiptFormatter` từ hợp đồng và viết test đối chiếu đầu ra ở mức phí 0, 4 và 10 đơn vị. [Bài định dạng biên nhận](../../wednesday/README.md#định-dạng-biên-nhận-phí-bằng-composition)

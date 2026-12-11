# A5 - Tự kiểm tra và giải thích

Dùng hai bài D7 (thứ Tư) đã lưu ở `sunday`: [giải thích `&&`](../sunday/README.md) và [ôn lỗi, lên lịch làm lại](../sunday/error-review.md).

- **Chạy Java:** cài JDK, dùng `javac -d <thư-mục> File.java` để biên dịch thành bytecode; dùng `java -cp <thư-mục> package.TenLop` để chạy `main`. Sửa mã thì biên dịch lại.
- **Biến, biểu thức, điều kiện:** `int` lưu số nguyên, `double` giữ phần thập phân, `boolean` lưu đúng/sai. `7 / 2` bằng `3`; `7 / 2.0` bằng `3.5`. `if/else` chọn nhánh theo điều kiện.
- **Kiểm tra miền dữ liệu:** trước phép tính, kiểm tra mẫu khác 0, kích thước > 0, điểm trong 0–10 hoặc năm > 0 tùy hợp đồng; dữ liệu sai phải được báo hoặc từ chối.
- **Một lựa chọn:** đặt `denominator != 0` trước phép chia trong `&&`; khi mẫu 0, Java bỏ qua vế phải nên tránh lỗi chia cho 0.
- **Một lỗi đã sửa:** ép `19.99` sang `int` làm in `19`. Giữ kết quả là `double`, bỏ ép kiểu để in đúng `19.99`.
- **Kết quả test:** mẫu 0 chạy nhánh `else`, không ngoại lệ; bản sửa in `19.99`. Chạy lại **2/2 ca đạt**, mã thoát `0`; [output và lệnh chạy](RESULTS.md).
- **Một bài cần làm lại:** `LossyConversion`, ngày **23/11/2026, 20:00–20:15**: tự giải thích phản ví dụ và sửa không nhìn bản mẫu, rồi đối chiếu output. Chưa đánh dấu buổi luyện đã làm.

Hồ sơ A5 hoàn tất; tổng **5/5 hồ sơ A1–A5 đạt yêu cầu đã giao**. Lịch tự luyện vẫn cần thực hiện.

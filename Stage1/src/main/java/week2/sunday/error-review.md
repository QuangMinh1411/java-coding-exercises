# Bài 2 - Ôn lỗi và theo dõi A1–A5 tuần 2

## Bài sai, counterexample và cách sửa bằng lời

Chọn bài “Làm lại isPrime và bắt lỗi vòng lặp”.
Bản lỗi dùng điều kiện divisor < n / divisor nên bỏ qua ước bằng căn bậc hai.

| Counterexample | Kết quả bản lỗi | Kết quả đúng | Nguyên nhân |
| --- | --- | --- | --- |
| n = 49 | true | false | Dừng trước divisor = 7, bỏ qua 49 % 7 = 0 |

Cách sửa bằng lời là thử cả ước bằng căn bậc hai.
Dùng điều kiện divisor ≤ n / divisor, gặp ước thì trả false,
hết các ước cần thử mới trả true.
Giữ phép chia trong điều kiện để tránh tràn khi tính divisor × divisor.

[Hồ sơ A3](../a3/README.md) giữ bản lỗi, bản sửa và regression test.
[Kết quả A3](../a3/RESULTS.md) xác nhận bản lỗi thất bại với 9, 25, 49,
còn bản sửa đạt 4/4 ca, gồm cả 2 → true.

## Lịch làm lại

Lịch tự luyện đề xuất là **30/11/2026, 20:00–20:15**, giờ Việt Nam.

- 20:00–20:05, che lời giải, tự viết lại isPrime.
- 20:05–20:10, giải thích điều kiện dừng và vì sao phải thử cả căn bậc hai.
- 20:10–20:15, dự đoán rồi chạy 9, 25, 49 → false và 2 → true.

Buổi luyện đạt khi bốn ca đều đúng và giải thích được vì sao bản dùng < sai.
Trạng thái buổi làm lại là **chưa thực hiện**.

## Số bài A1–A5 đã đạt

Đã xác minh **5/5 hồ sơ A1–A5 tuần 2** theo phạm vi đã giao.

| Bài | Bằng chứng đạt |
| --- | --- |
| [A1](../a1/README.md) | [Kết quả](../a1/RESULTS.md) có điểm chạy ghép, hai bài mở rộng và 42/42 ca đạt |
| [A2](../a2/README.md) | [Kết quả](../a2/RESULTS.md) có biến thể, ca biên, hai phản ví dụ và 58/58 lượt kiểm tra đạt |
| [A3](../a3/README.md) | [Kết quả](../a3/RESULTS.md) có bản lỗi bị test bắt và bản sửa đạt 4/4 |
| [A4](../a4/README.md) | [Kết quả](../a4/RESULTS.md) có menu tách tính toán/giao tiếp và 13/13 ca đạt, gồm hai ca lỗi D6 |
| [A5](../a5/README.md) | Có tóm tắt, điều kiện dừng, giải thích nguyên tố/Euclid, lựa chọn, lỗi sửa, kết quả test và bài cần làm lại |

Số hồ sơ đã đạt dựa trên bằng chứng nộp, lịch làm lại vẫn còn chờ thực hiện.

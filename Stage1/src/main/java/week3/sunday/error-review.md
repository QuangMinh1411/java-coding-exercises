# Bài 2 - Ôn lỗi và theo dõi A1–A5 tuần 3

## Bài sai, counterexample và cách sửa bằng lời

Chọn bài “Sửa so sánh String bằng `==`”.
Bản lỗi ([StringMenuBeforeFix.java](../friday/StringMenuBeforeFix.java)) dùng `choice == OPTION_JAVA`, chỉ so sánh địa chỉ tham chiếu thay vì nội dung chuỗi.

| Counterexample | Kết quả bản lỗi | Kết quả đúng | Nguyên nhân |
| --- | --- | --- | --- |
| `new String("java")` | `Lựa chọn không hợp lệ...` | `Đã chọn [java]: So sánh nội dung String bằng equals.` | `new String` tạo đối tượng mới trên Heap, khác địa chỉ với hằng `"java"` trong String Pool nên `==` trả `false` |

Cách sửa bằng lời: so sánh nội dung chuỗi bằng phương thức `equals` và đặt hằng số khác `null` ở vế trái (`OPTION_JAVA.equals(choice)`). Cách viết này khớp đúng từng ký tự (vẫn phân biệt `"Java"` với `"java"`) và trả `false` an toàn khi `choice` là `null` thay vì ném `NullPointerException`.

[Hồ sơ A3](../a3/README.md) giữ bản lỗi, bản sửa và regression test.
[Kết quả A3](../a3/RESULTS.md) xác nhận bản lỗi thất bại `3/5` ca `new String(...)` (mã thoát `1`), còn bản sửa đạt `5/5` ca cùng kiểm tra `==`/`equals`/`null`/`runMenu` (mã thoát `0`).

## Lịch làm lại

Lịch tự luyện đề xuất là **07/12/2026, 20:00–20:15**, giờ Việt Nam.

- 20:00–20:05: che lời giải, tự viết lại `StringMenu.handleMenuChoice` và `hasSameContent`.
- 20:05–20:10: giải thích bằng lời sự khác nhau giữa `==` và `equals` với `new String("java")`, và vì sao đặt hằng số trước tránh `NullPointerException`.
- 20:10–20:15: dự đoán rồi chạy `StringMenuTest` với `new String("java")`, `"Java"` và `null`.

Buổi luyện đạt khi tự viết vượt qua `5/5` ca menu và giải thích đúng phản ví dụ.
Trạng thái buổi làm lại là **chưa thực hiện**.

## Số bài A1–A5 đã đạt

Đã xác minh **5/5 hồ sơ A1–A5 tuần 3** theo phạm vi đã giao.

| Bài | Bằng chứng đạt |
| --- | --- |
| [A1](../a1/README.md) | [Kết quả](../a1/RESULTS.md) có điểm chạy ghép, hai bài mở rộng và `19/19` ca `FoundationModuleTest` cùng 4 bộ test gốc đạt |
| [A2](../a2/README.md) | [Kết quả](../a2/RESULTS.md) có biến thể anagram/chữ cái nhiều nhất, ca biên, phản ví dụ và `48/48` ca đạt |
| [A3](../a3/README.md) | [Kết quả](../a3/RESULTS.md) có bản lỗi bị test bắt `3/5` ca `new String(...)` và bản sửa đạt `5/5` |
| [A4](../a4/README.md) | [Kết quả](../a4/RESULTS.md) có menu tách giao tiếp/tính toán, cú pháp mảng đơn giản, bất biến mảng ngoài chức năng đảo và `12/12` ca đạt (10 ca chính + 2 ca lỗi D6) |
| [A5](../a5/README.md) | Có tóm tắt duyệt mảng, chuỗi ASCII, kiểm soát rỗng/chỉ số/so sánh `String`, lựa chọn, lỗi đã sửa, kết quả test và bài cần làm lại |

Số hồ sơ đã đạt dựa trên bằng chứng nộp; buổi tự luyện làm lại vẫn đang chờ thực hiện.

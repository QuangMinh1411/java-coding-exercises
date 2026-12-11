# A5 tuần 4 - Tự kiểm tra và giải thích

Hai phần nộp buổi D7 (thứ Tư) dưới đây dùng hai bài
[Chuẩn hóa khoảng trắng và đếm từ](../wednesday/WhitespaceNormalizer.java) và
[Giới hạn chuỗi ở n từ đầu](../wednesday/WordLimiter.java) đã làm trong tuần 4.

## Bài 1 - Giải bài mảng/chuỗi độc lập & hoàn thiện tiện ích menu

- **Giải bài mảng/chuỗi độc lập:**
  - **Mảng:** dùng cờ `boolean` (không dùng sentinel) để xử lý mảng âm, trùng hoặc `Integer.MIN_VALUE` ([`SecondLargestDistinct`](../monday/SecondLargestDistinct.java), [`TwoSmallestDistinct`](../monday/TwoSmallestDistinct.java)); xoay phải theo `k % length` giữ nguyên mảng gốc hoặc đảo 3 lần `O(1)` tại chỗ ([`ArrayRightRotator`](../tuesday/ArrayRightRotator.java)); so sánh ngặt `>` để giữ chỉ số đầu tiên của cực đại ([`TimedPractice.firstIndexOfMax`](../friday/TimedPractice.java)).
  - **Chuỗi (D7):** duyệt chuỗi một lần theo máy trạng thái `inWord` với 4 ký tự khoảng trắng ASCII (`' '`, `'\t'`, `'\n'`, `'\r'`) để chuẩn hóa khoảng trắng, đếm từ `O(1)` bộ nhớ phụ (`WhitespaceNormalizer`) và lấy tối đa `maxWords` từ đầu (`WordLimiter`). Kiểm tra `null` và `maxWords < 0` ngay đầu hàm bằng `IllegalArgumentException`; chấp nhận chuỗi rỗng/toàn khoảng trắng trả `""` hoặc `0`.
- **Hoàn thiện tiện ích có menu và kiểm tra đầu vào:**
  - [`Stage1UtilityMenu`](../saturday/Stage1UtilityMenu.java) (kế thừa từ [`ConsoleMenu`](../thursday/ConsoleMenu.java)) tách giao tiếp dòng lệnh khỏi 10 lớp tính toán Tuần 2–4: đọc trọn dòng bằng `Scanner.nextLine()` (tránh nuốt `'\n'`), parse chặt chẽ (`parseIntLine`, `parseLongLine`, `parseIntArrayLine`), so sánh lệnh `help`/`exit` bằng `equalsIgnoreCase`, bọc lời gọi chức năng bằng `try-catch` (`IllegalArgumentException`, `ArithmeticException`, `NoSuchElementException`) để phục hồi khi nhập sai định dạng, tràn `lcm` hoặc thoát sạch mã `0` khi gặp EOF.

## Bài 2 - Tự kiểm tra và ôn lỗi

- **Một lựa chọn:** trong `WordLimiter.limitWords`, chỉ `break` khi gặp khoảng trắng **sau khi** đã ở trong từ thứ `maxWords` (`if (inWord && wordCount == maxWords) break;`) thay vì dừng ngay khi chạm ký tự đầu từ thứ `n`; nhờ đó giữ trọn từ cuối (tránh cắt `"Java is"` thành `"Java i"` ở `n = 2`) mà vẫn dừng sớm `O(n)`.
- **Một lỗi đã sửa:** trong [`TimedPracticeBeforeFix`](../friday/TimedPracticeBeforeFix.java), `sumEvenUpTo` dùng `value < n` làm sót `n` chẵn (`n = 10` ra `20` thay vì `30`) và `firstIndexOfMax` dùng `>=` làm ghi đè sang chỉ số cuối của cực đại (`[3, 9, 9]` ra `2` thay vì `1`); sửa thành `value <= n` và `numbers[index] > maxValue` trong [`TimedPractice`](../friday/TimedPractice.java).
- **Kết quả test:**
  - Hai bài D7 (thứ Tư): `WhitespaceNormalizerTest` đạt `14` ca chuẩn hóa/đếm từ + `3` ca từ chối `null`; `WordLimiterTest` đạt `16` ca giới hạn từ + `5` ca từ chối `null`/`n < 0` (đều mã thoát `0`, `stderr` rỗng).
  - Chuỗi kiểm tra tuần 4: A1 đạt `32/32` (`FoundationModuleTest`) cùng 3 bộ test gốc ([kết quả A1](../a1/RESULTS.md)); A2 đạt `43/43` ca biên & phản ví dụ cùng 3 bộ test gốc ([kết quả A2](../a2/RESULTS.md)); A3 bản lỗi thất bại `9/16` ca (mã thoát `1`), bản sửa đạt `16/16` + `3` ca từ chối (mã thoát `0`, [kết quả A3](../a3/RESULTS.md)); A4 đạt `18/18` ca đầu-cuối (`Stage1UtilityMenuTest`, gồm 16 ca chính + 2 ca lỗi D6), kiểm thử parse và bất biến mảng (mã thoát `0`, `stderr` rỗng, [kết quả A4](../a4/RESULTS.md)).
- **Một bài cần làm lại:** che mẫu tự viết lại `TimedPractice.sumEvenUpTo` và `TimedPractice.firstIndexOfMax`, giải thích lý do dùng `<= n` và `>`, rồi chạy `TimedPracticeTest` kiểm chứng `sumEvenUpTo(2)`, `sumEvenUpTo(10)`, `firstIndexOfMax([3, 9, 9])` và `[-10, -2, -2, -5]`. Chưa đánh dấu đã làm lại.

Hồ sơ A5 tuần 4 hoàn tất (5/5 hồ sơ A1–A5 tuần 4 đã có bằng chứng kiểm chứng).

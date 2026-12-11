# A5 tuần 3 - Tự kiểm tra và giải thích

Hai phần nộp buổi D7 (thứ Tư) dưới đây dùng hai bài
[Đảo mảng tại chỗ](../wednesday/InPlaceArrayReverser.java) và
[Phân tích chuỗi ASCII](../wednesday/AsciiTextAnalyzer.java) đã làm trong tuần 3.

## Bài 1 - Duyệt mảng, xử lý chuỗi ASCII và kiểm soát dữ liệu

- **Duyệt mảng:** chỉ số hợp lệ nằm trong `[0, length - 1]`. Dùng vòng lặp `foreach` khi chỉ đọc giá trị (tính tổng, đếm tần suất), và vòng `for` hoặc hai con trỏ `left = 0`, `right = length - 1` lặp khi `left < right` khi cần vị trí hay đảo mảng tại chỗ (`InPlaceArrayReverser.reverseInPlace`).
- **Xử lý chuỗi ASCII:** kiểm tra miền ký tự trước khi xử lý (`text.charAt(i) <= 0x7F`), đưa chữ hoa `A–Z` về thường bằng phép trừ mã (`c - 'A' + 'a'`) để đếm nguyên âm `a, e, i, o, u` hoặc so sánh hai đầu không phân biệt hoa/thường (`AsciiTextAnalyzer`). Với anagram, đếm chênh lệch trên mảng `int[128]` giúp tránh sai như dùng tổng mã hay tập ký tự.
- **Kiểm soát dữ liệu rỗng, chỉ số và so sánh `String`:**
  - Chặn `null` ngay đầu hàm bằng `IllegalArgumentException`; phân biệt rõ mảng/chuỗi rỗng theo hợp đồng (`min/max/average` từ chối mảng rỗng, còn `reverseInPlace`, `countVowels` và `isPalindrome` chấp nhận rỗng).
  - Trong `isPalindrome`, các vòng lặp bỏ khoảng trắng ASCII luôn kiểm tra biên `left <= right` trước khi gọi `charAt` để không vượt biên chỉ số.
  - So sánh nội dung `String` bằng `CONSTANT.equals(input)` thay vì `==` để không so sánh nhầm địa chỉ tham chiếu và tránh `NullPointerException` khi `input == null`.

## Bài 2 - Tự kiểm tra và ôn lỗi

- **Một lựa chọn:** đặt `left <= right` trong vòng bỏ khoảng trắng ASCII của `isPalindrome` và giữ nguyên dấu câu theo hợp đồng (chỉ bỏ khoảng trắng), giúp chuỗi toàn khoảng trắng không vượt biên và `"! a"` trả đúng `false`.
- **Một lỗi đã sửa:** trong `StringMenuBeforeFix`, dùng `choice == OPTION_JAVA` khiến `new String("java")` hay chuỗi đọc từ `Scanner` bị rẽ sai sang nhánh không hợp lệ; sửa thành `OPTION_JAVA.equals(choice)` trong `StringMenu`.
- **Kết quả test:**
  - Hai bài D7 (thứ Tư): `InPlaceArrayReverserTest` đạt 6 mảng hợp lệ, đảo 2 lần và từ chối `null`; `AsciiTextAnalyzerTest` đạt 17 ca hợp lệ và 7 ca từ chối `null`/ngoài ASCII (đều mã thoát `0`, `stderr` rỗng).
  - Chuỗi kiểm tra tuần 3: A1 đạt `19/19` (`FoundationModuleTest`) cùng 4 bộ test gốc ([kết quả A1](../a1/RESULTS.md)); A2 đạt `48/48` ca biên và phản ví dụ ([kết quả A2](../a2/RESULTS.md)); A3 bản lỗi thất bại `3/5` ca `new String(...)`, bản sửa đạt `5/5` ([kết quả A3](../a3/RESULTS.md)); A4 đạt `12/12` ca (10 ca chính + 2 ca lỗi D6) và kiểm thử bất biến mảng ngoài chức năng đảo ([kết quả A4](../a4/RESULTS.md)).
- **Một bài cần làm lại:** tự viết lại `StringMenu.handleMenuChoice` (và kiểm chứng `new String("java")`, `"Java"`, `null`) không nhìn mẫu, sau đó giải thích vì sao `==` sai còn `CONSTANT.equals(choice)` vừa đúng nội dung vừa tránh `NullPointerException`. Đây là buổi luyện tiếp theo, chưa đánh dấu đã làm lại.

Lịch tự luyện đề xuất và bằng chứng 5/5 hồ sơ A1–A5 được ghi trong
[Bài 2 ôn lỗi](../sunday/error-review.md).

Hồ sơ A5 hoàn tất.

# A3 tuần 3 - Hồ sơ debug so sánh `String` bằng `==`

Hồ sơ đóng gói bài “Sửa so sánh String bằng `==`” của thứ Sáu.
Mã nguồn đã có được dùng lại để nộp phiên bản lỗi, regression test bắt được lỗi, bản sửa và kết quả thực chạy.
Đây là lỗi logic so sánh địa chỉ tham chiếu (`==`) thay vì so sánh nội dung đối tượng (`equals`), tương đồng với lưu ý phân biệt so sánh tham chiếu và so sánh nội dung trong [SIngleArray.md](../SIngleArray.md) (§3.1, §4.4 và §6).

## Các thành phần nộp

| Thành phần | Mã nguồn | Vai trò |
| --- | --- | --- |
| Bản lỗi có chủ đích | [StringMenuBeforeFix.java](../friday/StringMenuBeforeFix.java) | Dùng `choice == OPTION_*` trong điều kiện menu, so sánh địa chỉ tham chiếu thay vì nội dung chuỗi |
| Regression test | [StringMenuTest.java](../../../../test/java/week3/friday/StringMenuTest.java) | Giữ nguyên bộ đáp án mong đợi, chạy được với cả bản lỗi (`--before`) và bản sửa |
| Bản sửa | [StringMenu.java](../friday/StringMenu.java) | Dùng `OPTION_*.equals(choice)` (so sánh hằng số trước), an toàn với `null` và phân biệt hoa/thường |
| Kết quả thực chạy | [RESULTS.md](RESULTS.md) | Lưu nguyên văn stdout, stderr và mã thoát của cả hai phiên chạy |

### Hợp đồng phương thức

- `handleMenuChoice(String choice)` nhận chuỗi lựa chọn (`"java"`, `"array"`, `"exit"`, chuỗi khác hoặc `null`):
  - Khớp chính xác `"java"`, `"array"`, `"exit"` (phân biệt chữ hoa/thường) theo nội dung từng ký tự → trả về thông báo tương ứng.
  - Chuỗi khác (như `"Java"`) hoặc `null` → trả về `INVALID_CHOICE_MESSAGE` và không ném `NullPointerException`.
- `hasSameContent(String first, String second)` trả về `true` khi cả hai cùng `null` hoặc có cùng nội dung phân biệt hoa/thường; trả về `false` khi chỉ một bên `null` hoặc khác nội dung.
- `matchesMenuOption(String input, String constantOption)` gọi `constantOption.equals(input)`; ném `IllegalArgumentException` nếu `constantOption == null`.

## Nguyên nhân trong 3 câu

Điều kiện menu dùng toán tử `==` (`choice == OPTION_JAVA`) chỉ kiểm tra hai biến tham chiếu có trỏ tới cùng một địa chỉ đối tượng trên Heap hay không, thay vì so sánh nội dung chuỗi.
Vì vậy, mọi chuỗi được tạo mới trên Heap như `new String("java")` hoặc đọc từ `Scanner.nextLine()` đều cho kết quả `false` dù mang cùng nội dung `"java"` và bị rẽ nhầm sang nhánh lựa chọn không hợp lệ.
Đổi sang gọi `equals` với hằng số đặt trước (`OPTION_JAVA.equals(choice)`) giúp so sánh đúng nội dung từng ký tự, giữ phân biệt chữ hoa/thường và xử lý an toàn trường hợp `choice` là `null` mà không phát sinh `NullPointerException`.

## Phản ví dụ và bản sửa

| Đầu vào (`choice`) | Kiểm tra ở bản lỗi (`==`) | Kết quả ở bản lỗi | Kết quả ở bản sửa (`CONSTANT.equals(choice)`) | Ghi chú |
| --- | --- | --- | --- | --- |
| `new String("java")` | Khác địa chỉ tham chiếu với hằng `"java"` trong String Pool (`false`) | `INVALID_CHOICE_MESSAGE` | `"Đã chọn [java]: So sánh nội dung String bằng equals."` | Phản ví dụ chính bắt lỗi `==` |
| `new String("array")` | Khác địa chỉ tham chiếu với hằng `"array"` (`false`) | `INVALID_CHOICE_MESSAGE` | `"Đã chọn [array]: Ôn tập mảng một chiều (SingleArray)."` | Bắt lỗi nhánh `array` |
| `new String("exit")` | Khác địa chỉ tham chiếu với hằng `"exit"` (`false`) | `INVALID_CHOICE_MESSAGE` | `"Thoát menu."` | Bắt lỗi nhánh `exit` |
| `"Java"` | Khác tham chiếu và khác chữ hoa/thường (`false`) | `INVALID_CHOICE_MESSAGE` | `INVALID_CHOICE_MESSAGE` | Xác nhận vẫn phân biệt hoa/thường |
| `null` | `null == OPTION_*` là `false` | `INVALID_CHOICE_MESSAGE` | `INVALID_CHOICE_MESSAGE` | Đặt hằng số trước tránh `NullPointerException` (khác với `choice.equals(...)`) |

Tại sao không viết `choice.equals(OPTION_JAVA)`: nếu `choice` là `null`, `choice.equals(...)` sẽ ném `NullPointerException`, vi phạm hợp đồng xử lý `null`. Đặt hằng số khác `null` ở vế trái (`OPTION_JAVA.equals(choice)`) vừa so sánh đúng nội dung vừa an toàn với `null`.

```diff
-        if (choice == OPTION_JAVA) {
+        if (OPTION_JAVA.equals(choice)) {
             return "Đã chọn [java]: So sánh nội dung String bằng equals.";
-        } else if (choice == OPTION_ARRAY) {
+        } else if (OPTION_ARRAY.equals(choice)) {
             return "Đã chọn [array]: Ôn tập mảng một chiều (SingleArray).";
-        } else if (choice == OPTION_EXIT) {
+        } else if (OPTION_EXIT.equals(choice)) {
             return "Thoát menu.";
```

## Regression test và cách chạy

[StringMenuTest.java](../../../../test/java/week3/friday/StringMenuTest.java) giữ nguyên cùng 5 ca kiểm tra menu và cùng đáp án mong đợi trong cả hai lần chạy:
- Dùng tham số `--before` để gọi `StringMenuBeforeFix::handleMenuChoice` (tái hiện 3/5 ca thất bại với `new String(...)`).
- Chạy mặc định không tham số để gọi `StringMenu::handleMenuChoice`, đồng thời kiểm tra vòng lặp `runMenu` đọc từ `Scanner` (tạo đối tượng `String` mới trên Heap), kiểm tra `new String("java") == new String("java")` là `false`, `equals` là `true`, phân biệt `"Java"` và hợp đồng `null`.

Từ thư mục gốc dự án, dùng JDK 25:

```sh
mkdir -p Stage1/target/week3-a3-classes
javac -encoding UTF-8 -d Stage1/target/week3-a3-classes \
  Stage1/src/main/java/week3/friday/StringMenuBeforeFix.java \
  Stage1/src/main/java/week3/friday/StringMenu.java \
  Stage1/src/test/java/week3/friday/StringMenuTest.java
java -cp Stage1/target/week3-a3-classes week3.friday.StringMenuTest --before
java -cp Stage1/target/week3-a3-classes week3.friday.StringMenuTest
```

Lệnh có `--before` phải báo `FAIL` ở cả 3 ca `new String(...)`, ném `AssertionError: 3/5 ca kiểm tra menu thất bại.` và trả mã thoát `1`.
Lệnh cuối phải đạt `5/5` ca menu cùng toàn bộ kiểm tra `==`/`equals`/`null`/`runMenu`, trả mã thoát `0` và `stderr` rỗng.

## Kết quả nộp và rubric

Đã chạy lại ngày 2026-12-06 bằng `javac/java 25.0.2`, đối chiếu toàn bộ `stdout`, `stderr` và mã thoát.
Chi tiết nguyên văn nằm trong [RESULTS.md](RESULTS.md).

| Yêu cầu A3 | Bằng chứng | Kết quả |
| --- | --- | --- |
| Phiên bản lỗi | [StringMenuBeforeFix.java](../friday/StringMenuBeforeFix.java) dùng `choice == OPTION_*` | Đạt |
| Regression test bắt được lỗi | `StringMenuTest --before`: 3 ca `new String(...)` thất bại, 2 ca biên giữ đúng, `AssertionError` và mã thoát `1` | Đạt |
| Bản sửa | [StringMenu.java](../friday/StringMenu.java) dùng `OPTION_*.equals(choice)` | Đạt |
| Bản sửa vượt qua cùng test | `StringMenuTest`: cùng bộ đáp án, đạt `5/5` ca menu và kiểm tra hợp đồng, mã thoát `0`, `stderr` rỗng | Đạt |
| Giải thích nguyên nhân | Nguyên nhân 3 câu (Heap vs String Pool, `==` vs `equals`, tránh NPE bằng hằng số trước), bảng phản ví dụ và `diff` | Đạt |

A3 tuần 3 hoàn tất theo các yêu cầu trên.

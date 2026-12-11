# A2 tuần 4 – Biến thể và ca biên

[BoundaryVariantsModule.java](BoundaryVariantsModule.java) ghép hai bài nền tảng:
- **Thứ Tư – Bài 1: Chuẩn hóa khoảng trắng và đếm từ** ([WhitespaceNormalizer](../wednesday/WhitespaceNormalizer.java))
- **Thứ Năm – Bài 1: Menu lặp và nhập sai** ([ConsoleMenu](../thursday/ConsoleMenu.java))

Cùng các biến thể **Bài 2** của hai ngày:
- **Bài 2 thứ Tư: Giới hạn chuỗi ở `n` từ đầu** ([WordLimiter](../wednesday/WordLimiter.java))
- **Bài 2 thứ Năm: Lệnh điều khiển `help` / `exit` không phân biệt hoa/thường và xử lý dòng không vướng `'\n'`** ([ConsoleMenu](../thursday/ConsoleMenu.java))

Module chạy trên dữ liệu cố định và các phiên mô phỏng cố định, gọi lại trực tiếp các lớp đã cài đặt.

---

## Code và hợp đồng

| Bài | Hàm | Miền đầu vào và kết quả |
| --- | --- | --- |
| Chuẩn hóa khoảng trắng | `WhitespaceNormalizer.normalize(String text)` | `text != null` (cho phép rỗng); rút gọn cụm khoảng trắng ASCII (`' '`, `'\t'`, `'\n'`, `'\r'`) thành 1 dấu cách, bỏ đầu/cuối; tính lũy đẳng (`normalize(normalize(x)) == normalize(x)`) |
| Đếm từ O(1) bộ nhớ | `WhitespaceNormalizer.countWords(String text)` | `text != null`; đếm token không rỗng bằng 1 lần quét O(n), O(1) bộ nhớ phụ; chuỗi rỗng / toàn khoảng trắng trả `0` |
| Chuẩn hóa & đếm | `WhitespaceNormalizer.normalizeAndCount(String text)` | `text != null`; trả `NormalizationResult(normalized, wordCount)` trong 1 lần duyệt; `null` ném `IllegalArgumentException` |
| **Bài 2 thứ Tư** (Giới hạn `n` từ) | `WordLimiter.limitWords(String text, int maxWords)` | `text != null`, `maxWords >= 0`; giữ tối đa `maxWords` từ đầu và chuẩn hóa khoảng trắng giữa chúng; `maxWords == 0` hoặc chuỗi toàn khoảng trắng trả `""`; dừng sớm ngay khi kết thúc từ thứ `maxWords`; `null` hoặc `maxWords < 0` ném `IllegalArgumentException` |
| Menu lặp & nhập sai | `ConsoleMenu.run(Scanner input, PrintStream out)` | `input != null`, `out != null`; mọi dòng đọc bằng `nextLine()`, báo lỗi và lặp lại khi nhập chữ (`x`), số ngoài menu (`99`, `-1`), rỗng, tràn `int`, hay tham số chức năng sai (`k < 0`, `n < 0`); thoát sạch khi chọn `0` hoặc gặp EOF |
| Parse đầu vào menu | `ConsoleMenu.parseIntLine`, `parseIntArrayLine` | `parseIntLine` từ chối `null`/rỗng/không phải `int`; `parseIntArrayLine` coi dòng trống/chỉ khoảng trắng là `[]`, từ chối `null`, dấu phẩy, chữ và tràn `int` |
| **Bài 2 thứ Năm** (`help` / `exit` & newline-safe) | `ConsoleMenu.run` (`COMMAND_HELP`, `COMMAND_EXIT`) | Chuỗi `"help"` / `"exit"` không phân biệt hoa/thường, tự động `trim()` hai đầu; đọc chuỗi ngay sau lựa chọn số không bị nuốt `'\n'` |
| Điểm chạy chung A2 | `BoundaryVariantsModule.runMenuSession(String)` | `sessionInput != null`; chạy `ConsoleMenu.run` với `UTF-8` trên chuỗi mô phỏng cố định; `null` ném `IllegalArgumentException` |

- [WhitespaceNormalizer.java](../wednesday/WhitespaceNormalizer.java): chuẩn hóa khoảng trắng ASCII và đếm từ.
- [WordLimiter.java](../wednesday/WordLimiter.java): biến thể Bài 2 thứ Tư — giới hạn chuỗi ở `n` từ đầu.
- [ConsoleMenu.java](../thursday/ConsoleMenu.java): menu lặp, phục hồi nhập sai và biến thể Bài 2 thứ Năm (`help`, `exit`).
- [BoundaryVariantsModule.java](BoundaryVariantsModule.java): điểm chạy chung A2.
- [BoundaryVariantsTest.java](../../../../test/java/week4/a2/BoundaryVariantsTest.java): `43` ca kiểm tra biến thể, ca biên và 3 nhóm phản ví dụ.

---

## Ca biên và kết quả mong đợi

| Nhóm | Ca tiêu biểu | Mong đợi |
| --- | --- | --- |
| Chuẩn hóa & đếm từ | `""`, `"   "`, `"\t\n\r"`, `"   \t\n  "` | `""` (`0` từ) |
| Chuẩn hóa nhiều loại khoảng trắng | `" Java\t is\n fun "`, `"one\r\ntwo\rtwo\nthree"`, `"\r\n\tJava\r\n"` | `"Java is fun"` (`3`), `"one two two three"` (`4`), `"Java"` (`1`) |
| Ký tự ngoài 4 mã ASCII chuẩn | `"a\fb"` (`'\f'` không thuộc `' '`, `'\t'`, `'\n'`, `'\r'`) | Giữ nguyên `"a\fb"` (`1` từ) theo đúng hợp đồng |
| Giới hạn `n` từ (Bài 2 thứ Tư) | `n = 0`, `n = 1`, `n = 2`, `n = 5`, `n = 100`, `n = Integer.MAX_VALUE` trên `"  Java\t\tis  \n fun   every\r\nday  "` | `""`, `"Java"`, `"Java is"`, `"Java is fun every day"` (khi `n >= 5`) |
| Giới hạn trên chuỗi rỗng / khoảng trắng | `("", 0)`, `("", 5)`, `("   \t\n\r  ", 3)` | `""` (`0` từ) |
| Đầu vào sai (chuỗi & `WordLimiter`) | `normalize(null)`, `countWords(null)`, `limitWords(null, 0)`, `limitWords("Java", -1)`, `limitWords("", MIN_VALUE)` | `IllegalArgumentException` |
| Menu lặp & phục hồi lỗi | `x -> 99 -> 1 (5 5 3) -> 0`; `"" -> "   " -> -1 -> 2147483648 -> "  2  " (-3 -1 0) -> " 0 "` | Báo đúng số lần `Lỗi:`, phục hồi tính tiếp và thoát sạch bằng `0` |
| Tham số chức năng sai & EOF | Xoay mảng `k = -2`, giới hạn `n = -1`, EOF ngay sau lựa chọn `4` | Báo `Lỗi:` không crash, quay lại menu; EOF thoát sạch không rò ngoại lệ |
| Điều khiển Bài 2 thứ Năm | `sai -> help -> exit`; `"  HELP  " -> 4 -> "  Java\t is   fun  " -> 5 -> "  one   two   three  " -> 2 -> "  EXIT  "` | Không phân biệt hoa/thường, giữ nguyên dòng chuỗi sau lựa chọn số, thoát bằng `exit` |

---

## Các phản ví dụ được giữ lại

| Quy tắc sai | Đầu vào | Kết quả sai | Kết quả đúng | Cách sửa |
| --- | --- | --- | --- | --- |
| Đếm từ bằng `text.trim().split(" ").length` | `""`, `"   \t\n  "`, `"a  b"` | `1`, `1`, `3` | `0`, `0`, `2` | Duyệt một lần chuyển trạng thái `inWord` và kiểm tra đủ 4 ký tự `' '`, `'\t'`, `'\n'`, `'\r'` |
| Dừng `WordLimiter` ngay khi bắt đầu từ thứ `n` (`wordCount == maxWords`) | `"  Java\t\tis  \n fun  "`, `n = 2` | `"Java i"` (cụt từ cuối) | `"Java is"` | Chỉ `break` khi gặp khoảng trắng *sau khi* đã ở trong từ thứ `maxWords` (`inWord && wordCount == maxWords`) |
| Dùng `Scanner.nextInt()` rồi `nextLine()` ở menu | `"4\n  Java   is   fun  \n"` | Đọc chuỗi rỗng `""` (vướng `'\n'`) | `"Java is fun"` (`3` từ) | Luôn đọc trọn một dòng bằng `Scanner.nextLine()` rồi parse bằng `parseIntLine` |
| So sánh lệnh `"help"` từ `Scanner` bằng `==` | `"help\n"` đọc qua `Scanner.nextLine()` | `false` (khác địa chỉ tham chiếu) | `true` | Dùng `COMMAND_HELP.equalsIgnoreCase(rawChoice)` |

Các phản ví dụ đều được giữ và kiểm chứng song song (cả kết quả sai của quy tắc lỗi lẫn kết quả đúng của cài đặt chính thức) trong [BoundaryVariantsTest.java](../../../../test/java/week4/a2/BoundaryVariantsTest.java).

---

## Biên dịch và chạy

Chạy từ thư mục gốc dự án (`java-coding-exercises`) bằng JDK 25:

### Windows (PowerShell)

```powershell
New-Item -ItemType Directory -Force Stage1\target\week4-a2-classes | Out-Null
javac -encoding UTF-8 -d Stage1\target\week4-a2-classes `
  Stage1\src\main\java\week4\monday\SecondLargestDistinct.java `
  Stage1\src\main\java\week4\monday\TwoSmallestDistinct.java `
  Stage1\src\main\java\week4\tuesday\ArrayRightRotator.java `
  Stage1\src\main\java\week4\wednesday\WhitespaceNormalizer.java `
  Stage1\src\main\java\week4\wednesday\WordLimiter.java `
  Stage1\src\main\java\week4\thursday\ConsoleMenu.java `
  Stage1\src\main\java\week4\a2\BoundaryVariantsModule.java `
  Stage1\src\test\java\week4\wednesday\WhitespaceNormalizerTest.java `
  Stage1\src\test\java\week4\wednesday\WordLimiterTest.java `
  Stage1\src\test\java\week4\thursday\ConsoleMenuTest.java `
  Stage1\src\test\java\week4\a2\BoundaryVariantsTest.java

java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a2-classes week4.a2.BoundaryVariantsModule
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a2-classes week4.wednesday.WhitespaceNormalizerTest
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a2-classes week4.wednesday.WordLimiterTest
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a2-classes week4.thursday.ConsoleMenuTest
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a2-classes week4.a2.BoundaryVariantsTest
```

### Linux / macOS (Bash)

```bash
mkdir -p Stage1/target/week4-a2-classes
javac -encoding UTF-8 -d Stage1/target/week4-a2-classes \
  Stage1/src/main/java/week4/monday/*.java \
  Stage1/src/main/java/week4/tuesday/*.java \
  Stage1/src/main/java/week4/wednesday/*.java \
  Stage1/src/main/java/week4/thursday/*.java \
  Stage1/src/main/java/week4/a2/BoundaryVariantsModule.java \
  Stage1/src/test/java/week4/wednesday/*.java \
  Stage1/src/test/java/week4/thursday/*.java \
  Stage1/src/test/java/week4/a2/BoundaryVariantsTest.java

java -cp Stage1/target/week4-a2-classes week4.a2.BoundaryVariantsModule
java -cp Stage1/target/week4-a2-classes week4.wednesday.WhitespaceNormalizerTest
java -cp Stage1/target/week4-a2-classes week4.wednesday.WordLimiterTest
java -cp Stage1/target/week4-a2-classes week4.thursday.ConsoleMenuTest
java -cp Stage1/target/week4-a2-classes week4.a2.BoundaryVariantsTest
```

---

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu `stdout` thực tế của `BoundaryVariantsModule`, 3 bộ kiểm tra gốc (`WhitespaceNormalizerTest`, `WordLimiterTest`, `ConsoleMenuTest`) và **43/43 ca kiểm tra A2** (`BoundaryVariantsTest`). Toàn bộ tiến trình đều thoát với mã `0` và `stderr` rỗng.

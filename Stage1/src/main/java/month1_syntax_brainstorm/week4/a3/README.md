# A3 tuần 4 – Hồ sơ debug “Tự kiểm tra vòng lặp và mảng”

Hồ sơ đóng gói bài **“Tự kiểm tra vòng lặp và mảng”** của thứ Sáu ([week4/friday/README.md](../friday/README.md)).
Mã nguồn đã có được tổ chức thành hồ sơ A3 đầy đủ gồm: phiên bản lỗi có chủ đích, bộ regression test dùng chung bắt được lỗi, bản sửa hoàn chỉnh, giải thích nguyên nhân và nhật ký thực chạy đối chiếu.

---

## Các thành phần nộp

| Thành phần | Mã nguồn | Vai trò |
| --- | --- | --- |
| Bản lỗi có chủ đích | [TimedPracticeBeforeFix.java](../friday/TimedPracticeBeforeFix.java) | Chứa hai lỗi kinh điển: điều kiện biên chặt `value < n` trong `sumEvenUpTo` (bỏ sót `n` chẵn) và so sánh `>=` trong `firstIndexOfMax` (ghi đè sang chỉ số cuối của cực đại) |
| Regression test | [TimedPracticeTest.java](../../../../test/java/week4/friday/TimedPracticeTest.java) | Giữ nguyên cùng tập 16 ca kiểm thử giá trị + 3 ca từ chối đầu vào không hợp lệ, chạy được cho cả bản lỗi (`--before`) và bản sửa |
| Bản sửa | [TimedPractice.java](../friday/TimedPractice.java) | Đổi điều kiện vòng lặp sang `value <= n` (cộng bằng `long`) và cập nhật cực đại bằng so sánh ngặt `numbers[index] > maxValue` |
| Kết quả thực chạy | [RESULTS.md](RESULTS.md) | Lưu nguyên văn `stdout`, `stderr` và mã thoát của cả hai lần chạy (`--before` và bản sửa) |

### Hợp đồng phương thức

- `sumEvenUpTo(int n)` (`n >= 0`):
  - Tính tổng các số nguyên chẵn thuộc đoạn `[1, n]` bằng kiểu tích lũy `long` và biến chạy `long` (tránh tràn `int` khi `n` lớn).
  - `n == 0` hoặc `n == 1` trả `0L`; `n` chẵn phải tính cả chính `n` (ví dụ `sumEvenUpTo(10) == 30L`).
  - `n < 0` ném `IllegalArgumentException`.
- `firstIndexOfMax(int[] numbers)` (`numbers != null`):
  - Không làm thay đổi mảng đầu vào; mảng rỗng trả `-1`.
  - Mảng không rỗng trả **chỉ số nhỏ nhất (xuất hiện đầu tiên)** đạt giá trị lớn nhất, xử lý đúng mảng toàn số âm và `Integer.MIN_VALUE` (khởi tạo `maxValue = numbers[0]` thay vì sentinel).
  - `numbers == null` ném `IllegalArgumentException`.

---

## Nguyên nhân trong 3 câu

Trong `sumEvenUpTo`, vòng lặp dùng điều kiện biên chặt `value < n` thay vì `value <= n` nên luôn bỏ sót chính cận trên chẵn `n` (ví dụ `n = 10` chỉ cộng đến `8` ra `20` thay vì `30`).
Trong `firstIndexOfMax`, phép kiểm tra dùng `numbers[index] >= maxValue` thay vì so sánh ngặt `>` nên mỗi lần gặp phần tử trùng cực đại phía sau, chỉ số bị ghi đè sang vị trí cuối cùng thay vì giữ nguyên chỉ số xuất hiện đầu tiên (ví dụ `[3, 9, 9]` trả `2` thay vì `1`).
Đổi điều kiện vòng lặp sang `value <= n` và điều kiện cập nhật cực đại sang `numbers[index] > maxValue` giúp tính đủ cận trên chẵn và bảo toàn chỉ số đầu tiên của giá trị lớn nhất trên mọi ca biên, kể cả mảng toàn số âm và `Integer.MIN_VALUE`.

---

## Phản ví dụ và bản sửa

| Phương thức | Đầu vào | Kết quả ở bản lỗi | Kết quả ở bản sửa | Giải thích |
| --- | --- | --- | --- | --- |
| `sumEvenUpTo` | `10` | `20` | `30` | `value < 10` dừng ở `8`, bỏ sót `10` |
| `sumEvenUpTo` | `2` | `0` | `2` | `value < 2` không chạy lần nào dù `2` là số chẵn đầu tiên |
| `sumEvenUpTo` | `100` | `2450` | `2550` | Thiếu đúng cận trên `100` |
| `sumEvenUpTo` | `1000000` | `249999500000` | `250000500000` | Thiếu `1000000`, đồng thời kiểm chứng tích lũy `long` không tràn |
| `firstIndexOfMax` | `[3, 9, 9]` | `2` | `1` | `numbers[2] >= 9` ghi đè `firstMaxIndex` từ `1` sang `2` |
| `firstIndexOfMax` | `[9, 9, 9]` | `2` | `0` | Mọi phần tử bằng `9` đều kích hoạt `>=`, đẩy chỉ số về cuối mảng |
| `firstIndexOfMax` | `[-10, -2, -2, -5]` | `2` | `1` | Bắt lỗi trên mảng toàn số âm trùng cực đại |
| `firstIndexOfMax` | `[MIN_VALUE, MIN_VALUE]` | `1` | `0` | Bắt lỗi trùng cực đại ở biên `Integer.MIN_VALUE` |
| `firstIndexOfMax` | `[MIN_VALUE, MAX_VALUE, MAX_VALUE]` | `2` | `1` | Bắt lỗi trùng cực đại ở biên `Integer.MAX_VALUE` |

```diff
--- a/Stage1/src/main/java/week4/friday/TimedPracticeBeforeFix.java
+++ b/Stage1/src/main/java/week4/friday/TimedPractice.java
@@ sumEvenUpTo
-        for (long value = 2L; value < n; value += 2L) {
+        for (long value = 2L; value <= n; value += 2L) {
             sum += value;
         }
@@ firstIndexOfMax
         for (int index = 1; index < numbers.length; index++) {
-            if (numbers[index] >= maxValue) {
+            if (numbers[index] > maxValue) {
                 maxValue = numbers[index];
                 firstMaxIndex = index;
             }
         }
```

---

## Regression test và cách chạy

[TimedPracticeTest.java](../../../../test/java/week4/friday/TimedPracticeTest.java) dùng cùng tập 16 ca giá trị (7 ca `sumEvenUpTo`, 9 ca `firstIndexOfMax`), kiểm tra không làm thay đổi mảng đầu vào và 3 ca từ chối `IllegalArgumentException`:
- Tham số `--before` gọi `TimedPracticeBeforeFix`: tái hiện thất bại **9/16 ca** (4 ca `n` chẵn ở `sumEvenUpTo` và 5 ca trùng cực đại ở `firstIndexOfMax`), ném `AssertionError: 9/16 ca regression test thất bại.` và trả mã thoát `1`.
- Chạy mặc định không tham số gọi `TimedPractice`: đạt **16/16 ca giá trị + 3 ca từ chối đầu vào không hợp lệ**, trả mã thoát `0` và `stderr` rỗng.

Chạy từ thư mục gốc dự án (`java-coding-exercises`) bằng JDK 25:

### Windows (PowerShell)

```powershell
New-Item -ItemType Directory -Force Stage1\target\week4-a3-classes | Out-Null
javac -encoding UTF-8 -d Stage1\target\week4-a3-classes `
  Stage1\src\main\java\week4\friday\TimedPracticeBeforeFix.java `
  Stage1\src\main\java\week4\friday\TimedPractice.java `
  Stage1\src\test\java\week4\friday\TimedPracticeTest.java

java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a3-classes week4.friday.TimedPracticeTest --before
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a3-classes week4.friday.TimedPracticeTest
```

### Linux / macOS (Bash)

```bash
mkdir -p Stage1/target/week4-a3-classes
javac -encoding UTF-8 -d Stage1/target/week4-a3-classes \
  Stage1/src/main/java/week4/friday/TimedPracticeBeforeFix.java \
  Stage1/src/main/java/week4/friday/TimedPractice.java \
  Stage1/src/test/java/week4/friday/TimedPracticeTest.java

java -cp Stage1/target/week4-a3-classes week4.friday.TimedPracticeTest --before
java -cp Stage1/target/week4-a3-classes week4.friday.TimedPracticeTest
```

---

## Kết quả nộp và rubric

Đã chạy lại ngày `2026-12-11` bằng `javac 25.0.5.1`, đối chiếu toàn bộ `stdout`, `stderr` và mã thoát.
Chi tiết nguyên văn nằm trong [RESULTS.md](RESULTS.md).

| Yêu cầu A3 | Bằng chứng | Kết quả |
| --- | --- | --- |
| Phiên bản lỗi | [TimedPracticeBeforeFix.java](../friday/TimedPracticeBeforeFix.java) dùng `value < n` và `>=` | Đạt |
| Regression test bắt được lỗi | `TimedPracticeTest --before`: bắt đúng `9/16` ca thất bại (4 ca `sumEvenUpTo` + 5 ca `firstIndexOfMax`), `AssertionError` và mã thoát `1` | Đạt |
| Bản sửa | [TimedPractice.java](../friday/TimedPractice.java) sửa thành `value <= n` và `>` | Đạt |
| Bản sửa vượt qua cùng test | `TimedPracticeTest`: cùng bộ đáp án, đạt `16/16` ca giá trị + `3` ca từ chối hợp đồng + bất biến mảng, mã thoát `0`, `stderr` rỗng | Đạt |
| Giải thích nguyên nhân | Nguyên nhân 3 câu, bảng 9 ca phản ví dụ và `diff` trước/sau sửa | Đạt |

A3 tuần 4 hoàn tất theo các yêu cầu trên.

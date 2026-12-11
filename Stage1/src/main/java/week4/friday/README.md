# Luyện tập bấm giờ & Regression Test (Tuần 4 – Thứ Sáu)

Tài liệu tham chiếu mảng một chiều: [SIngleArray.md](../../week3/SIngleArray.md).

- [TimedPractice.java](TimedPractice.java): bản đã sửa cho hai bài `sumEvenUpTo(int n)` và `firstIndexOfMax(int[] numbers)`.
- [TimedPracticeBeforeFix.java](TimedPracticeBeforeFix.java): bản lỗi có chủ đích để tái hiện thất bại trước khi sửa.
- [TimedPracticeTest.java](../../../../test/java/week4/friday/TimedPracticeTest.java): regression test chạy chung cho bản lỗi (`--before`) và bản đã sửa.

## Nguyên nhân trong 3 câu

Trong `sumEvenUpTo`, vòng lặp dùng điều kiện biên chặt `value < n` thay vì `value <= n` nên luôn bỏ sót chính số chẵn `n` (ví dụ `n = 10` chỉ cộng đến `8` ra `20` thay vì `30`).
Trong `firstIndexOfMax`, phép so sánh dùng `numbers[index] >= maxValue` thay vì so sánh ngặt `>` nên mỗi khi gặp phần tử trùng cực đại phía sau, chỉ số bị ghi đè sang vị trí cuối thay vì giữ chỉ số đầu tiên (ví dụ `[3, 9, 9]` trả về `2` thay vì `1`).
Đổi điều kiện vòng lặp sang `value <= n` và điều kiện cập nhật cực đại sang `numbers[index] > maxValue` giúp tính đủ cận trên chẵn và bảo toàn chỉ số xuất hiện đầu tiên của giá trị lớn nhất trên mọi ca biên.

## Diff trước và sau sửa

```diff
-        for (long value = 2L; value < n; value += 2L) {
+        for (long value = 2L; value <= n; value += 2L) {
             sum += value;
         }
```

```diff
         for (int index = 1; index < numbers.length; index++) {
-            if (numbers[index] >= maxValue) {
+            if (numbers[index] > maxValue) {
                 maxValue = numbers[index];
                 firstMaxIndex = index;
             }
         }
```

## Kết quả thực chạy trước và sau sửa

Chạy regression test trên `TimedPracticeBeforeFix` (`--before`) trước khi sửa, mã thoát `1`:

```text
FAIL: sumEvenUpTo(10), expected=30, actual=20
PASS: sumEvenUpTo(0) -> 0
PASS: sumEvenUpTo(1) -> 0
FAIL: sumEvenUpTo(2), expected=2, actual=0
PASS: sumEvenUpTo(9) -> 20
FAIL: sumEvenUpTo(100), expected=2550, actual=2450
FAIL: sumEvenUpTo(1000000), expected=250000500000, actual=249999500000
FAIL: firstIndexOfMax([3, 9, 9]), expected=1, actual=2
PASS: firstIndexOfMax([]) -> -1
FAIL: firstIndexOfMax([9, 9, 9]), expected=0, actual=2
PASS: firstIndexOfMax([1, 2, 5]) -> 2
PASS: firstIndexOfMax([42]) -> 0
FAIL: firstIndexOfMax([-10, -2, -2, -5]), expected=1, actual=2
PASS: firstIndexOfMax([-2147483648]) -> 0
FAIL: firstIndexOfMax([-2147483648, -2147483648]), expected=0, actual=1
FAIL: firstIndexOfMax([-2147483648, 2147483647, 2147483647]), expected=1, actual=2
Exception in thread "main" java.lang.AssertionError: 9/16 ca regression test thất bại.
	at week4.friday.TimedPracticeTest.main(TimedPracticeTest.java:50)
```

Chạy lại cùng regression test trên `TimedPractice` sau khi sửa, mã thoát `0`:

```text
PASS: sumEvenUpTo(10) -> 30
PASS: sumEvenUpTo(0) -> 0
PASS: sumEvenUpTo(1) -> 0
PASS: sumEvenUpTo(2) -> 2
PASS: sumEvenUpTo(9) -> 20
PASS: sumEvenUpTo(100) -> 2550
PASS: sumEvenUpTo(1000000) -> 250000500000
PASS: firstIndexOfMax([3, 9, 9]) -> 1
PASS: firstIndexOfMax([]) -> -1
PASS: firstIndexOfMax([9, 9, 9]) -> 0
PASS: firstIndexOfMax([1, 2, 5]) -> 2
PASS: firstIndexOfMax([42]) -> 0
PASS: firstIndexOfMax([-10, -2, -2, -5]) -> 1
PASS: firstIndexOfMax([-2147483648]) -> 0
PASS: firstIndexOfMax([-2147483648, -2147483648]) -> 0
PASS: firstIndexOfMax([-2147483648, 2147483647, 2147483647]) -> 1
PASS: 7 ca sumEvenUpTo, 9 ca firstIndexOfMax và 3 ca từ chối đầu vào không hợp lệ.
```

## Phiếu nộp thời gian và phần còn chưa đạt (45 phút tự giải + 15 phút chấm)

> Điền số liệu thực tế của bạn sau khi kết thúc phiên `45 phút tự giải + 15 phút chấm`.

- **Thời gian tự giải Bài 1 (`sumEvenUpTo`):** `... / 45 phút`
- **Thời gian tự giải Bài 2 (`firstIndexOfMax`):** `... / 45 phút`
- **Thời gian chấm & sửa lỗi:** `... / 15 phút`
- **Tổng thời gian thực hiện:** `... / 60 phút`
- **Kết quả chạy `TimedPracticeTest` lần chấm đầu:** `Đạt ... / 16 ca`
- **Các lỗi phát hiện trong 15 phút chấm:**
  - *(Chưa ghi nhận — cập nhật sau phiên tự làm bài)*
- **Phần còn chưa đạt / cần ôn thêm:**
  - *(Chưa ghi nhận — cập nhật sau phiên tự làm bài)*

## Tái hiện

Chạy từ thư mục gốc dự án:

```sh
mvn -pl Stage1 test-compile
java -cp Stage1/target/classes:Stage1/target/test-classes week4.friday.TimedPracticeTest --before
java -cp Stage1/target/classes:Stage1/target/test-classes week4.friday.TimedPracticeTest
```

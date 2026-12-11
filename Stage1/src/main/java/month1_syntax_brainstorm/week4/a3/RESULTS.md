# Kết quả A3 tuần 4

Chạy ngày `2026-12-11` bằng `javac 25.0.5.1`, sau khi biên dịch ba tệp nguồn theo [README.md](README.md).

Cùng một bộ kiểm thử [TimedPracticeTest.java](../../../../test/java/week4/friday/TimedPracticeTest.java) và cùng tập đáp án mong đợi được dùng cho cả hai lần chạy.

---

## Phiên bản lỗi (`--before`)

```powershell
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a3-classes week4.friday.TimedPracticeTest --before
```

Mã thoát: `1`.

`stdout`:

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
```

`stderr`:

```text
Exception in thread "main" java.lang.AssertionError: 9/16 ca regression test thất bại.
	at week4.friday.TimedPracticeTest.main(TimedPracticeTest.java:50)
```

---

## Phiên bản đã sửa

```powershell
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a3-classes week4.friday.TimedPracticeTest
```

Mã thoát: `0`.

`stdout`:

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

`stderr`: rỗng.

---

## Đối chiếu

| Phiên bản | Ca thất bại | Ca thành công | Mã thoát | `stderr` |
| --- | --- | --- | ---: | --- |
| Lỗi (`TimedPracticeBeforeFix`: `< n` và `>=`) | `sumEvenUpTo`: `10`, `2`, `100`, `1000000`; `firstIndexOfMax`: `[3,9,9]`, `[9,9,9]`, `[-10,-2,-2,-5]`, `[MIN,MIN]`, `[MIN,MAX,MAX]` (`9/16`) | `sumEvenUpTo`: `0`, `1`, `9`; `firstIndexOfMax`: `[]`, `[1,2,5]`, `[42]`, `[MIN]` (`7/16`) + `3` ca từ chối | `1` | `AssertionError: 9/16 ca regression test thất bại.` |
| Sửa (`TimedPractice`: `<= n` và `>`) | Không có | `16/16` ca giá trị + `3/3` ca từ chối đầu vào không hợp lệ + bất biến mảng | `0` | Rỗng |

Đã đối chiếu toàn bộ `stdout`, `stderr`, mã thoát và ngoại lệ `AssertionError` của bản lỗi.
A3 tuần 4 đạt theo yêu cầu nộp phiên bản lỗi, regression test bắt được lỗi, bản sửa và giải thích nguyên nhân.

# A1 tuần 4 – Module nền tảng

[FoundationModule.java](FoundationModule.java) ghép hai bài nền tảng Tuần 4:
- **A1.1 – Số lớn thứ hai phân biệt:** [SecondLargestDistinct.java](../monday/SecondLargestDistinct.java)
- **A1.2 – Xoay phải mảng `k` bước (bản mảng phụ):** [ArrayRightRotator.java](../tuesday/ArrayRightRotator.java) (`rotateRight`)

Cùng hai bài mở rộng tương ứng:
- **Mở rộng 1 – Hai số nhỏ nhất phân biệt:** [TwoSmallestDistinct.java](../monday/TwoSmallestDistinct.java)
- **Mở rộng 2 – Xoay phải mảng `k` bước tại chỗ bằng đảo 3 lần (`O(1)` bộ nhớ phụ):** [ArrayRightRotator.java](../tuesday/ArrayRightRotator.java) (`rotateRightInPlace`)

Module gọi các phương thức hợp đồng thuần túy với dữ liệu cố định và không đọc bàn phím. Mỗi lớp gốc vẫn có `main` để chạy riêng. Toàn bộ hàm tìm cực trị phân biệt và bản xoay dùng mảng phụ đều không làm thay đổi mảng đầu vào; riêng `rotateRightInPlace` đảo trực tiếp trên mảng truyền vào theo đúng hợp đồng tại chỗ, còn `FoundationModule.formatRightRotation` và `formatRotateAndAnalyze` bảo toàn mảng gốc của người gọi.

---

## Hợp đồng phương thức

| Lớp và phương thức | Miền đầu vào | Kết quả, lỗi và tác dụng phụ |
| --- | --- | --- |
| `SecondLargestDistinct.findSecondLargest(int[] numbers)` | `numbers != null` (cho phép rỗng) | Duyệt 1 lần `O(n)` bằng cờ `boolean` (không sentinel); trả `OptionalInt` chứa số lớn thứ hai phân biệt, hoặc `empty()` nếu `< 2` giá trị phân biệt; không đổi mảng; `null` ném `IllegalArgumentException` |
| `SecondLargestDistinct.formatResult(int[] numbers)` | `numbers != null` (cho phép rỗng) | Trả chuỗi biểu diễn giá trị lớn thứ hai phân biệt hoặc `"không có"`; không đổi mảng |
| `TwoSmallestDistinct.findTwoSmallest(int[] numbers)` | `numbers != null` (cho phép rỗng) | Mở rộng 1: duyệt 1 lần `O(n)` bằng cờ `boolean` (không sentinel); trả `Optional<DistinctPair>` với `smallest < secondSmallest`, hoặc `empty()` nếu `< 2` giá trị phân biệt; không đổi mảng; `null` ném `IllegalArgumentException` |
| `TwoSmallestDistinct.formatResult(int[] numbers)` | `numbers != null` (cho phép rỗng) | Trả chuỗi dạng `"a, b"` hoặc `"không có"`; không đổi mảng |
| `ArrayRightRotator.rotateRight(int[] numbers, int k)` | `numbers != null` (cho phép rỗng), `k >= 0` | Xoay phải `k % length` bước bằng mảng phụ (`O(n)` thời gian, `O(n)` bộ nhớ phụ); trả mảng mới độc lập, giữ nguyên mảng gốc; `null` hoặc `k < 0` ném `IllegalArgumentException` |
| `ArrayRightRotator.rotateRightInPlace(int[] numbers, int k)` | `numbers != null` (cho phép rỗng), `k >= 0` | Mở rộng 2: xoay phải `k % length` bước trực tiếp trên `numbers` bằng đảo 3 lần (`O(n)` thời gian, `O(1)` bộ nhớ phụ); `null` hoặc `k < 0` ném `IllegalArgumentException` |
| `FoundationModule.findSecondLargestDistinct(int[] numbers)` | `numbers != null` | Ủy quyền `SecondLargestDistinct.findSecondLargest`, giữ nguyên mảng gốc |
| `FoundationModule.formatSecondLargestDistinct(int[] numbers)` | `numbers != null` | Trả chuỗi `"[...] -> <giá trị\|không có>"`, giữ nguyên mảng gốc |
| `FoundationModule.findTwoSmallestDistinct(int[] numbers)` | `numbers != null` | Ủy quyền `TwoSmallestDistinct.findTwoSmallest`, giữ nguyên mảng gốc |
| `FoundationModule.formatTwoSmallestDistinct(int[] numbers)` | `numbers != null` | Trả chuỗi `"[...] -> <a, b\|không có>"`, giữ nguyên mảng gốc |
| `FoundationModule.rotateRightCopy(int[] numbers, int k)` | `numbers != null`, `k >= 0` | Ủy quyền `ArrayRightRotator.rotateRight`, trả mảng mới độc lập |
| `FoundationModule.rotateRightInPlace(int[] numbers, int k)` | `numbers != null`, `k >= 0` | Ủy quyền `ArrayRightRotator.rotateRightInPlace`, xoay tại chỗ trực tiếp trên mảng truyền vào |
| `FoundationModule.formatRightRotation(int[] numbers, int k)` | `numbers != null`, `k >= 0` | Đối chiếu kết quả bản mảng phụ và bản đảo 3 lần (trên bản sao để không làm đổi mảng gốc) |
| `FoundationModule.formatRotateAndAnalyze(int[] numbers, int k)` | `numbers != null`, `k >= 0` | Ghép xoay phải `k` bước rồi phân tích lớn thứ hai và hai nhỏ nhất phân biệt; giữ nguyên mảng gốc |
| `FoundationModule.main(String[] args)` | Không dùng `args`, không đọc bàn phím | Chạy lần lượt 4 phần demo: A1.1, A1.2, Mở rộng 1, Mở rộng 2 |

---

## Code nộp

- [SecondLargestDistinct.java](../monday/SecondLargestDistinct.java): bài nền tảng 1 – tìm số lớn thứ hai phân biệt một lần duyệt không sentinel.
- [TwoSmallestDistinct.java](../monday/TwoSmallestDistinct.java): mở rộng 1 – tìm cặp hai số nhỏ nhất phân biệt một lần duyệt không sentinel.
- [ArrayRightRotator.java](../tuesday/ArrayRightRotator.java): bài nền tảng 2 (`rotateRight` dùng mảng phụ) và mở rộng 2 (`rotateRightInPlace` đảo 3 lần `O(1)` tại chỗ).
- [FoundationModule.java](FoundationModule.java): module nền tảng ghép hai bài gốc và hai bài mở rộng cùng hợp đồng phương thức rõ ràng.
- [FoundationModuleTest.java](../../../../test/java/week4/a1/FoundationModuleTest.java): bộ kiểm thử hợp đồng và tích hợp của A1 tuần 4 (`32` khẳng định).

---

## Biên dịch và chạy

Chạy từ thư mục gốc dự án (`java-coding-exercises`) bằng JDK 25:

### Windows (PowerShell)

```powershell
New-Item -ItemType Directory -Force Stage1\target\week4-a1-classes | Out-Null
javac -encoding UTF-8 -d Stage1\target\week4-a1-classes `
  Stage1\src\main\java\week4\monday\SecondLargestDistinct.java `
  Stage1\src\main\java\week4\monday\TwoSmallestDistinct.java `
  Stage1\src\main\java\week4\tuesday\ArrayRightRotator.java `
  Stage1\src\main\java\week4\a1\FoundationModule.java `
  Stage1\src\test\java\week4\monday\SecondLargestDistinctTest.java `
  Stage1\src\test\java\week4\monday\TwoSmallestDistinctTest.java `
  Stage1\src\test\java\week4\tuesday\ArrayRightRotatorTest.java `
  Stage1\src\test\java\week4\a1\FoundationModuleTest.java

# Chạy điểm chạy ghép A1
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a1-classes week4.a1.FoundationModule

# Chạy riêng hai bài mở rộng và cả 4 bộ kiểm tra
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a1-classes week4.monday.TwoSmallestDistinct
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a1-classes week4.tuesday.ArrayRightRotator
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a1-classes week4.a1.FoundationModuleTest
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a1-classes week4.monday.SecondLargestDistinctTest
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a1-classes week4.monday.TwoSmallestDistinctTest
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" -cp Stage1\target\week4-a1-classes week4.tuesday.ArrayRightRotatorTest
```

### Linux / macOS (Bash)

```bash
mkdir -p Stage1/target/week4-a1-classes
javac -encoding UTF-8 -d Stage1/target/week4-a1-classes \
  Stage1/src/main/java/week4/monday/*.java \
  Stage1/src/main/java/week4/tuesday/*.java \
  Stage1/src/main/java/week4/a1/FoundationModule.java \
  Stage1/src/test/java/week4/monday/*.java \
  Stage1/src/test/java/week4/tuesday/*.java \
  Stage1/src/test/java/week4/a1/FoundationModuleTest.java

java -cp Stage1/target/week4-a1-classes week4.a1.FoundationModule
java -cp Stage1/target/week4-a1-classes week4.monday.TwoSmallestDistinct
java -cp Stage1/target/week4-a1-classes week4.tuesday.ArrayRightRotator
java -cp Stage1/target/week4-a1-classes week4.a1.FoundationModuleTest
java -cp Stage1/target/week4-a1-classes week4.monday.SecondLargestDistinctTest
java -cp Stage1/target/week4-a1-classes week4.monday.TwoSmallestDistinctTest
java -cp Stage1/target/week4-a1-classes week4.tuesday.ArrayRightRotatorTest
```

---

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu nguyên văn `stdout` thực tế của `FoundationModule`, hai bài mở rộng chạy riêng và toàn bộ 4 bộ kiểm tra hợp đồng.

| Bài mở rộng | Ca chạy chính | Kết quả mong đợi và thực nhận |
| --- | --- | --- |
| **Mở rộng 1** (`TwoSmallestDistinct`) | `[2, 2]`, `[-3, -1, 0]`, `[0, -1, -3]`, `[]`, `[7]`, `[Integer.MAX_VALUE, 0]`, `[Integer.MIN_VALUE, Integer.MAX_VALUE]` | Trùng/rỗng/1 phần tử trả `không có`; mảng âm trả `-3, -1`; biên `int` trả `0, 2147483647` và `-2147483648, 2147483647` |
| **Mở rộng 2** (`ArrayRightRotator.rotateRightInPlace`) | `[1, 2, 3, 4, 5]` với `k = 0, 2, 5, 7`, mảng rỗng `[]` với `k = 8`, từ chối `k = -1` | Khớp 100% với bản mảng phụ (`[1,2,3,4,5]`, `[4,5,1,2,3]`, `[1,2,3,4,5]`, `[4,5,1,2,3]`, `[]`), chạy tại chỗ `O(1)` bộ nhớ phụ và từ chối `k < 0` |

A1 tuần 4 hoàn tất theo phạm vi hai bài nền tảng và hai bài mở rộng tương ứng.

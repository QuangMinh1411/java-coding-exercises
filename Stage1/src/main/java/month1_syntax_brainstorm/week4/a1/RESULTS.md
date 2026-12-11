# Kết quả nộp A1 tuần 4

Chạy ngày `2026-12-11` bằng JDK 25 (`javac 25.0.5.1`), sau khi biên dịch theo [README.md](README.md).

## Điểm chạy chung (`FoundationModule`)

Mã thoát `0`, `stderr` rỗng.

```powershell
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a1-classes week4.a1.FoundationModule
```

```text
=== A1.1: Số lớn thứ hai phân biệt (SecondLargestDistinct) ===
[5, 5, 3] -> 3
[-1, -2, -2] -> -2
[7, 7] -> không có
[] -> không có
[-2147483648, 0] -> -2147483648
[-2147483648, 2147483647] -> -2147483648
=== A1.2: Xoay phải mảng k bước – mảng phụ (ArrayRightRotator.rotateRight) ===
[1, 2, 3, 4, 5], k=0 -> [1, 2, 3, 4, 5]
[1, 2, 3, 4, 5], k=2 -> [4, 5, 1, 2, 3]
[1, 2, 3, 4, 5], k=5 -> [1, 2, 3, 4, 5]
[1, 2, 3, 4, 5], k=7 -> [4, 5, 1, 2, 3]
[], k=8 -> []
[1, 2, 3, 4, 5], k=-1 -> Từ chối: Số bước xoay k phải >= 0, nhận được: -1
=== Mở rộng 1: Hai số nhỏ nhất phân biệt (TwoSmallestDistinct) ===
[2, 2] -> không có
[-3, -1, 0] -> -3, -1
[0, -1, -3] -> -3, -1
[] -> không có
[7] -> không có
[2147483647, 0] -> 0, 2147483647
[-2147483648, 2147483647] -> -2147483648, 2147483647
=== Mở rộng 2: Xoay phải mảng tại chỗ – đảo 3 lần O(1) (ArrayRightRotator.rotateRightInPlace) ===
[1, 2, 3, 4, 5], k=0 -> mảng phụ: [1, 2, 3, 4, 5] | đảo 3 lần: [1, 2, 3, 4, 5]
[1, 2, 3, 4, 5], k=2 -> mảng phụ: [4, 5, 1, 2, 3] | đảo 3 lần: [4, 5, 1, 2, 3]
[1, 2, 3, 4, 5], k=5 -> mảng phụ: [1, 2, 3, 4, 5] | đảo 3 lần: [1, 2, 3, 4, 5]
[1, 2, 3, 4, 5], k=7 -> mảng phụ: [4, 5, 1, 2, 3] | đảo 3 lần: [4, 5, 1, 2, 3]
[], k=8 -> mảng phụ: [] | đảo 3 lần: []
Tích hợp xoay + phân tích: [5, 5, 3, -1, -2] (k=2) -> xoay=[-1, -2, 5, 5, 3], lớn thứ hai=3, hai nhỏ nhất=-2, -1
```

---

## Hai bài mở rộng chạy riêng

### Mở rộng 1 — `TwoSmallestDistinct` (Hai số nhỏ nhất phân biệt)

Mã thoát `0`, `stderr` rỗng.

```powershell
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a1-classes week4.monday.TwoSmallestDistinct
```

```text
[2, 2] -> không có
[-3, -1, 0] -> -3, -1
[0, -1, -3] -> -3, -1
[] -> không có
[7] -> không có
[2147483647] -> không có
[2147483647, 2147483647] -> không có
[2147483647, 0] -> 0, 2147483647
[0, 2147483647] -> 0, 2147483647
[-2147483648, 2147483647] -> -2147483648, 2147483647
```

### Mở rộng 2 — `ArrayRightRotator` (Đối chiếu bản mảng phụ & bản đảo 3 lần tại chỗ `O(1)`)

Mã thoát `0`, `stderr` rỗng.

```powershell
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a1-classes week4.tuesday.ArrayRightRotator
```

```text
[1, 2, 3, 4, 5], k=0 -> mảng phụ: [1, 2, 3, 4, 5] | đảo 3 lần: [1, 2, 3, 4, 5]
[1, 2, 3, 4, 5], k=2 -> mảng phụ: [4, 5, 1, 2, 3] | đảo 3 lần: [4, 5, 1, 2, 3]
[1, 2, 3, 4, 5], k=5 -> mảng phụ: [1, 2, 3, 4, 5] | đảo 3 lần: [1, 2, 3, 4, 5]
[1, 2, 3, 4, 5], k=7 -> mảng phụ: [4, 5, 1, 2, 3] | đảo 3 lần: [4, 5, 1, 2, 3]
[], k=8 -> mảng phụ: [] | đảo 3 lần: []
k=-1 -> Từ chối: Số bước xoay k phải >= 0, nhận được: -1
```

---

## Chạy lại các kiểm tra hợp đồng

Cả 4 chương trình kiểm tra kết thúc với mã thoát `0` và `stderr` rỗng.

### 1. `week4.a1.FoundationModuleTest`

```text
PASS: findSecondLargestDistinct([5, 5, 3]) == 3
PASS: formatSecondLargestDistinct([5, 5, 3])
PASS: findSecondLargestDistinct không thay đổi mảng gốc
PASS: findSecondLargestDistinct với mảng toàn âm trùng [-1, -2, -2]
PASS: findSecondLargestDistinct với Integer.MIN_VALUE và 0
PASS: formatSecondLargestDistinct với mảng toàn trùng [7, 7]
PASS: formatSecondLargestDistinct với mảng rỗng []
PASS: từ chối đầu vào sai (Mảng không được null.)
PASS: từ chối đầu vào sai (Mảng không được null.)
PASS: rotateRightCopy([1, 2, 3, 4, 5], 2) == [4, 5, 1, 2, 3]
PASS: rotateRightCopy không thay đổi mảng gốc
PASS: rotateRightCopy với k=0 trả mảng mới độc lập
PASS: rotateRightCopy với k > length (k=7)
PASS: rotateRightCopy với k = Integer.MAX_VALUE
PASS: rotateRightCopy với mảng rỗng và k=8
PASS: từ chối đầu vào sai (Số bước xoay k phải >= 0, nhận được: -1)
PASS: từ chối đầu vào sai (Mảng không được null.)
PASS: findTwoSmallestDistinct([0, -1, -3]) == (-3, -1)
PASS: formatTwoSmallestDistinct([0, -1, -3])
PASS: findTwoSmallestDistinct không thay đổi mảng gốc
PASS: findTwoSmallestDistinct với Integer.MAX_VALUE và 0
PASS: formatTwoSmallestDistinct với [2, 2] trả không có
PASS: formatTwoSmallestDistinct với mảng rỗng [] trả không có
PASS: từ chối đầu vào sai (Mảng không được null.)
PASS: rotateRightInPlace([1, 2, 3, 4, 5], 7) đổi trực tiếp thành [4, 5, 1, 2, 3]
PASS: rotateRightInPlace([], 5) giữ nguyên []
PASS: formatRightRotation đối chiếu mảng phụ và đảo 3 lần, giữ nguyên mảng gốc
PASS: từ chối đầu vào sai (Số bước xoay k phải >= 0, nhận được: -2)
PASS: từ chối đầu vào sai (Mảng không được null.)
PASS: formatRotateAndAnalyze ghép xoay + lớn thứ hai + hai nhỏ nhất
PASS: formatRotateAndAnalyze giữ nguyên mảng đầu vào
PASS: từ chối đầu vào sai (Số bước xoay k phải >= 0, nhận được: -1)
Results: 32 passed, 0 failed
```

### 2. `week4.monday.SecondLargestDistinctTest`

```text
PASS: 22 ca kiểm thử mảng hợp lệ (gồm MIN_VALUE) và 2 ca từ chối null.
```

### 3. `week4.monday.TwoSmallestDistinctTest`

```text
PASS: 20 ca kiểm thử mảng hợp lệ (gồm MAX_VALUE/MIN_VALUE) và 2 ca từ chối null.
```

### 4. `week4.tuesday.ArrayRightRotatorTest`

```text
PASS: 14 ca xoay hợp lệ (cả mảng phụ & đảo 3 lần) và 16 ca từ chối k âm/null.
```

A1 tuần 4 đạt trọn vẹn trên hai bài gốc (`SecondLargestDistinct`, `ArrayRightRotator.rotateRight`) và hai bài mở rộng (`TwoSmallestDistinct`, `ArrayRightRotator.rotateRightInPlace`) tại điểm chạy chung `FoundationModule`.

# Kết quả A4 tuần 4 & Tổng hợp chạy lại cuối Chặng 1

Chạy ngày `2026-12-11` bằng `javac 25.0.5.1` trên toàn bộ mã nguồn và kiểm thử Tuần 4 theo hướng dẫn tại [README.md](README.md) và [README menu](../saturday/README.md).

---

## 1. Bộ kiểm thử Mini Project (`Stage1UtilityMenuTest` – 18/18 ca đầu-cuối)

```powershell
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-all-classes week4.saturday.Stage1UtilityMenuTest
```

Mã thoát: `0`, `stderr` rỗng.

```text
PASS: Ca 1 - Số học isPrime: chia miền (âm, 0, 1, 2, hợp số 49, Integer.MAX_VALUE) rồi thoát 0
PASS: Ca 2 - Số học GCD/LCM: chia miền dương (1 dòng), có 0 (2 dòng) và (0, 0)
PASS: Ca 3 - Số học GCD/LCM: từ chối số âm và xử lý tràn LCM không làm dừng menu
PASS: Ca 4 - Số học tổng số chẵn 1..n: chia miền (âm bị từ chối, 0, 1, lẻ 9, chẵn 10, lớn 1000000)
PASS: Ca 5 - Mảng thống kê: mảng dương, toàn số âm, 1 phần tử và biên Integer.MIN/MAX
PASS: Ca 6 - Mảng thống kê: từ chối rỗng, chấp nhận toàn trùng, từ chối dấu phẩy/chữ/tràn int
PASS: Ca 7 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: trùng, toàn số âm và biên int
PASS: Ca 8 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: rỗng, 1 phần tử và toàn phần tử trùng
PASS: Ca 9 - Mảng xoay phải k bước: chia miền k (0, = length, > length, âm bị từ chối) và mảng rỗng
PASS: Ca 10 - Mảng chỉ số đầu tiên của phần tử lớn nhất: rỗng, trùng cực đại, toàn âm trùng
PASS: Ca 11 - Chuỗi chuẩn hóa khoảng trắng & đếm từ: nhiều khoảng trắng/tab, chuỗi rỗng và toàn khoảng trắng
PASS: Ca 12 - Chuỗi giới hạn n từ: chia miền n (0, nhỏ hơn, lớn hơn số từ, âm bị từ chối) và chuỗi rỗng
PASS: Ca 13 - Chuỗi phân tích ASCII: palindrome hợp lệ, chuỗi rỗng, có dấu câu và từ chối ngoài ASCII
PASS: Ca 14 - Nhập sai lựa chọn menu liên tiếp (chữ, vượt miền, âm, rỗng, tràn int) rồi khôi phục và thoát 0
PASS: Ca 15 - Điều khiển sai -> HELP -> chạy chuỗi không vướng newline -> EXIT (không phân biệt hoa/thường)
PASS: Ca 16 - Thiếu dữ liệu đột ngột (EOF giữa thao tác mảng) thoát an toàn với mã 0 và stderr rỗng
PASS: Ca 17 (Lỗi bổ sung 1) - Tham số sai định dạng trên cả 3 nhóm (số thực, dư token, dòng trống, tràn int k, chữ n) rồi phục hồi hợp lệ
PASS: Ca 18 (Lỗi bổ sung 2) - Thiếu dữ liệu đột ngột (EOF) ở bước 2 của thao tác xoay phải mảng (đã nhập mảng nhưng thiếu k)
Đạt 18/18 ca đầu-cuối (16 ca chính + 2 ca đầu vào lỗi bổ sung), kiểm thử đơn vị bộ parse và bất biến mảng.
```

---

## 2. Nhật ký thực chạy 2 ca đầu vào lỗi bổ sung (Ca 17 – Ca 18)

### Ca 17 (Lỗi bổ sung 1) – Tham số sai định dạng trên cả 3 nhóm rồi phục hồi hợp lệ

`stdin`:

```text
1
3.14
1
10 20
2

2
1 2 3
2
48
xyz
6
1 2 3
2147483648
9
Java Stage 1
hai
2
24 36
0
```

Các dòng lỗi và kết quả phục hồi thực nhận trên `stdout` (bản đầy đủ gồm 9 lần hiển thị menu nằm tại [input-output.md](../saturday/input-output.md)):

```text
Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: "3.14".
Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: "10 20".
Lỗi: Cần nhập hai số nguyên long a và b (không được để trống).
Lỗi: Cần nhập đúng hai số nguyên long a và b.
Lỗi: Giá trị không phải số nguyên long hợp lệ cho b: "xyz".
Lỗi: Giá trị không phải số nguyên int hợp lệ cho k: "2147483648".
Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: "hai".
Kết quả gcd(24, 36) = 12
Kết quả lcm(24, 36) = 72
Kết thúc chương trình.
```

Mã thoát: `0`, `stderr` rỗng, menu xuất hiện `9` lần, đúng `7` thông báo `Lỗi:`.

### Ca 18 (Lỗi bổ sung 2) – Thiếu dữ liệu đột ngột (EOF) ở bước 2 của thao tác xoay phải mảng

`stdin`:

```text
6
1 2 3 4
```

`stdout` nguyên văn:

```text
=== MENU TIỆN ÍCH STAGE 1 (SỐ HỌC - MẢNG - CHUỖI) ===
[Nhóm 1: Số học]
  1. Kiểm tra số nguyên tố (isPrime)
  2. Tìm ƯCLN và BCNN (GCD / LCM)
  3. Tính tổng các số chẵn trong đoạn 1..n
[Nhóm 2: Mảng số nguyên]
  4. Thống kê mảng (min, max, avg, range)
  5. Tìm số lớn thứ hai và hai số nhỏ nhất phân biệt
  6. Xoay phải mảng k bước
  7. Tìm chỉ số đầu tiên của phần tử lớn nhất
[Nhóm 3: Chuỗi]
  8. Chuẩn hóa khoảng trắng và đếm từ
  9. Giới hạn chuỗi ở n từ đầu
 10. Phân tích chuỗi ASCII (đếm nguyên âm & palindrome)
[Điều khiển]
  help. Xem hướng dẫn và miền dữ liệu
  0 / exit. Thoát chương trình
Chọn chức năng (0-10, help, exit):
Nhập mảng số nguyên int (cách nhau bằng dấu cách, để trống cho mảng rỗng):
Nhập số bước xoay phải k (>= 0):
Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.
Kết thúc chương trình.
```

Mã thoát: `0`, `stderr` rỗng, menu xuất hiện `1` lần, đúng `1` thông báo `Lỗi:`.

---

## 3. Tổng hợp chạy lại toàn bộ 8 bộ kiểm thử Tuần 4 (cuối Chặng 1)

| Bộ kiểm thử | Kết quả thực chạy (`2026-12-11`) | Mã thoát | `stderr` |
| --- | --- | ---: | --- |
| `week4.monday.SecondLargestDistinctTest` | `PASS: 22 ca kiểm thử mảng hợp lệ (gồm MIN_VALUE) và 2 ca từ chối null.` | `0` | Rỗng |
| `week4.monday.TwoSmallestDistinctTest` | `PASS: 20 ca kiểm thử mảng hợp lệ (gồm MAX_VALUE/MIN_VALUE) và 2 ca từ chối null.` | `0` | Rỗng |
| `week4.tuesday.ArrayRightRotatorTest` | `PASS: 14 ca xoay hợp lệ (cả mảng phụ & đảo 3 lần) và 16 ca từ chối k âm/null.` | `0` | Rỗng |
| `week4.wednesday.WhitespaceNormalizerTest` | `PASS: 14 ca chuẩn hóa/đếm từ hợp lệ và 3 ca từ chối null.` | `0` | Rỗng |
| `week4.wednesday.WordLimiterTest` | `PASS: 16 ca giới hạn từ hợp lệ (gồm n=0, nhiều khoảng trắng) và 5 ca từ chối null/n âm.` | `0` | Rỗng |
| `week4.thursday.ConsoleMenuTest` | `PASS: 8 kịch bản kiểm thử vòng lặp menu (gồm x -> 99 -> hợp lệ -> 0 và sai -> help -> exit).` | `0` | Rỗng |
| `week4.friday.TimedPracticeTest` | `PASS: 7 ca sumEvenUpTo, 9 ca firstIndexOfMax và 3 ca từ chối đầu vào không hợp lệ.` | `0` | Rỗng |
| `week4.saturday.Stage1UtilityMenuTest` | `Đạt 18/18 ca đầu-cuối (16 ca chính + 2 ca đầu vào lỗi bổ sung), kiểm thử đơn vị bộ parse và bất biến mảng.` | `0` | Rỗng |

Tất cả **8/8 bộ kiểm thử Tuần 4** đều đạt với mã thoát `0` và `stderr` rỗng.

# Nhật ký input/output thực tế – 18 ca kiểm thử Stage 1 (Tuần 4 – Thứ Bảy & Mốc A4)

Hồ sơ mốc A4 và chốt Mini Project cuối Chặng 1 nằm tại [README A4](../a4/README.md) và [kết quả chạy lại A4](../a4/RESULTS.md).

Kiểm tra ngày 2026-12-11 bằng `javac 25.0.5.1` trên lớp [Stage1UtilityMenu.java](Stage1UtilityMenu.java) thông qua [Stage1UtilityMenuTest.java](../../../../test/java/week4/saturday/Stage1UtilityMenuTest.java): đạt **18/18 ca đầu-cuối** (16 ca chính + 2 ca đầu vào lỗi bổ sung Ca 17–18), mã thoát `0`, `stderr` rỗng, kèm kiểm thử đơn vị bộ parse, bất biến mảng và các phiên biên (thoát ngay `0`, EOF ngay ở menu, tham số GCD/LCM sai).

Input và stdout được ghi tách biệt: khi truyền input qua luồng chuẩn (pipe), stdout không lặp lại các dòng người dùng nhập. Dòng trống trong khối Input biểu thị nhấn Enter trực tiếp (chuỗi rỗng / mảng rỗng).

## Ca 1 - Số học isPrime: chia miền (âm, 0, 1, 2, hợp số 49, Integer.MAX_VALUE) rồi thoát 0

### Input
```text
1
-7
1
0
1
1
1
2
1
49
1
2147483647
0
```

### Output (stdout thực tế)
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Kết quả isPrime(-7) = false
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Kết quả isPrime(0) = false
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Kết quả isPrime(1) = false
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Kết quả isPrime(2) = true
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Kết quả isPrime(49) = false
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Kết quả isPrime(2147483647) = true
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
Kết thúc chương trình.
```

## Ca 2 - Số học GCD/LCM: chia miền dương (1 dòng), có 0 (2 dòng) và (0, 0)

### Input
```text
2
48 18
2
0
15
2
0 0
0
```

### Output (stdout thực tế)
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Kết quả gcd(48, 18) = 6
Kết quả lcm(48, 18) = 144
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Nhập số nguyên long thứ hai b (>= 0): 
Kết quả gcd(0, 15) = 15
Kết quả lcm(0, 15) = 0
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Kết quả gcd(0, 0) = 0
Kết quả lcm(0, 0) = 0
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
Kết thúc chương trình.
```

## Ca 3 - Số học GCD/LCM: từ chối số âm và xử lý tràn LCM không làm dừng menu

### Input
```text
2
-4 6
2
3000000000 4000000001
0
```

### Output (stdout thực tế)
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Lỗi: a và b phải là số không âm.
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Kết quả gcd(3000000000, 4000000001) = 1
Lỗi: BCNN lcm(3000000000, 4000000001) vượt quá Long.MAX_VALUE.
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
Kết thúc chương trình.
```

## Ca 4 - Số học tổng số chẵn 1..n: chia miền (âm bị từ chối, 0, 1, lẻ 9, chẵn 10, lớn 1000000)

### Input
```text
3
-5
3
0
3
1
3
9
3
10
3
1000000
0
```

### Output (stdout thực tế)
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
Nhập số nguyên không âm n (>= 0) để tính tổng số chẵn 1..n:
Lỗi: n phải >= 0, nhận được: -5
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
Nhập số nguyên không âm n (>= 0) để tính tổng số chẵn 1..n:
Tổng các số chẵn trong đoạn 1..0 = 0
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
Nhập số nguyên không âm n (>= 0) để tính tổng số chẵn 1..n:
Tổng các số chẵn trong đoạn 1..1 = 0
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
Nhập số nguyên không âm n (>= 0) để tính tổng số chẵn 1..n:
Tổng các số chẵn trong đoạn 1..9 = 20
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
Nhập số nguyên không âm n (>= 0) để tính tổng số chẵn 1..n:
Tổng các số chẵn trong đoạn 1..10 = 30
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
Nhập số nguyên không âm n (>= 0) để tính tổng số chẵn 1..n:
Tổng các số chẵn trong đoạn 1..1000000 = 250000500000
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
Kết thúc chương trình.
```

## Ca 5 - Mảng thống kê: mảng dương, toàn số âm, 1 phần tử và biên Integer.MIN/MAX

### Input
```text
4
2 4 6
4
  -3   -8  -1  
4
-5
4
-2147483648 2147483647
0
```

### Output (stdout thực tế)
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Thống kê mảng [2, 4, 6] -> min = 2, max = 6, avg = 4.0, range = 4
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Thống kê mảng [-3, -8, -1] -> min = -8, max = -1, avg = -4.0, range = 7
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Thống kê mảng [-5] -> min = -5, max = -5, avg = -5.0, range = 0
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Thống kê mảng [-2147483648, 2147483647] -> min = -2147483648, max = 2147483647, avg = -0.5, range = 4294967295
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
Kết thúc chương trình.
```

## Ca 6 - Mảng thống kê: từ chối rỗng, chấp nhận toàn trùng, từ chối dấu phẩy/chữ/tràn int

### Input
```text
4

4
4 4 4
4
1,2,3
4
1 abc 3
4
2147483648
0
```

### Output (stdout thực tế)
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Lỗi: Mảng phải có ít nhất một phần tử.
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Thống kê mảng [4, 4, 4] -> min = 4, max = 4, avg = 4.0, range = 0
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: "1,2,3".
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: "abc".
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: "2147483648".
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
Kết thúc chương trình.
```

## Ca 7 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: trùng, toàn số âm và biên int

### Input
```text
5
5 5 3
5
-1 -2 -2
5
-2147483648 0 2147483647
0
```

### Output (stdout thực tế)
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
Mảng [5, 5, 3] -> lớn thứ hai phân biệt: 3 | hai nhỏ nhất phân biệt: 3, 5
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
Mảng [-1, -2, -2] -> lớn thứ hai phân biệt: -2 | hai nhỏ nhất phân biệt: -2, -1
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
Mảng [-2147483648, 0, 2147483647] -> lớn thứ hai phân biệt: 0 | hai nhỏ nhất phân biệt: -2147483648, 0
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
Kết thúc chương trình.
```

## Ca 8 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: rỗng, 1 phần tử và toàn phần tử trùng

### Input
```text
5

5
7
5
7 7 7
0
```

### Output (stdout thực tế)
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
Mảng [] -> lớn thứ hai phân biệt: không có | hai nhỏ nhất phân biệt: không có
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
Mảng [7] -> lớn thứ hai phân biệt: không có | hai nhỏ nhất phân biệt: không có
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
Mảng [7, 7, 7] -> lớn thứ hai phân biệt: không có | hai nhỏ nhất phân biệt: không có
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
Kết thúc chương trình.
```

## Ca 9 - Mảng xoay phải k bước: chia miền k (0, = length, > length, âm bị từ chối) và mảng rỗng

### Input
```text
6
1 2 3 4 5
0
6
1 2 3 4 5
5
6
1 2 3 4 5
7
6
1 2 3 4 5
-2
6

4
0
```

### Output (stdout thực tế)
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
Mảng sau khi xoay phải 0 bước: [1, 2, 3, 4, 5]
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
Mảng sau khi xoay phải 5 bước: [1, 2, 3, 4, 5]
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
Mảng sau khi xoay phải 7 bước: [4, 5, 1, 2, 3]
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
Lỗi: Số bước xoay k phải >= 0, nhận được: -2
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
Mảng sau khi xoay phải 4 bước: []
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
Kết thúc chương trình.
```

## Ca 10 - Mảng chỉ số đầu tiên của phần tử lớn nhất: rỗng, trùng cực đại, toàn âm trùng

### Input
```text
7

7
3 9 9
7
-10 -2 -2 -5
7
9 9 9
0
```

### Output (stdout thực tế)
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
Chỉ số đầu tiên của phần tử lớn nhất: -1 (mảng rỗng)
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
Chỉ số đầu tiên của phần tử lớn nhất trong [3, 9, 9]: 1 (giá trị = 9)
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
Chỉ số đầu tiên của phần tử lớn nhất trong [-10, -2, -2, -5]: 1 (giá trị = -2)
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
Chỉ số đầu tiên của phần tử lớn nhất trong [9, 9, 9]: 0 (giá trị = 9)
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
Kết thúc chương trình.
```

## Ca 11 - Chuỗi chuẩn hóa khoảng trắng & đếm từ: nhiều khoảng trắng/tab, chuỗi rỗng và toàn khoảng trắng

### Input
```text
8
  Java	  is   fun  
8

8
   	   
0
```

### Output (stdout thực tế)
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
Nhập chuỗi cần chuẩn hóa khoảng trắng:
Chuỗi chuẩn hóa: 'Java is fun' (3 từ)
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
Nhập chuỗi cần chuẩn hóa khoảng trắng:
Chuỗi chuẩn hóa: '' (0 từ)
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
Nhập chuỗi cần chuẩn hóa khoảng trắng:
Chuỗi chuẩn hóa: '' (0 từ)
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
Kết thúc chương trình.
```

## Ca 12 - Chuỗi giới hạn n từ: chia miền n (0, nhỏ hơn, lớn hơn số từ, âm bị từ chối) và chuỗi rỗng

### Input
```text
9
  one   two  three  four 
0
9
  one   two  three  four 
2
9
  one   two  three  four 
10
9
  one   two  three  four 
-1
9

3
0
```

### Output (stdout thực tế)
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
Nhập chuỗi cần giới hạn từ:
Nhập số từ tối đa n (>= 0):
Kết quả giới hạn 0 từ: ''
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
Nhập chuỗi cần giới hạn từ:
Nhập số từ tối đa n (>= 0):
Kết quả giới hạn 2 từ: 'one two'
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
Nhập chuỗi cần giới hạn từ:
Nhập số từ tối đa n (>= 0):
Kết quả giới hạn 10 từ: 'one two three four'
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
Nhập chuỗi cần giới hạn từ:
Nhập số từ tối đa n (>= 0):
Lỗi: Số từ tối đa n phải >= 0, nhận được: -1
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
Nhập chuỗi cần giới hạn từ:
Nhập số từ tối đa n (>= 0):
Kết quả giới hạn 3 từ: ''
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
Kết thúc chương trình.
```

## Ca 13 - Chuỗi phân tích ASCII: palindrome hợp lệ, chuỗi rỗng, có dấu câu và từ chối ngoài ASCII

### Input
```text
10
Never odd or even
10

10
! a
10
Tiếng Việt
0
```

### Output (stdout thực tế)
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
Nhập chuỗi ASCII (mã 0..127) để đếm nguyên âm và kiểm tra palindrome:
Phân tích ASCII "Never odd or even" -> nguyên âm: 6, palindrome: true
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
Nhập chuỗi ASCII (mã 0..127) để đếm nguyên âm và kiểm tra palindrome:
Phân tích ASCII "" -> nguyên âm: 0, palindrome: true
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
Nhập chuỗi ASCII (mã 0..127) để đếm nguyên âm và kiểm tra palindrome:
Phân tích ASCII "! a" -> nguyên âm: 1, palindrome: false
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
Nhập chuỗi ASCII (mã 0..127) để đếm nguyên âm và kiểm tra palindrome:
Lỗi: Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127).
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
Kết thúc chương trình.
```

## Ca 14 - Nhập sai lựa chọn menu liên tiếp (chữ, vượt miền, âm, rỗng, tràn int) rồi khôi phục và thoát 0

### Input
```text
x
99
-1

999999999999
  1  
29
 0 
```

### Output (stdout thực tế)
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
Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: "x". Hãy nhập số 0-10, "help" hoặc "exit".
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
Lỗi: Lựa chọn 99 không tồn tại. Hãy nhập số 0-10, "help" hoặc "exit".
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
Lỗi: Lựa chọn -1 không tồn tại. Hãy nhập số 0-10, "help" hoặc "exit".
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
Lỗi: Chưa nhập lựa chọn menu. Hãy nhập số 0-10, "help" hoặc "exit".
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
Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: "999999999999". Hãy nhập số 0-10, "help" hoặc "exit".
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Kết quả isPrime(29) = true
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
Kết thúc chương trình.
```

## Ca 15 - Điều khiển sai -> HELP -> chạy chuỗi không vướng newline -> EXIT (không phân biệt hoa/thường)

### Input
```text
sai
  HELP  
8
  Hello   Stage1  
  EXIT  
```

### Output (stdout thực tế)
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
Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: "sai". Hãy nhập số 0-10, "help" hoặc "exit".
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
--- HƯỚNG DẪN SỬ DỤNG MENU STAGE 1 ---
Quy ước chung: nhập từng dòng rồi nhấn Enter; mảng nhập trên 1 dòng cách nhau bằng dấu cách (dòng trống = []).
  1 (isPrime)       : int bất kỳ; n < 2 trả false.
  2 (GCD / LCM)     : 2 số long >= 0 (1 dòng hoặc 2 dòng); gcd(0,0)=0, lcm(0,0)=0; từ chối số âm.
  3 (Tổng số chẵn)  : int n >= 0; tính tổng số chẵn trong [1, n] bằng long.
  4 (Thống kê mảng) : mảng int >= 1 phần tử (từ chối mảng rỗng); không đổi mảng gốc.
  5 (Phân biệt)     : mảng int (cho phép rỗng); trả "không có" nếu < 2 giá trị phân biệt.
  6 (Xoay phải)     : mảng int (cho phép rỗng) và k >= 0; áp dụng k % length.
  7 (Max đầu tiên)  : mảng int (cho phép rỗng -> -1); giữ chỉ số đầu khi trùng cực đại.
  8 (Chuẩn hóa)     : chuỗi bất kỳ (cho phép rỗng); gom khoảng trắng ASCII và đếm từ.
  9 (Giới hạn từ)   : chuỗi bất kỳ và n >= 0; giữ tối đa n từ đầu.
 10 (ASCII)         : chuỗi ASCII (mã 0..127); đếm a/e/i/o/u và kiểm tra palindrome.
  help              : xem lại hướng dẫn này.
  0 / exit          : thoát chương trình an toàn.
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
Nhập chuỗi cần chuẩn hóa khoảng trắng:
Chuỗi chuẩn hóa: 'Hello Stage1' (2 từ)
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
Kết thúc chương trình.
```

## Ca 16 - Thiếu dữ liệu đột ngột (EOF giữa thao tác mảng) thoát an toàn với mã 0 và stderr rỗng

### Input
```text
4
```

### Output (stdout thực tế)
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
Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):
Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.
Kết thúc chương trình.
```

## Ca 17 (Lỗi bổ sung 1) - Tham số sai định dạng trên cả 3 nhóm (số thực, dư token, dòng trống, tràn int k, chữ n) rồi phục hồi hợp lệ

### Input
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

### Output (stdout thực tế)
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: "3.14".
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
Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: "10 20".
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Lỗi: Cần nhập hai số nguyên long a và b (không được để trống).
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Lỗi: Cần nhập đúng hai số nguyên long a và b.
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Nhập số nguyên long thứ hai b (>= 0): 
Lỗi: Giá trị không phải số nguyên long hợp lệ cho b: "xyz".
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
Lỗi: Giá trị không phải số nguyên int hợp lệ cho k: "2147483648".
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
Nhập chuỗi cần giới hạn từ:
Nhập số từ tối đa n (>= 0):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: "hai".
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
Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):
Kết quả gcd(24, 36) = 12
Kết quả lcm(24, 36) = 72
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
Kết thúc chương trình.
```

## Ca 18 (Lỗi bổ sung 2) - Thiếu dữ liệu đột ngột (EOF) ở bước 2 của thao tác xoay phải mảng (đã nhập mảng nhưng thiếu k)

### Input
```text
6
1 2 3 4
```

### Output (stdout thực tế)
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


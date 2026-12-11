# Kết quả A4 tuần 2

Chạy ngày 2026-11-29 bằng javac/java 25.0.2 sau khi biên dịch theo README.

## Bộ kiểm tra tích lũy

Đạt 8/8 ca cũ, 3/3 phiên chức năng và 2/2 ca lỗi Bài 2 D6, tổng 13/13.

Mã thoát 0, stderr rỗng.

```sh
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenuTest
```

```text
PASS: Cũ 1 - nhiệt độ rồi diện tích
PASS: Cũ 2 - nhiệt độ âm
PASS: Cũ 3 - 100 Celsius
PASS: Cũ 4 - kích thước thập phân
PASS: Cũ 5 - thoát ngay
PASS: Cũ 6 - lựa chọn ngoài menu
PASS: Cũ 7 - kích thước 0 rồi tính lại
PASS: Cũ 8 - kích thước âm
PASS: Phiên 1 - GCD
PASS: Phiên 2 - isPrime
PASS: Phiên 3 - thoát
PASS: Lỗi 1 - chữ thay lựa chọn
PASS: Lỗi 2 - GCD âm rồi tính lại
Đạt 13/13 ca: 8 ca tích lũy, 3 phiên chức năng và 2 ca nhập lỗi.
```

## Phiên 1 - GCD

```sh
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenu
```

stdin

```text
4
48 18
0
```

stdout

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Nhập a, b kiểu long từ 0 đến 9223372036854775807, gcd(0, 0) = 0:
gcd(48, 18) = 6
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Kết thúc chương trình.
```

Mã thoát 0, stderr rỗng, menu xuất hiện 2 lần.

## Phiên 2 - isPrime

```sh
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenu
```

stdin

```text
3
49
0
```

stdout

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Nhập n kiểu int (-2147483648 đến 2147483647), n < 2 cho kết quả false:
isPrime(49) = false
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Kết thúc chương trình.
```

Mã thoát 0, stderr rỗng, menu xuất hiện 2 lần.

## Phiên 3 - Thoát

```sh
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenu
```

stdin

```text
0
```

stdout

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Kết thúc chương trình.
```

Mã thoát 0, stderr rỗng, menu xuất hiện 1 lần.

## D6 lỗi 1 - Chữ ở menu

```sh
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenu
```

stdin

```text
abc
```

stdout

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Lỗi: Thiếu dữ liệu hoặc số nhập không đúng kiểu/miền đã hướng dẫn.
Kết thúc chương trình.
```

Mã thoát 0, stderr rỗng, menu xuất hiện 1 lần.

## D6 lỗi 2 - GCD âm rồi nhập lại

```sh
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenu
```

stdin

```text
4
-48 18
4
48 18
0
```

stdout

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Nhập a, b kiểu long từ 0 đến 9223372036854775807, gcd(0, 0) = 0:
Lỗi: a và b phải là số không âm.
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Nhập a, b kiểu long từ 0 đến 9223372036854775807, gcd(0, 0) = 0:
gcd(48, 18) = 6
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
0. Thoát
Nhập lựa chọn:
Kết thúc chương trình.
```

Mã thoát 0, stderr rỗng, menu xuất hiện 3 lần.

## Chốt A4

A4 đạt theo rubric trong README, bao gồm hai ca lỗi và README Bài 2 D6.

Nhập chữ ở menu dẫn đến thông báo và kết thúc. Nhập GCD âm dẫn đến từ chối và cho chọn lại.

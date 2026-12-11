# Nhật ký input/output thực tế

Đã chạy lại để nộp A4 ngày 2026-11-22: cả 10 ca khớp toàn bộ stdout, stderr và mã thoát. Xem [kết quả A4](../a4/RESULTS.md) và [README kèm hai ca lỗi Bài 2 D6](../a4/README.md).

Kiểm tra lại mốc tuần 1 ngày 2026-11-21 bằng `javac 25.0.2`: 8/8 ca ban đầu khớp toàn bộ stdout đã lưu, mã thoát `0`; thêm 2 ca nhập lỗi tái hiện `InputMismatchException`, mã thoát `1`. Tổng cộng 10 ca. Hai ca mới ghi nhận giới hạn, không được tính là phục hồi nhập sai thành công.

Input, stdout và stderr được lưu riêng: khi truyền input tự động, stdout không lặp lại các số đã nhập.

## 1. Demo liên tục theo yêu cầu

Input:

```text
1
0
2
3 4
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập nhiệt độ Celsius (có thể âm):
Kết quả: 0.0 °C = 32.0 °F
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
Diện tích hình chữ nhật: 12.0
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 2. Nhiệt độ âm

Input:

```text
1
-40
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập nhiệt độ Celsius (có thể âm):
Kết quả: -40.0 °C = -40.0 °F
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 3. Nhiệt độ 100 Celsius

Input:

```text
1
100
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập nhiệt độ Celsius (có thể âm):
Kết quả: 100.0 °C = 212.0 °F
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 4. Kích thước thập phân, nhập khác dòng

Input:

```text
2
2.5
4
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
Diện tích hình chữ nhật: 10.0
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 5. Thoát ngay

Input:

```text
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 6. Lựa chọn ngoài menu rồi chọn lại

Input:

```text
9
1
0
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Lựa chọn không hợp lệ. Hãy chọn 1, 2 hoặc 0.
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập nhiệt độ Celsius (có thể âm):
Kết quả: 0.0 °C = 32.0 °F
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 7. Kích thước bằng 0 rồi tính lại

Input:

```text
2
0 4
2
3 4
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
Lỗi: Chiều dài và chiều rộng phải lớn hơn 0.
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
Diện tích hình chữ nhật: 12.0
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 8. Kích thước âm

Input:

```text
2
3 -1
0
```

Output thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
Lỗi: Chiều dài và chiều rộng phải lớn hơn 0.
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

Kết quả kiểm tra: PASS; mã thoát `0`.

## 9. Chữ thay cho lựa chọn menu

Input:

```text
abc
```

Stdout thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
```

Stderr thực tế:

```text
Exception in thread "main" java.util.InputMismatchException
	at java.base/java.util.Scanner.throwFor(Scanner.java:977)
	at java.base/java.util.Scanner.next(Scanner.java:1632)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2297)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2251)
	at week1.saturday.TemperatureAreaMenu.main(TemperatureAreaMenu.java:14)
```

Mã thoát: `1`. Đã tái hiện giới hạn xử lý nhập sai: chương trình dừng với `InputMismatchException`, chưa cho nhập lại. Đây không phải ca đạt tiêu chí phục hồi sau nhập sai.

## 10. Dấu phẩy thay cho khoảng trắng giữa hai kích thước

Input:

```text
2
3,4
```

Stdout thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
```

Stderr thực tế:

```text
Exception in thread "main" java.util.InputMismatchException
	at java.base/java.util.Scanner.throwFor(Scanner.java:977)
	at java.base/java.util.Scanner.next(Scanner.java:1632)
	at java.base/java.util.Scanner.nextDouble(Scanner.java:2603)
	at week1.saturday.TemperatureAreaMenu.main(TemperatureAreaMenu.java:25)
```

Mã thoát: `1`. Đã tái hiện giới hạn xử lý nhập sai: chương trình dừng với `InputMismatchException`, chưa cho nhập lại. Đây không phải ca đạt tiêu chí phục hồi sau nhập sai.

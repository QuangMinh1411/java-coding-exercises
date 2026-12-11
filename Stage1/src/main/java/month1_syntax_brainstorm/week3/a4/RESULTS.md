# Kết quả A4 tuần 3

Chạy ngày 2026-12-06 bằng `javac 25.0.2` sau khi biên dịch toàn bộ lớp nguồn và bộ kiểm tra theo [README.md](README.md).

## Bộ kiểm tra tổng hợp (10 ca chính + 2 ca lỗi D6 + bất biến mảng)

```sh
java -cp Stage1/target/week3-a4-classes week3.saturday.UtilityMenuTest
```

Mã thoát: `0`, `stderr` rỗng.

```text
PASS: Ca 1 - Min/max/avg mảng số nguyên dương
PASS: Ca 2 - Min/max/avg mảng số âm và nhiều khoảng trắng
PASS: Ca 3 - Min/max/avg mảng rỗng rồi nhập lại mảng 1 phần tử
PASS: Ca 4 - Đảo ngược mảng độ dài chẵn và lẻ
PASS: Ca 5 - Đảo ngược mảng rỗng và nhập sai cú pháp mảng (dấu phẩy)
PASS: Ca 6 - Đếm nguyên âm trên chuỗi ASCII và chuỗi rỗng
PASS: Ca 7 - Kiểm tra palindrome (hợp lệ, sai và có dấu câu)
PASS: Ca 8 - Từ chối chuỗi ngoài ASCII ở đếm nguyên âm và palindrome
PASS: Ca 9 - Phiên tổng hợp Tuần 1-2-3 (nhiệt độ, diện tích, isPrime, GCD, min/max/avg)
PASS: Ca 10 - Lựa chọn ngoài menu (chữ và số), palindrome chuỗi rỗng rồi thoát
PASS: D6 Lỗi 1 - Nhập chữ và tràn int trong mảng rồi nhập lại hợp lệ
PASS: D6 Lỗi 2 - Thiếu dữ liệu giữa chừng (EOF sau khi chọn chức năng mảng)
Đạt 12/12 ca (10 ca input/output + 2 ca lỗi Bài 2 D6), kiểm thử parseIntArray và bất biến mảng ngoài chức năng đảo.
```

## D6 Lỗi 1 - Chữ và tràn `int` trong mảng rồi nhập lại hợp lệ

```sh
java -cp Stage1/target/week3-a4-classes week3.saturday.UtilityMenu
```

stdin:

```text
5
1 abc 3
5
2147483648
5
-10 0 10
0
```

stdout:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
5. Tìm min, max và trung bình của mảng số nguyên
6. Đảo ngược mảng số nguyên
7. Đếm nguyên âm trong chuỗi ASCII
8. Kiểm tra chuỗi palindrome (ASCII)
0. Thoát
Nhập lựa chọn:
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (ví dụ: 2 4 6):
Lỗi: Phần tử không phải số nguyên int hợp lệ: "abc". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
5. Tìm min, max và trung bình của mảng số nguyên
6. Đảo ngược mảng số nguyên
7. Đếm nguyên âm trong chuỗi ASCII
8. Kiểm tra chuỗi palindrome (ASCII)
0. Thoát
Nhập lựa chọn:
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (ví dụ: 2 4 6):
Lỗi: Phần tử không phải số nguyên int hợp lệ: "2147483648". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
5. Tìm min, max và trung bình của mảng số nguyên
6. Đảo ngược mảng số nguyên
7. Đếm nguyên âm trong chuỗi ASCII
8. Kiểm tra chuỗi palindrome (ASCII)
0. Thoát
Nhập lựa chọn:
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (ví dụ: 2 4 6):
Mảng [-10, 0, 10] -> min = -10, max = 10, avg = 0.0
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
5. Tìm min, max và trung bình của mảng số nguyên
6. Đảo ngược mảng số nguyên
7. Đếm nguyên âm trong chuỗi ASCII
8. Kiểm tra chuỗi palindrome (ASCII)
0. Thoát
Nhập lựa chọn:
Kết thúc chương trình.
```

Mã thoát: `0`, `stderr` rỗng, menu xuất hiện 4 lần.

## D6 Lỗi 2 - Thiếu dữ liệu giữa chừng (EOF sau khi chọn chức năng mảng)

```sh
java -cp Stage1/target/week3-a4-classes week3.saturday.UtilityMenu
```

stdin:

```text
5
```

stdout:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
3. Kiểm tra số nguyên tố (isPrime)
4. Tìm ước chung lớn nhất (GCD)
5. Tìm min, max và trung bình của mảng số nguyên
6. Đảo ngược mảng số nguyên
7. Đếm nguyên âm trong chuỗi ASCII
8. Kiểm tra chuỗi palindrome (ASCII)
0. Thoát
Nhập lựa chọn:
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (ví dụ: 2 4 6):
Lỗi: Thiếu dữ liệu đầu vào trước khi kết thúc.
Kết thúc chương trình.
```

Mã thoát: `0`, `stderr` rỗng, menu xuất hiện 1 lần.

## Đối chiếu toàn bộ 12 ca trong nhật ký

Đã chạy riêng từng ca và đối chiếu tự động toàn bộ `stdout`, `stderr` và mã thoát với [input-output.md](../saturday/input-output.md).

| Ca | Nội dung | Điểm phủ yêu cầu | Mã thoát | Đối chiếu |
| --- | --- | --- | ---: | --- |
| 1 | Min/max/avg mảng dương | Mảng chuẩn | 0 | Khớp toàn bộ stdout và stderr |
| 2 | Min/max/avg mảng âm, nhiều khoảng trắng | **Số âm**, giữ nguyên mảng | 0 | Khớp toàn bộ stdout và stderr |
| 3 | Min/max/avg mảng rỗng rồi mảng 1 phần tử | **Mảng rỗng**, **1 phần tử**, **số âm** | 0 | Khớp toàn bộ stdout và stderr |
| 4 | Đảo ngược mảng chẵn và lẻ | Đảo mảng tại chỗ | 0 | Khớp toàn bộ stdout và stderr |
| 5 | Đảo mảng rỗng và sai dấu phẩy | **Mảng rỗng**, lỗi cú pháp | 0 | Khớp toàn bộ stdout và stderr |
| 6 | Đếm nguyên âm chuỗi ASCII và chuỗi rỗng | Đếm nguyên âm, **chuỗi trống** | 0 | Khớp toàn bộ stdout và stderr |
| 7 | Palindrome đúng, sai và có dấu câu | **Palindrome** | 0 | Khớp toàn bộ stdout và stderr |
| 8 | Chuỗi ngoài ASCII ở mục 7 và mục 8 | Kiểm tra miền ASCII | 0 | Khớp toàn bộ stdout và stderr |
| 9 | Phiên tổng hợp Tuần 1–2–3 | Kế thừa Tuần 1–2 + Tuần 3 | 0 | Khớp toàn bộ stdout và stderr |
| 10 | Ngoài menu (`abc`, `9`), palindrome `""` | **Chuỗi trống**, **palindrome** | 0 | Khớp toàn bộ stdout và stderr |
| 11 | D6 Lỗi 1 - Chữ và tràn `int` rồi nhập lại | **Bài 2 D6** (phục hồi lỗi nhập) | 0 | Khớp toàn bộ stdout và stderr |
| 12 | D6 Lỗi 2 - EOF sau khi chọn mục `5` | **Bài 2 D6** (xử lý thiếu dữ liệu) | 0 | Khớp toàn bộ stdout và stderr |

## Chốt A4

A4 tuần 3 đạt đầy đủ các tiêu chí trong [README.md](README.md): bổ sung min/max/avg, đảo mảng, đếm nguyên âm và palindrome; cú pháp nhập mảng đơn giản kèm ví dụ; 10 ca input/output phủ đủ mảng rỗng, 1 phần tử, âm, chuỗi trống và palindrome; xác minh bất biến mảng ngoài chức năng đảo; và 2 ca lỗi cùng README của Bài 2 buổi D6 (thứ Ba).

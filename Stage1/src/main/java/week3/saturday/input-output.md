# Nhật ký input/output thực tế - Tuần 3

Hồ sơ nộp A4 và phần bổ sung Bài 2 D6 (thứ Ba) được chốt trong [README A4](../a4/README.md) và [kết quả chạy lại A4](../a4/RESULTS.md).

Kiểm tra ngày 2026-12-06 bằng `javac 25.0.2` trên lớp [UtilityMenu.java](UtilityMenu.java) thông qua [UtilityMenuTest.java](../../../../test/java/week3/saturday/UtilityMenuTest.java): đạt **12/12 ca** (10 ca input/output chính + 2 ca lỗi Bài 2 D6), mã thoát `0`, `stderr` rỗng, và đúng một dòng `Kết thúc chương trình.` ở cuối mỗi phiên.

Input và stdout được ghi riêng: khi truyền input tự động qua luồng chuẩn, stdout không lặp lại các dòng người dùng đã nhập. Dòng trống trong khối input biểu thị nhấn Enter trực tiếp (chuỗi rỗng / mảng rỗng).

## 1. Min/max/avg mảng số nguyên dương

Input:

```text
5
2 4 6
0
```

Output thực tế:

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
Mảng [2, 4, 6] -> min = 2, max = 6, avg = 4.0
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 2. Min/max/avg mảng số âm và nhiều khoảng trắng

Input:

```text
5
  -3   -8  -1  
0
```

Output thực tế:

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
Mảng [-3, -8, -1] -> min = -8, max = -1, avg = -4.0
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 3. Min/max/avg mảng rỗng rồi nhập lại mảng 1 phần tử

Input:

```text
5

5
-5
0
```

Output thực tế:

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
Lỗi: Mảng phải có ít nhất một phần tử.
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
Mảng [-5] -> min = -5, max = -5, avg = -5.0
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 4. Đảo ngược mảng độ dài chẵn và lẻ

Input:

```text
6
1 2 3 4
6
10 20 30
0
```

Output thực tế:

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
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (để trống cho mảng rỗng, ví dụ: 1 2 3 4):
Mảng sau khi đảo: [4, 3, 2, 1]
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
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (để trống cho mảng rỗng, ví dụ: 1 2 3 4):
Mảng sau khi đảo: [30, 20, 10]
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 5. Đảo ngược mảng rỗng và nhập sai cú pháp mảng (dấu phẩy)

Input:

```text
6

6
1,2,3
0
```

Output thực tế:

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
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (để trống cho mảng rỗng, ví dụ: 1 2 3 4):
Mảng sau khi đảo: []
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
Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (để trống cho mảng rỗng, ví dụ: 1 2 3 4):
Lỗi: Phần tử không phải số nguyên int hợp lệ: "1,2,3". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 6. Đếm nguyên âm trên chuỗi ASCII và chuỗi rỗng

Input:

```text
7
Hello Java
7

0
```

Output thực tế:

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
Nhập chuỗi ASCII trên một dòng (đếm nguyên âm a, e, i, o, u không phân biệt hoa/thường):
Số nguyên âm trong "Hello Java": 4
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
Nhập chuỗi ASCII trên một dòng (đếm nguyên âm a, e, i, o, u không phân biệt hoa/thường):
Số nguyên âm trong "": 0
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 7. Kiểm tra palindrome (hợp lệ, sai và có dấu câu)

Input:

```text
8
Never odd or even
8
Java
8
! a
0
```

Output thực tế:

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
Nhập chuỗi ASCII trên một dòng (bỏ qua khoảng trắng, không phân biệt hoa/thường, giữ dấu câu):
isPalindrome("Never odd or even") = true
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
Nhập chuỗi ASCII trên một dòng (bỏ qua khoảng trắng, không phân biệt hoa/thường, giữ dấu câu):
isPalindrome("Java") = false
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
Nhập chuỗi ASCII trên một dòng (bỏ qua khoảng trắng, không phân biệt hoa/thường, giữ dấu câu):
isPalindrome("! a") = false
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 8. Từ chối chuỗi ngoài ASCII ở đếm nguyên âm và palindrome

Input:

```text
7
Tiếng Việt
8
Tiếng Việt
0
```

Output thực tế:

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
Nhập chuỗi ASCII trên một dòng (đếm nguyên âm a, e, i, o, u không phân biệt hoa/thường):
Lỗi: Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127).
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
Nhập chuỗi ASCII trên một dòng (bỏ qua khoảng trắng, không phân biệt hoa/thường, giữ dấu câu):
Lỗi: Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127).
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 9. Phiên tổng hợp Tuần 1–2–3 (nhiệt độ, diện tích, isPrime, GCD, min/max/avg)

Input:

```text
1
0
2
3 4
3
49
4
48 18
5
1 2 3 4
0
```

Output thực tế:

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
Nhập Celsius kiểu double, cho phép âm, dùng dấu chấm thập phân:
Kết quả: 0.0 °C = 32.0 °F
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
Nhập hai kích thước kiểu double > 0, cách nhau bằng khoảng trắng, dùng dấu chấm thập phân:
Diện tích hình chữ nhật: 12.0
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
Nhập n kiểu int (-2147483648 đến 2147483647), n < 2 cho kết quả false:
isPrime(49) = false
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
Nhập a, b kiểu long từ 0 đến 9223372036854775807, gcd(0, 0) = 0:
gcd(48, 18) = 6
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
Mảng [1, 2, 3, 4] -> min = 1, max = 4, avg = 2.5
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 10. Lựa chọn ngoài menu (chữ và số), palindrome chuỗi rỗng rồi thoát

Input:

```text
abc
9
8

0
```

Output thực tế:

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
Lựa chọn không hợp lệ. Hãy chọn 1, 2, 3, 4, 5, 6, 7, 8 hoặc 0.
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
Lựa chọn không hợp lệ. Hãy chọn 1, 2, 3, 4, 5, 6, 7, 8 hoặc 0.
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
Nhập chuỗi ASCII trên một dòng (bỏ qua khoảng trắng, không phân biệt hoa/thường, giữ dấu câu):
isPalindrome("") = true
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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 11. D6 Lỗi 1 - Nhập chữ và tràn `int` trong mảng rồi nhập lại hợp lệ

Input:

```text
5
1 abc 3
5
2147483648
5
-10 0 10
0
```

Output thực tế:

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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

## 12. D6 Lỗi 2 - Thiếu dữ liệu giữa chừng (EOF sau khi chọn chức năng mảng)

Input:

```text
5
```

Output thực tế:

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

Kết quả kiểm tra: PASS; mã thoát `0`; `stderr` rỗng.

# Kết quả nộp A1 tuần 2

Chạy ngày 2026-11-29 bằng JDK 25, sau khi biên dịch theo README.

## Điểm chạy chung

Đối chiếu toàn bộ stdout với dữ liệu mong đợi, gồm thứ tự bốn phần và đủ 10 dòng bảng nhân.

Mã thoát 0, stderr rỗng.

```sh
java -cp Stage1/target/week2-a1-classes week2.a1.FoundationModule
```

```text
=== A1.1: Tính tổng và giai thừa ===
sumToN(0) = 0
sumToN(10) = 55
factorial(0) = 1
factorial(5) = 120
=== A1.2: Bảng cửu chương và chữ số ===
7 × 1 = 7
7 × 2 = 14
7 × 3 = 21
7 × 4 = 28
7 × 5 = 35
7 × 6 = 42
7 × 7 = 49
7 × 8 = 56
7 × 9 = 63
7 × 10 = 70
digitCount(0) = 1
digitCount(1005) = 4
=== Mở rộng 1: Tổng chữ số ===
sumDigits(0) = 0
sumDigits(1002) = 3
=== Mở rộng 2: Đảo chữ số ===
reverse(1200) = 21
reverse(0) = 0
```

## Hai bài mở rộng chạy riêng

Mã thoát 0, stderr rỗng.

```sh
java -cp Stage1/target/week2-a1-classes week2.monday.SumOfDigits
```

```text
sumDigits(0) = 0
sumDigits(1002) = 3
```

Mã thoát 0, stderr rỗng.

```sh
java -cp Stage1/target/week2-a1-classes week2.tuesday.ReverseDigits
```

```text
reverse(1200) = 21
reverse(0) = 0
```

## Chạy lại các kiểm tra hợp đồng

Cả năm chương trình kiểm tra kết thúc với mã 0 và stderr rỗng.

```sh
java -cp Stage1/target/week2-a1-classes week2.monday.SumAndFactorialTest
```

```text
PASS: sumToN(0) = 0
PASS: sumToN(10) = 55
PASS: sumToN(4) = 10
PASS: sumToN(1_000_000) = 500000500000
PASS: factorial(0) = 1
PASS: factorial(5) = 120
PASS: factorial(4) = 24
PASS: factorial(20) = 2432902008176640000
PASS: sumToN(-1) bị từ chối
PASS: sumToN(1_000_001) bị từ chối
PASS: factorial(-1) bị từ chối
PASS: factorial(21) bị từ chối
Đạt toàn bộ 12 ca kiểm tra.
```

```sh
java -cp Stage1/target/week2-a1-classes week2.monday.SumOfDigitsTest
```

```text
PASS: sumDigits(0) = 0
PASS: sumDigits(1002) = 3
PASS: sumDigits(7) = 7
PASS: sumDigits(999) = 27
PASS: sumDigits(2147483647) = 46
PASS: sumDigits(-1) bị từ chối
Đạt toàn bộ 6 ca kiểm tra.
```

```sh
java -cp Stage1/target/week2-a1-classes week2.tuesday.MultiplicationTableTest
```

```text
Đạt toàn bộ 4 ca kiểm tra bảng nhân.
```

```sh
java -cp Stage1/target/week2-a1-classes week2.tuesday.DigitCountTest
```

```text
Đạt toàn bộ 10 ca kiểm tra digitCount.
```

```sh
java -cp Stage1/target/week2-a1-classes week2.tuesday.ReverseDigitsTest
```

```text
Đạt toàn bộ 10 ca kiểm tra đảo chữ số.
```

Tổng cộng 42/42 ca kiểm tra hợp đồng đạt.

A1 tuần 2 đạt trong phạm vi hai bài gốc và hai bài mở rộng được ghép ở điểm chạy chung.

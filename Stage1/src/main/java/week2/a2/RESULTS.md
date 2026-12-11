# Kết quả A2 tuần 2

Chạy ngày 2026-11-29 bằng JDK 25, sau khi biên dịch theo README.

Đạt 25/25 ca số nguyên tố có sẵn và 33/33 ca A2, tổng 58/58 lượt kiểm tra.

Module chung và phiên GCD có theo dõi cặp cũng được đối chiếu toàn bộ stdout với kết quả mong đợi.

## Điểm chạy chung

Mã thoát 0, stderr rỗng.

```sh
java -cp Stage1/target/week2-a2-classes week2.a2.BoundaryVariantsModule
```

```text
=== Số nguyên tố ===
isPrime(-1) = false
isPrime(0) = false
isPrime(1) = false
isPrime(2) = true
isPrime(9) = false
isPrime(25) = false
isPrime(29) = true
isPrime(49) = false
primesUpTo(10) = [2, 3, 5, 7]
=== Bài 2 thứ Tư: Đếm số nguyên tố trong đoạn ===
countPrimes(1, 10) = 4
countPrimes(5, 7) = 2
countPrimes(14, 16) = 0
=== GCD và tách method ===
gcd(48, 18) = 6
gcd(0, 12) = 12
gcd(7, 0) = 7
gcd(0, 0) = 0
=== Bài 2 thứ Năm: LCM dựa trên GCD ===
lcm(48, 18) = 144
lcm(0, 12) = 0
lcm(0, 0) = 0
lcm(Long.MAX_VALUE, Long.MAX_VALUE) = 9223372036854775807
```

## Bộ kiểm tra số nguyên tố có sẵn

Mã thoát 0, stderr rỗng.

```sh
java -cp Stage1/target/week2-a2-classes week2.wednesday.PrimeNumbersTest
```

```text
Đạt toàn bộ 25 ca kiểm tra số nguyên tố.
```

## Ca biên và hai phản ví dụ

Mã thoát 0, stderr rỗng.

```sh
java -cp Stage1/target/week2-a2-classes week2.a2.BoundaryVariantsTest
```

```text
PASS: isPrime(9) = false
PASS: isPrime(25) = false
PASS: isPrime(49) = false
PASS: countPrimes(-5, 1) = 0
PASS: countPrimes(5, 7) = 2
PASS: countPrimes(MAX_INT, MAX_INT) = 1
PASS: Đoạn đảo [10, 1] bị từ chối bằng IllegalArgumentException
PASS: gcd(48, 18) = 6
PASS: gcd(18, 48) = 6
PASS: gcd(0, 12) = 12
PASS: gcd(7, 0) = 7
PASS: gcd(0, 0) = 0
PASS: gcd(MAX_LONG, MAX_LONG) = MAX_LONG
PASS: gcd(MAX_LONG, 0) = MAX_LONG
PASS: gcd(MAX_LONG, MAX_LONG - 1) = 1
PASS: gcd(-1, 0) bị từ chối bằng IllegalArgumentException
PASS: gcd(0, -1) bị từ chối bằng IllegalArgumentException
PASS: gcd(MIN_LONG, 12) bị từ chối bằng IllegalArgumentException
PASS: lcm(48, 18) = 144
PASS: lcm(18, 48) = 144
PASS: lcm(0, 12) = 0
PASS: lcm(7, 0) = 0
PASS: lcm(0, 0) = 0
PASS: lcm(MAX_LONG, MAX_LONG) = MAX_LONG
PASS: lcm(MAX_LONG, 1) = MAX_LONG
PASS: lcm(MAX_LONG, 0) = 0
PASS: lcm(-1, 0) bị từ chối bằng IllegalArgumentException
PASS: lcm(0, -1) bị từ chối bằng IllegalArgumentException
PASS: lcm(1, MIN_LONG) bị từ chối bằng IllegalArgumentException
PASS: lcm(MAX_LONG, 2) tràn long bị từ chối bằng ArithmeticException
PASS: lcm(MAX_LONG, MAX_LONG - 1) tràn long bị từ chối bằng ArithmeticException
PASS: Phản ví dụ căn bậc hai: bản lỗi nhận 49 là nguyên tố
PASS: Phản ví dụ LCM: nhân trước chia trả 0, đúng là MAX_LONG
Đạt 33/33 ca kiểm tra A2.
```

## Theo dõi các cặp Euclid

Mã thoát 0, stderr rỗng.

Nhập hai số 48 và 18.

```sh
java -cp Stage1/target/week2-a2-classes week2.thursday.EuclideanGcd
```

```text
Nhập hai số nguyên long không âm a và b:
(a, b) = (48, 18)
(a, b) = (18, 12)
(a, b) = (12, 6)
(a, b) = (6, 0)
gcd(48, 18) = 6
```

A2 tuần 2 hoàn tất theo hợp đồng và hai biến thể trong README.

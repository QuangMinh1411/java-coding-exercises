# Kết quả A3 tuần 2

Chạy ngày 2026-11-29 bằng javac/java 25.0.2, sau khi biên dịch ba file theo README.

Cùng PrimeCheckTest và cùng đáp án được dùng cho cả hai lần chạy.

## Phiên bản lỗi

```sh
java -cp Stage1/target/week2-a3-classes week2.friday.PrimeCheckTest --before
```

Mã thoát 1.

stdout

```text
FAIL: isPrime(9), expected=false, actual=true
FAIL: isPrime(25), expected=false, actual=true
FAIL: isPrime(49), expected=false, actual=true
PASS: isPrime(2) = true
```

stderr

```text
Exception in thread "main" java.lang.AssertionError: 3/4 ca kiểm tra thất bại.
	at week2.friday.PrimeCheckTest.main(PrimeCheckTest.java:26)
```

## Phiên bản đã sửa

```sh
java -cp Stage1/target/week2-a3-classes week2.friday.PrimeCheckTest
```

Mã thoát 0.

stdout

```text
PASS: isPrime(9) = false
PASS: isPrime(25) = false
PASS: isPrime(49) = false
PASS: isPrime(2) = true
PASS: 4/4 ca kiểm tra.
```

stderr rỗng.

## Đối chiếu

| Phiên bản | Ca thất bại | Ca thành công | Mã thoát |
| --- | --- | --- | ---: |
| Lỗi, điều kiện < | 9, 25, 49 | 2 | 1 |
| Sửa, điều kiện <= | Không có | 9, 25, 49, 2 | 0 |

Đã đối chiếu toàn bộ stdout, mã thoát và AssertionError của bản lỗi.

A3 đạt theo yêu cầu nộp bản lỗi, regression test bắt lỗi, bản sửa và giải thích nguyên nhân.

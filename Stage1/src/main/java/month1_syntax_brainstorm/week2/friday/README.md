# Bài luyện isPrime trong khung 30 phút

Hồ sơ nộp A3 tuần 2 và kết quả chạy lại nằm trong [README A3](../a3/README.md)
và [RESULTS A3](../a3/RESULTS.md).

Bài áp dụng phương thức trả về giá trị trong [Methods](../Methods.md) và
lỗi lệch một đơn vị ở điều kiện vòng lặp trong [Loops](../Loops.md).

- [PrimeCheck.java](PrimeCheck.java) chứa phương thức đã sửa và main minh hoạ.
- [PrimeCheckBeforeFix.java](PrimeCheckBeforeFix.java) giữ bản lỗi để tái hiện thất bại.
- [PrimeCheckTest.java](../../../../test/java/week2/friday/PrimeCheckTest.java) là
  cùng một test chạy trước và sau khi sửa.

## Nguyên nhân trong 3 câu

Điều kiện `divisor < n / divisor` dừng vòng lặp trước khi kiểm tra ước bằng căn bậc hai của n.
Vì vậy, các số chính phương 9, 25, 49 bị bỏ qua ước tương ứng 3, 5, 7 và bị nhận nhầm là số nguyên tố.
Đổi `<` thành `<=` giúp kiểm tra cả ước ở căn bậc hai, còn phép chia `n / divisor` tránh tràn số khi tính tích `divisor * divisor`.

## Bản lỗi và bản sửa

| n | Ước bị bỏ qua | Điều kiện bản lỗi tại ước đó | Kết quả bản lỗi | Mong đợi |
| ---: | ---: | --- | --- | --- |
| 9 | 3 | 3 < 3 là false | true | false |
| 25 | 5 | 5 < 5 là false | true | false |
| 49 | 7 | 7 < 7 là false | true | false |

Sửa duy nhất điều kiện vòng lặp trong `PrimeCheck.isPrime`.

```diff
-        for (int divisor = 2; divisor < n / divisor; divisor++) {
+        for (int divisor = 2; divisor <= n / divisor; divisor++) {
```

## Kết quả thực chạy trước và sau sửa

Lần đầu chạy test trên `PrimeCheck` với điều kiện `<`, trước khi sửa mã nguồn.
Tiến trình kết thúc với mã 1.

```text
FAIL: isPrime(9), expected=false, actual=true
FAIL: isPrime(25), expected=false, actual=true
FAIL: isPrime(49), expected=false, actual=true
PASS: isPrime(2) = true
Exception in thread "main" java.lang.AssertionError: 3/4 ca kiểm tra thất bại.
    at week2.friday.PrimeCheckTest.main(PrimeCheckTest.java:26)
```

Sau khi đổi điều kiện thành `<=`, chạy lại cùng test.
Tiến trình kết thúc với mã 0.

```text
PASS: isPrime(9) = false
PASS: isPrime(25) = false
PASS: isPrime(49) = false
PASS: isPrime(2) = true
PASS: 4/4 ca kiểm tra.
```

## Tái hiện bài nộp

Chạy từ thư mục gốc dự án.

```sh
mkdir -p Stage1/target/week2-friday-classes
javac -encoding UTF-8 -d Stage1/target/week2-friday-classes Stage1/src/main/java/week2/friday/PrimeCheck.java Stage1/src/main/java/week2/friday/PrimeCheckBeforeFix.java Stage1/src/test/java/week2/friday/PrimeCheckTest.java
java -cp Stage1/target/week2-friday-classes week2.friday.PrimeCheckTest --before
java -cp Stage1/target/week2-friday-classes week2.friday.PrimeCheckTest
```

Lệnh có `--before` chọn bản lỗi lưu lại và phải thất bại với mã 1.
Lệnh cuối chọn bản đã sửa và phải thành công với mã 0.

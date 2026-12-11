# Kiểm tra, liệt kê và đếm số nguyên tố

Bài thực hành áp dụng [Loops](../Loops.md) và [Methods](../Methods.md).
Mã nguồn: [PrimeNumbers.java](PrimeNumbers.java).

- `public static boolean isPrime(int n)`: trả về `false` nếu `n < 2`.
  Thử các ước `i` từ `2` trong khi `i <= n / i`; gặp ước thì trả về `false`,
  hết vòng lặp thì trả về `true`.
- `public static List<Integer> primesUpTo(int n)`: duyệt từ `2` đến `n`
  (bao gồm `n`), gọi lại `isPrime` và thêm số nguyên tố vào danh sách tăng dần.
  Với `n < 2`, trả về danh sách rỗng.
- `public static int countPrimes(int a, int b)`: đếm số nguyên tố trong `[a, b]`,
  tính cả hai đầu mút, bằng vòng lặp gọi lại `isPrime`. Bắt đầu từ `max(a, 2)`
  để bỏ qua các số không thể là số nguyên tố. Nếu `a > b`, ném
  `IllegalArgumentException`; nếu đoạn không có số nguyên tố, trả về `0`.
  Ví dụ `countPrimes(1, 10) = 4` nhờ các số `2, 3, 5, 7`.
  Biến lặp dùng `long` để xử lý được cả đầu mút `Integer.MAX_VALUE`.
  Bộ nhớ phụ O(1), thời gian O(m√b) với b >= 2 và m là số ứng viên được duyệt.

Nếu một số là hợp số thì ít nhất một ước của nó không vượt căn bậc hai của số đó.
Với `n` dương và `i >= 2`, điều kiện `i <= n / i` tương đương `i * i <= n`,
nhưng tránh phép nhân có thể tràn `int`. Dấu `<=` giúp phát hiện cả số chính
phương: với `49`, cần thử cả `i = 7` để tìm ra ước.
Riêng `2` không vào vòng lặp và trả về `true`.

Biến duyệt trong `primesUpTo` dùng `long` để bước tăng sau `Integer.MAX_VALUE`
không bị tràn; các giá trị đưa vào `isPrime` vẫn nằm trong phạm vi `int`.
`isPrime` có thời gian O(√n), bộ nhớ phụ O(1). `primesUpTo` có thời gian
O(n√n) theo cận trên và bộ nhớ O(k), với k là số nguyên tố trong kết quả;
duyệt đến n rất lớn sẽ tốn nhiều thời gian và bộ nhớ.

## Chạy và kiểm tra

Chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/week2-wednesday-classes
javac -encoding UTF-8 -d Stage1/target/week2-wednesday-classes Stage1/src/main/java/week2/wednesday/*.java Stage1/src/test/java/week2/wednesday/*.java
java -cp Stage1/target/week2-wednesday-classes week2.wednesday.PrimeNumbers
java -cp Stage1/target/week2-wednesday-classes week2.wednesday.PrimeNumbersTest
```

Kiểm tra gồm `-1, 0, 1 → false`, `2, 29 → true`, `49 → false`,
`primesUpTo(10) → [2, 3, 5, 7]`, danh sách rỗng, cận trên là số nguyên tố,
số chính phương lớn và `isPrime(Integer.MAX_VALUE)` để kiểm tra tránh tràn số.
Phần đếm kiểm tra `[1, 10] → 4`, tính cả hai đầu mút nguyên tố, `a = b`,
đoạn có số âm, đoạn không có số nguyên tố, đầu mút `Integer.MAX_VALUE`
và từ chối đoạn đảo `[10, 1]`.

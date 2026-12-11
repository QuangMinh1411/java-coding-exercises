# Bảng nhân, đếm và đảo chữ số

Bài thực hành áp dụng [Loops](../Loops.md) và [Methods](../Methods.md).

- [MultiplicationTable.java](MultiplicationTable.java): nhập một số nguyên không âm
  trong phạm vi `int`, gọi `printMultiplicationTable(int number)` để in 10 dòng
  từ `number × 1` đến `number × 10`. Tích dùng `long` để tránh tràn `int`.
- [DigitCount.java](DigitCount.java): `public static int digitCount(long n)` nhận
  `0 <= n <= Long.MAX_VALUE`. Riêng `0` trả về `1`; với số dương, mỗi lần
  `n /= 10` bỏ một chữ số và tăng biến đếm. Ví dụ `1005 → 100 → 10 → 1 → 0`
  cần 4 lần nên có 4 chữ số. Thời gian O(d), bộ nhớ phụ O(1).

- [ReverseDigits.java](ReverseDigits.java): `public static long reverse(long n)`
  đảo chữ số bằng cách lấy `n % 10`, ghép vào `reversed * 10 + digit`, rồi
  bỏ chữ số cuối bằng `n /= 10`. `1200 → 21` vì số nguyên không giữ số 0 ở đầu;
  `0 → 0` vì vòng lặp không chạy và kết quả khởi tạo là `0`.
  Nếu kết quả vượt `Long.MAX_VALUE`, hàm ném `ArithmeticException` trước khi nhân.
  Thời gian O(d), bộ nhớ phụ O(1).

Các phương thức từ chối số âm bằng `IllegalArgumentException` trước khi lặp.
Chương trình nhập bảng nhân hiển thị thông báo `Lỗi:` nếu đầu vào không hợp lệ.

## Chạy và kiểm tra

Chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/week2-tuesday-classes
javac -encoding UTF-8 -d Stage1/target/week2-tuesday-classes Stage1/src/main/java/week2/tuesday/*.java Stage1/src/test/java/week2/tuesday/*.java
java -cp Stage1/target/week2-tuesday-classes week2.tuesday.MultiplicationTable
java -cp Stage1/target/week2-tuesday-classes week2.tuesday.DigitCount
java -cp Stage1/target/week2-tuesday-classes week2.tuesday.ReverseDigits
java -cp Stage1/target/week2-tuesday-classes week2.tuesday.DigitCountTest
java -cp Stage1/target/week2-tuesday-classes week2.tuesday.MultiplicationTableTest
java -cp Stage1/target/week2-tuesday-classes week2.tuesday.ReverseDigitsTest
```

Nhập `7` để nhận bảng từ `7 × 1 = 7` đến `7 × 10 = 70`.
Các kiểm tra gồm `digitCount(0) = 1`, `digitCount(1005) = 4`, ranh giới chữ số,
`Long.MAX_VALUE`, bảng nhân đủ 10 dòng, bảng 0, tích vượt `int` và từ chối số âm.
Kiểm tra đảo chữ số gồm `1200 → 21`, `0 → 0`, chữ số 0 ở giữa,
số một chữ số, kết quả sát giới hạn `long`, số âm và kết quả tràn `long`.

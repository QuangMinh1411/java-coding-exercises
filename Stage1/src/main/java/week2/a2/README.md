# A2 tuần 2 - Biến thể và ca biên

[BoundaryVariantsModule.java](BoundaryVariantsModule.java) ghép hai bài “Số nguyên tố”
và “GCD và tách method”, cùng các biến thể Bài 2 của hai ngày.
Theo các bài đã làm trong tuần 2, biến thể thứ Tư là đếm số nguyên tố trong đoạn,
còn biến thể thứ Năm là LCM dựa trên GCD.
Module dùng dữ liệu cố định và gọi lại các hàm đã có.

## Code và hợp đồng

| Bài | Hàm | Miền đầu vào và kết quả |
| --- | --- | --- |
| Số nguyên tố | PrimeNumbers.isPrime(int n) | Mọi int, n < 2 trả false, hợp số trả false, còn lại true |
| Liệt kê số nguyên tố | PrimeNumbers.primesUpTo(int n) | Mọi int, trả danh sách tăng dần các số nguyên tố ≤ n, n < 2 trả rỗng |
| Bài 2 thứ Tư | PrimeNumbers.countPrimes(int a, int b) | Hai int với a ≤ b, đếm trong [a,b] bao gồm hai đầu, a > b ném IllegalArgumentException |
| GCD | EuclideanGcd.gcd(long a, long b) | Hai long không âm, gcd(0,0) = 0, gcd(a,0) = a, số âm ném IllegalArgumentException |
| Bài 2 thứ Năm | LeastCommonMultiple.lcm(long a, long b) | Hai long không âm, có số 0 thì trả 0, số âm ném IllegalArgumentException, kết quả vượt Long.MAX_VALUE ném ArithmeticException |

Các hàm tính toán trả kết quả, không đọc bàn phím hay in console.
Riêng main của EuclideanGcd đọc hai số và in các cặp a,b do phần thuật toán cung cấp,
bao gồm cặp ban đầu và cặp cuối có b = 0.
LCM gọi lại GCD, xử lý trường hợp có số 0 trước khi chia, rồi tính
`Math.multiplyExact(a / gcd, b)`.
GCD kiểm tra số âm trước nên cả `lcm(-1,0)` cũng bị từ chối.

- [PrimeNumbers.java](../wednesday/PrimeNumbers.java) chứa isPrime, danh sách và đếm nguyên tố.
- [EuclideanGcd.java](../thursday/EuclideanGcd.java) tách thuật toán Euclid khỏi nhập/xuất.
- [LeastCommonMultiple.java](../thursday/LeastCommonMultiple.java) chứa biến thể LCM.
- [BoundaryVariantsModule.java](BoundaryVariantsModule.java) là điểm chạy chung A2.
- [BoundaryVariantsTest.java](../../../../test/java/week2/a2/BoundaryVariantsTest.java) giữ ca biên và phản ví dụ.

Phần tính toán và các biến thể đã có trước A2.
Hồ sơ này bổ sung điểm chạy ghép, kiểm tra và kết quả nộp cho hai ngày.

## Ca biên và kết quả mong đợi

| Nhóm | Ca tiêu biểu | Mong đợi |
| --- | --- | --- |
| Nguyên tố | -1, 0, 1 | false |
| Nguyên tố | 2, 29, Integer.MAX_VALUE | true |
| Căn bậc hai | 9, 25, 49, 46337² | false |
| Danh sách | primesUpTo(1), primesUpTo(10) | [], [2, 3, 5, 7] |
| Đếm, bao gồm hai đầu | [1,10], [5,7], [2,2] | 4, 2, 1 |
| Đếm, đoạn rỗng nguyên tố | [-5,1], [14,16] | 0, 0 |
| Đếm ở giới hạn int | [Integer.MAX_VALUE, Integer.MAX_VALUE] | 1, biến lặp không tràn |
| Đoạn đảo | [10,1] | IllegalArgumentException |
| Euclid | gcd(48,18), gcd(18,48) | 6, 6 |
| GCD có số 0 | gcd(0,12), gcd(7,0), gcd(0,0) | 12, 7, 0 |
| GCD ở giới hạn long | gcd(MAX,MAX), gcd(MAX,0), gcd(MAX,MAX-1) | MAX, MAX, 1 |
| LCM thông thường | lcm(48,18), lcm(18,48) | 144, 144 |
| LCM có số 0 | lcm(0,12), lcm(7,0), lcm(0,0), lcm(MAX,0) | Đều bằng 0 |
| LCM ở giới hạn long | lcm(MAX,MAX), lcm(MAX,1) | MAX |
| LCM tràn kết quả | lcm(MAX,2), lcm(MAX,MAX-1) | ArithmeticException |
| Số âm cho GCD/LCM | -1 hoặc Long.MIN_VALUE ở từng vị trí, kể cả đi cùng số 0 | IllegalArgumentException |

MAX trong bảng là Long.MAX_VALUE.
Đếm nguyên tố gọi lại isPrime và dùng biến lặp long để tăng qua cận trên int an toàn.
Các phép thử ước của isPrime dùng `divisor <= n / divisor`.
Liệt kê hoặc đếm trên đoạn rất lớn vẫn tốn thời gian, danh sách lớn còn tốn bộ nhớ.

## Hai phản ví dụ được giữ lại

| Quy tắc sai | Đầu vào | Kết quả sai | Kết quả đúng | Cách sửa |
| --- | --- | --- | --- | --- |
| Dừng trước căn bậc hai bằng divisor < n / divisor | 49 | true | false | Dùng ≤ để thử cả ước 7 |
| Tính a * b trước rồi chia GCD | a = b = Long.MAX_VALUE | 0 | 9223372036854775807 | Chia a cho GCD trước, rồi nhân có kiểm tra tràn |

Phản ví dụ nguyên tố chạy lại [PrimeCheckBeforeFix](../friday/PrimeCheckBeforeFix.java)
và đối chiếu với PrimeNumbers.isPrime.
Phản ví dụ LCM được giữ trong test bằng phép nhân sai có chủ đích.
Tích MAX × MAX bị tràn thành 1 trong long, nên chia tiếp cho MAX nhận 0,
dù LCM đúng vẫn nằm trong long.
Hai kiểm tra phản ví dụ thành công khi xác nhận cả kết quả sai và kết quả đúng.

## Biên dịch và chạy

Chạy từ thư mục gốc dự án bằng JDK 25.

```sh
mkdir -p Stage1/target/week2-a2-classes
javac -encoding UTF-8 -d Stage1/target/week2-a2-classes \
  Stage1/src/main/java/week2/wednesday/PrimeNumbers.java \
  Stage1/src/main/java/week2/thursday/EuclideanGcd.java \
  Stage1/src/main/java/week2/thursday/LeastCommonMultiple.java \
  Stage1/src/main/java/week2/friday/PrimeCheckBeforeFix.java \
  Stage1/src/main/java/week2/a2/BoundaryVariantsModule.java \
  Stage1/src/test/java/week2/wednesday/PrimeNumbersTest.java \
  Stage1/src/test/java/week2/a2/BoundaryVariantsTest.java
java -cp Stage1/target/week2-a2-classes week2.a2.BoundaryVariantsModule
java -cp Stage1/target/week2-a2-classes week2.wednesday.PrimeNumbersTest
java -cp Stage1/target/week2-a2-classes week2.a2.BoundaryVariantsTest
java -cp Stage1/target/week2-a2-classes week2.thursday.EuclideanGcd
```

Ở lệnh cuối, nhập `48 18` để nhận các cặp
(48,18) → (18,12) → (12,6) → (6,0), kết quả GCD là 6.

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu output thực chạy của module, hai bộ kiểm tra
và phiên GCD có theo dõi cặp.
Đạt 25/25 ca số nguyên tố có sẵn và 33/33 ca A2, tổng 58/58 lượt kiểm tra.
Toàn bộ stdout của module và phiên GCD đã được đối chiếu với mong đợi,
các tiến trình đều có mã thoát 0 và stderr rỗng.
A2 tuần 2 hoàn tất theo các hợp đồng và hai biến thể nêu trên.

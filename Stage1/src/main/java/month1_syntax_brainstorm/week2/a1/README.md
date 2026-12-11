# A1 tuần 2 - Module nền tảng

[FoundationModule.java](FoundationModule.java) ghép hai bài “Tính tổng và giai thừa”
và “Bảng cửu chương và chữ số” thành một chương trình chạy từ dòng lệnh.
Hai bài mở rộng tương ứng được lấy từ các bài đã có trong tuần 2,
gồm tổng chữ số và đảo chữ số.

Module gọi các phương thức runDemo của từng lớp với dữ liệu cố định.
Mỗi lớp vẫn có main để chạy riêng.
Các hàm tính tổng, giai thừa, tổng chữ số, đếm và đảo chữ số nhận tham số,
trả kết quả, không đọc/ghi console và không thay đổi dữ liệu bên ngoài.
Hàm in bảng nhân và các runDemo có tác dụng in ra System.out.

## Hợp đồng phương thức

| Lớp và phương thức | Miền đầu vào | Kết quả, lỗi và tác dụng phụ |
| --- | --- | --- |
| SumAndFactorial.sumToN(int n) | 0 ≤ n ≤ 1_000_000 | Trả long là tổng 1 đến n, sumToN(0) = 0, ngoài miền ném IllegalArgumentException |
| SumAndFactorial.factorial(int n) | 0 ≤ n ≤ 20 | Trả long là n!, factorial(0) = 1, ngoài miền ném IllegalArgumentException |
| MultiplicationTable.printMultiplicationTable(int number) | 0 ≤ number ≤ Integer.MAX_VALUE | void, in đúng 10 dòng từ number × 1 đến number × 10, tích dùng long, số âm bị từ chối trước khi in |
| DigitCount.digitCount(long n) | 0 ≤ n ≤ Long.MAX_VALUE | Trả int là số chữ số thập phân, digitCount(0) = 1, số âm ném IllegalArgumentException |
| SumOfDigits.sumDigits(int n) | 0 ≤ n ≤ Integer.MAX_VALUE | Trả int là tổng chữ số thập phân, sumDigits(0) = 0, số âm ném IllegalArgumentException |
| ReverseDigits.reverse(long n) | 0 ≤ n ≤ Long.MAX_VALUE | Trả long có thứ tự chữ số đảo ngược, reverse(0) = 0, bỏ số 0 ở đầu kết quả, số âm ném IllegalArgumentException, kết quả tràn long ném ArithmeticException |
| runDemo() của năm lớp trên | Không nhận tham số, không đọc bàn phím | In dữ liệu mẫu cố định bằng cách gọi các hàm đã liệt kê |
| FoundationModule.main(String[] args) | Không dùng args, không đọc bàn phím | In lần lượt hai bài gốc, rồi hai bài mở rộng |

Tổng lớn nhất là 500_000_500_000 và 20! là 2_432_902_008_176_640_000,
đều nằm trong long.
Bảng nhân chuyển number sang long trước khi nhân.
Đảo chữ số kiểm tra tràn trước khi ghép chữ số tiếp theo.

## Code nộp

- [SumAndFactorial.java](../monday/SumAndFactorial.java) chứa tổng và giai thừa.
- [MultiplicationTable.java](../tuesday/MultiplicationTable.java) in bảng nhân.
- [DigitCount.java](../tuesday/DigitCount.java) đếm chữ số.
- [SumOfDigits.java](../monday/SumOfDigits.java) là mở rộng 1.
- [ReverseDigits.java](../tuesday/ReverseDigits.java) là mở rộng 2.
- [FoundationModule.java](FoundationModule.java) điều phối các bài.

Nội dung áp dụng phương thức trả về giá trị và tái sử dụng mã trong
[Methods](../Methods.md), cùng vòng for/while trong [Loops](../Loops.md).
Bảng biến vòng lặp cho n = 4 được lưu trong [bài tổng và giai thừa](../monday/README.md).

## Biên dịch và chạy

Chạy từ thư mục gốc dự án bằng JDK 25 theo pom.xml.

```sh
mkdir -p Stage1/target/week2-a1-classes
javac -encoding UTF-8 -d Stage1/target/week2-a1-classes \
  Stage1/src/main/java/week2/monday/*.java \
  Stage1/src/main/java/week2/tuesday/*.java \
  Stage1/src/main/java/week2/a1/FoundationModule.java \
  Stage1/src/test/java/week2/monday/*.java \
  Stage1/src/test/java/week2/tuesday/*.java
java -cp Stage1/target/week2-a1-classes week2.a1.FoundationModule
```

Chạy riêng hai bài mở rộng và các bộ kiểm tra.

```sh
java -cp Stage1/target/week2-a1-classes week2.monday.SumOfDigits
java -cp Stage1/target/week2-a1-classes week2.tuesday.ReverseDigits
java -cp Stage1/target/week2-a1-classes week2.monday.SumAndFactorialTest
java -cp Stage1/target/week2-a1-classes week2.monday.SumOfDigitsTest
java -cp Stage1/target/week2-a1-classes week2.tuesday.MultiplicationTableTest
java -cp Stage1/target/week2-a1-classes week2.tuesday.DigitCountTest
java -cp Stage1/target/week2-a1-classes week2.tuesday.ReverseDigitsTest
```

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu stdout thực tế của module, hai bài mở rộng chạy riêng
và năm bộ kiểm tra.

| Bài mở rộng | Ca chạy | Kết quả mong đợi và thực nhận |
| --- | --- | --- |
| Tổng chữ số | 0, 1002 | 0, 3 |
| Đảo chữ số | 1200, 0 | 21, 0 |

Đã đối chiếu toàn bộ output của module và hai bài mở rộng.
Năm bộ kiểm tra đạt tổng cộng 42/42 ca, bao gồm số 0, các cận trên,
từ chối số âm, factorial(21), bảng nhân vượt int và đảo chữ số tràn long.
A1 tuần 2 hoàn tất theo phạm vi hai bài gốc và hai bài mở rộng nêu trên.

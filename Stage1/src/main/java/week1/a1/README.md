# A1 - Module nền tảng

Ghép hai bài “Cài JDK và chạy HelloJava” và “Đổi nhiệt độ và tính diện tích” thành một chương trình chạy được từ dòng lệnh. Hai bài mở rộng tương ứng trong mã hiện có là **chia an toàn** và **đổi nhiệt độ khứ hồi**.

[FoundationModule.java](FoundationModule.java) là điểm chạy chung, gọi `runDemo()` của các lớp bên dưới. Mỗi lớp vẫn có `main` để chạy riêng. Các phép tính nằm trong phương thức nhận tham số và trả kết quả; chương trình demo phụ trách in console, dùng dữ liệu đặt sẵn.

## Hợp đồng phương thức

| Lớp / phương thức | Đầu vào và điều kiện | Kết quả / lỗi |
| --- | --- | --- |
| `HelloJava.runDemo()` | Không có tham số, không nhập bàn phím | In 3 dòng giới thiệu và kết quả `3`, `3.5`, `20` |
| `SafeDivision.safeDivide(int, int)` | Hai số nguyên | Trả chuỗi thương nguyên, bỏ phần lẻ về 0; mẫu 0 trả `Không thể chia cho 0.` |
| `SafeDivision.safeDivide(double, double)` | Hai giá trị double | Trả chuỗi thương thực; mẫu `+0.0` hoặc `-0.0` trả thông báo lỗi |
| `TemperatureAndRectangle.celsiusToFahrenheit(celsius)` | Celsius dạng double, có thể âm | Trả Fahrenheit theo `celsius * (9.0 / 5) + 32` |
| `TemperatureAndRectangle.rectangleArea(length, width)` | Hai chiều cùng đơn vị, mỗi chiều > 0 | Trả tích, đơn vị bình phương; ném `IllegalArgumentException` nếu một chiều không > 0, kể cả `NaN` |
| `TemperatureRoundTrip.fahrenheitToCelsius(fahrenheit)` | Fahrenheit dạng double, có thể âm | Trả Celsius theo `(fahrenheit - 32) * (5.0 / 9)` |
| `TemperatureRoundTrip.runDemo()` | Ba ca cố định: -40, 0, 100°C | In C → F → C; ném `AssertionError` nếu sai số Fahrenheit hoặc khứ hồi vượt `1e-9` |

Các hàm tính toán không đọc/ghi console và không thay đổi trạng thái bên ngoài. Các hàm `runDemo()` chỉ in dữ liệu mẫu; `main` không sử dụng `args`. Hàm demo diện tích bắt ngoại lệ kích thước sai và in thông báo để tiếp tục các ca còn lại.

Phép tính giữ quy tắc kiểu số của Java: phép chia `int` có thể tràn tại `Integer.MIN_VALUE / -1`; phép tính `double` có sai số và có thể trả `NaN` hoặc `Infinity`. Hàm diện tích hiện chấp nhận chiều dương vô cực. A1 dùng dữ liệu hữu hạn thông thường và không bổ sung giới hạn số học khác. Javadoc trong từng lớp mô tả các hành vi này.

## Mã nguồn nộp

- [HelloJava](../monday/HelloJava.java): bài gốc và phương thức `runDemo()`.
- [SafeDivision](../monday/SafeDivision.java): mở rộng 1, hai phiên bản `safeDivide`.
- [TemperatureAndRectangle](../tuesday/TemperatureAndRectangle.java): hai hàm đổi nhiệt độ / diện tích.
- [TemperatureRoundTrip](../tuesday/TemperatureRoundTrip.java): mở rộng 2, đổi ngược và kiểm tra sai số.
- [FoundationModule](FoundationModule.java): ghép các bài bằng lời gọi phương thức, dùng lại công thức đã có.
- [FoundationModuleTest](../../../../test/java/week1/a1/FoundationModuleTest.java): kiểm tra kết quả, dữ liệu sai và vòng khứ hồi.

## Cài JDK, biên dịch và chạy

Cài JDK 25 theo cấu hình `pom.xml`, đặt thư mục `bin` của JDK trong `PATH`. Kiểm tra cả trình biên dịch và máy chạy Java:

```sh
javac -version
java -version
```

Từ thư mục gốc `java-coding-exercises`:

```sh
mkdir -p Stage1/target/a1-classes
javac -encoding UTF-8 -d Stage1/target/a1-classes \
  Stage1/src/main/java/week1/monday/HelloJava.java \
  Stage1/src/main/java/week1/monday/SafeDivision.java \
  Stage1/src/main/java/week1/tuesday/TemperatureAndRectangle.java \
  Stage1/src/main/java/week1/tuesday/TemperatureRoundTrip.java \
  Stage1/src/main/java/week1/a1/FoundationModule.java \
  Stage1/src/test/java/week1/a1/FoundationModuleTest.java
java -cp Stage1/target/a1-classes week1.a1.FoundationModule
java -cp Stage1/target/a1-classes week1.a1.FoundationModuleTest
```

Để chạy riêng hai bài mở rộng sau khi biên dịch:

```sh
java -cp Stage1/target/a1-classes week1.monday.SafeDivision
java -cp Stage1/target/a1-classes week1.tuesday.TemperatureRoundTrip
```

## Kết quả nộp

Xem [RESULTS.md](RESULTS.md) để xem output thực tế của chương trình chung, hai bài mở rộng và kiểm tra hợp đồng. Chỉ đánh dấu A1 đạt sau khi biên dịch và các kiểm tra thành công; chưa suy ra trạng thái A2–A5 từ A1.

# Bộ tiện ích Java trên dòng lệnh - Tuần 2

Hồ sơ nộp A4 và phần Bài 2 D6 (thứ Ba) được chốt trong
[README A4](../a4/README.md) và [kết quả chạy lại](../a4/RESULTS.md).

Chạy main của [MathMenu.java](MathMenu.java).
Menu tiếp nối bài nhiệt độ/diện tích tuần 1, bổ sung isPrime và GCD.
Áp dụng vòng lặp trong [Loops](../Loops.md) và phân tách phương thức trong
[Methods](../Methods.md).

Kiểm tra mốc ngày 2026-11-29, đạt 13/13 ca gồm 8 ca tích lũy, 3 phiên chức năng
và 2 ca nhập lỗi mới. Mini project tuần 2 hoàn tất trong phạm vi menu đã giao,
với rubric đối chiếu ở cuối tài liệu.

## Miền đầu vào và phân tách trách nhiệm

MathMenu đọc dữ liệu, chọn chức năng và in kết quả.
Các lớp tính toán nhận tham số, trả kết quả hoặc ném ngoại lệ khi ngoài miền.
Các lời gọi tính toán bên dưới không đọc bàn phím hay in kết quả.

| Chọn | Chức năng | Miền đầu vào và kết quả | Lớp tính toán được gọi |
| --- | --- | --- | --- |
| 1 | Celsius sang Fahrenheit | Celsius kiểu double, cho phép số âm, dùng dấu chấm thập phân | week1.tuesday.TemperatureAndRectangle.celsiusToFahrenheit |
| 2 | Diện tích hình chữ nhật | Hai số double cùng đơn vị, mỗi số > 0, cách nhau bằng khoảng trắng | week1.tuesday.TemperatureAndRectangle.rectangleArea |
| 3 | isPrime | n kiểu int từ -2147483648 đến 2147483647, n < 2 trả false | week2.wednesday.PrimeNumbers.isPrime |
| 4 | GCD | Hai số long từ 0 đến 9223372036854775807, gcd(0,0) = 0, từ chối số âm | week2.thursday.EuclideanGcd.gcd |
| 0 | Thoát | Không cần nhập thêm dữ liệu | Kết thúc vòng lặp |

Các phép tính double giữ hành vi của lớp tuần 1, gồm NaN/Infinity và tràn số
theo Java. Kích thước không thỏa điều kiện > 0 bị từ chối.
Menu hiện lại sau mỗi phép tính hoặc lỗi miền giá trị.
Lựa chọn ngoài 0–4 được báo lỗi để chọn lại.
Nhập sai kiểu, vượt phạm vi kiểu số hoặc hết dữ liệu sẽ được thông báo và kết thúc.

## Giữ lại 8 ca kiểm tra tích lũy

Tám ca lấy từ menu tuần 1 và được chạy lại trên MathMenu.
Ca 6 dùng thông báo đã bổ sung hai lựa chọn mới.
Trong cột input, dấu / biểu thị xuống dòng.
Mọi ca đều phải kết thúc với mã 0, stderr rỗng và đúng một thông báo
`Kết thúc chương trình.`.

| Ca | Input | Kết quả mong đợi | Số lần hiện menu | Thực chạy |
| --- | --- | --- | ---: | --- |
| 1 | 1 / 0 / 2 / 3 4 / 0 | 0°C → 32°F, diện tích 12 | 3 | Đạt |
| 2 | 1 / -40 / 0 | -40°C → -40°F | 2 | Đạt |
| 3 | 1 / 100 / 0 | 100°C → 212°F | 2 | Đạt |
| 4 | 2 / 2.5 / 4 / 0 | Diện tích 10 | 2 | Đạt |
| 5 | 0 | Kết thúc ngay | 1 | Đạt |
| 6 | 9 / 1 / 0 / 0 | Báo lựa chọn không hợp lệ, sau đó 0°C → 32°F | 3 | Đạt |
| 7 | 2 / 0 4 / 2 / 3 4 / 0 | Từ chối kích thước 0, sau đó diện tích 12 | 3 | Đạt |
| 8 | 2 / 3 -1 / 0 | Từ chối kích thước âm | 2 | Đạt |

## Ba phiên chạy yêu cầu

Mỗi phiên được khởi động trong một tiến trình Java riêng.

| Phiên | Input | Kết quả mong đợi và đã nhận | Số lần hiện menu | Mã thoát |
| --- | --- | --- | ---: | ---: |
| GCD | 4 / 48 18 / 0 | gcd(48, 18) = 6, sau đó kết thúc | 2 | 0 |
| isPrime | 3 / 49 / 0 | isPrime(49) = false, sau đó kết thúc | 2 | 0 |
| Thoát | 0 | Kết thúc chương trình. | 1 | 0 |

Đã biên dịch và chạy [MathMenuTest.java](../../../../test/java/week2/saturday/MathMenuTest.java)
bằng JDK 25, đạt 8/8 ca tích lũy và 3/3 phiên chức năng.
Test đối chiếu kết quả, số lần hiện menu, stderr, mã thoát và thông báo kết thúc.

## Hai ca nhập lỗi bổ sung và kết quả chạy lại

Hai ca sau chạy trong các tiến trình riêng, với cùng bộ kiểm tra 11 ca cũ.
Dấu / trong input biểu thị xuống dòng.

| Ca mới | Input | Kết quả mong đợi và thực nhận | Số lần hiện menu | Mã thoát | stderr |
| --- | --- | --- | ---: | ---: | --- |
| Lỗi 1, chữ thay lựa chọn | abc | Lỗi nhập liệu, không in kết quả tính toán, thông báo kết thúc đúng một lần | 1 | 0 | Rỗng |
| Lỗi 2, GCD âm rồi tính lại | 4 / -48 18 / 4 / 48 18 / 0 | Từ chối số âm, cho chọn lại, nhận gcd(48, 18) = 6, rồi thoát | 3 | 0 | Rỗng |

Ca lỗi 1 in đúng thông báo sau rồi kết thúc.

```text
Lỗi: Thiếu dữ liệu hoặc số nhập không đúng kiểu/miền đã hướng dẫn.
Kết thúc chương trình.
```

Ca lỗi 2 in các dòng kết quả sau, xen giữa các lần hiển thị menu.
Test cũng xác nhận không có dòng kết quả GCD cho cặp (-48, 18).

```text
Lỗi: a và b phải là số không âm.
gcd(48, 18) = 6
Kết thúc chương trình.
```

Sai kiểu nhập liệu hiện được xử lý bằng thông báo và kết thúc.
Ca GCD âm xác nhận có thể nhập lại qua menu.
Hai ca mới đã phù hợp với hành vi công bố nên lần kiểm tra này bổ sung test
và hồ sơ kết quả, không cần sửa MathMenu.

Kết quả thực chạy toàn bộ bộ kiểm tra ngày 2026-11-29.

```text
PASS: Cũ 1 - nhiệt độ rồi diện tích
PASS: Cũ 2 - nhiệt độ âm
PASS: Cũ 3 - 100 Celsius
PASS: Cũ 4 - kích thước thập phân
PASS: Cũ 5 - thoát ngay
PASS: Cũ 6 - lựa chọn ngoài menu
PASS: Cũ 7 - kích thước 0 rồi tính lại
PASS: Cũ 8 - kích thước âm
PASS: Phiên 1 - GCD
PASS: Phiên 2 - isPrime
PASS: Phiên 3 - thoát
PASS: Lỗi 1 - chữ thay lựa chọn
PASS: Lỗi 2 - GCD âm rồi tính lại
Đạt 13/13 ca: 8 ca tích lũy, 3 phiên chức năng và 2 ca nhập lỗi.
```

## Hoàn tất mini project và rubric tuần 2

Rubric tự kiểm dưới đây được lập từ các yêu cầu menu tuần 2 trong phiên làm việc.
Phạm vi chốt là mini project Bộ tiện ích Java trên dòng lệnh của tuần 2.

| Tiêu chí | Bằng chứng | Kết quả |
| --- | --- | --- |
| Giữ nhiệt độ, diện tích và thêm isPrime/GCD | MathMenu có các lựa chọn 1, 2, 3, 4, 0 | Đạt |
| Lặp menu đến khi chọn thoát | 8 ca tích lũy, 3 phiên chức năng kiểm tra số lần hiện menu và kết thúc | Đạt |
| Tách tính toán khỏi giao tiếp | MathMenu điều phối, gọi TemperatureAndRectangle, PrimeNumbers và EuclideanGcd | Đạt |
| Công bố miền đầu vào ở mỗi chức năng | Prompt nhập liệu và bảng miền đầu vào trong README | Đạt |
| Chạy riêng GCD, kiểm tra 49 và thoát | 3/3 phiên chức năng đạt, GCD bằng 6 và isPrime bằng false | Đạt |
| Giữ 8 ca tích lũy và kết quả mong đợi | Bảng 8 ca và MathMenuTest, đạt 8/8 | Đạt |
| Bổ sung hai ca lỗi và ghi nhận hành vi | Chữ ở menu và GCD âm rồi tính lại, đạt 2/2 | Đạt |
| Có hướng dẫn chạy lại và bằng chứng | Lệnh biên dịch/chạy, nhật ký 13/13 ca trong README | Đạt |

Mini project tuần 2 đã hoàn tất theo các tiêu chí trên.

## Biên dịch và chạy

Chạy từ thư mục gốc dự án.

```sh
mkdir -p Stage1/target/week2-saturday-classes
javac -encoding UTF-8 -d Stage1/target/week2-saturday-classes \
  Stage1/src/main/java/week1/tuesday/TemperatureAndRectangle.java \
  Stage1/src/main/java/week2/wednesday/PrimeNumbers.java \
  Stage1/src/main/java/week2/thursday/EuclideanGcd.java \
  Stage1/src/main/java/week2/saturday/MathMenu.java \
  Stage1/src/test/java/week2/saturday/MathMenuTest.java
java -cp Stage1/target/week2-saturday-classes week2.saturday.MathMenu
java -cp Stage1/target/week2-saturday-classes week2.saturday.MathMenuTest
```

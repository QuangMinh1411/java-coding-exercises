# A4 tuần 2 - Mốc dự án Bộ tiện ích Java trên dòng lệnh

Điểm chạy là [MathMenu.java](../saturday/MathMenu.java).
Menu giữ hai chức năng nhiệt độ/diện tích của tuần 1, thêm isPrime và GCD.
Hồ sơ A4 dùng lại menu, các lớp tính toán và bộ kiểm tra hiện có.

Phần Bài 2 buổi D6 (thứ Ba) gồm hai ca nhập lỗi và README.
Hai ca đã bổ sung ở mốc menu tuần 2 là chữ thay lựa chọn và GCD âm rồi nhập lại.
Hồ sơ này chốt lại các ca đó cùng 8 ca tích lũy và ba phiên chức năng.

## Tách giao tiếp khỏi tính toán

MathMenu phụ trách Scanner, menu, các phương thức handleTemperature/handleArea/
handlePrime/handleGcd, thông báo kết quả và lỗi.
Các hàm tính toán nhận tham số, trả kết quả hoặc ném ngoại lệ,
không đọc bàn phím hay in console.

| Chọn | Chức năng | Miền đầu vào và quy ước | Hàm tính toán |
| --- | --- | --- | --- |
| 1 | Celsius sang Fahrenheit | Một double, cho phép âm, dấu chấm thập phân | TemperatureAndRectangle.celsiusToFahrenheit |
| 2 | Diện tích hình chữ nhật | Hai double cùng đơn vị, mỗi chiều > 0 | TemperatureAndRectangle.rectangleArea |
| 3 | isPrime | Mọi int từ -2147483648 đến 2147483647, n < 2 trả false | PrimeNumbers.isPrime |
| 4 | GCD | Hai long không âm từ 0 đến 9223372036854775807, gcd(0,0) = 0 | EuclideanGcd.gcd |
| 0 | Thoát | Không nhập thêm dữ liệu | Kết thúc vòng lặp |

Prompt của từng chức năng nhắc lại miền đầu vào trước khi đọc.
Các phép tính double giữ quy tắc Java với NaN/Infinity và tràn số.
Hàm diện tích từ chối chiều không thỏa > 0, kể cả NaN.
GCD từ chối số âm bằng IllegalArgumentException.

Menu hiện lại sau phép tính, lựa chọn ngoài 0–4 hoặc lỗi miền giá trị.
Nhập sai kiểu, số vượt phạm vi kiểu hoặc hết dữ liệu sẽ báo lỗi và kết thúc.

## Giữ lại 8 ca tích lũy

Dấu / trong bảng biểu thị xuống dòng.
Tám ca lấy từ menu tuần 1 và được chạy lại trên MathMenu tuần 2.
Ca 6 dùng thông báo lựa chọn đã cập nhật thành 1, 2, 3, 4 hoặc 0.
Mọi ca phải có mã thoát 0, stderr rỗng và đúng một thông báo kết thúc.

| Ca | Input | Kết quả mong đợi và đã nhận | Số lần hiện menu | Kết quả |
| --- | --- | --- | ---: | --- |
| 1 | 1 / 0 / 2 / 3 4 / 0 | 0°C → 32°F, diện tích 12 | 3 | Đạt |
| 2 | 1 / -40 / 0 | -40°C → -40°F | 2 | Đạt |
| 3 | 1 / 100 / 0 | 100°C → 212°F | 2 | Đạt |
| 4 | 2 / 2.5 / 4 / 0 | Diện tích 10 | 2 | Đạt |
| 5 | 0 | Kết thúc ngay | 1 | Đạt |
| 6 | 9 / 1 / 0 / 0 | Báo lựa chọn không hợp lệ, sau đó 0°C → 32°F | 3 | Đạt |
| 7 | 2 / 0 4 / 2 / 3 4 / 0 | Từ chối kích thước 0, sau đó diện tích 12 | 3 | Đạt |
| 8 | 2 / 3 -1 / 0 | Từ chối kích thước âm | 2 | Đạt |

## Ba phiên chức năng

Mỗi phiên chạy trong một tiến trình Java riêng.

| Phiên | Input | Kết quả mong đợi và đã nhận | Số lần hiện menu | Mã thoát |
| --- | --- | --- | ---: | ---: |
| GCD | 4 / 48 18 / 0 | gcd(48, 18) = 6, sau đó kết thúc | 2 | 0 |
| isPrime | 3 / 49 / 0 | isPrime(49) = false, sau đó kết thúc | 2 | 0 |
| Thoát | 0 | Kết thúc chương trình. | 1 | 0 |

## Bài 2 D6 - Hai ca lỗi và README

| Ca | Input | Kết quả mong đợi và đã nhận | Số lần hiện menu | Mã thoát |
| --- | --- | --- | ---: | ---: |
| Chữ thay lựa chọn | abc | Báo lỗi nhập liệu rồi kết thúc, không in kết quả tính toán | 1 | 0 |
| GCD âm rồi tính lại | 4 / -48 18 / 4 / 48 18 / 0 | Từ chối số âm, cho chọn lại, gcd(48,18) = 6 rồi thoát | 3 | 0 |

Thông báo ở ca chữ thay lựa chọn là
`Lỗi: Thiếu dữ liệu hoặc số nhập không đúng kiểu/miền đã hướng dẫn.`
Ca này kết thúc sau lỗi.

Thông báo ở ca GCD âm là `Lỗi: a và b phải là số không âm.`
Ca này tiếp tục qua menu và tính được với đầu vào hợp lệ.
Bộ kiểm tra xác nhận không có dòng kết quả cho gcd(-48,18).
Cả hai ca có stderr rỗng và đúng một dòng `Kết thúc chương trình.`

README này là phần hướng dẫn và kết quả nộp Bài 2 D6.
[README của menu](../saturday/README.md) lưu thêm mô tả mốc tuần 2.

## Mã nguồn và chạy lại

- [MathMenu.java](../saturday/MathMenu.java) là điểm vào giao tiếp.
- [TemperatureAndRectangle.java](../../week1/tuesday/TemperatureAndRectangle.java) chứa hai hàm tính toán từ tuần 1.
- [PrimeNumbers.java](../wednesday/PrimeNumbers.java) chứa isPrime với điều kiện thử ước bao gồm căn bậc hai.
- [EuclideanGcd.java](../thursday/EuclideanGcd.java) chứa GCD Euclid và kiểm tra miền long không âm.
- [MathMenuTest.java](../../../../test/java/week2/saturday/MathMenuTest.java) giữ đủ 13 ca.

Từ thư mục gốc dự án, dùng JDK 25.

```sh
mkdir -p Stage1/target/week2-a4-classes
javac -encoding UTF-8 -d Stage1/target/week2-a4-classes \
  Stage1/src/main/java/week1/tuesday/TemperatureAndRectangle.java \
  Stage1/src/main/java/week2/wednesday/PrimeNumbers.java \
  Stage1/src/main/java/week2/thursday/EuclideanGcd.java \
  Stage1/src/main/java/week2/saturday/MathMenu.java \
  Stage1/src/test/java/week2/saturday/MathMenuTest.java
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenu
java -cp Stage1/target/week2-a4-classes week2.saturday.MathMenuTest
```

Test chạy từng ca trong tiến trình riêng, kiểm tra kết quả, số lần hiển thị menu,
mã thoát, stderr, thông báo lỗi và kết thúc.

## Kết quả và rubric A4

Đã biên dịch và chạy lại ngày 2026-11-29, đạt 13/13 ca.
[RESULTS.md](RESULTS.md) lưu output bộ kiểm tra cùng đầy đủ stdin/stdout,
mã thoát và trạng thái stderr của ba phiên chức năng và hai ca lỗi.

| Yêu cầu A4 | Bằng chứng | Kết quả |
| --- | --- | --- |
| Thêm isPrime/GCD vào menu | Các lựa chọn 3 và 4 trong MathMenu | Đạt |
| Tách tính toán khỏi giao tiếp | Bốn handler gọi hàm trong các lớp tính toán | Đạt |
| Mô tả miền đầu vào mỗi chức năng | Prompt và bảng hợp đồng trong README | Đạt |
| Ba phiên GCD, kiểm tra 49, thoát | Kết quả 6, false và kết thúc, 3/3 đạt | Đạt |
| Giữ 8 ca tích lũy và đáp án | Bảng 8 ca và MathMenuTest, 8/8 đạt | Đạt |
| Hai ca lỗi Bài 2 D6 | Chữ ở menu và GCD âm rồi nhập lại, 2/2 đạt | Đạt |
| README và bằng chứng chạy lại | Hướng dẫn này và RESULTS.md | Đạt |

A4 tuần 2 hoàn tất trong phạm vi yêu cầu menu và phần bổ sung D6 nêu trên.

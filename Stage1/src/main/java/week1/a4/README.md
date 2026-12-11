# A4 - Mốc dự án: Bộ tiện ích Java trên dòng lệnh

Điểm chạy là [TemperatureAreaMenu.java](../saturday/TemperatureAreaMenu.java). A4 dùng lại menu đã viết trong thư mục `saturday`, gọi các hàm của [TemperatureAndRectangle](../tuesday/TemperatureAndRectangle.java). Không cần chép lại menu hay công thức vào một lớp A4 khác.

Phần bổ sung **Bài 2 buổi D6 (thứ Ba)** theo yêu cầu là hai ca nhập lỗi và README. Nhãn buổi học này được ghi ở đây; đường dẫn mã nguồn hiện có vẫn là `saturday`.

## Danh sách chức năng và cách nhập

| Chọn | Chức năng | Nhập tiếp theo | Hàm được gọi |
| --- | --- | --- | --- |
| `1` | Đổi Celsius sang Fahrenheit | Một số thực Celsius, được phép âm | `celsiusToFahrenheit(celsius)` |
| `2` | Tính diện tích hình chữ nhật | Chiều dài và chiều rộng cùng đơn vị, cả hai > 0 | `rectangleArea(length, width)` |
| `0` | Thoát | Không cần nhập thêm | Kết thúc vòng lặp |

Nhập lựa chọn rồi nhấn Enter; sau đó nhập dữ liệu khi có lời nhắc. Hai kích thước nhập dạng `3 4`, hoặc mỗi số một dòng. Dùng dấu chấm cho số thập phân, ví dụ `2.5`. Cụm “3,4” trong đề được hiểu là hai kích thước **3 và 4**, không phải chuỗi nhập có dấu phẩy.

Menu hiện lại sau mỗi phép tính, lựa chọn ngoài menu hoặc kích thước không dương. Kết quả dùng `double`, vì vậy `32.0` và `12.0` tương ứng với `32` và `12`. Tên chức năng, đơn vị nhiệt độ, quy tắc nhập và lỗi kích thước được in ngay trên console.

## Biên dịch và chạy

Từ thư mục gốc dự án, dùng JDK 25:

```sh
mkdir -p Stage1/target/a4-classes
javac -encoding UTF-8 -d Stage1/target/a4-classes \
  Stage1/src/main/java/week1/tuesday/TemperatureAndRectangle.java \
  Stage1/src/main/java/week1/saturday/TemperatureAreaMenu.java \
  Stage1/src/test/java/week1/a4/TemperatureAreaMenuTest.java
java -cp Stage1/target/a4-classes week1.saturday.TemperatureAreaMenu
```

Demo bắt buộc, nhập liên tiếp trong cùng một lần chạy:

```text
1
0
2
3 4
0
```

Kết quả: `0.0 °C = 32.0 °F`, sau đó diện tích `12.0`, cuối cùng `Kết thúc chương trình.`; không hiện menu sau khi thoát.

## Bài 2 D6 - Hai ca đầu vào lỗi

| Ca | Input theo thứ tự | Kết quả đã quan sát | Mã thoát |
| --- | --- | --- | --- |
| Nhập chữ thay lựa chọn | `abc` | `InputMismatchException` ở `nextInt()` | 1 |
| Sai dấu phân cách kích thước | `2`, sau đó `3,4` | `InputMismatchException` ở `nextDouble()` | 1 |

Hai ca này ghi nhận giới hạn xử lý hiện tại, không phải hai ca phục hồi nhập sai thành công. A4 chưa bắt buộc xử lý mọi kiểu nhập sai, nên giữ nguyên hành vi và ghi kết quả rõ ràng. Để nhập đúng, chọn một số trong menu và dùng khoảng trắng giữa hai kích thước. Chương trình đã có thông báo và cho chọn lại với lựa chọn số ngoài menu hoặc kích thước không dương.

Tái hiện sau khi biên dịch:

```sh
printf 'abc\n' | java -cp Stage1/target/a4-classes week1.saturday.TemperatureAreaMenu
printf '2\n3,4\n' | java -cp Stage1/target/a4-classes week1.saturday.TemperatureAreaMenu
```

Nhập chữ, hết input, `NaN`, vô cực và các trường hợp khác chưa được xử lý toàn diện.

## Nhật ký và kiểm tra chạy lại

[Nhật ký 10 input/output](../saturday/input-output.md) lưu đầy đủ dữ liệu nhập, stdout và stderr khi có ngoại lệ: 8 ca chức năng, gồm demo liên tục, và 2 ca lỗi. Số ca vượt yêu cầu tối thiểu 5.

[TemperatureAreaMenuTest.java](../../../../test/java/week1/a4/TemperatureAreaMenuTest.java) chạy từng ca trong tiến trình Java riêng, kiểm tra kết quả, số lần hiện menu, thông báo kết thúc, mã thoát và stderr. Hai ca lỗi được ghi nhận riêng, không cộng thành chức năng phục hồi nhập sai đã đạt.

```sh
java -cp Stage1/target/a4-classes week1.a4.TemperatureAreaMenuTest
```

[RESULTS.md](RESULTS.md) lưu kết quả chạy lại A4 và đối chiếu nhật ký.

## Rubric theo yêu cầu A4

| Tiêu chí | Bằng chứng |
| --- | --- |
| Menu 1 / 2 / 0, gọi hàm đã viết | Mã menu gọi hai hàm của `TemperatureAndRectangle` |
| Danh sách chức năng và cách nhập | README này và lời nhắc console |
| Demo `1 → 0 → 32`, `2 → 3 4 → 12`, `0 → thoát` | Ca 1 chạy liền mạch |
| Ít nhất 5 input/output | Nhật ký lưu 10 ca |
| Bổ sung hai ca lỗi và README Bài 2 D6 | Hai ca lỗi phía trên, nhật ký đầy đủ và bộ kiểm tra |

Tiêu chí phục hồi mọi kiểu nhập sai không thuộc phạm vi bắt buộc. Trạng thái A4 và tiến độ A1–A5 được chốt theo kết quả chạy trong [RESULTS.md](RESULTS.md).

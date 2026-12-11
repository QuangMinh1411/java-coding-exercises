# Bộ tiện ích Java trên dòng lệnh - Tuần 1

Hồ sơ nộp mốc A4, gồm phần bổ sung Bài 2 D6 (thứ Ba): [README A4](../a4/README.md), [kết quả chạy lại](../a4/RESULTS.md). Lần kiểm tra A4 ngày 2026-11-22 xác nhận 8 ca chức năng đạt và tái hiện đúng 2 giới hạn nhập sai; cả 10 ca khớp nhật ký đã lưu.

Chạy `main` của [TemperatureAreaMenu.java](TemperatureAreaMenu.java) trong IntelliJ IDEA.
Chương trình dùng lại hai hàm trong `month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle`.

## Chức năng và cách nhập

| Lựa chọn | Chức năng | Dữ liệu nhập tiếp theo | Hàm được gọi |
| --- | --- | --- | --- |
| `1` | Đổi Celsius sang Fahrenheit | Một số thực Celsius; cho phép số âm | `celsiusToFahrenheit(celsius)` |
| `2` | Tính diện tích hình chữ nhật | Chiều dài, chiều rộng cùng đơn vị; cả hai > 0 | `rectangleArea(length, width)` |
| `0` | Thoát chương trình | Không nhập thêm | Kết thúc vòng lặp |

Nhập lựa chọn rồi nhấn Enter. Khi được hỏi, nhập dữ liệu và nhấn Enter.
Hai kích thước có thể nằm cùng dòng, cách nhau bằng khoảng trắng, hoặc mỗi số một dòng.
Ví dụ kích thước 3 và 4 phải nhập `3 4`, không nhập `3,4`.
Dùng dấu chấm cho phần thập phân, ví dụ `2.5`; không dùng dấu phân cách hàng nghìn.
Sau mỗi phép tính, menu xuất hiện lại để tiếp tục chọn chức năng.
Kết quả dùng kiểu `double`, nên `32.0` tương đương `32` và `12.0` tương đương `12`.

Chương trình báo lỗi khi chọn số ngoài menu hoặc nhập kích thước không dương.
Theo phạm vi bài tập, chưa xử lý mọi kiểu nhập sai: nhập chữ thay cho số hoặc hết dữ liệu trước khi thoát có thể làm chương trình dừng với ngoại lệ.

## Biên dịch và chạy từ thư mục gốc dự án

```sh
mkdir -p Stage1/target/menu-classes
javac -encoding UTF-8 -d Stage1/target/menu-classes \
  Stage1/src/main/java/week1/tuesday/TemperatureAndRectangle.java \
  Stage1/src/main/java/week1/saturday/TemperatureAreaMenu.java
java -cp Stage1/target/menu-classes week1.saturday.TemperatureAreaMenu
```

## Demo yêu cầu

Nhập lần lượt các dòng sau trong một lần chạy:

```text
1
0
2
3 4
0
```

Chọn `1`, nhập `0` → `Kết quả: 0.0 °C = 32.0 °F`.
Chọn `2`, nhập `3 4` → `Diện tích hình chữ nhật: 12.0`.
Chọn `0` → `Kết thúc chương trình.` và không hiện lại menu.

Các input và output thực tế, gồm cả demo liên tục, được lưu đầy đủ trong [input-output.md](input-output.md).


## Kiểm tra mốc tuần 1 (2026-11-21)

Mini project tuần 1: hoàn tất trong phạm vi đã giao (menu đổi nhiệt độ / tính diện tích / thoát, gọi hàm đã viết, hướng dẫn nhập và ít nhất 5 input/output). Điểm vào là `month1_syntax_brainstorm.week1.saturday.TemperatureAreaMenu`; không cần tạo chương trình khác cho cùng chức năng. Đây là mốc cuối tuần 1; chưa có căn cứ coi đây là cuối toàn bộ Stage1.

Đã biên dịch lại hai lớp bằng `javac 25.0.2`, chạy từng ca trong tiến trình Java riêng và đối chiếu toàn bộ stdout của 8 ca cũ với bản lưu. Kết quả: **8/8 ca cũ đạt**. Hai ca lỗi mới đều làm chương trình dừng với `InputMismatchException` và mã thoát `1`; kết quả thực tế được ghi bên dưới. Không sửa mã Java ở lần kiểm tra này vì yêu cầu ban đầu chưa bắt buộc xử lý mọi loại nhập sai.

Trong bảng, `→` biểu thị thứ tự nhập; `3 4` là hai số cách nhau bằng khoảng trắng.

| Ca | Input theo thứ tự | Kết quả thực tế | Mã thoát | Đánh giá |
| --- | --- | --- | --- | --- |
| 1 | `1 → 0 → 2 → 3 4 → 0` | `32.0 °F`, diện tích `12.0`, kết thúc | 0 | Đạt demo liên tục |
| 2 | `1 → -40 → 0` | `-40.0 °F`, kết thúc | 0 | Đạt |
| 3 | `1 → 100 → 0` | `212.0 °F`, kết thúc | 0 | Đạt |
| 4 | `2 → 2.5 → 4 → 0` | Diện tích `10.0`, kết thúc | 0 | Đạt, kích thước nhập khác dòng |
| 5 | `0` | Kết thúc ngay; không hiện lại menu | 0 | Đạt |
| 6 | `9 → 1 → 0 → 0` | Báo lựa chọn không hợp lệ, cho chọn lại và tính được `32.0 °F` | 0 | Đạt |
| 7 | `2 → 0 4 → 2 → 3 4 → 0` | Báo kích thước phải > 0, sau đó tính được `12.0` | 0 | Đạt |
| 8 | `2 → 3 -1 → 0` | Báo kích thước phải > 0, kết thúc | 0 | Đạt |
| 9 (mới) | `abc` | `InputMismatchException` tại `nextInt()` | 1 | Ghi nhận giới hạn: chưa cho nhập lại |
| 10 (mới) | `2 → 3,4` | `InputMismatchException` tại `nextDouble()` | 1 | Ghi nhận giới hạn: chưa cho nhập lại |

Cả 8 ca cũ kết thúc bằng đúng một thông báo `Kết thúc chương trình.`. Hai ca mới không in kết quả tính toán hay thông báo kết thúc bình thường. Nhật ký đủ 10 ca nằm ở [input-output.md](input-output.md).

### Ca lỗi 1: Chữ thay cho lựa chọn menu

Input:

```text
abc
```

Stdout thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
```

Stderr thực tế:

```text
Exception in thread "main" java.util.InputMismatchException
	at java.base/java.util.Scanner.throwFor(Scanner.java:977)
	at java.base/java.util.Scanner.next(Scanner.java:1632)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2297)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2251)
	at week1.saturday.TemperatureAreaMenu.main(TemperatureAreaMenu.java:14)
```

Mã thoát: `1`. Đã tái hiện giới hạn xử lý nhập sai: chương trình dừng với `InputMismatchException`, chưa cho nhập lại. Đây không phải ca đạt tiêu chí phục hồi sau nhập sai.

### Ca lỗi 2: Dấu phẩy thay cho khoảng trắng giữa hai kích thước

Input:

```text
2
3,4
```

Stdout thực tế:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
```

Stderr thực tế:

```text
Exception in thread "main" java.util.InputMismatchException
	at java.base/java.util.Scanner.throwFor(Scanner.java:977)
	at java.base/java.util.Scanner.next(Scanner.java:1632)
	at java.base/java.util.Scanner.nextDouble(Scanner.java:2603)
	at week1.saturday.TemperatureAreaMenu.main(TemperatureAreaMenu.java:25)
```

Mã thoát: `1`. Đã tái hiện giới hạn xử lý nhập sai: chương trình dừng với `InputMismatchException`, chưa cho nhập lại. Đây không phải ca đạt tiêu chí phục hồi sau nhập sai.


### Tái hiện hai ca lỗi mới

Sau bước biên dịch ở trên, chạy lần lượt từ thư mục gốc dự án:

```sh
printf 'abc\n' | java -cp Stage1/target/menu-classes week1.saturday.TemperatureAreaMenu
printf '2\n3,4\n' | java -cp Stage1/target/menu-classes week1.saturday.TemperatureAreaMenu
```

Cả hai lệnh hiện ngoại lệ trên stderr và trả mã thoát `1`. Đây là kết quả đã quan sát, không phải ví dụ về xử lý lỗi thành công.

## Rubric tự đánh giá mini project tuần 1

Chưa tìm thấy rubric chính thức cho mốc “Bộ tiện ích Java trên dòng lệnh” trong tài liệu dự án. Bảng này là rubric tự đánh giá theo yêu cầu đã giao; không thay thế rubric của khóa học và không dùng để kết luận hoàn thành cả Stage1.

| Tiêu chí | Bằng chứng | Kết quả |
| --- | --- | --- |
| Có menu 1 / 2 / 0 và lặp đến khi thoát | Ca 1, 5, 6; chọn `0` không hiện lại menu | Đạt |
| Gọi lại hàm đã viết, không chép lại công thức | Hai lời gọi `TemperatureAndRectangle.celsiusToFahrenheit` và `rectangleArea` trong mã menu | Đạt qua đọc mã |
| Đổi nhiệt độ chính xác, cho phép nhiệt độ âm | Ca 1, 2, 3: `0 → 32`, `-40 → -40`, `100 → 212` | Đạt |
| Tính diện tích chính xác | Ca 1, 4: `3 × 4 = 12`, `2.5 × 4 = 10` | Đạt |
| Có danh sách chức năng, cách nhập và cách chạy | Các phần hướng dẫn phía trên | Đạt |
| Lưu ít nhất 5 input/output và chạy lại demo | 10 ca trong nhật ký, gồm demo liên tục và 2 ca lỗi mới | Đạt |
| Phản hồi lựa chọn ngoài menu và kích thước không dương | Ca 6, 7, 8 | Đạt |
| Phục hồi khi nhập chữ hoặc sai dấu phân cách (mở rộng, chưa bắt buộc) | Ca 9, 10 dừng với `InputMismatchException` | Chưa đạt phần mở rộng |

Kết luận mốc tuần 1: hoàn tất mini project theo phạm vi bắt buộc; đã bổ sung và chạy 2 ca nhập lỗi. Nếu mở rộng yêu cầu thành chương trình chịu được nhập sai, cần kiểm tra kiểu dữ liệu và cho nhập lại; hiện chưa kiểm tra toàn bộ các trường hợp như hết input, `NaN` hoặc vô cực.

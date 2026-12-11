# Kết quả chạy lại A4

Ngày kiểm tra: 2026-11-22. Môi trường: `javac 25.0.2`. Đã biên dịch lại mã menu, hai hàm dùng chung và bộ kiểm tra theo lệnh trong README.

## Bộ kiểm tra hành vi menu

```sh
java -cp Stage1/target/a4-classes week1.a4.TemperatureAreaMenuTest
```

Mã thoát bộ kiểm tra: `0`; stderr rỗng.

```text
PASS: Demo 1 -> 0, 2 -> 3 4, 0 -> thoat -> exit=0
PASS: Nhiet do am -> exit=0
PASS: 100 Celsius -> exit=0
PASS: Kich thuoc thap phan, khac dong -> exit=0
PASS: Thoat ngay -> exit=0
PASS: Chon ngoai menu roi chon lai -> exit=0
PASS: Kich thuoc 0 roi tinh lai -> exit=0
PASS: Kich thuoc am -> exit=0
CONFIRMED LIMITATION: D6 Bai 2: chu thay lua chon -> InputMismatchException, exit=1
CONFIRMED LIMITATION: D6 Bai 2: nhap 3,4 thay 3 4 -> InputMismatchException, exit=1
Results: 8 functional cases passed, 2 input-error limitations confirmed
```

8 ca chức năng đạt và 2 giới hạn nhập sai được tái hiện đúng. Bộ kiểm tra thành công không có nghĩa hai lỗi nhập đã được xử lý; chính tiến trình menu ở hai ca đó vẫn thoát với mã `1`.

## Demo liên tục bắt buộc

Input:

```text
1
0
2
3 4
0
```

Stdout thực tế; mã thoát `0`, stderr rỗng:

```text
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập nhiệt độ Celsius (có thể âm):
Kết quả: 0.0 °C = 32.0 °F
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):
Diện tích hình chữ nhật: 12.0
=== MENU ===
1. Đổi nhiệt độ Celsius sang Fahrenheit
2. Tính diện tích hình chữ nhật
0. Thoát
Dùng dấu chấm cho số thập phân (ví dụ: 2.5).
Nhập lựa chọn:
Kết thúc chương trình.
```

## Đối chiếu nhật ký đầy đủ

Chạy riêng lại từng input trong [nhật ký 10 ca](../saturday/input-output.md), đối chiếu chính xác toàn bộ stdout, stderr và mã thoát; cả 10 khớp bản lưu. Nhật ký giữ đầy đủ input/output của các ca, không chỉ kết quả rút gọn.

| Ca | Nội dung | Mã thoát menu | Đối chiếu |
| --- | --- | --- | --- |
| 1 | Demo liên tục theo yêu cầu | 0 | Khớp toàn bộ stdout và stderr |
| 2 | Nhiệt độ âm | 0 | Khớp toàn bộ stdout và stderr |
| 3 | Nhiệt độ 100 Celsius | 0 | Khớp toàn bộ stdout và stderr |
| 4 | Kích thước thập phân, nhập khác dòng | 0 | Khớp toàn bộ stdout và stderr |
| 5 | Thoát ngay | 0 | Khớp toàn bộ stdout và stderr |
| 6 | Lựa chọn ngoài menu rồi chọn lại | 0 | Khớp toàn bộ stdout và stderr |
| 7 | Kích thước bằng 0 rồi tính lại | 0 | Khớp toàn bộ stdout và stderr |
| 8 | Kích thước âm | 0 | Khớp toàn bộ stdout và stderr |
| 9 | Chữ thay cho lựa chọn menu | 1 | Khớp toàn bộ stdout và stderr |
| 10 | Dấu phẩy thay cho khoảng trắng giữa hai kích thước | 1 | Khớp toàn bộ stdout và stderr |

## Kết luận theo rubric

**A4 đạt**: có menu gọi hàm đã viết, hướng dẫn chức năng/cách nhập, demo liên tục đúng `0°C → 32°F`, `3 × 4 → 12`, chọn `0` kết thúc, nhật ký 10 input/output và hai ca lỗi kèm README cho Bài 2 D6.

Giữ đúng phạm vi chưa bắt buộc xử lý mọi loại nhập sai. Hai ca `abc` và `3,4` vẫn gây `InputMismatchException`; không đánh dấu đạt phần phục hồi nhập sai.

Tại thời điểm chốt A4 đã xác minh **4/5 module: A1, A2, A3, A4**. Xem [bản ghi tiến độ hiện tại](../sunday/error-review.md).

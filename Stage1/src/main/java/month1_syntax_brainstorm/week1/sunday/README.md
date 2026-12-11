# Chủ nhật - Tự giải thích một ý khó của tuần 01

Chủ đề: dùng điều kiện `&&` để kiểm tra mẫu số trước khi chia hai biến `int`.
Bài ghi dưới đây trình bày ý tưởng và một ca kiểm tra; lịch 15 phút là gợi ý tự luyện, không phải xác nhận người học đã hoàn thành buổi luyện.

## Tự luyện trong 15 phút, không nhìn lời giải

- Phút 0–3: chỉ đọc câu hỏi rồi che phần giải thích và mã nguồn bên dưới: “Với hai biến `int`, làm sao kiểm tra mẫu khác 0 và thương nguyên lớn hơn 2 mà không chia cho 0?”
- Phút 3–8: tự nói hoặc viết điều kiện, giải thích thứ tự kiểm tra bằng lời của mình.
- Phút 8–12: chọn tử số `7`, mẫu số `0`; ghi dự đoán kết quả và xem phép chia có được thực hiện không.
- Phút 12–15: chạy chương trình để đối chiếu; ghi lại điểm mình giải thích thiếu hoặc sai.

## Ý tưởng và giải thích

Mình cần hai điều kiện cùng đúng: mẫu số khác 0, rồi thương nguyên lớn hơn 2.
Vì phép chia số nguyên cho 0 gây `ArithmeticException`, mình phải kiểm tra mẫu trước:

```java
boolean accepted = denominator != 0 && numerator / denominator > 2;
```

`numerator` và `denominator` là biến `int`; `accepted` là biến `boolean` lưu kết quả đúng hoặc sai.
Java đánh giá `&&` từ trái sang phải. Nếu vế trái sai thì cả điều kiện chắc chắn sai, nên Java bỏ qua vế phải. Cơ chế này gọi là đánh giá ngắn mạch.

Với mẫu số bằng `0`, `denominator != 0` là `false`. Java gán `false` cho `accepted` mà không thực hiện phép chia; nhánh `else` được chạy.
Với mẫu khác `0`, Java mới tính thương và so sánh với `2`. Vì hai toán hạng đều là `int`, phép chia bỏ phần thập phân, không làm tròn.

Thứ tự viết điều kiện quyết định việc bảo vệ phép chia: viết `numerator / denominator > 2` trước thì phép chia có thể gây lỗi trước khi kiểm tra mẫu. Cũng không thay `&&` bằng `&`: với toán hạng boolean, `&` vẫn đánh giá cả hai vế.

## Một ca kiểm tra

Input là hai giá trị đặt sẵn trong [ShortCircuitDemo.java](ShortCircuitDemo.java), chưa nhập từ bàn phím.

| Input | Dự đoán | Lý do |
| --- | --- | --- |
| `numerator = 7`, `denominator = 0` | `accepted = false`, chạy nhánh `else`, không phát sinh ngoại lệ | Vế trái của `&&` sai nên bỏ qua phép chia ở vế phải |

Chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/sunday-classes
javac -encoding UTF-8 -d Stage1/target/sunday-classes Stage1/src/main/java/week1/sunday/ShortCircuitDemo.java
java -cp Stage1/target/sunday-classes week1.sunday.ShortCircuitDemo
```

Output mong đợi:

```text
Tử số: 7
Mẫu số: 0
Không đạt: mẫu bằng 0 hoặc thương nguyên không lớn hơn 2.
```

## Kết quả chạy thực tế

Đã biên dịch và chạy ngày 2026-11-22 bằng `javac 25.0.2`. Stdout khớp toàn bộ output mong đợi phía trên; stderr rỗng, mã thoát `0`. Ca kiểm tra đạt: chương trình chạy nhánh `else` và không phát sinh lỗi chia cho 0.

Ca này chỉ kiểm tra đường đi mẫu bằng 0; chưa kiểm tra các đường đi khi mẫu khác 0.

## Ôn lỗi và theo dõi A1–A5

- **Bài sai:** `LossyConversion` — ép số thực sang số nguyên làm mất phần thập phân.
- **Counterexample:** đầu vào `19.99`, bản sai in `19`; yêu cầu là giữ `19.99`.
- **Sửa bằng lời:** giữ biến kết quả ở kiểu `double`, bỏ ép sang `int`, rồi đối chiếu output với giá trị mong đợi.
- **Làm lại:** 23/11/2026, 20:00–20:15; ôn tiếp ngày 25/11 và 29/11 cùng giờ, theo giờ Việt Nam. Chưa đánh dấu đã làm.
- **A1–A5 đã đạt:** **5/5 hồ sơ**, có bằng chứng kiểm tra trong từng module.

Xem [bài sai, counterexample, cách sửa bằng lời và lịch làm lại](error-review.md). Bản ghi dùng định nghĩa A1 mới nhất và liên kết hồ sơ module nền tảng đã kiểm tra.

Bản tóm tắt hai bài D7 (thứ Tư) dùng để nộp A5: [Tự kiểm tra và giải thích](../a5/README.md).

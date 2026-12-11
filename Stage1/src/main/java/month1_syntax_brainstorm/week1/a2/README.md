# A2 - Biến thể và ca biên

Hoàn tất hai bài thứ Tư và thứ Năm bằng các hàm đã có, thêm điểm chạy chung [BoundaryVariantsModule](BoundaryVariantsModule.java) và bộ kiểm tra ca biên. Theo các lớp hiện có, biến thể Bài 2 của thứ Tư là **phân loại tam giác**, của thứ Năm là **tính số ngày tháng 2**. Module dùng dữ liệu đặt sẵn, không nhập bàn phím.

## Phạm vi và hợp đồng

| Bài / biến thể | Hàm | Miền đầu vào và kết quả |
| --- | --- | --- |
| Tìm max | `ElementaryExercises.maxOfThree(a, b, c)` | Ba số `int` bất kỳ; trả số lớn nhất, kể cả số âm và đồng hạng |
| Phân loại điểm | `ElementaryExercises.classifyScore(score)` | Điểm nguyên 0–10: 0–4 `chưa đạt`, 5–7 `đạt`, 8–10 `tốt`; ngoài miền ném `IllegalArgumentException` |
| Bài 2 thứ Tư: tam giác | `ElementaryExercises.classifyTriangle(a, b, c)` | Cạnh nguyên dương; tổng hai cạnh nhỏ phải lớn hơn cạnh lớn nhất; trả `đều`, `cân`, `thường`; dữ liệu không hợp lệ ném `IllegalArgumentException` |
| Kiểm tra năm nhuận | `LeapYear.isLeapYear(year)` | Năm nguyên dương theo quy tắc Gregory; trả `boolean`; năm không dương ném `IllegalArgumentException` |
| Bài 2 thứ Năm: tháng 2 | `FebruaryDays.daysInFebruary(year)` | Cùng hợp đồng năm với `isLeapYear`; gọi lại hàm đó, trả 29 hoặc 28 |

Các hàm tính toán không đọc/ghi console và không thay đổi trạng thái bên ngoài. `runDemo()` của từng lớp in ví dụ và được gọi từ module chung; các `main` cũ vẫn chạy riêng được. Với năm nhuận, quy tắc Gregory được áp dụng cho mọi năm nguyên dương, không mô phỏng lịch sử đổi lịch từng quốc gia.

Các thuật toán chính đã đúng trong mã ban đầu. Lần hoàn tất A2 này bổ sung cách chạy ghép, demo đủ ba loại tam giác, thêm ví dụ tháng 2 và kiểm tra các ca biên; không chép lại thuật toán thành lớp mới.

## Ca biên được kiểm tra

- Max: số lớn nhất ở từng vị trí, đồng hạng, ba số bằng nhau, toàn số âm, hai giới hạn `int`.
- Điểm: `0`, `4`, `5`, `7`, `8`, `10`; từ chối `-1`, `11` và các giá trị cực trị ngoài miền.
- Tam giác: đều, cân ở ba hoán vị, thường; từ chối cạnh 0 ở từng vị trí, cạnh âm, tam giác suy biến `1,2,3` ở ba hoán vị, bộ `1,1,3`.
- Tràn số khi cộng cạnh: ba cạnh `Integer.MAX_VALUE` vẫn là tam giác đều hợp lệ; phép cộng dùng `long`.
- Năm nhuận: năm `1`, `4`, `100`, `400`, `1900`, `2000`, `2024`, `2025`, `2100`, `2400`, `Integer.MAX_VALUE`; tháng 2 được kiểm tra tương ứng.
- Cả hai hàm về năm đều từ chối `0`, `-1`, `Integer.MIN_VALUE`.

## Phản ví dụ được giữ lại

| Quy tắc sai | Input | Kết quả sai | Kết quả đúng | Cách sửa bằng lời |
| --- | --- | --- | --- | --- |
| Khởi tạo max bằng 0 rồi chỉ cập nhật khi gặp số lớn hơn | `-5, -2, -8` | `0` | `-2` | Bắt đầu bằng một giá trị đầu vào hoặc so sánh trực tiếp ba số; 0 không thuộc bộ số này |
| Chia hết cho 4 là năm nhuận | `1900` | `true`, kéo theo 29 ngày tháng 2 | `false`, 28 ngày tháng 2 | Xử lý ngoại lệ năm thế kỷ: chia hết cho 400 thì nhuận; chia hết cho 100 còn lại thì không; sau đó mới xét chia hết cho 4 |

Năm `2000` kiểm tra chiều ngược lại: vẫn là năm nhuận dù chia hết cho 100, vì cũng chia hết cho 400. Với tam giác, `1,2,3` là ví dụ cho việc phải dùng bất đẳng thức **nghiêm ngặt**: tổng hai cạnh bằng cạnh còn lại tạo đoạn thẳng, không phải tam giác.

Các phản ví dụ được tái hiện trong [BoundaryVariantsTest](../../../../test/java/week1/a2/BoundaryVariantsTest.java); quy tắc sai không được đưa vào hàm sử dụng chính thức.

## Mã nguồn và cách chạy

- [ElementaryExercises](../wednesday/ElementaryExercises.java): max, điểm và tam giác.
- [LeapYear](../thursday/LeapYear.java): quy tắc năm nhuận.
- [FebruaryDays](../thursday/FebruaryDays.java): tái sử dụng kiểm tra năm nhuận.
- [BoundaryVariantsModule](BoundaryVariantsModule.java): điểm chạy chung.

Từ thư mục gốc dự án, dùng JDK 25:

```sh
mkdir -p Stage1/target/a2-classes
javac -encoding UTF-8 -d Stage1/target/a2-classes \
  Stage1/src/main/java/week1/wednesday/ElementaryExercises.java \
  Stage1/src/main/java/week1/thursday/LeapYear.java \
  Stage1/src/main/java/week1/thursday/FebruaryDays.java \
  Stage1/src/main/java/week1/a2/BoundaryVariantsModule.java \
  Stage1/src/test/java/week1/a2/BoundaryVariantsTest.java
java -cp Stage1/target/a2-classes week1.a2.BoundaryVariantsModule
java -cp Stage1/target/a2-classes week1.a2.BoundaryVariantsTest
```

## Kết quả

Đã chạy thật: **64/64 kiểm tra đạt**, demo và kiểm tra đều có mã thoát `0`, stderr rỗng. [RESULTS.md](RESULTS.md) lưu đầy đủ stdout, gồm hai phản ví dụ. A2 đạt trong phạm vi hợp đồng nêu trên.

Tại thời điểm chốt A2: **2/5 module đã xác minh đạt — A1, A2**. Xem [bản ghi tiến độ hiện tại](../sunday/error-review.md).

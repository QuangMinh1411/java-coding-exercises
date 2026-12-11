# A3 - Hồ sơ debug: sửa 5 lỗi Java

Hồ sơ này đóng gói bài “Sửa 5 lỗi biên dịch” từ thứ Sáu, dùng lại toàn bộ bản lỗi, bản sửa và regression test hiện có. Phân loại theo hành vi thực tế: **3 lỗi biên dịch, 1 lỗi khởi chạy, 1 lỗi logic**. Không đổi các ví dụ thành lỗi biên dịch khác vì sẽ làm mất bài học kiểm tra output.

## Phiên bản lỗi, nguyên nhân và bản sửa

| Ca / phân loại | Phiên bản lỗi | Dấu hiệu regression test bắt được | Nguyên nhân và cách sửa | Bản sửa / output mong đợi |
| --- | --- | --- | --- | --- |
| MissingSemicolon — biên dịch | [Bản lỗi](../friday/broken/MissingSemicolon.java.txt) | `javac exit=1`, `';' expected` | Câu lệnh `println` thiếu dấu kết thúc. Thêm `;` sau lời gọi. | [Bản sửa](../friday/MissingSemicolon.java) → `Hello Java` |
| WrongMainCase — khởi chạy | [Bản lỗi](../friday/broken/WrongMainCase.java.txt) | Biên dịch được; `java exit=1`, `Main method not found` | Java phân biệt hoa/thường. `Main` không phải điểm vào mà launcher yêu cầu; đổi thành `public static void main(String[] args)`. | [Bản sửa](../friday/WrongMainCase.java) → `Hello Java` |
| UndeclaredVariable — biên dịch | [Bản lỗi](../friday/broken/UndeclaredVariable.java.txt) | `javac exit=1`, `cannot find symbol`, biến `age` | Sử dụng biến chưa được khai báo trong phạm vi. Khai báo và gán `age = 18` trước khi in. | [Bản sửa](../friday/UndeclaredVariable.java) → `18` |
| LossyConversion — logic | [Bản lỗi](../friday/broken/LossyConversion.java.txt) | Biên dịch và chạy thành công; `expected <19.99> but was <19>` | Ép `double` sang `int` bỏ phần thập phân, trái yêu cầu giữ `19.99`. Giữ biến kết quả là `double` và bỏ ép kiểu. | [Bản sửa](../friday/LossyConversion.java) → `19.99` |
| MissingBrace — biên dịch | [Bản lỗi](../friday/broken/MissingBrace.java.txt) | `javac exit=1`, `reached end of file while parsing` | Thiếu ngoặc đóng lớp sau khối `main`; compiler gặp cuối file khi khối chưa đóng. Thêm `}` đóng lớp. | [Bản sửa](../friday/MissingBrace.java) → `Hello Java` |

Các bản lỗi dùng đuôi `.java.txt` để không làm hỏng quá trình biên dịch dự án. Regression test tự sao chép từng bản sang thư mục tạm, đổi về tên `.java` trước khi biên dịch; bản lỗi và bản sửa được kiểm tra riêng, không dùng chung file `.class` cũ.

## Regression test và cách tái hiện

Mã nộp: [FiveErrorsRegressionTest.java](../../../../test/java/week1/friday/FiveErrorsRegressionTest.java). Không cần thư viện ngoài; chạy từ thư mục gốc dự án với JDK 25.

Trước sửa:

```sh
java Stage1/src/test/java/week1/friday/FiveErrorsRegressionTest.java Stage1/src/main/java/week1/friday/broken
```

Sau sửa, chạy cùng test và cùng đáp án mong đợi:

```sh
java Stage1/src/test/java/week1/friday/FiveErrorsRegressionTest.java
```

Test xử lý từng chương trình độc lập: biên dịch và kiểm tra mã thoát; nếu biên dịch thành công thì khởi chạy và kiểm tra mã thoát; cuối cùng so sánh chính xác toàn bộ output với chuỗi mong đợi, gồm cả xuống dòng. Một ca sai không ngăn test kiểm tra các ca còn lại. Nếu có ca thất bại, test tổng kết rồi ném `AssertionError`; thư mục tạm được dọn sau mỗi ca.

## Phản ví dụ cho cách kiểm tra thiếu

Với `value = 19.99`, bản lỗi `LossyConversion` vẫn biên dịch và thoát bình thường nhưng in `19`. Vì vậy, chỉ kiểm tra biên dịch hoặc mã thoát sẽ bỏ sót lỗi. Regression test cần giữ đáp án `19.99` và so sánh output; thay đáp án thành `19` để test xanh sẽ che lỗi.

Tương tự, compiler chấp nhận phương thức tên `Main`, nên phải thực sự khởi chạy chương trình để phát hiện lỗi điểm vào.

## Kết quả nộp và rubric

[RESULTS.md](RESULTS.md) lưu output thực tế trước/sau sửa ngày 2026-11-22.

| Yêu cầu A3 | Bằng chứng | Kết quả |
| --- | --- | --- |
| Có phiên bản lỗi | 5 file `.java.txt` trong bảng | Đạt |
| Regression test bắt được lỗi | Bản lỗi: từng ca đều `FAIL`, tổng `0 passed, 5 failed`, mã thoát `1` | Đạt |
| Có bản sửa | 5 file `.java` trong bảng | Đạt |
| Bản sửa vượt qua cùng test | `5 passed, 0 failed`, mã thoát `0` | Đạt |
| Giải thích nguyên nhân và cách sửa | Bảng phân tích từng ca; phân biệt compile, khởi chạy, logic | Đạt |

**A3 đạt** theo yêu cầu được giao. Tại thời điểm chốt A3 đã xác minh **3/5 module: A1, A2, A3**. Xem [bản ghi tiến độ hiện tại](../sunday/error-review.md).

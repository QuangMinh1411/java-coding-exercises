# HelloJava — Tuần 1, thứ Hai

Lớp `month1_syntax_brainstorm.week1.monday.HelloJava` có phương thức `main`, in ba dòng giới thiệu rồi in kết quả ba biểu thức.

## Dự đoán trước khi chạy

| Biểu thức | Dự đoán | Giải thích |
| --- | --- | --- |
| `7/2` | `3` | Hai toán hạng là `int`: chia số nguyên, bỏ phần lẻ. |
| `7/2.0` | `3.5` | `2.0` là `double`, nên thực hiện phép chia số thực. |
| `(2+3)*4` | `20` | Tính trong ngoặc trước: `5 * 4`. |

## Biên dịch và chạy từ terminal

Yêu cầu: đã cài JDK và có `javac`, `java` trong `PATH` (dự án dùng JDK 25).
Mở terminal tại thư mục gốc `java-coding-exercises`, chạy:

```sh
mkdir -p Stage1/target/classes
javac -encoding UTF-8 -d Stage1/target/classes Stage1/src/main/java/week1/monday/HelloJava.java
java -cp Stage1/target/classes week1.monday.HelloJava
```

`javac` tạo bytecode tại `Stage1/target/classes/week1/monday/HelloJava.class`.
`java` chạy bằng tên lớp đầy đủ, gồm package `week1.monday`.
Sau khi sửa mã, chạy lại cả ba lệnh để biên dịch phiên bản mới.

## Kết quả mong đợi

```text
Xin chào, Java!
Mình đang học lập trình Java ở Stage1.
Đây là bài thực hành đầu tiên của tuần 1.
7/2 = 3
7/2.0 = 3.5
(2+3)*4 = 20
```

Đối chiếu ba dòng cuối với bảng dự đoán để kiểm tra kết quả.

Đã biên dịch và chạy hai lần từ terminal bằng các lệnh trên với JDK 25.0.2.
Cả hai lần đều in đúng sáu dòng mong đợi; ba phép tính khớp dự đoán.

## Phép chia an toàn — SafeDivision

`SafeDivision.java` dùng hai phiên bản `safeDivide`: `int` cho phép chia số nguyên,
`double` cho phép chia số thực. Mỗi phiên bản kiểm tra mẫu số trước khi chia,
trả về chuỗi kết quả hoặc thông báo nếu mẫu bằng `0`.

Chạy từ thư mục gốc `java-coding-exercises`:

```sh
mkdir -p Stage1/target/classes
javac -encoding UTF-8 -d Stage1/target/classes Stage1/src/main/java/week1/monday/SafeDivision.java
java -cp Stage1/target/classes week1.monday.SafeDivision
```

Kết quả mong đợi:

```text
7/2 = 3
7/2.0 = 3.5
1/0 = Không thể chia cho 0.
```

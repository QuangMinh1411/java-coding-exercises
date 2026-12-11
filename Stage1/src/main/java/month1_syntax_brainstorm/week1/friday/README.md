# Thực hành nhận diện và sửa 5 lỗi Java

Môi trường kiểm tra thực tế: `javac 25.0.2`. Mỗi bản lỗi được biên dịch riêng bằng `javac`, sau đó chạy bằng `java` nếu biên dịch thành công. Cả 5 bản sửa đã được biên dịch và chạy; đầu ra được đối chiếu với kết quả mong đợi.

Các bản lỗi nằm trong `broken/` với đuôi `.java.txt` để lưu bài thực hành mà không làm hỏng quá trình biên dịch dự án. Khi kiểm tra, sao chép từng bản vào thư mục tạm và đổi đuôi thành `.java`. Năm file `.java` ở thư mục này là các bản đã sửa, có thể chạy trong IntelliJ IDEA.

## Bảng lỗi → thông báo compiler → nguyên nhân → cách sửa

| Bản lỗi | Thông báo compiler thực tế | Nguyên nhân / phân loại | Cách sửa | Kết quả sau sửa |
| --- | --- | --- | --- | --- | --- |
| [Thiếu `;`](broken/MissingSemicolon.java.txt) | `error: ';' expected` | Compile: câu lệnh chưa kết thúc. | [Thêm `;` sau `println(...)`.](MissingSemicolon.java) | `Hello Java` |
| [Sai chữ hoa `Main`](broken/WrongMainCase.java.txt) | Không có; biên dịch thành công. Khi chạy: `Error: Main method not found in class week1.friday.WrongMainCase, please define the main method as:` | Khởi chạy: `Main` là tên hợp lệ nhưng không phải điểm vào `main`. | [Đổi `Main` thành `main`, giữ chữ ký `public static void main(String[] args)`.](WrongMainCase.java) | `Hello Java` |
| [Biến chưa khai báo](broken/UndeclaredVariable.java.txt) | `error: cannot find symbol`; `symbol: variable age` | Compile: biến `age` chưa được khai báo trong phạm vi sử dụng. | [Thêm `int age = 18;` trước khi in.](UndeclaredVariable.java) | `18` |
| [Ép kiểu mất dữ liệu](broken/LossyConversion.java.txt) | Không có; biên dịch và chạy thành công, nhưng in `19` thay vì `19.99`. | Logic: ép `(int)` bỏ phần thập phân, không làm tròn. | [Dùng `double result = value;` để giữ phần thập phân.](LossyConversion.java) | `19.99` |
| [Thiếu ngoặc `}`](broken/MissingBrace.java.txt) | `error: reached end of file while parsing` | Compile: thiếu ngoặc đóng lớp, compiler gặp cuối file khi vẫn đang chờ ngoặc. | [Thêm `}` đóng lớp sau khi đóng `main`.](MissingBrace.java) | `Hello Java` |

## Nhật ký thực tế trước và sau sửa

Thông báo bên dưới được ghi trực tiếp từ lần kiểm tra. Mã thoát `0` là thành công; mã khác `0` là thất bại. Lệnh biên dịch bản lỗi được chạy trong thư mục tạm riêng, sau khi đổi đuôi file về `.java`.

### MissingSemicolon

Bản lỗi: `javac -encoding UTF-8 -d broken-classes MissingSemicolon.java` → mã thoát `1`.

```text
MissingSemicolon.java:5: error: ';' expected
        System.out.println("Hello Java")
                                        ^
1 error
```

Không chạy bản lỗi vì biên dịch thất bại.

Bản sửa: `javac -encoding UTF-8 -d fixed-classes <đường-dẫn-bản-sửa>/MissingSemicolon.java` → mã thoát `0`, không có thông báo.

Chạy: `java -cp fixed-classes week1.friday.MissingSemicolon` → mã thoát `0`.

```text
Hello Java
```

### WrongMainCase

Bản lỗi: `javac -encoding UTF-8 -d broken-classes WrongMainCase.java` → mã thoát `0`.

Compiler không xuất thông báo.

Chạy: `java -cp broken-classes week1.friday.WrongMainCase` → mã thoát `1`.

```text
Error: Main method not found in class week1.friday.WrongMainCase, please define the main method as:
   public static void main(String[] args)
or a JavaFX application class must extend javafx.application.Application
```

Bản sửa: `javac -encoding UTF-8 -d fixed-classes <đường-dẫn-bản-sửa>/WrongMainCase.java` → mã thoát `0`, không có thông báo.

Chạy: `java -cp fixed-classes week1.friday.WrongMainCase` → mã thoát `0`.

```text
Hello Java
```

### UndeclaredVariable

Bản lỗi: `javac -encoding UTF-8 -d broken-classes UndeclaredVariable.java` → mã thoát `1`.

```text
UndeclaredVariable.java:5: error: cannot find symbol
        System.out.println(age);
                           ^
  symbol:   variable age
  location: class UndeclaredVariable
1 error
```

Không chạy bản lỗi vì biên dịch thất bại.

Bản sửa: `javac -encoding UTF-8 -d fixed-classes <đường-dẫn-bản-sửa>/UndeclaredVariable.java` → mã thoát `0`, không có thông báo.

Chạy: `java -cp fixed-classes week1.friday.UndeclaredVariable` → mã thoát `0`.

```text
18
```

### LossyConversion

Bản lỗi: `javac -encoding UTF-8 -d broken-classes LossyConversion.java` → mã thoát `0`.

Compiler không xuất thông báo.

Chạy: `java -cp broken-classes week1.friday.LossyConversion` → mã thoát `0`.

```text
19
```

Bản sửa: `javac -encoding UTF-8 -d fixed-classes <đường-dẫn-bản-sửa>/LossyConversion.java` → mã thoát `0`, không có thông báo.

Chạy: `java -cp fixed-classes week1.friday.LossyConversion` → mã thoát `0`.

```text
19.99
```

### MissingBrace

Bản lỗi: `javac -encoding UTF-8 -d broken-classes MissingBrace.java` → mã thoát `1`.

```text
MissingBrace.java:6: error: reached end of file while parsing
    }
     ^
1 error
```

Không chạy bản lỗi vì biên dịch thất bại.

Bản sửa: `javac -encoding UTF-8 -d fixed-classes <đường-dẫn-bản-sửa>/MissingBrace.java` → mã thoát `0`, không có thông báo.

Chạy: `java -cp fixed-classes week1.friday.MissingBrace` → mã thoát `0`.

```text
Hello Java
```

## Phân biệt các loại lỗi

- **Lỗi compile:** thiếu `;`, biến chưa khai báo, thiếu ngoặc. `javac` báo lỗi; cần sửa trước khi chạy.
- **Lỗi khởi chạy:** `Main` thay cho `main`. `javac` thành công, nhưng lệnh `java` không tìm thấy điểm vào. Thân phương thức chưa được chạy. Đây không phải lỗi compile hay trường hợp chạy ra kết quả sai.
- **Lỗi logic:** `(int) 19.99` cho `19`. Cả `javac` và `java` đều thành công, nhưng kết quả không đạt yêu cầu giữ phần thập phân. Cần so sánh đầu ra thực tế với kết quả mong đợi.
- **Lỗi thực thi trong thân chương trình:** chẳng hạn chia một số nguyên cho biến có giá trị `0`, gây `ArithmeticException` khi chạy. Khác với lỗi logic, chương trình dừng vì ngoại lệ. Trường hợp này chỉ để đối chiếu, không nằm trong 5 bản lỗi trên.

### Phân biệt ép kiểu tường minh với chuyển kiểu ngầm định

Trong bản lỗi thứ tư, yêu cầu là giữ giá trị `19.99`. Việc ép `(int)` được Java cho phép, nhưng làm mất phần thập phân nên sai yêu cầu. Sửa bằng `double result = value;`.

Nếu bỏ `(int)` mà vẫn giữ `int result = value;`, compiler lại chặn việc chuyển kiểu thu hẹp ngầm định. Thông báo thực tế của biến thể này:

```text
LossyConversion.java:6: error: incompatible types: possible lossy conversion from double to int
        int result = value;
                     ^
1 error
```

Thêm `(int)` giúp biến thể này biên dịch, nhưng không đáp ứng yêu cầu giữ phần thập phân.

## Tự chạy lại một ví dụ

Từ thư mục gốc dự án (cần JDK), dùng thư mục tạm để tránh chạy nhầm file `.class` cũ:

```sh
example_dir="$(mktemp -d)"
cp Stage1/src/main/java/week1/friday/broken/WrongMainCase.java.txt "$example_dir/WrongMainCase.java"
javac -encoding UTF-8 -d "$example_dir/broken-classes" "$example_dir/WrongMainCase.java"
java -cp "$example_dir/broken-classes" week1.friday.WrongMainCase

javac -encoding UTF-8 -d "$example_dir/fixed-classes" Stage1/src/main/java/week1/friday/WrongMainCase.java
java -cp "$example_dir/fixed-classes" week1.friday.WrongMainCase
```

Thay `WrongMainCase` bằng tên ví dụ khác để kiểm tra. Chỉ chạy bản lỗi nếu bước `javac` của bản đó thành công.

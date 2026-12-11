# BÀI GIẢNG CHUYÊN SÂU & TỔNG HỢP KIẾN THỨC
## CHƯƠNG 2: ELEMENTARY PROGRAMMING (LẬP TRÌNH CĂN BẢN)
*Giáo trình tham chiếu: "Introduction to Java Programming and Data Structures, Comprehensive Version" (12th Edition, Global Edition) - Y. Daniel Liang (Trang 55 – 98)*
*Biên soạn: Giảng viên Bộ môn Kỹ thuật Phần mềm / Công nghệ Thông tin*

---

## 1. MỤC TIÊU HỌC TẬP VÀ CÁC KIẾN THỨC TIÊN QUYẾT

### 1.1. Mục tiêu học tập (Learning Objectives) [§2.1–§2.19, Trang 55–56]
Sau khi hoàn thành chương này, sinh viên cần làm chủ các chuẩn đầu ra sau:
1. **Viết được các chương trình Java thực hiện các phép tính toán số học căn bản** thông qua việc khai báo và thao tác trên biến số [§2.2].
2. **Thu nhận dữ liệu nhập từ bàn phím (console input)** bằng cách khởi tạo và sử dụng đối tượng thuộc lớp `Scanner` trong gói `java.util` [§2.3].
3. **Hiểu và áp dụng đúng quy tắc đặt định danh (identifiers)** cho tên lớp (class), phương thức (method), biến (variable) và hằng số (constant) [§2.4].
4. **Khai báo (declare), gán giá trị (assign), và xác định phạm vi (scope)** của các biến nguyên thủy trong bộ nhớ [§2.5, §2.6].
5. **Sử dụng hằng số có tên (named constants)** với từ khóa `final` để bảo toàn dữ liệu bất biến và tăng tính bảo trì của mã nguồn [§2.7].
6. **Tuân thủ quy ước đặt tên (naming conventions)** chuẩn mực của cộng đồng phát triển Java [§2.8].
7. **Phân biệt và lựa chọn chính xác 6 kiểu dữ liệu số nguyên thủy**: `byte`, `short`, `int`, `long`, `float`, `double` cùng các toán tử số học `+`, `-`, `*`, `/`, `%` và hàm số mũ `Math.pow(a, b)` [§2.9].
8. **Viết đúng các hằng số trực tiếp (numeric literals)** ở các hệ đếm (thập phân, nhị phân `0b`, bát phân `0`, thập lục phân `0x`), phân biệt hậu tố kiểu dữ liệu (`L`, `F`, `D`), ký pháp khoa học (scientific notation `E`), và sử dụng dấu gạch dưới `_` tăng tính trực quan [§2.10].
9. **Sử dụng công cụ tương tác dòng lệnh JShell (REPL)** để kiểm thử nhanh biểu thức và câu lệnh đơn lẻ mà không cần tạo lớp hoàn chỉnh [§2.11].
10. **Đánh giá biểu thức và nắm vững thứ tự ưu tiên của toán tử (operator precedence)** và tính kết hợp (associativity) [§2.12].
11. **Hiểu cơ chế đọc thời gian hệ thống** với `System.currentTimeMillis()` dựa trên mốc kỷ nguyên UNIX (UNIX epoch) [§2.13].
12. **Thành thạo toán tử gán tăng cường (augmented assignment operators)** như `+=`, `-=`, `*=`, `/=`, `%=` [§2.14].
13. **Phân biệt triệt để cơ chế tiền tố (prefix) và hậu tố (postfix)** của toán tử tăng/giảm (`++`, `--`) [§2.15].
14. **Nắm vững cơ chế chuyển đổi kiểu dữ liệu (numeric type conversions)**: ép kiểu mở rộng ngầm định (widening / implicit casting) và ép kiểu thu hẹp tường minh (narrowing / explicit casting) [§2.16].
15. **Vận dụng quy trình phát triển phần mềm chuẩn mực (Software Development Life Cycle)** gồm 7 pha: Đặc tả yêu cầu, Phân tích, Thiết kế, Cài đặt, Kiểm thử, Triển khai và Bảo trì [§2.17].
16. **Nhận diện và phòng tránh các lỗi lập trình kinh điển**: tràn số nguyên (integer overflow), chia nguyên ngoài ý muốn (unintended integer division), lỗi làm tròn số thực (round-off error), và lạm dụng khởi tạo đối tượng `Scanner` [§2.19].

### 1.2. Kiến thức tiên quyết (Prerequisites)
* **Từ Chương 1:** Cấu trúc khung của một chương trình Java cơ bản, phương thức điểm vào `public static void main(String[] args)`, lệnh xuất dữ liệu chuẩn `System.out.println()` và `System.out.print()`, cấu trúc khối lệnh bằng cặp ngoặc nhọn `{}`, kết thúc câu lệnh bằng dấu chấm phẩy `;`, cùng chu trình biên dịch `javac` sang mã bytecode (`.class`) và thực thi qua máy ảo JVM `java`.
* **[Kiến thức bổ sung của giảng viên]:** Nền tảng toán học đại số trung học (thứ tự thực hiện phép tính, biểu thức phân số, tỷ lệ phần trăm) và tư duy logic tuần tự giải quyết bài toán theo mô hình IPO (Input - Process - Output).

---

## 2. CÁC KHÁI NIỆM QUAN TRỌNG VÀ ĐỊNH NGHĨA CHÍNH XÁC

* **Định danh (Identifier)** [§2.4, Trang 62]: Là tên gọi do lập trình viên đặt để định danh cho các thành phần trong chương trình như biến, hằng số, phương thức, lớp, gói (packages).
* **Biến (Variable)** [§2.2, §2.5, Trang 57, 62]: Là một ô nhớ được định danh trong bộ nhớ máy tính dùng để lưu trữ giá trị có thể thay đổi trong quá trình thực thi chương trình. Mỗi biến sở hữu: Tên (name), Kiểu dữ liệu (data type) và Giá trị (value).
* **Kiểu dữ liệu nguyên thủy (Primitive Data Types)** [§2.2, §2.9, Trang 57, 67]: Các kiểu dữ liệu cơ bản được xây dựng sẵn trong Java, không phải là đối tượng. Java cung cấp 8 kiểu nguyên thủy, trong đó Chương 2 tập trung vào 6 kiểu số: 4 kiểu số nguyên (`byte`, `short`, `int`, `long`) và 2 kiểu số thực dấu phẩy động (`float`, `double`).
* **Số thực dấu phẩy động (Floating-Point Numbers)** [§2.2, §2.9, Trang 57, 67]: Là số thực có chứa phần thập phân, được máy tính biểu diễn theo chuẩn nhị phân quốc tế **IEEE 754**.
* **Hằng số trực tiếp (Literal)** [§2.10, Trang 70]: Là giá trị hằng số cố định xuất hiện trực tiếp trong mã nguồn chương trình (ví dụ: `34`, `0.305`, `100L`, `1.5e-3`).
* **Hằng số có tên (Named Constant / Final Variable)** [§2.7, Trang 65]: Là định danh đại diện cho một giá trị cố định, vĩnh viễn không thay đổi trong suốt vòng đời chương trình; được khai báo bằng từ khóa `final`.
* **Toán tử gán (Assignment Operator `=`) & Biểu thức gán (Assignment Expression)** [§2.6, Trang 64]: Toán tử `=` dùng để lấy giá trị từ vế phải gán vào vùng nhớ của biến ở vế trái. Bản thân câu lệnh gán cũng là một biểu thức trả về giá trị vừa được gán.
* **Toán tử số học (Arithmetic Operators)** [§2.9.2, Trang 68]: Các ký hiệu thực hiện phép tính toán học: cộng `+`, trừ `-`, nhân `*`, chia `/`, và chia lấy phần dư `%` (remainder/modulo).
* **Phép chia nguyên (Integer Division)** [§2.9.2, Trang 68]: Phép chia giữa hai toán hạng đều là số nguyên; kết quả trả về là thương số nguyên, phần thập phân bị cắt bỏ hoàn toàn (truncate), không làm tròn.
* **Mô hình IPO (Input - Process - Output)** [§2.3, Trang 61]: Kiến trúc tuần tự căn bản của phần mềm sơ cấp gồm ba giai đoạn: Nhập dữ liệu (Input) -> Xử lý tính toán (Process) -> Xuất kết quả (Output).
* **Nhập theo thẻ (Token-Based Input)** [§2.3, Trang 60, §12.11.4]: Phương thức đọc dữ liệu của `Scanner` (như `nextInt()`, `nextDouble()`), trong đó dữ liệu được phân tách bằng các ký tự khoảng trắng (whitespaces: dấu cách, tab, dấu xuống dòng).
* **Ép kiểu (Type Casting)** [§2.16, Trang 81]: Thao tác chuyển đổi giá trị từ kiểu dữ liệu này sang kiểu dữ liệu khác. Bao gồm:
  * *Widening (Mở rộng)*: Chuyển từ kiểu có miền giá trị hẹp sang kiểu rộng hơn (diễn ra tự động).
  * *Narrowing (Thu hẹp)*: Chuyển từ kiểu có miền giá trị rộng sang hẹp hơn (bắt buộc lập trình viên phải ép kiểu tường minh, có nguy cơ mất mát dữ liệu).
* **Kỷ nguyên UNIX (UNIX Epoch)** [§2.13, Trang 76]: Mốc thời gian chuẩn quốc tế được quy ước là nửa đêm ngày 01 tháng 01 năm 1970 GMT (00:00:00 GMT, Jan 1, 1970).
* **REPL (Read-Evaluate-Print Loop)** [§2.11, Trang 72]: Môi trường lập trình tương tác dòng lệnh cho phép đọc biểu thức, đánh giá tính toán và in kết quả ngay lập tức (hiện thực qua công cụ `jshell`).

---

## 3. GIẢI THÍCH NGUYÊN LÝ HOẠT ĐỘNG TỪNG BƯỚC

### 3.1. Cơ chế cấp phát và gán giá trị vùng nhớ cho biến [§2.2, §2.5, Trang 57, 63]
Khi thực thi câu lệnh khai báo và gán:
```java
double radius = 20.0;
```
1. **Bước 1 (Declaration):** Trình biên dịch thông báo cho hệ thống cấp phát chính xác 64-bit (8 bytes) trên ngăn xếp (stack memory) cho định danh `radius` với kiểu dữ liệu `double`.
2. **Bước 2 (Initialization/Assignment):** Toán tử gán `=` nạp mẫu bit nhị phân tương ứng với giá trị thực `20.0` (theo định dạng chuẩn IEEE 754) vào chính xác địa chỉ bộ nhớ được gán cho `radius`.
3. **Bước 3 (Evaluation):** Khi biến `radius` xuất hiện trong một biểu thức tiếp theo (ví dụ `radius * radius * 3.14159`), CPU truy xuất trực tiếp giá trị tại ô nhớ này để chuyển vào thanh ghi (register) của ALU phục vụ phép nhân.

### 3.2. Cơ chế tiền tố (`++var`) vs. Hậu tố (`var++`) [§2.15, Trang 79–80]
Xét hai cơ chế tăng biến lên 1 đơn vị:
* **Tiền tố (Pre-increment: `++var`):**
  1. Biến `var` được tăng giá trị lên 1 ngay lập tức trong ô nhớ: `var = var + 1`.
  2. Giá trị **mới** của `var` được trả về để tham gia vào biểu thức xung quanh.
  * *Ví dụ:* `int i = 1; int j = ++i;` -> Bước 1: `i` thành 2; Bước 2: `j` nhận giá trị 2. (Kết quả: `i = 2, j = 2`).
* **Hậu tố (Post-increment: `var++`):**
  1. Giá trị **hiện tại (cũ)** của `var` được lưu tạm vào một biến ảo của hệ thống để tham gia vào biểu thức hiện thời.
  2. Biến `var` trong ô nhớ được tăng lên 1: `var = var + 1`.
  * *Ví dụ:* `int i = 1; int j = i++;` -> Bước 1: `j` nhận giá trị cũ là 1; Bước 2: `i` trong ô nhớ tăng thành 2. (Kết quả: `i = 2, j = 1`).

```mermaid
graph TD
    subgraph PreIncrement ["Tiền tố: int j = ++i (với i = 1)"]
        A1[Bắt đầu: i = 1] --> B1["Tăng i: i = i + 1 (i = 2)"]
        B1 --> C1["Trả về giá trị mới cho biểu thức: j = 2"]
        C1 --> D1["Kết quả: i = 2, j = 2"]
    end
    subgraph PostIncrement ["Hậu tố: int j = i++ (với i = 1)"]
        A2[Bắt đầu: i = 1] --> B2["Lưu giá trị cũ tạm thời: temp = 1"]
        B2 --> C2["Tăng i trong ô nhớ: i = i + 1 (i = 2)"]
        C2 --> D2["Gán giá trị cũ cho biểu thức: j = temp = 1"]
        D2 --> E2["Kết quả: i = 2, j = 1"]
    end
```

### 3.3. Thuật toán trích xuất thời gian hiện tại từ `System.currentTimeMillis()` [§2.13, Trang 76–77]
Phương thức `System.currentTimeMillis()` trả về tổng số mili-giây trôi qua tính từ mốc 00:00:00 GMT ngày 01/01/1970 (UNIX epoch). Thuật toán phân giải thành giờ, phút, giây hiện tại (GMT) diễn ra như sau:
1. **Tổng số giây (`totalSeconds`):** Lấy tổng mili-giây chia nguyên cho 1000:
   $$\text{totalSeconds} = \text{totalMilliseconds} / 1000$$
2. **Giây hiện tại (`currentSecond`):** Lấy phần dư của tổng số giây khi chia cho 60:
   $$\text{currentSecond} = \text{totalSeconds} \% 60$$
3. **Tổng số phút (`totalMinutes`):** Lấy tổng số giây chia nguyên cho 60:
   $$\text{totalMinutes} = \text{totalSeconds} / 60$$
4. **Phút hiện tại (`currentMinute`):** Lấy phần dư của tổng số phút khi chia cho 60:
   $$\text{currentMinute} = \text{totalMinutes} \% 60$$
5. **Tổng số giờ (`totalHours`):** Lấy tổng số phút chia nguyên cho 60:
   $$\text{totalHours} = \text{totalMinutes} / 60$$
6. **Giờ hiện tại (`currentHour` GMT):** Lấy phần dư của tổng số giờ khi chia cho 24:
   $$\text{currentHour} = \text{totalHours} \% 24$$

---

## 4. THUẬT TOÁN, KIẾN TRÚC, BẢNG VÀ SƠ ĐỒ QUAN TRỌNG

### 4.1. Sơ đồ quy trình phát triển phần mềm (Software Development Life Cycle) [§2.17, Hình 2.9, Trang 83]

```mermaid
graph TD
    Req["1. Đặc tả yêu cầu (Requirements Specification)<br><i>Hiểu rõ vấn đề và tài liệu hóa chức năng phần mềm</i>"] --> Analysis["2. Phân tích hệ thống (System Analysis)<br><i>Xác định dữ liệu đầu vào (Input), đầu ra (Output) và công thức</i>"]
    Analysis --> Design["3. Thiết kế hệ thống (System Design)<br><i>Thiết kế thuật toán, luồng xử lý từng bước (IPO)</i>"]
    Design --> Impl["4. Cài đặt mã nguồn (Implementation / Coding)<br><i>Viết mã lệnh bằng ngôn ngữ Java</i>"]
    Impl --> Test["5. Kiểm thử (Testing)<br><i>Chạy thử với bộ dữ liệu mẫu, phát hiện và gỡ lỗi</i>"]
    Test --> Deploy["6. Triển khai (Deployment)<br><i>Phát hành cho người dùng cuối sử dụng</i>"]
    Deploy --> Maint["7. Bảo trì (Maintenance)<br><i>Sửa lỗi phát sinh, nâng cấp tính năng định kỳ</i>"]
    
    Test -.->|Phát hiện lỗi logic / thiếu sót| Impl
    Test -.->|Lỗi cấu trúc giải thuật| Design
    Design -.->|Thiếu dữ liệu đầu vào| Analysis
```

### 4.2. Bảng tổng hợp 6 kiểu dữ liệu số nguyên thủy trong Java [§2.9, Bảng 2.1, Trang 67]

| Kiểu dữ liệu | Dung lượng lưu trữ | Miền giá trị (Range) | Số chữ số có nghĩa | Ghi chú & Ứng dụng |
| :--- | :--- | :--- | :--- | :--- |
| **`byte`** | 8 bits (1 byte) có dấu | $-2^7$ đến $2^7 - 1$ ($-128$ đến $127$) | Không áp dụng | Tiết kiệm bộ nhớ trong mảng lớn xử lý file/nhị phân |
| **`short`** | 16 bits (2 bytes) có dấu | $-2^{15}$ đến $2^{15} - 1$ ($-32,768$ đến $32,767$) | Không áp dụng | Ít dùng, chủ yếu tương thích phần cứng cũ |
| **`int`** | 32 bits (4 bytes) có dấu | $-2^{31}$ đến $2^{31} - 1$ ($-2,147,483,648$ đến $2,147,483,647$) | Không áp dụng | Kiểu số nguyên mặc định cho mọi biểu thức tính toán |
| **`long`** | 64 bits (8 bytes) có dấu | $-2^{63}$ đến $2^{63} - 1$ ($-9.22 \times 10^{18}$ đến $9.22 \times 10^{18}$) | Không áp dụng | Dùng cho dữ liệu lớn (thời gian mili-giây, dân số); thêm hậu tố `L` |
| **`float`** | 32 bits (4 bytes) IEEE 754 | Âm: $-3.4028235 \times 10^{38}$ đến $-1.4 \times 10^{-45}$<br>Dương: $1.4 \times 10^{-45}$ đến $3.4028235 \times 10^{38}$ | 6 – 9 chữ số | Độ chính xác đơn (single-precision); bắt buộc có hậu tố `f` hoặc `F` |
| **`double`** | 64 bits (8 bytes) IEEE 754 | Âm: $-1.7976931348623157 \times 10^{308}$ đến $-4.9 \times 10^{-324}$<br>Dương: $4.9 \times 10^{-324}$ đến $1.7976931348623157 \times 10^{308}$ | 15 – 17 chữ số | Độ chính xác kép (double-precision); là kiểu số thực mặc định trong Java |

### 4.3. Bảng các phương thức đọc bàn phím của đối tượng `Scanner` [§2.9.1, Bảng 2.2, Trang 68]

| Phương thức | Kiểu dữ liệu đọc vào | Ví dụ câu lệnh |
| :--- | :--- | :--- |
| `nextByte()` | `byte` | `byte b = input.nextByte();` |
| `nextShort()` | `short` | `short s = input.nextShort();` |
| `nextInt()` | `int` | `int i = input.nextInt();` |
| `nextLong()` | `long` | `long l = input.nextLong();` |
| `nextFloat()` | `float` | `float f = input.nextFloat();` |
| `nextDouble()` | `double` | `double d = input.nextDouble();` |

### 4.4. Sơ đồ cây thứ bậc ép kiểu tự động (Widening Numeric Conversions) [§2.16, Trang 81]
Các kiểu dữ liệu nhỏ hơn tự động chuyển đổi ngầm định sang kiểu lớn hơn mà không gây lỗi biên dịch:

```mermaid
graph LR
    byte --> short
    short --> int
    char --> int
    int --> long
    long --> float
    float --> double
    
    style byte fill:#f9f,stroke:#333
    style short fill:#bbf,stroke:#333
    style char fill:#bbf,stroke:#333
    style int fill:#dfd,stroke:#333
    style long fill:#fdd,stroke:#333
    style float fill:#ffd,stroke:#333
    style double fill:#dff,stroke:#333
```

### 4.5. Bảng thứ tự ưu tiên của toán tử (Operator Precedence) trong Chương 2 [§2.12, §2.15, Trang 75, 129]

| Mức ưu tiên | Nhóm toán tử | Ký hiệu toán tử | Tính kết hợp (Associativity) |
| :---: | :--- | :--- | :---: |
| 1 (Cao nhất) | Hậu tố (Postfix) | `var++`, `var--` | Từ trái qua phải |
| 2 | Tiền tố & Đơn phân | `++var`, `--var`, `+` (dương), `-` (âm), Ép kiểu `(type)` | Từ phải qua trái |
| 3 | Nhân, Chia, Chia dư | `*`, `/`, `%` | Từ trái qua phải |
| 4 | Cộng, Trừ nhị phân | `+`, `-` | Từ trái qua phải |
| 5 (Thấp nhất)| Phép gán & Gán tăng cường| `=`, `+=`, `-=`, `*=`, `/=`, `%=` | Từ phải qua trái |

---

## 5. VÍ DỤ CODE CÓ GIẢI THÍCH TỪNG PHẦN VÀ KẾT QUẢ MONG ĐỢI

### 5.1. Code mẫu 1: Đọc dữ liệu từ bàn phím và tính diện tích (`Listing 2.2: ComputeAreaWithConsoleInput.java`, Trang 60)
```java
import java.util.Scanner; // Bước 1: Import lớp Scanner từ thư viện java.util

public class ComputeAreaWithConsoleInput {
    public static void main(String[] args) {
        // Bước 2: Khởi tạo đối tượng Scanner liên kết với luồng nhập chuẩn bàn phím (System.in)
        Scanner input = new Scanner(System.in);

        // Bước 3: In thông báo nhắc người dùng nhập dữ liệu (prompt)
        System.out.print("Enter a number for radius: ");
        double radius = input.nextDouble(); // Đọc một số thực double từ bàn phím

        // Bước 4: Xử lý tính toán diện tích
        double area = radius * radius * 3.14159;

        // Bước 5: Xuất kết quả nối chuỗi ra màn hình console
        System.out.println("The area for the circle of radius " +
            radius + " is " + area);
    }
}
```
* **Giải thích chi tiết:**
  * `import java.util.Scanner;`: Khai báo sử dụng cụ thể lớp `Scanner` (specific import).
  * `Scanner input = new Scanner(System.in);`: `new Scanner(System.in)` tạo ra đối tượng Scanner trong bộ nhớ heap; biến `input` kiểu Scanner lưu tham chiếu đến đối tượng đó.
  * `input.nextDouble()`: Chương trình dừng lại chờ người dùng gõ ký tự số và nhấn `Enter`. Token số được chuyển đổi tự động thành giá trị nhị phân 64-bit kiểu `double`.
  * `+` trong câu lệnh in: Đóng vai trò là toán tử nối chuỗi (string concatenation operator), tự động biến đổi các số `radius` và `area` thành chuỗi văn bản để hiển thị.
* **Kết quả thực thi mẫu (Sample Run):**
  ```text
  Enter a number for radius: 2.5
  The area for the circle of radius 2.5 is 19.6349375
  ```

---

### 5.2. Code mẫu 2: Bài toán thực tế - Tính tiền trả góp hàng tháng (`Listing 2.9: ComputeLoan.java`, Trang 85–86)
```java
import java.util.Scanner;

public class ComputeLoan {
    public static void main(String[] args) {
        // Tạo đối tượng Scanner
        Scanner input = new Scanner(System.in);

        // 1. Nhập lãi suất năm (dạng phần trăm, ví dụ 5.75)
        System.out.print("Enter annual interest rate, e.g., 7.25: ");
        double annualInterestRate = input.nextDouble();

        // Tính lãi suất tháng (dạng thập phân: chia cho 100 rồi chia cho 12 -> chia cho 1200)
        double monthlyInterestRate = annualInterestRate / 1200;

        // 2. Nhập thời hạn vay theo năm
        System.out.print("Enter number of years as an integer, e.g., 5: ");
        int numberOfYears = input.nextInt();

        // 3. Nhập số tiền vay ban đầu (gốc)
        System.out.print("Enter loan amount, e.g., 120000.95: ");
        double loanAmount = input.nextDouble();

        // 4. Tính khoản thanh toán hàng tháng theo công thức tài chính
        double monthlyPayment = loanAmount * monthlyInterestRate / (1
            - 1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12));
        double totalPayment = monthlyPayment * numberOfYears * 12;

        // 5. Xuất kết quả với 2 chữ số thập phân (sử dụng kỹ thuật ép kiểu int)
        System.out.println("The monthly payment is $" + 
            (int)(monthlyPayment * 100) / 100.0);
        System.out.println("The total payment is $" + 
            (int)(totalPayment * 100) / 100.0);
    }
}
```
* **Giải thích chi tiết:**
  * Công thức thanh toán hàng tháng:
    $$\text{monthlyPayment} = \frac{\text{loanAmount} \times \text{monthlyInterestRate}}{1 - \frac{1}{(1 + \text{monthlyInterestRate})^{\text{numberOfYears} \times 12}}}$$
  * `Math.pow(1 + monthlyInterestRate, numberOfYears * 12)`: Tính số mũ cơ số $(1 + r)$ với bậc là tổng số tháng vay. Hàm thuộc lớp `Math` sẵn có trong gói `java.lang` nên không cần lệnh `import`.
  * `(int)(monthlyPayment * 100) / 100.0`: Kỹ thuật định dạng làm tròn cắt đuôi 2 chữ số thập phân bằng ép kiểu. Ví dụ `2076.0252... * 100 = 207602.52...` -> ép kiểu `(int)` thành `207602` -> chia cho số thực `100.0` được kết quả `2076.02`.
* **Kết quả thực thi mẫu (Sample Run):**
  ```text
  Enter annual interest rate, e.g., 7.25: 5.75
  Enter number of years as an integer, e.g., 5: 15
  Enter loan amount, e.g., 120000.95: 250000
  The monthly payment is $2076.02
  The total payment is $373684.53
  ```

---

## 6. CÁC LỖI PHỔ BIẾN VÀ CÁCH TRÁNH

Mục §2.19 (Trang 89–91) của giáo trình tổng kết các lỗi nghiêm trọng nhất mà người học lập trình căn bản thường mắc phải:

### 6.1. Biến chưa được khai báo hoặc chưa được khởi tạo (Undeclared/Uninitialized Variables) [§2.19, Trang 89]
* **Mô tả lỗi:** Cố tình sử dụng một biến trước khi khai báo kiểu dữ liệu, hoặc sử dụng biến cục bộ trong phương thức khi chưa gán giá trị khởi tạo.
  ```java
  // LỖI: interestRate chưa được khởi tạo giá trị ban đầu đã đem ra tính toán
  double interestRate;
  double interest = interestRate * 45; // Biên dịch báo lỗi: variable interestRate might not have been initialized
  ```
* **Cách khắc phục:** Luôn khai báo biến kèm giá trị khởi tạo trên cùng một dòng khi có thể (`double interestRate = 0.05;`).

### 6.2. Tràn số nguyên (Integer Overflow) [§2.19, Trang 89–90]
* **Mô tả lỗi:** Xảy ra khi một phép toán tạo ra giá trị vượt quá miền lưu trữ cực đại hoặc cực tiểu của kiểu dữ liệu. Java **hoàn toàn không** báo lỗi biên dịch hay văng ngoại lệ runtime khi tràn số; thay vào đó, giá trị bị quay vòng (wrap-around) thành số âm.
  ```java
  int value = 2147483647 + 1; // 2147483647 là Integer.MAX_VALUE
  System.out.println(value);  // In ra: -2147483648 (Bị đảo dấu!)
  ```
* **Cách khắc phục:** Khi làm việc với các đại lượng tích lũy lớn (thời gian mili-giây, khoảng cách thiên văn, tiền tệ quy mô lớn), hãy chủ động chọn kiểu dữ liệu `long`.

### 6.3. Lỗi làm tròn số thực dấu phẩy động (Round-off Errors) [§2.19, Trang 90]
* **Mô tả lỗi:** Số thực trong máy tính được lưu trữ dưới dạng nhị phân xấp xỉ theo chuẩn IEEE 754. Do đó, các phân số thập phân quen thuộc như $0.1$ không thể biểu diễn tuyệt đối chính xác trong hệ nhị phân hữu hạn bit.
  ```java
  System.out.println(1.0 - 0.1 - 0.1 - 0.1 - 0.1 - 0.1); // Kỳ vọng: 0.5, Thực tế in ra: 0.5000000000000001
  System.out.println(1.0 - 0.9);                         // Kỳ vọng: 0.1, Thực tế in ra: 0.09999999999999998
  ```
* **Cách khắc phục:** Không bao giờ dùng toán tử so sánh bằng tuyệt đối `==` với hai số thực. Với tính toán tài chính đòi hỏi độ chính xác tuyệt đối, hãy quy đổi toàn bộ sang đơn vị nguyên nhỏ nhất (cents thay vì dollars) hoặc sử dụng lớp `BigDecimal` (học ở Chương 10).

### 6.4. Phép chia số nguyên ngoài ý muốn (Unintended Integer Division) [§2.19, Trang 90]
* **Mô tả lỗi:** Sử dụng toán tử `/` với hai số nguyên sẽ tự động thực hiện phép chia nguyên và làm mất phần thập phân.
  ```java
  int number1 = 1;
  int number2 = 2;
  double average = (number1 + number2) / 2; // (1 + 2) / 2 = 3 / 2 = 1 (mất .5!)
  System.out.println(average);             // In ra 1.0 thay vì 1.5
  ```
* **Cách khắc phục:** Ép ít nhất một toán hạng thành số thực: `(number1 + number2) / 2.0`.

### 6.5. Khởi tạo dư thừa nhiều đối tượng `Scanner` (Redundant Input Objects) [§2.19, Trang 90–91]
* **Mô tả lỗi:** Mỗi khi cần đọc dữ liệu lại viết câu lệnh `new Scanner(System.in)`. Điều này lãng phí tài nguyên bộ nhớ và dễ gây xung đột luồng nhập dữ liệu.
* **Cách khắc phục:** Chỉ tạo **duy nhất một đối tượng `Scanner`** ở đầu hàm `main` và tái sử dụng nó cho toàn bộ các thao tác nhập trong chương trình.

---

## 7. SO SÁNH CÁC CÔNG NGHỆ HOẶC PHƯƠNG PHÁP LIÊN QUAN

### 7.1. So sánh Nhập dữ liệu cụ thể (`Specific Import`) vs. Nhập dữ liệu bằng ký tự đại diện (`Wildcard Import`) [§2.3, Trang 60]

| Tiêu chí so sánh | Specific Import (Ví dụ: `import java.util.Scanner;`) | Wildcard Import (Ví dụ: `import java.util.*;`) |
| :--- | :--- | :--- |
| **Bản chất cú pháp** | Chỉ định danh rõ ràng một lớp duy nhất từ gói thư viện. | Dùng dấu sao `*` báo hiệu trình biên dịch cho phép tìm kiếm bất kỳ lớp nào trong gói khi cần. |
| **Hiệu năng khi chạy (Runtime)** | **Hoàn toàn như nhau** (Không có sự khác biệt về tốc độ thực thi hay dung lượng bộ nhớ). | **Hoàn toàn như nhau** (Bytecode sinh ra chỉ liên kết đúng các lớp thực sự được sử dụng). |
| **Tốc độ biên dịch (Compile time)**| Nhanh hơn một chút vì trình biên dịch không cần quét danh mục gói. | Chậm hơn một chút ở pha biên dịch nếu gói chứa hàng trăm lớp. |
| **Độ rõ ràng của mã nguồn** | Rất minh bạch, người đọc mã biết ngay lớp nào được nạp vào. | Kém minh bạch hơn, dễ gây xung đột tên lớp nếu import nhiều gói chứa lớp cùng tên. |

### 7.2. So sánh Kiểu `float` (Single-precision) và Kiểu `double` (Double-precision) [§2.9, §2.10.2, Trang 67, 71]

| Tiêu chí | `float` (Độ chính xác đơn) | `double` (Độ chính xác kép) |
| :--- | :--- | :--- |
| **Kích thước bộ nhớ** | 32 bits (4 bytes) | 64 bits (8 bytes) |
| **Độ chính xác** | 6 đến 9 chữ số có nghĩa | 15 đến 17 chữ số có nghĩa |
| **Cú pháp Hằng trực tiếp**| Bắt buộc có hậu tố `f` hoặc `F` (Ví dụ: `100.2f`) | Mặc định không cần hậu tố, hoặc dùng `d`, `D` (Ví dụ: `100.2`) |
| **Tần suất ứng dụng** | Đồ họa máy tính 3D, hệ thống nhúng hạn chế RAM | Lựa chọn tiêu chuẩn hàng đầu cho hầu hết mọi tính toán khoa học, tài chính |

### 7.3. So sánh Ép kiểu mở rộng (Widening) và Ép kiểu thu hẹp (Narrowing) [§2.16, Trang 80–81]

| Tiêu chí | Ép kiểu mở rộng (Widening Casting) | Ép kiểu thu hẹp (Narrowing Casting) |
| :--- | :--- | :--- |
| **Hướng chuyển đổi** | Từ kiểu có miền giá trị nhỏ sang kiểu lớn hơn (Ví dụ: `int` -> `double`) | Từ kiểu có miền giá trị lớn sang kiểu nhỏ hơn (Ví dụ: `double` -> `int`) |
| **Cú pháp** | Ngầm định (Implicit) - Hệ thống tự thực hiện: `double d = 5;` | Bắt buộc tường minh (Explicit): `int i = (int)5.7;` |
| **Mất mát dữ liệu** | **Không** làm mất mát giá trị số học căn bản | **Có nguy cơ mất dữ liệu**: Cắt bỏ phần thập phân hoặc sai lệch giá trị do tràn số |
| **Lỗi biên dịch** | An toàn tuyệt đối | Gây lỗi biên dịch nếu thiếu cặp ngoặc tròn chỉ định kiểu đích `(type)` |

---

## 8. 10 CÂU HỎI ÔN TẬP KÈM ĐÁP ÁN

*(Hệ thống hóa từ các câu hỏi trọng tâm của mục CheckPoint Chương 2)*

**Câu 1 (CheckPoint 2.4.1, Trang 62):** Trong các định danh sau, định danh nào hợp lệ? Định danh nào là từ khóa (keyword) của Java?
`miles`, `Test`, `a++`, `--a`, `4#R`, `$4`, `#44`, `apps`, `class`, `public`, `int`, `x`, `y`, `radius`.
* **Đáp án:**
  * *Hợp lệ:* `miles`, `Test`, `$4`, `apps`, `x`, `y`, `radius`.
  * *Không hợp lệ:* `a++` (chứa toán tử `+`), `--a` (chứa toán tử `-`), `4#R` (bắt đầu bằng số và chứa ký tự `#`), `#44` (chứa ký tự `#`).
  * *Từ khóa Java:* `class`, `public`, `int`.

**Câu 2 (CheckPoint 2.6.1, Trang 65):** Đoạn mã sau có lỗi biên dịch gì và sửa lại như thế nào cho đúng cú pháp?
```java
int i = j = k = 2;
```
* **Đáp án:** Lỗi do các biến `j` và `k` chưa được khai báo kiểu dữ liệu trước đó. Sửa lại:
```java
int j, k;
int i = j = k = 2; // Hoặc: int i = 2, j = 2, k = 2;
```

**Câu 3 (CheckPoint 2.7.1, Trang 66):** Việc sử dụng hằng số có tên (`named constants`) mang lại những lợi ích kỹ thuật nào? Hãy viết lệnh khai báo hằng số `SIZE` kiểu `int` có giá trị là 20.
* **Đáp án:** Mang lại 3 lợi ích: (1) Tránh phải nhập đi nhập lại một giá trị cố định nhiều lần; (2) Dễ dàng bảo trì và thay đổi giá trị tại một vị trí duy nhất trong mã nguồn; (3) Tên hằng có tính mô tả giúp mã nguồn tường minh, dễ đọc. Khai báo:
```java
final int SIZE = 20;
```

**Câu 4 (CheckPoint 2.9.2, Trang 70):** Hãy tính kết quả của các phép chia lấy dư sau: `56 % 6`, `78 % -4`, `-34 % 5`, `-34 % -5`, `5 % 1`, `1 % 5`.
* **Đáp án:**
  * `56 % 6 = 2`
  * `78 % -4 = 2` (Dấu của số chia bị bỏ qua)
  * `-34 % 5 = -4` (Dấu phần dư phụ thuộc dấu số bị chia)
  * `-34 % -5 = -4`
  * `5 % 1 = 0`
  * `1 % 5 = 1`

**Câu 5 (CheckPoint 2.9.4, Trang 70):** Kết quả của phép tính `25 / 4` trong Java là bao nhiêu? Muốn kết quả trả về là số thực thì phải viết như thế nào?
* **Đáp án:** `25 / 4` cho kết quả là `6` (vì là phép chia nguyên). Để nhận kết quả số thực `6.25`, cần viết: `25.0 / 4` hoặc `25 / 4.0` hoặc `(double)25 / 4`.

**Câu 6 (CheckPoint 2.10.1, 2.10.2, Trang 72):** Trong các hằng số trực tiếp sau, hằng số nào hợp lệ cho số thực: `12.3`, `12.3e+2`, `23.4e-2`, `-334.4`, `20.5`, `39F`, `40D`?
* **Đáp án:** Tất cả các hằng số trên đều hoàn toàn hợp lệ. `39F` biểu diễn số thực kiểu `float`, `40D` biểu diễn kiểu `double`.

**Câu 7 (CheckPoint 2.11.1, Trang 74):** REPL là viết tắt của cụm từ gì? Nêu cách khởi động và thoát khỏi công cụ JShell trong JDK.
* **Đáp án:** REPL là viết tắt của **Read-Evaluate-Print Loop**. Để khởi chạy, mở Terminal/Command Prompt và gõ lệnh `jshell`. Để thoát khỏi JShell, gõ lệnh `/exit`.

**Câu 8 (CheckPoint 2.15.2, Trang 80):** Cho biết kết quả in ra màn hình của đoạn mã sau:
```java
int a = 6;
int b = a++;
System.out.println(a);
System.out.println(b);
a = 6;
b = ++a;
System.out.println(a);
System.out.println(b);
```
* **Đáp án:**
  * Khối 1: In `a = 7`, `b = 6` (do hậu tố `a++` gán giá trị cũ của `a` cho `b` trước khi tăng).
  * Khối 2: In `a = 7`, `b = 7` (do tiền tố `++a` tăng `a` lên trước rồi mới gán cho `b`).

**Câu 9 (CheckPoint 2.16.2, Trang 83):** Thao tác ép kiểu tường minh từ `double` sang `int` xử lý phần thập phân như thế nào? Việc ép kiểu có làm thay đổi giá trị lưu trong biến ban đầu không?
* **Đáp án:** Ép kiểu từ `double` sang `int` sẽ **cắt bỏ hoàn toàn** phần thập phân (truncate). Việc ép kiểu **không bao giờ** làm thay đổi giá trị lưu trong biến gốc (Ví dụ: `double d = 4.5; int i = (int)d;` thì `i = 4` nhưng `d` vẫn giữ nguyên là `4.5`).

**Câu 10 (CheckPoint 2.19.2, 2.19.3, Trang 91):** Hiện tượng tràn số nguyên (Integer overflow) là gì? Nó có gây ra lỗi thực thi (runtime error) làm sập chương trình không?
* **Đáp án:** Tràn số nguyên xảy ra khi kết quả tính toán vượt quá giới hạn biểu diễn của kiểu dữ liệu. Java **không** báo lỗi biên dịch và **không** gây lỗi runtime; giá trị sẽ âm thầm bị quay vòng (wrap-around) dẫn đến sai lệch kết quả tính toán.

---

## 9. 5 BÀI TẬP THỰC HÀNH TĂNG DẦN ĐỘ KHÓ

*(Trích xuất và thiết kế chuẩn từ Programming Exercises của Chương 2)*

### Bài 1 (Mức độ 1 - Dễ): Chuyển đổi Dặm sang Kilômét *(Exercise 2.1, Trang 92)*
* **Yêu cầu:** Viết chương trình đọc một giá trị số thực đại diện cho dặm (miles) từ bàn phím, chuyển đổi sang kilômét và xuất kết quả. Công thức: $1 \text{ mile} = 1.6 \text{ kilometers}$.
* **Mục tiêu:** Sử dụng `Scanner`, khai báo biến `double`, thực hiện phép nhân số thực cơ bản.

### Bài 2 (Mức độ 2 - Trung bình): Tính tổng các chữ số trong một số nguyên *(Exercise 2.6, Trang 93)*
* **Yêu cầu:** Viết chương trình đọc vào một số nguyên nằm trong khoảng từ $0$ đến $1000$ và tính tổng tất cả các chữ số của nó. Ví dụ: nhập `932`, tổng các chữ số là $9 + 3 + 2 = 14$.
* **Gợi ý từ sách:** Sử dụng toán tử `% 10` để trích xuất chữ số hàng đơn vị và toán tử `/ 10` để loại bỏ chữ số vừa trích xuất.

### Bài 3 (Mức độ 3 - Khá): Tính chỉ số khối cơ thể (BMI) *(Exercise 2.14, Trang 95)*
* **Yêu cầu:** Viết chương trình yêu cầu người dùng nhập cân nặng bằng pound (lbs) và chiều cao bằng inch. Sau đó tính và hiển thị chỉ số BMI.
  * Biết: $1 \text{ pound} = 0.45359237 \text{ kg}$; $1 \text{ inch} = 0.0254 \text{ mét}$.
  * Công thức: $\text{BMI} = \frac{\text{Cân nặng (kg)}}{\text{Chiều cao (m)}^2}$.

### Bài 4 (Mức độ 4 - Nâng cao): Tính toán giá trị tương lai của khoản đầu tư *(Exercise 2.21, Trang 97)*
* **Yêu cầu:** Viết chương trình đọc vào số tiền đầu tư ban đầu (investment amount), lãi suất năm tính theo phần trăm (annual interest rate), và số năm đầu tư (number of years). Tính và in ra giá trị tích lũy trong tương lai theo công thức:
  $$\text{futureInvestmentValue} = \text{investmentAmount} \times (1 + \text{monthlyInterestRate})^{\text{numberOfYears} \times 12}$$
* **Mục tiêu:** Xử lý lãi suất tháng từ lãi suất năm, sử dụng hàm `Math.pow(a, b)` và định dạng tiền tệ.

### Bài 5 (Mức độ 5 - Thách thức): Đổi tiền lẻ tối ưu tránh lỗi số thực *(Exercise 2.22 kết hợp Listing 2.10, Trang 86–89, 97)*
* **Yêu cầu:** Viết lại chương trình đổi một số tiền thành các mệnh giá tiền đô la Mỹ (dollars, quarters: 25¢, dimes: 10¢, nickels: 5¢, pennies: 1¢) sao cho số lượng đồng tiền thối lại là ít nhất.
* **Yêu cầu kỹ thuật đặc thù:** Để tránh triệt để lỗi làm tròn số thực (round-off error) khi nhập số `double` (ví dụ nhập `10.03` bị biến thành `1002.9999999999999`), hãy yêu cầu người dùng nhập số tiền trực tiếp dưới dạng số nguyên đại diện cho tổng số cents (ví dụ nhập `1156` ứng với 11 đô la và 56 cents). Thực hiện toàn bộ thuật toán bằng phép chia nguyên `/` và chia dư `%`.

---

## 10. MINI PROJECT ÁP DỤNG KIẾN THỨC CỦA CHƯƠNG

### Đề tài: Hệ Thống Bảng Tính Lương & Thuế Thu Nhập Cá Nhân Tự Động (Payroll & Tax Deduction System)

* **Ý tưởng thực tế:** Một doanh nghiệp cần phần mềm tính toán chi phí lương của nhân viên theo giờ làm việc, tự động tính tổng lương (Gross Pay), trích xuất thuế thu nhập liên bang và địa phương, và hiển thị bảng lương thực lĩnh (Net Pay) với độ chính xác đến từng cent.
* **Quy trình chuẩn hóa IPO:**
  * **Input:** Tên nhân viên (String), Số giờ làm việc trong tuần (double), Mức lương theo giờ (double), Tỷ lệ thuế liên bang (double), Tỷ lệ thuế địa phương (double).
  * **Process:** 
    * $\text{Gross Pay} = \text{Hours Worked} \times \text{Hourly Pay Rate}$
    * $\text{Federal Withholding} = \text{Gross Pay} \times \text{Federal Tax Rate}$
    * $\text{State Withholding} = \text{Gross Pay} \times \text{State Tax Rate}$
    * $\text{Total Deduction} = \text{Federal Withholding} + \text{State Withholding}$
    * $\text{Net Pay} = \text{Gross Pay} - \text{Total Deduction}$
  * **Output:** Định dạng xuất bảng lương rõ ràng, làm tròn 2 chữ số thập phân.

### Mã nguồn dự án (`PayrollSystemApp.java`):
```java
import java.util.Scanner;

/**
 * Mini Project: Payroll & Tax Deduction Calculation System
 * Description: Chương trình tính lương và khấu trừ thuế theo chuẩn IPO.
 * Course: Introduction to Java Programming - Chapter 2
 */
public class PayrollSystemApp {
    public static void main(String[] args) {
        // 1. Khởi tạo Scanner để nhập dữ liệu
        Scanner input = new Scanner(System.in);

        // 2. Nhận dữ liệu đầu vào (Input)
        System.out.println("==================================================");
        System.out.println("         HỆ THỐNG QUẢN LÝ LƯƠNG NHÂN VIÊN         ");
        System.out.println("==================================================");

        System.out.print("Nhập họ và tên nhân viên: ");
        String employeeName = input.nextLine();

        System.out.print("Nhập số giờ làm việc trong tuần (ví dụ: 40): ");
        double hoursWorked = input.nextDouble();

        System.out.print("Nhập mức thù lao mỗi giờ (USD, ví dụ: 20.50): ");
        double hourlyPayRate = input.nextDouble();

        System.out.print("Nhập tỷ lệ thuế liên bang (%, ví dụ: 20): ");
        double federalTaxRate = input.nextDouble();

        System.out.print("Nhập tỷ lệ thuế tiểu bang (%, ví dụ: 9): ");
        double stateTaxRate = input.nextDouble();

        // 3. Xử lý tính toán (Process)
        double grossPay = hoursWorked * hourlyPayRate;
        
        // Chuyển đổi tỷ lệ phần trăm sang số thập phân
        double federalWithholding = grossPay * (federalTaxRate / 100.0);
        double stateWithholding = grossPay * (stateTaxRate / 100.0);
        double totalDeduction = federalWithholding + stateWithholding;
        double netPay = grossPay - totalDeduction;

        // 4. Xuất kết quả báo cáo (Output) - Sử dụng kỹ thuật làm tròn 2 chữ số thập phân
        System.out.println("\n--------------------------------------------------");
        System.out.println("             BẢNG TỔNG KẾT THU NHẬP               ");
        System.out.println("--------------------------------------------------");
        System.out.println("Nhân viên: " + employeeName);
        System.out.println("Số giờ làm việc: " + hoursWorked);
        System.out.println("Lương theo giờ: $" + hourlyPayRate);
        System.out.println("Tổng thu nhập trước thuế (Gross Pay): $" + 
            (int)(grossPay * 100) / 100.0);
        
        System.out.println("Khoản khấu trừ:");
        System.out.println("  - Thuế liên bang (" + federalTaxRate + "%): $" + 
            (int)(federalWithholding * 100) / 100.0);
        System.out.println("  - Thuế tiểu bang (" + stateTaxRate + "%): $" + 
            (int)(stateWithholding * 100) / 100.0);
        System.out.println("  - Tổng các khoản giảm trừ: $" + 
            (int)(totalDeduction * 100) / 100.0);
        
        System.out.println("--------------------------------------------------");
        System.out.println("LƯƠNG THỰC LĨNH (NET PAY): $" + 
            (int)(netPay * 100) / 100.0);
        System.out.println("==================================================");
    }
}
```

* **Kết quả thực thi mẫu (Sample Run):**
  ```text
  ==================================================
           HỆ THỐNG QUẢN LÝ LƯƠNG NHÂN VIÊN         
  ==================================================
  Nhập họ và tên nhân viên: Nguyen Van A
  Nhập số giờ làm việc trong tuần (ví dụ: 40): 40
  Nhập mức thù lao mỗi giờ (USD, ví dụ: 20.50): 20.50
  Nhập tỷ lệ thuế liên bang (%, ví dụ: 20): 20
  Nhập tỷ lệ thuế tiểu bang (%, ví dụ: 9): 9

  --------------------------------------------------
               BẢNG TỔNG KẾT THU NHẬP               
  --------------------------------------------------
  Nhân viên: Nguyen Van A
  Số giờ làm việc: 40.0
  Lương theo giờ: $20.5
  Tổng thu nhập trước thuế (Gross Pay): $820.0
  Khoản khấu trừ:
    - Thuế liên bang (20.0%): $164.0
    - Thuế tiểu bang (9.0%): $73.8
    - Tổng các khoản giảm trừ: $237.8
  --------------------------------------------------
  LƯƠNG THỰC LĨNH (NET PAY): $582.2
  ==================================================
  ```

---
*Tài liệu được thiết kế theo đúng quy chuẩn sư phạm của giáo trình Y. Daniel Liang - Comprehensive Version.*

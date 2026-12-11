# Tóm tắt Chương 4: Các hàm Toán học, Ký tự và Chuỗi (`Mathematical Functions, Characters, and Strings`)

> **Thông tin tài liệu nguồn & Tính toàn vẹn dữ liệu (`Source Integrity Note`):**
> * **Tài liệu:** *Introduction to Java Programming and Data Structures* (Y. Daniel Liang) – Chương 4: *Mathematical Functions, Characters, and Strings* (Mục lục tr. 12, VideoNotes tr. 19, Nội dung từ tr. 143 đến tr. 180).
> * **Minh bạch về các phần bị khuyết/không đọc được trong bản trích xuất nguồn:**
>   1. **Hình ảnh/Sơ đồ đồ họa:** Bản đồ tọa độ GPS 4 thành phố Charlotte, Atlanta, Savannah, Orlando (tr. 144), hình tam giác minh họa các góc $A, B, C$ và đỉnh $(x_1, y_1), (x_2, y_2), (x_3, y_3)$ (tr. 147), và hình ngũ giác đều minh họa bán kính $r$ và cạnh $s$ (tr. 173) không hiển thị dưới dạng tệp ảnh trong bản trích xuất văn bản. Sơ đồ chỉ số chuỗi *Figure 4.1* (tr. 154) và các hình tròn/ngũ giác *Figure 4.4a, 4.4b, 4.4c* (tr. 175) chỉ giữ lại nhãn văn bản.
>   2. **Các bảng và đoạn văn bản/mã nguồn bị cắt bớt khi trích xuất:**
>      * Các bảng chi tiết của lớp `Math` về phương thức lượng giác (`Table 4.1`), phương thức hàm mũ (`Table 4.2`), và phương thức `min`, `max`, `abs` (`Table 4.4`, tr. 145–146) không xuất hiện đầy đủ dưới dạng bảng trong bản trích xuất (tên các phương thức được liệt kê trong *Chapter Summary* mục 1, tr. 172).
>      * Bảng mã thoát (`Escape Sequences`, `Table 4.5`, tr. 150) bị khuyết phần bảng tổng hợp.
>      * Các bảng phương thức so sánh chuỗi (`Table 4.8`), trích xuất chuỗi con (`Table 4.9`), tìm kiếm chuỗi (`Table 4.10`, tr. 158–160), và bảng đặc tả định dạng (`Format Specifiers`, `Table 4.11`, tr. 169) bị cắt bớt trong bản trích xuất (chỉ giữ lại các ví dụ minh họa và *Table 4.12*, tr. 170).
>      * Mã nguồn đầy đủ của `ComputeAngles.java` (tr. 147–148), `GuessBirthday.java` (tr. 162–163), `HexDigit2Dec.java` (tr. 164), `LotteryUsingStrings.java` (tr. 167), và `FormatDemo.java` (tr. 171–172) chỉ giữ lại một số dòng trích đoạn và kết quả chạy mẫu (*sample run*). Mọi chương trình đầy đủ được khôi phục trong ghi chú này đều được đánh dấu rõ là **\[Kiến thức bổ sung\]**.
>   3. **Lỗi nhận diện ký tự (`OCR`) trong nguồn:** Một số ký hiệu bị nhận diện sai ký tự trong bản trích xuất, cụ thể: từ `"Math class"` bị lỗi thành `"Math lass"` (tr. 144); công thức tính góc tam giác bị lỗi định dạng phân số thành `A = acos(a*a - b*b - c*c) / (-2*b*c)` (đúng về mặt toán học là $A = \arccos\left(\frac{a^2 - b^2 - c^2}{-2bc}\right)$, tr. 147); biểu thức `'a' < 'A'` bị dính ký tự thành `` `a'<'A' `` (tr. 151); lỗi dấu ngoặc và khoảng trắng ở *CheckPoint 4.4.1* (các mục `a` đến `s` bị cắt mất, chỉ còn `t, u, v` ở tr. 160); và ký tự `"` trong `indexOf` bị xuống dòng (tr. 160).

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Mục tiêu học tập (`Learning Objectives`)
**\[Nội dung giáo trình – Chapter 4 Objectives, tr. 143\]**

Sau khi hoàn thành Chương 4, sinh viên cần đạt được 17 mục tiêu cụ thể sau:
1. Giải quyết các bài toán toán học bằng cách sử dụng các phương thức có sẵn trong lớp `Math` ($\S 4.2$).
2. Biểu diễn dữ liệu ký tự bằng kiểu dữ liệu `char` ($\S 4.3$).
3. Hiểu cách mã hóa ký tự bằng bảng mã `ASCII` và `Unicode` ($\S 4.3.1$).
4. Biểu diễn các ký tự đặc biệt thông qua chuỗi thoát (`escape sequences`) ($\S 4.3.2$).
5. Thực hiện ép kiểu (`casting`) giữa giá trị số và ký tự `char` ($\S 4.3.3$).
6. So sánh và kiểm tra đặc tính của ký tự bằng các phương thức tĩnh (`static methods`) trong lớp `Character` ($\S 4.3.4$).
7. Làm quen với khái niệm đối tượng (`objects`) và phương thức thực thể (`instance methods`) ($\S 4.4$).
8. Biểu diễn chuỗi ký tự bằng đối tượng `String` ($\S 4.4$).
9. Lấy độ dài của chuỗi bằng phương thức `length()` ($\S 4.4.1$).
10. Truy xuất một ký tự tại vị trí bất kỳ trong chuỗi bằng phương thức `charAt(i)` ($\S 4.4.2$).
11. Sử dụng toán tử `+` để nối chuỗi (`concatenate strings`) ($\S 4.4.3$).
12. Chuyển đổi chuỗi sang chữ hoa, chữ thường và cắt bỏ khoảng trắng thừa hai đầu (`trim`) ($\S 4.4.4$).
13. Đọc dữ liệu chuỗi từ bàn phím (`console`) ($\S 4.4.5$).
14. Đọc một ký tự đơn lẻ từ bàn phím (`console`) ($\S 4.4.6$).
15. So sánh hai chuỗi bằng các phương thức `equals` và `compareTo` ($\S 4.4.7$).
16. Trích xuất chuỗi con (`substrings`) từ một chuỗi ban đầu ($\S 4.4.8$).
17. Tìm kiếm vị trí của ký tự hoặc chuỗi con bằng phương thức `indexOf` ($\S 4.4.9$), vận dụng qua các bài toán thực tế (`GuessBirthday`, `HexDigit2Dec`, `LotteryUsingStrings` – $\S 4.5$), và định dạng dữ liệu xuất ra console bằng `System.out.printf` ($\S 4.6$).

### 1.2. Kiến thức tiên quyết (`Prerequisites`)
**\[Nội dung giáo trình – Preface, tr. 6 & Chapters 1–3, tr. 23–131\]**

Theo cấu trúc *Part I: Fundamentals of Programming* (tr. 6), trước khi tiếp cận Chương 4, sinh viên cần nắm vững:
* **Chương 1 (tr. 23–48):** Cấu trúc cơ bản của một chương trình Java, cách viết câu lệnh xuất dữ liệu (`System.out.print`, `System.out.println`), các ký tự đặc biệt (`{ }`, `;`, `//`, `""`) và quy tắc phân biệt chữ hoa – chữ thường (`case-sensitive`).
* **Chương 2 (tr. 55–91):** Khai báo biến (`variables`), hằng số (`constants`), các kiểu dữ liệu số nguyên thủy (`byte`, `short`, `int`, `long`, `float`, `double`), toán tử số học (`+`, `-`, `*`, `/`, `%`), toán tử tăng/giảm (`++`, `--`), quy tắc ép kiểu (`implicit` và `explicit casting`), và đọc dữ liệu đầu vào bằng lớp `Scanner`.
* **Chương 3 (tr. 99–131):** Kiểu dữ liệu `boolean`, toán tử quan hệ (`<`, `<=`, `==`, `!=`, `>`, `>=`), toán tử logic (`!`, `&&`, `||`, `^`), cấu trúc rẽ nhánh (`if`, `if-else`, `switch`), và kỹ thuật sinh số ngẫu nhiên cơ bản với `Math.random()`.

**\[Kiến thức bổ sung từ Giảng viên\]**
* Kiến thức toán học phổ thông về lượng giác (đơn vị radian và độ, định lý hàm số cosin trong tam giác), hệ đếm cơ số 16 (`hexadecimal`), và tư duy đánh chỉ số mảng/chuỗi bắt đầu từ $0$ (`0-based indexing`).

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

| Thuật ngữ (Tiếng Việt & Tiếng Anh) | Định nghĩa chính xác | Trích dẫn nguồn |
| :--- | :--- | :--- |
| **Phương thức (`method`)** | Một nhóm các câu lệnh được gom lại với nhau để thực hiện một tác vụ cụ thể. | $\S 4.2$, tr. 144 |
| **Lớp `Math` (`Math class`)** | Lớp tiện ích nằm sẵn trong gói `java.lang` (tự động import), cung cấp các hằng số toán học (`Math.PI`, `Math.E`) và các phương thức tĩnh (`static methods`) cho phép toán lượng giác, hàm mũ, làm tròn, `min`, `max`, `abs`, `random`. | $\S 4.2$, tr. 144; *CheckPoint 4.2.6*, tr. 148 |
| **Kiểu ký tự (`char` data type)** | Kiểu dữ liệu nguyên thủy (`primitive data type`) dùng để biểu diễn một ký tự đơn lẻ. Hằng ký tự (`character literal`) phải đặt trong cặp dấu nháy đơn (`' '`), ví dụ `'A'`. | $\S 4.3$, tr. 148–149 (*Key Point*, *Caution*) |
| **Mã hóa ký tự (`encoding`) & Bảng mã `Unicode` / `ASCII`** | `Encoding` là quá trình ánh xạ một ký tự sang biểu diễn nhị phân (`0` và `1`) trong máy tính. `Unicode` là chuẩn mã hóa quốc tế (ban đầu dùng 16-bit biểu diễn $65,536$ ký tự từ `\u0000` đến `\uFFFF`, sau mở rộng lên $1,112,064$ ký tự). `ASCII` là tập con 7-bit ($0$–$127$) của Unicode. | $\S 4.3.1$, tr. 149; *Appendix B*, tr. 1186 |
| **Chuỗi thoát (`escape sequence`) & Ký tự thoát (`escape character`)** | Ký tự dấu gạch chéo ngược `\` được gọi là `escape character`. Tổ hợp gồm `\` theo sau bởi một ký tự hoặc dãy chữ số dùng để biểu diễn các ký tự điều khiển hoặc ký tự đặc biệt (như `\t`, `\n`, `\"`, `\\`) được gọi là `escape sequence`. | $\S 4.3.2$, tr. 150; *Summary* mục 3–4, tr. 172 |
| **Lớp `Character` (`Character class`)** | Lớp bao bọc nằm trong `java.lang` cung cấp các phương thức tĩnh kiểm tra tính chất ký tự (`isDigit`, `isLetter`, `isLetterOrDigit`, `isLowerCase`, `isUpperCase`) và chuyển đổi hoa/thường (`toLowerCase`, `toUpperCase`). | $\S 4.3.4$, tr. 152 (*Table 4.6*) |
| **Chuỗi ký tự (`String`)** | Một dãy tuần tự các ký tự (`sequence of characters`). Hằng chuỗi (`string literal`) đặt trong cặp dấu nháy kép (`" "`). | $\S 4.4$, tr. 153 (*Key Point*); $\S 4.3$ *Caution*, tr. 149 |
| **Kiểu tham chiếu (`reference type`) & Biến tham chiếu (`reference variable`)** | `String` không phải kiểu nguyên thủy mà là một lớp định nghĩa sẵn; do đó `String` là một `reference type`. Biến khai báo theo kiểu này gọi là `reference variable`, dùng để trỏ (tham chiếu) tới một đối tượng (`object`) trong bộ nhớ. | $\S 4.4$, tr. 153 |
| **Phương thức thực thể (`instance method`) vs. Phương thức tĩnh (`static method`)** | `Instance method` là phương thức chỉ có thể được gọi thông qua một đối tượng cụ thể (ví dụ `s.length()`). Ngược lại, `static method` được gọi trực tiếp thông qua tên lớp mà không cần tạo đối tượng (ví dụ `Math.sqrt(4)`). | $\S 4.4$, tr. 153–154; *Key Terms*, tr. 172 |
| **Ký tự khoảng trắng (`whitespace character`)** | Tập hợp gồm 5 ký tự: dấu cách `' '`, tab ngang `\t`, sang trang `\f`, về đầu dòng `\r`, và xuống dòng `\n`. | $\S 4.4.4$, tr. 156; *Summary* mục 5, tr. 172 |
| **Đầu vào dựa trên token (`token-based input`)** | Phương thức nhập liệu của `Scanner` (như `next()`, `nextInt()`) đọc các chuỗi ký tự được phân tách bởi ký tự khoảng trắng (`whitespace`). | *Key Terms*, tr. 172; Index tr. 156 |
| **Đặc tả định dạng (`format specifier`)** | Chuỗi ký hiệu bắt đầu bằng dấu phần trăm `%` (như `%d`, `%f`, `%s`, `%c`, `%b`, `%e`) dùng trong `System.out.printf` để quy định kiểu dữ liệu, độ rộng (`width`) và độ chính xác (`precision`) khi xuất dữ liệu. | $\S 4.6$, tr. 168–170 (*Table 4.12*) |

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Nguyên lý hoạt động của các phương thức lớp `Math`
**\[Nội dung giáo trình – $\S 4.2$, tr. 144–148\]**

1. **Gọi phương thức tĩnh (`Static Invocation`):** Vì gói `java.lang` được trình biên dịch tự động nạp vào mọi chương trình Java (*CheckPoint 4.2.6*, tr. 148), lập trình viên gọi trực tiếp các phương thức qua tên lớp `Math.<tên_phương_thức>(đối_số)`.
2. **Đơn vị góc trong lượng giác:** Các hàm `Math.sin(x)`, `Math.cos(x)`, `Math.tan(x)` nhận tham số `x` tính bằng **radian** (không phải độ). Để chuyển đổi từ độ sang radian, dùng `Math.toRadians(degrees)`; ngược lại, các hàm nghịch đảo `asin`, `acos`, `atan` trả về góc theo radian và chuyển sang độ bằng `Math.toDegrees(radians)` (tr. 144, 172).
3. **Cơ chế hoạt động của 4 hàm làm tròn (`Table 4.3`, tr. 146):**
   * `Math.ceil(x)`: Làm tròn **lên** số nguyên gần nhất $\ge x$, trả về `double` (ví dụ `Math.ceil(2.1)` $\rightarrow$ `3.0`, `Math.ceil(-2.1)` $\rightarrow$ `-2.0`).
   * `Math.floor(x)`: Làm tròn **xuống** số nguyên gần nhất $\le x$, trả về `double` (ví dụ `Math.floor(2.9)` $\rightarrow$ `2.0`, `Math.floor(-2.1)` $\rightarrow$ `-3.0`).
   * `Math.rint(x)`: Làm tròn tới số nguyên gần nhất (`double`). Nếu `x` cách đều hai số nguyên (đuôi `.5`), ưu tiên trả về **số nguyên chẵn** (ví dụ `Math.rint(2.5)` $\rightarrow$ `2.0`, `Math.rint(3.5)` $\rightarrow$ `4.0`).
   * `Math.round(x)`: Tính theo công thức $\lfloor x + 0.5 \rfloor$. Trả về kiểu `int` nếu `x` là `float`, và trả về kiểu `long` nếu `x` là `double`.

### 3.2. Nguyên lý xử lý ký tự (`char`) và Ép kiểu số – ký tự
**\[Nội dung giáo trình – $\S 4.3$, tr. 148–152\]**

1. **Biểu diễn nội bộ:** Mỗi biến `char` chiếm 16-bit (2 byte) lưu trữ mã nguyên không âm trong khoảng `0` đến `65535` (`\u0000` đến `\uFFFF`).
2. **Tương tác với toán tử số học & quan hệ:**
   * Khi sử dụng toán tử tăng/giảm (`++ch`, `--ch`), Java cộng hoặc trừ $1$ vào mã Unicode hiện tại để thu được ký tự liền sau hoặc liền trước trong bảng mã (tr. 149).
   * Khi một toán hạng `char` tham gia phép toán số học (`+`, `-`, `*`, `/`, `%`) với một số hoặc một `char` khác, Java **tự động chuyển đổi `char` sang mã số nguyên Unicode** của nó (tr. 151).
   * Khi nối một `char` với một `String` bằng toán tử `+`, ký tự được chuyển thành chuỗi con 1 ký tự (ví dụ `"Chapter " + '2'` cho kết quả `"Chapter 2"`, tr. 151).
   * Khi so sánh hai `char` bằng `<`, `<=`, `>`, `>=`, `==`, `!=`, Java thực chất so sánh hai giá trị mã số nguyên Unicode của chúng (tr. 151).

### 3.3. Nguyên lý quản lý chỉ số và thao tác trên đối tượng `String`
**\[Nội dung giáo trình – $\S 4.4$, tr. 153–161\]**

1. **Đánh chỉ số (`0-based indexing` – $\S 4.4.2$, tr. 154):** Chuỗi có $N$ ký tự (`s.length() == N`) được đánh chỉ số từ `0` (ký tự đầu tiên) đến `N - 1` (ký tự cuối cùng).
2. **Thứ tự đánh giá biểu thức nối chuỗi ($\S 4.4.3$, tr. 155):** Toán tử `+` có tính kết hợp từ trái sang phải (*left-associative*). Nếu toán hạng bên trái là `String`, toán hạng bên phải sẽ bị ép thành `String` trước khi thực hiện phép tiếp theo. Vì vậy `"i + j is " + 1 + 2` cho ra `"i + j is 12"`, muốn cộng số học trước phải dùng ngoặc đơn `"i + j is " + (1 + 2)` để cho ra `"i + j is 3"`.
3. **Cơ chế trích xuất chuỗi con `substring` ($\S 4.4.8$, tr. 159–160):**
   * `s.substring(beginIndex)`: Trích xuất từ vị trí `beginIndex` đến hết chuỗi.
   * `s.substring(beginIndex, endIndex)`: Trích xuất từ vị trí `beginIndex` đến vị trí **`endIndex - 1`** (không bao gồm ký tự tại `endIndex`). Độ dài chuỗi con thu được luôn bằng `endIndex - beginIndex`.
4. **Cơ chế tìm kiếm `indexOf` và `lastIndexOf` ($\S 4.4.9$, tr. 160):**
   * `indexOf` quét từ trái sang phải; `lastIndexOf` quét từ phải sang trái. Cả hai đều trả về chỉ số xuất hiện đầu tiên tìm thấy, hoặc trả về **`-1`** nếu không tìm thấy.

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Sơ đồ chỉ số của đối tượng `String` (Tái dựng từ *Figure 4.1*, tr. 154)
**\[Nội dung giáo trình – $\S 4.4.2$, tr. 154\]**

```
Chuỗi: String message = "Welcome to Java";  (message.length() == 15)

Chỉ số (Indices):   0   1   2   3   4   5   6   7   8   9  10  11  12  13  14
Ký tự (Chars):    | W | e | l | c | o | m | e |   | t | o |   | J | a | v | a |
                    ^                                                       ^
                    |                                                       |
            message.charAt(0)                                      message.charAt(14)
```

### 4.2. Sơ đồ tách họ và tên bằng `indexOf` và `substring` (Tái dựng từ tr. 160)
**\[Nội dung giáo trình – $\S 4.4.9$, tr. 160\]**

```
Chuỗi đầu vào: String s = "Kim Jones";
Chỉ số:  0   1   2   3   4   5   6   7   8
Ký tự: | K | i | m |   | J | o | n | e | s |
                     ^
                     |
             int k = s.indexOf(' ');  // k = 3

-> Họ (First name):  s.substring(0, k)   => "Kim"   (từ index 0 đến 2)
-> Tên (Last name):  s.substring(k + 1)  => "Jones" (từ index 4 đến hết)
```

### 4.3. Bảng tổng hợp các phương thức của lớp `Character` (`Table 4.6`, tr. 152)
**\[Nội dung giáo trình – $\S 4.3.4$, tr. 152\]**

| Phương thức (`static`) | Kiểu trả về | Mô tả chức năng & Ví dụ trong giáo trình |
| :--- | :--- | :--- |
| `Character.isDigit(ch)` | `boolean` | Trả về `true` nếu `ch` là chữ số (`'0'`–`'9'`). |
| `Character.isLetter(ch)` | `boolean` | Trả về `true` nếu `ch` là chữ cái. |
| `Character.isLetterOrDigit(ch)` | `boolean` | Trả về `true` nếu `ch` là chữ cái hoặc chữ số. |
| `Character.isLowerCase(ch)` | `boolean` | Trả về `true` nếu `ch` là chữ cái in thường. |
| `Character.isUpperCase(ch)` | `boolean` | Trả về `true` nếu `ch` là chữ cái in hoa (VD: `isUpperCase('a')` $\rightarrow$ `false`). |
| `Character.toLowerCase(ch)` | `char` | Trả về dạng chữ thường của `ch` (VD: `toLowerCase('T')` $\rightarrow$ `'t'`). |
| `Character.toUpperCase(ch)` | `char` | Trả về dạng chữ hoa của `ch` (VD: `toUpperCase('q')` $\rightarrow$ `'Q'`). |

### 4.4. Bảng tổng hợp các phương thức cơ bản của lớp `String` (`Table 4.7`, tr. 154 & $\S 4.4.7\text{--}4.4.10$, tr. 158–161)
**\[Nội dung giáo trình – $\S 4.4$, tr. 154–161\]**

| Nhóm chức năng | Phương thức | Mô tả hoạt động |
| :--- | :--- | :--- |
| **Thông tin & Truy xuất** | `length()` | Trả về số lượng ký tự trong chuỗi (`int`). |
| | `charAt(index)` | Trả về ký tự (`char`) tại vị trí `index` ($0 \le \text{index} \le \text{length()}-1$). |
| **Biến đổi chuỗi** *(Trả về chuỗi mới)* | `concat(s1)` | Nối chuỗi hiện tại với `s1` (tương đương toán tử `+`). |
| | `toUpperCase()` | Trả về chuỗi mới với toàn bộ chữ cái chuyển thành in hoa. |
| | `toLowerCase()` | Trả về chuỗi mới với toàn bộ chữ cái chuyển thành in thường. |
| | `trim()` | Trả về chuỗi mới đã xóa sạch ký tự khoảng trắng (`whitespace`) ở hai đầu. |
| **So sánh chuỗi** *(tr. 158)* | `equals(s1)` | Trả về `true` nếu nội dung hai chuỗi giống hệt nhau (phân biệt hoa/thường). |
| | `equalsIgnoreCase(s1)` | So sánh nội dung hai chuỗi, bỏ qua phân biệt chữ hoa/thường (*CheckPoint 4.4.5c*, tr. 161). |
| | `compareTo(s1)` | So sánh theo thứ tự từ điển (`Unicode`): trả về `0` (bằng nhau), số nguyên âm (`< s1`), hoặc số nguyên dương (`> s1`). |
| | `compareToIgnoreCase(s1)` | Tương tự `compareTo` nhưng không phân biệt hoa/thường (*CheckPoint 4.4.5d*, tr. 161). |
| | `startsWith(prefix)` / `endsWith(suffix)` | Kiểm tra tiền tố/hậu tố của chuỗi, trả về `boolean` (*CheckPoint 4.4.5e–f*, tr. 161). |
| **Cắt & Tìm kiếm** *(tr. 159–160)* | `substring(beginIndex)` | Trả về chuỗi con từ `beginIndex` đến cuối chuỗi. |
| | `substring(beginIndex, endIndex)` | Trả về chuỗi con từ `beginIndex` đến `endIndex - 1`. |
| | `indexOf(ch)` / `indexOf(s)` | Vị trí xuất hiện đầu tiên của `ch` hoặc chuỗi `s` (trả về `-1` nếu không thấy). |
| | `indexOf(ch, fromIndex)` | Tìm xuất hiện đầu tiên bắt đầu từ vị trí `fromIndex`. |
| | `lastIndexOf(ch)` / `lastIndexOf(s)` | Vị trí xuất hiện cuối cùng (quét ngược từ cuối chuỗi). |
| **Chuyển đổi kiểu** *(tr. 160–161)* | `Integer.parseInt(str)` | Chuyển chuỗi số nguyên (như `"123"`) thành kiểu `int`. |
| | `Double.parseDouble(str)` | Chuyển chuỗi số thực (như `"123.45"`) thành kiểu `double`. |

### 4.5. Bảng ví dụ đặc tả định dạng `System.out.printf` (`Table 4.12`, tr. 170)
**\[Nội dung giáo trình – $\S 4.6$, tr. 170\]**

| Đặc tả mẫu | Quy tắc hiển thị & Căn lề |
| :--- | :--- |
| `%5c` | In 1 ký tự với độ rộng tối thiểu 5 cột (thêm 4 dấu cách ở bên trái để căn phải). |
| `%6b` | In giá trị `boolean` với độ rộng 6 cột (thêm 1 dấu cách trước `false`, 2 dấu cách trước `true`). |
| `%5d` | In số nguyên với độ rộng tối thiểu 5 cột (căn phải; tự động mở rộng nếu số có nhiều hơn 5 chữ số). |
| `%10.2f` | In số thực dấu phẩy động với tổng độ rộng 10 cột, gồm 2 chữ số sau dấu thập phân, 1 dấu chấm, và 7 vị trí cho phần nguyên (căn phải). |
| `%10.2e` | In số thực dưới dạng ký hiệu khoa học (`scientific notation`) với tổng độ rộng 10 cột và 2 chữ số sau dấu thập phân. |
| `%12s` | In chuỗi với độ rộng tối thiểu 12 cột (căn phải; dùng dấu trừ `%-12s` để căn lề trái – tr. 172). |

### 4.6. Các thuật toán trọng tâm trong Case Studies của Chương 4
**\[Nội dung giáo trình – $\S 4.2.6$ tr. 147 & $\S 4.5$ tr. 162–168\]**

1. **Tính ba góc của tam giác từ tọa độ 3 đỉnh (`ComputeAngles` – $\S 4.2.6$, tr. 147):**
   * Tính độ dài 3 cạnh $a, b, c$ bằng công thức khoảng cách Euclid (`Math.sqrt(Math.pow(x2 - x3, 2) + Math.pow(y2 - y3, 2))`).
   * Áp dụng định lý hàm số cosin để tính 3 góc (đổi sang độ bằng `Math.toDegrees`):
     $$A = \text{Math.toDegrees}\left(\text{Math.acos}\left(\frac{a^2 - b^2 - c^2}{-2bc}\right)\right)$$
     $$B = \text{Math.toDegrees}\left(\text{Math.acos}\left(\frac{b^2 - a^2 - c^2}{-2ac}\right)\right)$$
     $$C = \text{Math.toDegrees}\left(\text{Math.acos}\left(\frac{c^2 - a^2 - b^2}{-2ab}\right)\right)$$
2. **Đoán ngày sinh bằng biểu diễn nhị phân 5 tập hợp (`GuessBirthday` – $\S 4.5.1$, tr. 162–163):**
   * Mọi số nguyên từ $1$ đến $31$ đều biểu diễn được dưới dạng tổng các lũy thừa của $2$: $b_4 \cdot 16 + b_3 \cdot 8 + b_2 \cdot 4 + b_1 \cdot 2 + b_0 \cdot 1$.
   * Năm tập hợp `Set1` đến `Set5` lần lượt chứa các ngày có bit thứ $0, 1, 2, 3, 4$ bằng $1$. Nếu người dùng trả lời Có (`1`), cộng dồn $1, 2, 4, 8, 16$ tương ứng vào biến `day`.
3. **Chuyển đổi 1 ký tự Thập lục phân sang Thập phân (`HexDigit2Dec` – $\S 4.5.2$, tr. 164):**
   * Chuyển ký tự nhập vào thành chữ hoa `Character.toUpperCase(ch)`.
   * Nếu `'A' <= ch && ch <= 'F'`: giá trị thập phân là `ch - 'A' + 10`.
   * Ngược lại nếu `Character.isDigit(ch)`: giá trị thập phân là `ch - '0'` (hoặc `Integer.parseInt(ch + "")`).
4. **Xổ số 2 chữ số dùng `String` (`LotteryUsingStrings` – $\S 4.5.3$, tr. 167–168):**
   * Sinh chuỗi 2 chữ số ngẫu nhiên bằng cách ghép 2 ký tự số độc lập: `String lottery = "" + (int)(Math.random() * 10) + (int)(Math.random() * 10);` (đảm bảo giữ được số `0` đứng đầu như `"00"`, `"07"` – giải thích cho *CheckPoint 4.5.3*, tr. 168).

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### 5.1. Các đoạn mã trích nguyên văn từ giáo trình

#### Ví dụ 1: Phép toán số học và ép kiểu giữa `char` và `int`
**\[Nội dung giáo trình – $\S 4.3.3$, tr. 151\]**
```java
int i = '2' + '3'; // (int)'2' is 50 and (int)'3' is 51
System.out.println("i is " + i); // i is 101
int j = 2 + 'a'; // (int)'a' is 97
System.out.println("j is " + j); // j is 99
System.out.println(j + " is the Unicode for character " + (char)j);
System.out.println("Chapter " + '2');
```
* **Giải thích từng phần:**
  * Dòng 1: Khi cộng hai ký tự `'2'` (mã ASCII $50$) và `'3'` (mã ASCII $51$), Java tự động chuyển cả hai sang kiểu `int` và thực hiện phép cộng số học: $50 + 51 = 101$.
  * Dòng 3: Cộng số nguyên `2` với ký tự `'a'` (mã ASCII $97$) cho kết quả `99`.
  * Dòng 5: Biểu thức ép kiểu tường minh `(char)j` chuyển mã số `99` ngược lại thành ký tự tương ứng trong bảng mã Unicode là `'c'`.
  * Dòng 6: Toán hạng bên trái là chuỗi `"Chapter "`, nên ký tự `'2'` được chuyển thành chuỗi `"2"` và nối vào sau.
* **Kết quả mong đợi (tr. 151):**
  ```text
  i is 101
  j is 99
  99 is the Unicode for character c
  Chapter 2
  ```

#### Ví dụ 2: In ký tự thoát (`Escape Sequence`) trên console
**\[Nội dung giáo trình – $\S 4.3.2$, tr. 150\]**
```java
System.out.println("\\t is a tab character");
```
* **Giải thích từng phần:**
  * Dấu `\` đầu tiên đóng vai trò là `escape character` để vô hiệu hóa ý nghĩa điều khiển của dấu `\` thứ hai. Nhờ đó chương trình in ra nguyên văn chuỗi `\t` thay vì tạo khoảng cách tab.
* **Kết quả mong đợi (tr. 150):**
  ```text
  \t is a tab character
  ```

### 5.2. Ví dụ code hoàn chỉnh minh họa Case Study trong giáo trình

#### Ví dụ 3: Chuyển đổi ký tự Thập lục phân sang Thập phân (`HexDigit2Dec.java`)
**\[Kiến thức bổ sung – Mã nguồn đầy đủ khôi phục bám sát mô tả dòng 22–27 và logic của $\S 4.5.2$, tr. 164\]**
```java
import java.util.Scanner;

public class HexDigit2Dec {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a hex digit: ");
        String hexString = input.nextLine();

        // Kiểm tra người dùng chỉ nhập đúng 1 ký tự
        if (hexString.length() != 1) {
            System.out.println("You must enter exactly one character");
            System.exit(1);
        }

        // Lấy ký tự đầu tiên và chuẩn hóa về chữ hoa
        char ch = Character.toUpperCase(hexString.charAt(0));
        if ('A' <= ch && ch <= 'F') {
            int value = ch - 'A' + 10;
            System.out.println("The decimal value for hex digit " + ch + " is " + value);
        } else if (Character.isDigit(ch)) {
            System.out.println("The decimal value for hex digit " + ch + " is " + ch);
        } else {
            System.out.println(ch + " is an invalid input");
        }
    }
}
```
* **Giải thích từng phần:**
  * Java không có phương thức `input.nextChar()` trực tiếp trong lớp `Scanner`; để đọc 1 ký tự từ console, ta đọc cả chuỗi qua `input.nextLine()` rồi lấy ký tự đầu tiên bằng `hexString.charAt(0)` ($\S 4.4.6$, tr. 157).
  * `Character.toUpperCase(ch)` giúp chương trình chấp nhận cả chữ thường (`'a'`–`'f'`) lẫn chữ hoa (`'A'`–`'F'`).
  * Nhánh `else if (Character.isDigit(ch))` kiểm tra ký tự có thuộc `'0'`–`'9'` hay không (tương ứng dòng 22 trong mô tả tr. 164).
* **Kết quả mong đợi:**
  ```text
  Enter a hex digit: B
  The decimal value for hex digit B is 11
  ```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Nhầm lẫn giữa dấu nháy đơn `' '` và dấu nháy kép `" "` ($\S 4.3$ *Caution*, tr. 149):**
   * *Lỗi:* Gán `char ch = "A";` hoặc `String s = 'A';`.
   * *Cách tránh:* Nhớ quy tắc: `char` chỉ chứa **1 ký tự** trong dấu nháy đơn `' '`; `String` là đối tượng chuỗi đặt trong dấu nháy kép `" "`.
2. **Truy cập vượt quá chỉ số biên của chuỗi (`StringIndexOutOfBoundsException` – $\S 4.4.2$ *Caution*, tr. 155 & *CheckPoint 4.4.2*, tr. 160):**
   * *Lỗi:* Gọi `s.charAt(s.length())` hoặc truy cập chỉ số âm.
   * *Cách tránh:* Chỉ số hợp lệ của chuỗi `s` luôn nằm trong đoạn `[0, s.length() - 1]`. Ký tự cuối cùng luôn là `s.charAt(s.length() - 1)`.
3. **Dùng toán tử quan hệ (`==`, `<`, `<=`, `>`, `>=`) để so sánh nội dung hai chuỗi ($\S 4.4.7$ *Caution*, tr. 158):**
   * *Lỗi:* Viết `s1 < s2` hoặc `s1 >= s2` sẽ gây **lỗi biên dịch** (*syntax error*). Viết `s1 == s2` chỉ so sánh địa chỉ tham chiếu của hai đối tượng chứ không so sánh nội dung chuỗi.
   * *Cách tránh:* Luôn dùng `s1.equals(s2)` để kiểm tra bằng nhau và `s1.compareTo(s2)` để so sánh lớn hơn/nhỏ hơn theo thứ tự từ điển.
4. **Quên dấu ngoặc đơn khi nối chuỗi với biểu thức số học ($\S 4.4.3$, tr. 155):**
   * *Lỗi:* `System.out.println("1" + 1 + 1);` in ra `"111"` thay vì `"12"`.
   * *Cách tránh:* Bao bọc phép toán số học trong cặp ngoặc đơn: `"1" + (1 + 1)`.
5. **Ép kiểu ngầm định giá trị Unicode lớn vào kiểu `byte` ($\S 4.3.3$, tr. 151):**
   * *Lỗi:* `byte b = '\uFFF4';` gây lỗi biên dịch vì giá trị của `\uFFF4` vượt quá giới hạn tối đa $127$ của kiểu `byte`.
   * *Cách tránh:* Phải dùng ép kiểu tường minh `byte b = (byte) '\uFFF4';`.
6. **Gọi `nextLine()` ngay sau các phương thức đọc token (`next()`, `nextInt()`, `nextDouble()`):**
   * **\[Kiến thức bổ sung – Quy tắc phối hợp của `Scanner` trong $\S 4.4.5$, tr. 156–157\]**
   * *Lỗi:* `nextInt()` chỉ đọc số và để lại ký tự xuống dòng `\n` trong bộ đệm; lệnh `nextLine()` kế tiếp sẽ đọc ngay ký tự `\n` đó và trả về chuỗi rỗng `""`.
   * *Cách tránh:* Không trộn lẫn `nextLine()` sau các hàm đọc token, hoặc gọi thêm một lệnh `input.nextLine();` phụ để dọn sạch ký tự xuống dòng trước khi đọc chuỗi dòng mới.
7. **Mất chữ số `0` đứng đầu khi sinh số ngẫu nhiên dạng chuỗi (*CheckPoint 4.5.3*, tr. 168):**
   * *Lỗi:* Viết `String lottery = "" + (int)(Math.random() * 100);`. Nếu số sinh ra nhỏ hơn $10$ (ví dụ $7$), chuỗi chỉ có $1$ ký tự `"7"` thay vì `"07"`, gây lỗi `StringIndexOutOfBoundsException` khi gọi `lottery.charAt(1)`.
   * *Cách tránh:* Sinh riêng từng chữ số và ghép lại: `"" + (int)(Math.random() * 10) + (int)(Math.random() * 10)`.
8. **Sai kiểu dữ liệu giữa đặc tả định dạng và đối số trong `System.out.printf` ($\S 4.6$, tr. 169–170):**
   * *Lỗi:* Dùng `%d` cho số thực `double` (ví dụ `printf("%d", 5.5)`) hoặc `%f` cho số nguyên `int` sẽ gây lỗi thực thi `IllegalFormatConversionException`.
   * *Cách tránh:* Khớp đúng đặc tả: `%d` cho số nguyên (`byte, short, int, long`), `%f` cho số thực (`float, double`), `%s` cho `String`, `%c` cho `char`, và `%b` cho `boolean`.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. So sánh Kiểu nguyên thủy `char` và Lớp đối tượng `String`
**\[Nội dung giáo trình – $\S 4.3$ & $\S 4.4$, tr. 148–154\]**

| Tiêu chí so sánh | Kiểu `char` (`Primitive Type`) | Lớp `String` (`Reference Type`) |
| :--- | :--- | :--- |
| **Bản chất dữ liệu** | Kiểu nguyên thủy, lưu trực tiếp 1 mã ký tự Unicode 16-bit. | Lớp thư viện chuẩn (`java.lang.String`), lưu trữ một dãy nhiều ký tự. |
| **Cú pháp hằng (`Literal`)** | Đặt trong dấu nháy đơn `' '` (ví dụ `'A'`). Không thể rỗng `''`. | Đặt trong dấu nháy kép `" "` (ví dụ `"A"`, hoặc chuỗi rỗng `""`). |
| **Cách gọi phương thức** | Không có phương thức riêng; xử lý qua các **phương thức tĩnh** của lớp `Character` (VD: `Character.isDigit(ch)`). | Gọi các **phương thức thực thể** trực tiếp trên biến đối tượng (VD: `s.length()`, `s.toUpperCase()`). |
| **Toán tử so sánh** | Hỗ trợ đầy đủ toán tử quan hệ (`==`, `!=`, `<`, `<=`, `>`, `>=`). | Bắt buộc dùng phương thức `equals()` hoặc `compareTo()`. |

### 7.2. So sánh các phương thức đọc dữ liệu chuỗi từ Console của `Scanner`
**\[Nội dung giáo trình – $\S 4.4.5$, tr. 156–157 & *Key Terms*, tr. 172\]**

| Tiêu chí so sánh | `input.next()` (`Token-based input`) | `input.nextLine()` (`Line-based input`) |
| :--- | :--- | :--- |
| **Ký tự kết thúc đọc** | Dừng lại ngay khi gặp bất kỳ **ký tự khoảng trắng (`whitespace`)** nào (`' '`, `\t`, `\n`, `\r`, `\f`). | Đọc toàn bộ dòng bao gồm cả dấu cách, chỉ dừng lại khi gặp phím `Enter` (`\n`). |
| **Trường hợp sử dụng** | Đọc từng từ đơn lẻ, mã số, tên viết liền không dấu cách. | Đọc họ tên đầy đủ, địa chỉ, hoặc cả một câu văn bản. |

### 7.3. Mở rộng: Tính bất biến của `String` (`Immutability`) và lớp `StringBuilder`
**\[Nội dung giáo trình – Liên kết Chương 4 ($\S 4.4.4$, tr. 155) với Chương 10 ($\S 10.10\text{--}10.11$, tr. 410–418)\]**

* Trong Chương 4, các phương thức như `toUpperCase()`, `toLowerCase()`, `trim()`, `concat()` đều **trả về một đối tượng `String` mới** mà không làm thay đổi nội dung chuỗi gốc (vì đối tượng `String` trong Java là **bất biến – `immutable`**).
* Khi cần chỉnh sửa, chèn, xóa hoặc nối chuỗi liên tục trong các vòng lặp lớn (Chương 5 & Chương 10), giáo trình khuyến nghị sử dụng lớp **`StringBuilder`** (hoặc `StringBuffer`) để thao tác trực tiếp trên vùng đệm có thể thay đổi (`mutable`), tránh lãng phí bộ nhớ tạo hàng loạt đối tượng `String` trung gian.

---

## 8. 10 câu hỏi ôn tập kèm đáp án

Các câu hỏi dưới đây được chọn lọc và biên soạn từ hệ thống *CheckPoint* của Chương 4 trong giáo trình:

**Câu 1 (*CheckPoint 4.2.5*, tr. 148): Viết biểu thức Java để sinh:**
* (a) Một số nguyên ngẫu nhiên nằm trong đoạn $[34, 55]$.
* (b) Một số nguyên ngẫu nhiên nằm trong đoạn $[0, 999]$.
* (c) Một số thực ngẫu nhiên nằm trong nửa khoảng $[5.5, 55.5)$.
* **Đáp án:**
  * (a) `34 + (int)(Math.random() * 22)` (vì $55 - 34 + 1 = 22$).
  * (b) `(int)(Math.random() * 1000)`.
  * (c) `5.5 + Math.random() * 50.0` (vì $55.5 - 5.5 = 50.0$).

**Câu 2 (*CheckPoint 4.2.6 & 4.2.7*, tr. 148): Tại sao không cần câu lệnh `import` khi sử dụng lớp `Math`? Và cho biết giá trị của `Math.rint(2.5)` cùng `Math.rint(3.5)`?**
* **Đáp án:** Lớp `Math` nằm trong gói `java.lang`, mà mọi lớp thuộc `java.lang` đều được trình biên dịch Java tự động import vào mọi chương trình. Theo quy tắc làm tròn về số chẵn gần nhất của `rint` (*Table 4.3*, tr. 146), `Math.rint(2.5)` trả về `2.0` và `Math.rint(3.5)` trả về `4.0`.

**Câu 3 (*CheckPoint 4.3.1 & 4.3.2*, tr. 152): (a) Trong các hằng ký tự sau, hằng nào hợp lệ: `'1'`, `'\u345dE'`, `'\u3fFa'`, `'\b'`, `'\t'`? (b) Làm thế nào để in ra hai ký tự `\` và `"`?**
* **Đáp án:**
  * (a) Các hằng hợp lệ là `'1'`, `'\u3fFa'`, `'\b'`, `'\t'`. Hằng `'\u345dE'` **không hợp lệ** vì mã thoát Unicode 16-bit chỉ cho phép đúng 4 chữ số thập lục phân sau `\u`.
  * (b) Sử dụng chuỗi thoát: `System.out.println("\\ \"");`.

**Câu 4 (*CheckPoint 4.3.4*, tr. 152): Tính giá trị của các biến sau (biết mã ASCII của `'1'` là $49$, `'a'` là $97$, `'b'` là $98$):**
```java
int i = '1';
int j = '1' + '2' * ('4' - '3') + 'b' / 'a';
int k = 'a';
char c = 90;
```
* **Đáp án:**
  * `i = 49`
  * `j = 49 + 50 * (52 - 51) + 98 / 97 = 49 + 50 * 1 + 1 = 100` (lưu ý phép chia nguyên `98 / 97` bằng `1`).
  * `k = 97`
  * `c = 'Z'` (vì $90$ là mã ASCII của ký tự `'Z'`).

**Câu 5 (*CheckPoint 4.3.5*, tr. 152): Các phép ép kiểu sau có hợp lệ không? Nếu có, cho biết kết quả:**
```java
char c = 'A';
int i = (int)c;

float f = 1000.34f;
int i = (int)f;

double d = 1000.34;
int i = (int)d;

int i = 97;
char c = (char)i;
```
* **Đáp án:** Tất cả các phép ép kiểu đều hợp lệ (nếu xét riêng từng cặp lệnh):
  * `(int)'A'` cho kết quả `65`.
  * `(int)1000.34f` cắt bỏ phần thập phân, cho kết quả `1000`.
  * `(int)1000.34` cắt bỏ phần thập phân, cho kết quả `1000`.
  * `(char)97` cho kết quả ký tự `'a'`.

**Câu 6 (*CheckPoint 4.4.2*, tr. 160): Cho hai chuỗi `s1` và `s2`. Chỉ ra các câu lệnh/biểu thức sai cú pháp hoặc gây lỗi thực thi trong danh sách sau:**
`(a) String s3 = s1 + s2;`  `(b) s3 = s1 - s2;`  `(c) s1 == s2;`  `(d) s1 >= s2;`  `(e) s1.compareTo(s2);`  `(f) int i = s1.length();`  `(g) char c = s1(0);`  `(h) char c = s1.charAt(s1.length());`
* **Đáp án:**
  * `(b)` Sai cú pháp: không có toán tử trừ `-` cho `String`.
  * `(d)` Sai cú pháp: không dùng được toán tử `>=` để so sánh `String`.
  * `(g)` Sai cú pháp: truy xuất ký tự phải dùng `s1.charAt(0)`, không dùng ngoặc tròn như hàm.
  * `(h)` Lỗi thực thi (`StringIndexOutOfBoundsException`): chỉ số tối đa là `s1.length() - 1`.

**Câu 7 (*CheckPoint 4.4.3 & 4.4.4*, tr. 160–161): Cho biết kết quả xuất ra màn hình của các biểu thức sau:**
* (a) `"1" + 1 + 1`
* (b) `"1" + (1 + 1)`
* (c) `'1' + 1 + 1`
* (d) `1 + "Welcome " + 'a' + 1`
* **Đáp án:**
  * (a) `"111"` (nối chuỗi từ trái sang phải).
  * (b) `"12"` (tính `1 + 1 = 2` trong ngoặc trước, rồi nối với `"1"`).
  * (c) `51` (`'1'` có mã ASCII là $49$, cộng số học $49 + 1 + 1 = 51$).
  * (d) `"1Welcome a1"`.

**Câu 8 (*CheckPoint 4.4.5*, tr. 161): Cho `s1 = " Welcome "` và `s2 = " welcome "`. Viết câu lệnh thực hiện:**
* (a) Kiểm tra `s1` có bằng `s2` không (không phân biệt hoa/thường) và gán vào `boolean isEqual`.
* (b) Kiểm tra `s1` có bắt đầu bằng tiền tố `"AAA"` không và gán vào `boolean b`.
* (c) Lấy ký tự đầu tiên của `s1` gán vào `char x`.
* **Đáp án:**
  * (a) `boolean isEqual = s1.equalsIgnoreCase(s2);`
  * (b) `boolean b = s1.startsWith("AAA");`
  * (c) `char x = s1.charAt(0);`

**Câu 9 (*CheckPoint 4.4.6 & 4.4.7*, tr. 162): Viết đúng một câu lệnh Java để trả về số lượng chữ số của một số nguyên dương `int i` và một số thực dương `double d` (không tính dấu chấm thập phân)?**
* **Đáp án:**
  * Với số nguyên `i`: `(i + "").length()` (chuyển `i` thành chuỗi bằng cách cộng với `""` rồi lấy độ dài).
  * Với số thực `d`: `(d + "").length() - 1` (trừ đi 1 ký tự dấu chấm thập phân `.`).

**Câu 10 ($\S 4.6$, tr. 170–172): Giải thích sự khác biệt giữa hai đặc tả định dạng `%10.2f` và `%-10.2f` trong `System.out.printf`?**
* **Đáp án:** Cả hai đều hiển thị số thực dấu phẩy động trong vùng có độ rộng tối thiểu $10$ ký tự với $2$ chữ số sau dấu thập phân. Tuy nhiên, `%10.2f` mặc định **căn lề phải** (thêm dấu cách ở bên trái), trong khi dấu trừ `-` trong `%-10.2f` chỉ thị **căn lề trái** (thêm dấu cách ở bên phải).

---

## 9. 5 bài tập thực hành tăng dần độ khó

*(Các bài tập được chọn lọc và Việt hóa từ mục Programming Exercises của Chương 4, tr. 173–179).*

### Bài 1 (Mức độ: Dễ – Ứng dụng lớp `Math` trong hình học)
* **Tham chiếu giáo trình:** Bài `4.1` (*Geometry: area of a pentagon*, tr. 173–174).
* **Đề bài:** Viết chương trình nhắc người dùng nhập độ dài $r$ từ tâm đến một đỉnh của hình ngũ giác đều và tính diện tích của ngũ giác đó theo công thức:
  $$\text{Area} = \frac{5 \times s^2}{4 \times \tan(\frac{\pi}{5})}, \quad \text{với } s = 2r \sin\left(\frac{\pi}{5}\right)$$
  Làm tròn kết quả đến 2 chữ số sau dấu thập phân.
* **Gợi ý kỹ thuật:** Sử dụng hằng số `Math.PI` cùng các phương thức `Math.sin()`, `Math.tan()`, `Math.pow()`, và hiển thị bằng `System.out.printf("%.2f", area)`.

### Bài 2 (Mức độ: Trung bình – Chuyển đổi mã ký tự `ASCII` / `Unicode`)
* **Tham chiếu giáo trình:** Bài `*4.8` (*Find the character of an ASCII code*, tr. 175).
* **Đề bài:** Viết chương trình nhận vào một mã số nguyên `ASCII` (từ $0$ đến $127$) hoặc một ký tự từ bàn phím:
  * Nếu người dùng nhập số nguyên trong $[0, 127]$, hiển thị ký tự tương ứng (ví dụ nhập `69` hiển thị `'E'`).
  * Nếu nhập một ký tự, hiển thị mã số `ASCII` tương ứng của ký tự đó.
* **Gợi ý kỹ thuật:** Vận dụng ép kiểu tường minh `(char)code` và `(int)ch` ($\S 4.3.3$, tr. 150–151).

### Bài 3 (Mức độ: Khá – Kiểm tra ký tự và phân loại nguyên âm/phụ âm)
* **Tham chiếu giáo trình:** Bài `*4.13` (*Vowel or consonant?*, tr. 176).
* **Đề bài:** Viết chương trình nhắc người dùng nhập một ký tự chữ cái và kiểm tra xem đó là nguyên âm (`vowel`: `A, E, I, O, U` không phân biệt hoa/thường) hay phụ âm (`consonant`). Nếu người dùng nhập ký tự không phải chữ cái (như `#` hoặc `5`), hiển thị `"<ký_tự> is an invalid input"`.
* **Gợi ý kỹ thuật:** Dùng `Character.isLetter(ch)` để lọc đầu vào hợp lệ trước, sau đó chuẩn hóa về chữ hoa bằng `Character.toUpperCase(ch)` để kiểm tra nguyên âm gọn gàng.

### Bài 4 (Mức độ: Nâng cao – Xử lý định dạng chuỗi & Phương thức `Character`)
* **Tham chiếu giáo trình:** Bài `*4.21` (*Check IMEI number*, tr. 178).
* **Đề bài:** Viết chương trình nhắc người dùng nhập mã số nhận dạng thiết bị di động quốc tế (`IMEI`) theo định dạng chuẩn `DD-DDDDDD-DDDDDD-D` (tổng cộng 18 ký tự, trong đó `D` là chữ số từ `0` đến `9` và dấu gạch ngang `-` nằm chính xác tại các chỉ số `2`, `9`, `16`). Kiểm tra và thông báo mã `IMEI` nhập vào là hợp lệ hay không hợp lệ.
* **Gợi ý kỹ thuật:** Kiểm tra độ dài `imei.length() == 18`, kiểm tra các vị trí dấu gạch ngang bằng `charAt(2) == '-'`, `charAt(9) == '-'`, `charAt(16) == '-'`, và kiểm tra các vị trí còn lại bằng `Character.isDigit()`.

### Bài 5 (Mức độ: Thử thách – Kết hợp `indexOf`, `substring` để tránh mất độ chính xác số thực)
* **Tham chiếu giáo trình:** Bài `*4.26` (*Financial application: monetary units*, tr. 179).
* **Đề bài:** Trong bài toán quy đổi tiền tệ ở Chương 2 (`ComputeChange.java`), việc đọc số tiền dạng `double` (như `11.56`) rồi nhân với `100` để chuyển sang xu (`cents`) có thể gặp sai số làm tròn dấu phẩy động. Hãy viết lại chương trình bằng cách đọc số tiền dưới dạng chuỗi `String` (ví dụ `"11.56"`), sử dụng `indexOf('.')` và `substring()` để tách riêng phần đô-la (`dollars`) trước dấu chấm và phần xu (`cents`) sau dấu chấm, sau đó quy đổi ra số tờ $1$ đô-la, đồng $25$ xu (`quarters`), $10$ xu (`dimes`), $5$ xu (`nickels`), và $1$ xu (`pennies`).
* **Gợi ý kỹ thuật:** Nếu `int dotIndex = amountStr.indexOf('.');`, phần đô-la là `Integer.parseInt(amountStr.substring(0, dotIndex))` và phần xu là `Integer.parseInt(amountStr.substring(dotIndex + 1))`.

---

## 10. Một mini project áp dụng kiến thức của chương

**\[Kiến thức bổ sung – Dự án tổng hợp kiến thức Chương 1 đến Chương 4\]**

### Tên dự án: Trạm Xử lý Dữ liệu Hàng không & Mã định danh (`Aviation & Flight ID Terminal`)

#### 10.1. Mô tả bài toán & Mục tiêu áp dụng
Xây dựng một chương trình giao diện dòng lệnh (`console`) chuyên nghiệp phục vụ nhân viên điều phối hàng không thực hiện 3 nghiệp vụ cốt lõi chỉ bằng kiến thức thuần túy của **Chương 1 đến Chương 4** (không dùng mảng hay vòng lặp):
1. **Tính khoảng cách đường tròn lớn (`Great Circle Distance` – Bài `*4.2`, tr. 174):** Nhập tọa độ vĩ độ, kinh độ (theo độ) của hai sân bay bất kỳ, tính khoảng cách thực tế trên bề mặt Trái Đất (bán kính $R = 6,371.01\text{ km}$) theo công thức:
   $$d = R \times \arccos\big(\sin(x_1) \times \sin(x_2) + \cos(x_1) \times \cos(x_2) \times \cos(y_1 - y_2)\big)$$
   *(Lưu ý: Phải đổi tọa độ sang radian bằng `Math.toRadians()` trước khi tính).*
2. **Xác thực & Giải mã Mã định danh Sinh viên/Hành khách (`Student Major & Status` – Bài `*4.18`, tr. 178 & `String` parsing):** Nhập chuỗi mã thẻ 6 ký tự dạng `M-S-NN` (ví dụ: `C-2-09`), dùng `charAt()`, `Character.isDigit()`, `substring()` và `Integer.parseInt()` để kiểm tra tính hợp lệ và xuất thông tin chi tiết chuyên ngành (`I`: Information Management, `C`: Computer Science, `A`: Accounting), năm học (`1`–`4`), và số thứ tự ghế.
3. **Sinh Mã Biển số / Số hiệu Chuyến bay Ngẫu nhiên (`Generate Plate Numbers` – Bài `*4.25`, tr. 179):** Tạo ngẫu nhiên một mã hiệu gồm **3 chữ cái in hoa** (`'A'`–`'Z'`) theo sau bởi **4 chữ số** (`0000`–`9999`), hiển thị toàn bộ kết quả dưới dạng bảng định dạng thẳng hàng bằng `System.out.printf`.

#### 10.2. Mã nguồn mẫu hoàn chỉnh (Thuần kiến thức Chương 1–4)
```java
import java.util.Scanner;

public class AviationTerminal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double EARTH_RADIUS = 6371.01;

        System.out.println("======================================================");
        System.out.println("      TRAM XU LY DU LIEU HANG KHONG & MA DINH DANH    ");
        System.out.println("======================================================");
        System.out.println("1. Tinh khoang cach bay giua 2 toa do GPS (Great Circle)");
        System.out.println("2. Kiem tra & giai ma The dinh danh (Dinh dang M-S-NN)");
        System.out.println("3. Cap phat Ma hieu Chuyen bay ngau nhien (AAA-0000)");
        System.out.print("Chon nghiep vu (1, 2 hoac 3): ");
        int choice = input.nextInt();
        input.nextLine(); // Xoa ky tu xuong dong trong bo dem

        switch (choice) {
            case 1: {
                // Nghiep vu 1: Ung dung lop Math (Muc 4.2 & Bai 4.2)
                System.out.print("Nhap ten san bay di: ");
                String airport1 = input.nextLine().trim();
                System.out.print("Nhap vi do va kinh do san bay di (do): ");
                double lat1 = Math.toRadians(input.nextDouble());
                double lon1 = Math.toRadians(input.nextDouble());
                input.nextLine();

                System.out.print("Nhap ten san bay den: ");
                String airport2 = input.nextLine().trim();
                System.out.print("Nhap vi do va kinh do san bay den (do): ");
                double lat2 = Math.toRadians(input.nextDouble());
                double lon2 = Math.toRadians(input.nextDouble());

                double distance = EARTH_RADIUS * Math.acos(
                    Math.sin(lat1) * Math.sin(lat2) +
                    Math.cos(lat1) * Math.cos(lat2) * Math.cos(lon1 - lon2)
                );

                // Dinh dang bang bang System.out.printf (Muc 4.6)
                System.out.println("\n--- KET QUA DO KHOANG CACH DUONG BAY ---");
                System.out.printf("%-18s %-18s %15s\n", "Diem di", "Diem den", "Khoang cach (km)");
                System.out.printf("%-18s %-18s %15.2f\n", airport1, airport2, distance);
                break;
            }

            case 2: {
                // Nghiep vu 2: Ung dung char, Character va String (Muc 4.3, 4.4 & Bai 4.18)
                System.out.print("Nhap ma the dinh danh (VD: C-2-15): ");
                String cardId = input.nextLine().trim().toUpperCase();

                if (cardId.length() != 6 || cardId.charAt(1) != '-' || cardId.charAt(3) != '-'
                        || !Character.isDigit(cardId.charAt(4)) || !Character.isDigit(cardId.charAt(5))) {
                    System.out.println("Loi: Ma the khong dung dinh dang M-S-NN!");
                    System.exit(1);
                }

                char majorCode = cardId.charAt(0);
                char statusCode = cardId.charAt(2);
                int seatNumber = Integer.parseInt(cardId.substring(4));

                String majorName;
                if (majorCode == 'I') majorName = "Information Management";
                else if (majorCode == 'C') majorName = "Computer Science";
                else if (majorCode == 'A') majorName = "Accounting";
                else {
                    System.out.println("Loi: Ma chuyen nganh '" + majorCode + "' khong hop le!");
                    System.exit(1);
                    return;
                }

                String statusName;
                switch (statusCode) {
                    case '1': statusName = "Freshman (Nam 1)"; break;
                    case '2': statusName = "Sophomore (Nam 2)"; break;
                    case '3': statusName = "Junior (Nam 3)"; break;
                    case '4': statusName = "Senior (Nam 4)"; break;
                    default:
                        System.out.println("Loi: Ma nam hoc '" + statusCode + "' khong hop le!");
                        System.exit(1);
                        return;
                }

                System.out.println("\n--- THONG TIN THE HOP LE ---");
                System.out.printf("%-15s : %s\n", "Chuyen nganh", majorName);
                System.out.printf("%-15s : %s\n", "Cap bac", statusName);
                System.out.printf("%-15s : %02d\n", "So ghe", seatNumber);
                break;
            }

            case 3: {
                // Nghiep vu 3: Sinh ky tu & chu so ngau nhien (Muc 4.2, 4.3 & Bai 4.25)
                char c1 = (char) ('A' + (int) (Math.random() * 26));
                char c2 = (char) ('A' + (int) (Math.random() * 26));
                char c3 = (char) ('A' + (int) (Math.random() * 26));

                int d1 = (int) (Math.random() * 10);
                int d2 = (int) (Math.random() * 10);
                int d3 = (int) (Math.random() * 10);
                int d4 = (int) (Math.random() * 10);

                String flightCode = "" + c1 + c2 + c3 + "-" + d1 + d2 + d3 + d4;
                System.out.println("\nMa hieu chuyen bay moi duoc cap phat: " + flightCode);
                break;
            }

            default:
                System.out.println("Lua chon khong hop le! Vui long chon 1, 2 hoac 3.");
        }

        input.close();
    }
}
```
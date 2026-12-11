# TÀI LIỆU HỌC TẬP CHUYÊN SÂU: LỚP `java.lang.String` TRONG JAVA SE 21

> **Thông tin tài liệu nguồn:**
> - **Tài liệu gốc:** [String (Java SE 21 & JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html) — Mô-đun `java.base`, Gói `java.lang`.
> - **Vai trò biên soạn:** Giảng viên Công nghệ Thông tin (IT Lecturer).
> - **Quy ước ký hiệu trong bài giảng:**
>   - **[Nội dung từ tài liệu nguồn]**: Kiến thức, định nghĩa, công thức, chữ ký phương thức và ví dụ trích xuất trực tiếp từ tài liệu đặc tả API chính thức của Oracle Java SE 21 (kèm trích dẫn mục tương ứng).
>   - **[Kiến thức bổ sung từ giảng viên]**: Phân tích kiến trúc nội bộ JVM, ví dụ mở rộng, lưu ý thực chiến, câu hỏi ôn tập và bài tập được biên soạn thêm nhằm giúp sinh viên nắm vững bản chất.
> - **Ghi chú kiểm tra khả năng đọc tài liệu nguồn:** Toàn bộ nội dung văn bản kỹ thuật của trang web tài liệu API `String (Java SE 21 & JDK 21)` đều hiển thị rõ ràng và đọc được đầy đủ. Ảnh chụp khung nhìn trình duyệt (Browser viewport) chỉ hiển thị phần cuối trang (mục `describeConstable`, `resolveConstantDesc` và thông tin bản quyền Oracle), ngoài một biểu tượng tiện ích nhỏ ở mép phải màn hình không thuộc nội dung tài liệu, **không có sơ đồ, biểu đồ hay hình ảnh kỹ thuật nào trong tài liệu gốc bị mờ hoặc không đọc được**.

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Mục tiêu học tập (Learning Objectives)
Sau khi hoàn thành bài học này, người học có khả năng:
1. **Hiểu rõ bản chất thiết kế của lớp `String`:** Giải thích được tính bất biến (Immutability), cấu trúc khai báo lớp `final`, các giao diện (Interfaces) được triển khai và cơ chế lưu trữ nội bộ theo chuẩn UTF-16 (`[Nguồn: Class String - Tổng quan]`).
2. **Phân biệt đơn vị mã và điểm mã Unicode:** Xử lý chính xác chuỗi chứa ký tự đa ngôn ngữ và biểu tượng cảm xúc (Emoji) thông qua sự khác biệt giữa đơn vị mã (Code unit - `char`) và điểm mã Unicode (Unicode code point - `int`) (`[Nguồn: Class String - Tổng quan & Method Details]`).
3. **Sử dụng thành thạo bộ API của Java SE 21:** Áp dụng đúng các hàm khởi tạo (Constructors) với bảng mã (Charset) và các nhóm phương thức kiểm tra, tìm kiếm, trích xuất, định dạng, tách/ghép chuỗi, bao gồm các phương thức mới từ Java 11 đến Java 21 như `strip()`, `indent()`, `translateEscapes()`, `formatted()`, `indexOf(..., beginIndex, endIndex)` và `splitWithDelimiters()` (`[Nguồn: Constructor Summary & Method Details]`).
4. **Tối ưu hiệu năng và tránh lỗi phổ biến:** Phân tích được cơ chế Hồ bơi chuỗi (String pool) với `intern()`, tránh rò rỉ bộ nhớ hoặc lỗi hiệu năng khi nối chuỗi trong vòng lặp, và xử lý an toàn ngoại lệ `NullPointerException`, `IndexOutOfBoundsException` cũng như vấn đề bản địa hóa (Locale) (`[Nguồn: Class String & Method Details]` + `[Kiến thức bổ sung từ giảng viên]`).

### 1.2. Kiến thức tiên quyết (Prerequisites)
- **[Kiến thức bổ sung từ giảng viên]** Người học cần nắm vững:
  - Cú pháp Java cơ bản, kiểu dữ liệu nguyên thủy (Primitive types) như `char`, `byte`, `int`, `boolean` và mảng (Arrays).
  - Lập trình hướng đối tượng (OOP): khái niệm lớp (Class), đối tượng (Object), từ khóa `final`, nạp chồng phương thức (Method overloading), ghi đè phương thức (Method overriding) `equals()` và `hashCode()`.
  - Khái niệm cơ bản về hệ thống mã hóa ký tự (Character encoding) như ASCII, UTF-8, UTF-16 và xử lý ngoại lệ (Exception handling).

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

### 2.1. Định nghĩa và cấu trúc lớp `String`
- **[Nội dung từ tài liệu nguồn — `Class String`]:**
  - Lớp `java.lang.String` đại diện cho các chuỗi ký tự (Character strings). Tất cả các chuỗi hằng (String literals) trong chương trình Java (ví dụ `"abc"`) đều được triển khai dưới dạng các thực thể (Instances) của lớp này.
  - **Khai báo chính thức:**
    ```java
    public final class String
        extends Object
        implements Serializable, Comparable<String>, CharSequence, Constable, ConstantDesc
    ```
  - Lớp có từ phiên bản **JDK 1.0**, thuộc mô-đun (Module) `java.base` và gói (Package) `java.lang`.
- **[Kiến thức bổ sung từ giảng viên]:**
  - Từ khóa `final` ngăn chặn mọi lớp khác kế thừa (`extends`) `String`, đảm bảo không ai có thể tạo lớp con để phá vỡ tính bất biến (Immutability) hoặc thay đổi hành vi của chuỗi.
  - Việc triển khai `Constable` và `ConstantDesc` (từ Java 12) cho phép đối tượng `String` tự mô tả chính nó dưới dạng hằng số tượng trưng trong quá trình liên kết động (Dynamic linking / JVM constant pool).

### 2.2. Tính bất biến (Immutability)
- **[Nội dung từ tài liệu nguồn — `Class String`]:**
  - *"Strings are constant; their values cannot be changed after they are created."* (Chuỗi là hằng số; giá trị của chúng không thể bị thay đổi sau khi được tạo ra).
  - Nhờ tính bất biến, các đối tượng `String` có thể được chia sẻ (Shared) an toàn giữa nhiều biến hoặc luồng thực thi.
  - Khi cần chuỗi có thể thay đổi nội dung (Mutable strings), Java cung cấp các lớp bộ đệm chuỗi như `StringBuffer` (và `StringBuilder` được đề cập ở phần ghi chú triển khai và hàm tạo).

### 2.3. Biểu diễn UTF-16, Đơn vị mã (Code unit) và Điểm mã (Code point)
- **[Nội dung từ tài liệu nguồn — `Class String`]:**
  - Một đối tượng `String` biểu diễn chuỗi theo định dạng **UTF-16**.
  - **Đơn vị mã (Code unit):** Giá trị kiểu `char` (16-bit). Mọi giá trị chỉ mục (Index) trong `String` đều tham chiếu theo đơn vị mã `char` (từ `0` đến `length() - 1`).
  - **Ký tự bổ sung (Supplementary characters) và Cặp thay thế (Surrogate pairs):** Các ký tự nằm ngoài Mặt phẳng đa ngôn ngữ cơ bản (BMP - U+0000 đến U+FFFF), ví dụ các chữ Hán cổ hoặc Emoji, được biểu diễn bằng một **cặp thay thế (Surrogate pair)** gồm 2 giá trị `char` liên tiếp (một High-surrogate và một Low-surrogate). Do đó, một ký tự bổ sung chiếm **2 vị trí chỉ mục** trong `String`.
  - **Điểm mã Unicode (Unicode code point):** Giá trị số nguyên `int` đại diện cho một ký tự hoàn chỉnh theo chuẩn Unicode (bao gồm cả ký tự thường 1 `char` lẫn ký tự bổ sung 2 `char`).

### 2.4. Hồ bơi chuỗi (String Pool) và Nội hóa chuỗi (`intern()`)
- **[Nội dung từ tài liệu nguồn — `Method Details: intern()`]:**
  - Lớp `String` duy trì một kho chứa (Pool) các chuỗi duy nhất ở chế độ riêng tư (ban đầu rỗng).
  - Tất cả chuỗi hằng (String literals) và các biểu thức hằng có giá trị chuỗi (String-valued constant expressions) đều tự động được đưa vào pool (Interned).
  - Khi gọi `s.intern()`: nếu pool đã chứa một chuỗi bằng với `s` (theo phương thức `equals(Object)`), tham chiếu của chuỗi trong pool sẽ được trả về; ngược lại, đối tượng `s` được thêm vào pool và tham chiếu của nó được trả về.
  - Hệ quả định lý: Với hai chuỗi bất kỳ `s` và `t`, `s.intern() == t.intern()` trả về `true` **khi và chỉ khi** `s.equals(t)` trả về `true`.

### 2.5. Khoảng trắng (White space) vs. Ký tự điều khiển nhỏ hơn U+0020
- **[Nội dung từ tài liệu nguồn — `Method Details: trim()` và `strip()`]:**
  - **Định nghĩa khoảng trắng của `trim()`:** Bất kỳ ký tự nào có điểm mã nhỏ hơn hoặc bằng `'U+0020'` (ký tự dấu cách ASCII và các ký tự điều khiển như `\t`, `\n`, `\r`, `\0`). Không nhận diện các ký tự khoảng trắng Unicode mở rộng (như dấu cách không ngắt `U+00A0` hoặc dấu cách tiếng Nhật `U+3000`).
  - **Định nghĩa khoảng trắng của `strip()`, `stripLeading()`, `stripTrailing()`, `isBlank()` (từ Java 11):** Dựa trên tiêu chuẩn `Character.isWhitespace(int)`, nhận diện đầy đủ mọi ký tự khoảng trắng theo chuẩn Unicode.

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Cơ chế khởi tạo chuỗi và chia sẻ tham chiếu
- **[Nội dung từ tài liệu nguồn — `Class String` & `Constructor Summary`]:**
  1. **Khi khai báo chuỗi hằng:** `String str = "abc";`
     - JVM tìm kiếm `"abc"` trong String Pool. Nếu chưa có, tạo thực thể `String` trong pool và gán tham chiếu cho `str`. Nếu đã có, trỏ trực tiếp tới thực thể sẵn có.
  2. **Khi khởi tạo qua mảng ký tự:** `char data[] = {'a', 'b', 'c'}; String str = new String(data);`
     - Hàm tạo cấp phát một đối tượng `String` mới trên vùng nhớ Heap và **sao chép (Copy)** toàn bộ nội dung của mảng `data` vào bên trong. Mọi thay đổi sau đó trên mảng `data` không làm ảnh hưởng đến `str`, đảm bảo tính bất biến.
  3. **Khi khởi tạo từ mảng `byte[]` (Giải mã - Decoding):**
     - **Bước 1:** Nhận mảng `byte[]`, vị trí bắt đầu `offset`, độ dài `length` và bộ mã ký tự (`Charset` hoặc tên `charsetName`, hoặc `default charset`).
     - **Bước 2:** Kiểm tra biên chỉ số; nếu `offset < 0`, `length < 0`, hoặc `offset > bytes.length - length`, ném `IndexOutOfBoundsException`.
     - **Bước 3:** Giải mã các byte thành chuỗi ký tự UTF-16. *Lưu ý quan trọng từ tài liệu nguồn:* Nếu dùng hàm tạo nhận đối tượng `Charset`, các chuỗi byte lỗi (malformed-input) hoặc không ánh xạ được (unmappable-character) sẽ **luôn được thay thế** bằng chuỗi thay thế mặc định của `Charset` đó; còn nếu dùng `String charsetName` hoặc bộ mã mặc định, hành vi khi gặp byte lỗi là **không xác định (unspecified)** (nên dùng `CharsetDecoder` nếu cần kiểm soát chặt).

### 3.2. Nguyên lý hoạt động của toán tử nối chuỗi `+`
- **[Nội dung từ tài liệu nguồn — `Class String: Implementation Note`]:**
  1. Ngôn ngữ Java hỗ trợ đặc biệt cho toán tử `+` khi ít nhất một toán hạng là `String`.
  2. Nếu toán hạng còn lại là đối tượng (Object), Java tự động chuyển đổi sang chuỗi thông qua phương thức `toString()` (kế thừa từ `Object`, hoặc trả về `"null"` nếu tham chiếu là `null`).
  3. Ở mức trình biên dịch (Compiler `javac`), cách hiện thực toán tử `+` không cố định trong đặc tả ngôn ngữ mà tùy thuộc vào phiên bản JDK: `javac` có thể biên dịch `+` thành `StringBuffer`, `StringBuilder`, hoặc `java.lang.invoke.StringConcatFactory` (sử dụng lệnh `invokedynamic` từ Java 9 trở đi) để tối ưu cấp phát bộ nhớ.

### 3.3. Nguyên lý tính mã băm `hashCode()`
- **[Nội dung từ tài liệu nguồn — `Method Details: hashCode()`]:**
  - Mã băm của một đối tượng `String` có độ dài $n$ được tính theo đa thức lũy thừa cơ số 31 bằng số học kiểu `int`:
    $$\text{hashCode} = s[0] \cdot 31^{n-1} + s[1] \cdot 31^{n-2} + \dots + s[n-1]$$
  - Trong đó $s[i]$ là giá trị ký tự (`char`) tại vị trí thứ $i$. Nếu chuỗi rỗng ($n = 0$), giá trị trả về là `0`.
- **[Kiến thức bổ sung từ giảng viên]:**
  - Vì `String` là bất biến, JVM lưu trữ đệm (Cache) giá trị `hashCode` ngay sau lần tính đầu tiên. Nhờ đó, `String` trở thành khóa (Key) lý tưởng cho `HashMap` hoặc `HashSet` với tốc độ tra cứu $O(1)$.

### 3.4. Nguyên lý của `stripIndent()` cho khối văn bản (Text Blocks)
- **[Nội dung từ tài liệu nguồn — `Method Details: stripIndent()`]:**
  1. **Bước 1 (Tách dòng):** Tách chuỗi thành các dòng dựa trên ký tự ngắt dòng (`\n`, `\r`, hoặc `\r\n`). Dòng cuối cùng gồm các ký tự từ sau dấu ngắt dòng cuối cùng đến hết chuỗi.
  2. **Bước 2 (Tìm thụt lề tối thiểu `min`):** Đếm số ký tự khoảng trắng đầu dòng trên tất cả các dòng không rỗng (`!isBlank()`), **cộng thêm dòng cuối cùng** (kể cả khi dòng cuối cùng là dòng trắng). Giá trị nhỏ nhất trong các số đếm này là `min`.
  3. **Bước 3 (Cắt tỉa từng dòng):** Với mỗi dòng không trắng, xóa đúng `min` ký tự khoảng trắng ở đầu và xóa toàn bộ khoảng trắng dư thừa ở cuối dòng; các dòng trắng được thay bằng chuỗi rỗng `""`.
  4. **Bước 4 (Ghép nối chuẩn hóa):** Nối các dòng lại với nhau bằng ký tự LF (`\n`, U+000A).

### 3.5. Nguyên lý tách chuỗi có giữ dấu phân cách `splitWithDelimiters(regex, limit)` (Mới trong Java 21)
- **[Nội dung từ tài liệu nguồn — `Method Details: splitWithDelimiters(String, int)`]:**
  1. Tìm các đoạn khớp với biểu thức chính quy (Regular expression) `regex`.
  2. Trả về mảng `String[]` gồm các chuỗi con (Substrings) và các dấu phân cách (Delimiters) khớp được **xen kẽ nhau** theo đúng thứ tự xuất hiện (mỗi chuỗi con đứng ngay trước dấu phân cách kết thúc nó, ngoại trừ chuỗi con cuối cùng).
  3. **Xử lý khớp tại vị trí đầu tiên (Index 0):** Nếu khớp có độ rộng dương (positive-width match) ở ngay đầu chuỗi, một chuỗi con rỗng `""` sẽ được chèn vào đầu mảng kết quả. Khớp có độ rộng bằng 0 (zero-width match) ở đầu chuỗi sẽ không sinh chuỗi rỗng này.
  4. **Quy tắc tham số `limit`:**
     - `limit > 0`: Mẫu được áp dụng tối đa `limit - 1` lần; độ dài mảng kết quả tối đa là $2 \times \text{limit} - 1$; phần tử cuối chứa toàn bộ phần còn lại chưa tách.
     - `limit == 0`: Áp dụng nhiều lần nhất có thể, độ dài mảng bất kỳ, và **loại bỏ các chuỗi rỗng ở cuối mảng**.
     - `limit < 0`: Áp dụng nhiều lần nhất có thể, độ dài mảng bất kỳ, và **giữ nguyên các chuỗi rỗng ở cuối mảng**.

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Sơ đồ kiến trúc phân cấp và bộ nhớ của `String`

```
+-------------------------------------------------------------------+
|                     KIẾN TRÚC LỚP java.lang.String                |
+-------------------------------------------------------------------+
|  Kế thừa (Extends):  java.lang.Object                             |
|  Giao diện (Implements):                                          |
|    ├── Serializable          (Tuần tự hóa đối tượng)              |
|    ├── Comparable<String>    (So sánh thứ tự từ điển tự nhiên)    |
|    ├── CharSequence          (Chuỗi ký tự chỉ đọc thống nhất)     |
|    └── Constable, ConstantDesc (Mô tả hằng số JVM từ Java 12)     |
+-------------------------------------------------------------------+
                                 |
                                 v
+-------------------------------------------------------------------+
|                 MÔ HÌNH BỘ NHỚ JVM (HEAP & STRING POOL)           |
+-------------------------------------------------------------------+
|  String s1 = "Java";   -----\                                     |
|                              +---> [ String Pool: "Java" ]        |
|  String s2 = "Java";   -----/              ^                      |
|                                            | s3.intern()          |
|  String s3 = new String("Java") -> [ Heap Object: "Java" ]        |
+-------------------------------------------------------------------+
```
*(Ghi chú: Phần cấu trúc kế thừa và giao diện thuộc `[Nội dung từ tài liệu nguồn — Class String]`; sơ đồ minh họa vùng nhớ Heap & String Pool thuộc `[Kiến thức bổ sung từ giảng viên]`).*

### 4.2. Bảng hành vi của `split(regex, limit)` (Trích từ tài liệu nguồn)
- **[Nội dung từ tài liệu nguồn — `Method Details: split(String, int)`]:**
  Với chuỗi đầu vào `"boo:and:foo"`:

| Regex | Limit | Kết quả mảng `String[]` trả về | Giải thích nguyên lý |
| :---: | :---: | :--- | :--- |
| `":"` | `2` | `{ "boo", "and:foo" }` | Áp dụng tối đa $2 - 1 = 1$ lần, phần còn lại giữ nguyên. |
| `":"` | `5` | `{ "boo", "and", "foo" }` | Không đủ 4 dấu `:`, tách hết các vị trí khớp. |
| `":"` | `-2` | `{ "boo", "and", "foo" }` | `limit < 0`: tách tối đa, giữ chuỗi rỗng cuối (nếu có). |
| `"o"` | `5` | `{ "b", "", ":and:f", "", "" }` | Giữa 2 chữ `o` là `""`; sau 2 chữ `o` cuối là 2 chuỗi `""`. |
| `"o"` | `-2` | `{ "b", "", ":and:f", "", "" }` | Giữ lại toàn bộ các chuỗi rỗng ở cuối mảng. |
| `"o"` | `0` | `{ "b", "", ":and:f" }` | `limit == 0` (tương đương `split("o")`): cắt bỏ chuỗi rỗng ở cuối. |

### 4.3. Bảng hành vi của `splitWithDelimiters(regex, limit)` (Mới trong Java 21)
- **[Nội dung từ tài liệu nguồn — `Method Details: splitWithDelimiters(String, int)`]:**
  Với chuỗi đầu vào `"boo:::and::foo"`:

| Regex | Limit | Kết quả mảng `String[]` trả về |
| :---: | :---: | :--- |
| `":+"` | `2` | `{ "boo", ":::", "and::foo" }` |
| `":+"` | `5` | `{ "boo", ":::", "and", "::", "foo" }` |
| `":+"` | `-1` | `{ "boo", ":::", "and", "::", "foo" }` |
| `"o"` | `5` | `{ "b", "o", "", "o", ":::and::f", "o", "", "o", "" }` |
| `"o"` | `-1` | `{ "b", "o", "", "o", ":::and::f", "o", "", "o", "" }` |
| `"o"` | `0` | `{ "b", "o", "", "o", ":::and::f", "o", "", "o" }` |

### 4.4. Bảng chuyển đổi chữ hoa/thường đặc biệt theo `Locale`
- **[Nội dung từ tài liệu nguồn — `Method Details: toLowerCase(Locale)` & `toUpperCase(Locale)`]:**

| Mã Locale | Đầu vào | Phương thức | Kết quả | Giải thích từ tài liệu nguồn |
| :---: | :---: | :--- | :---: | :--- |
| `tr` (Thổ Nhĩ Kỳ) | `"\u0130"` (`İ`) | `toLowerCase(locale)` | `"\u0069"` (`i`) | Chữ `I` hoa có dấu chấm trên $\rightarrow$ chữ `i` thường. |
| `tr` (Thổ Nhĩ Kỳ) | `"\u0049"` (`I`) | `toLowerCase(locale)` | `"\u0131"` (`ı`) | Chữ `I` hoa $\rightarrow$ chữ `ı` thường không dấu chấm (Dotless i). |
| `tr` (Thổ Nhĩ Kỳ) | `"\u0069"` (`i`) | `toUpperCase(locale)` | `"\u0130"` (`İ`) | Chữ `i` thường $\rightarrow$ chữ `İ` hoa có dấu chấm trên. |
| `(all)` | `"\u00df"` (`ß`) | `toUpperCase(locale)` | `"SS"` | Chữ Sharp s (`ß`) biến thành **2 ký tự** `"SS"` (độ dài chuỗi tăng lên!). |

### 4.5. Bảng phân nhóm các phương thức cốt lõi của `String` (Java SE 21)
- **[Nội dung từ tài liệu nguồn — `Method Summary`]:**

| Nhóm chức năng | Các phương thức tiêu biểu | Phiên bản giới thiệu (Since) |
| :--- | :--- | :--- |
| **Kiểm tra & Điểm mã** | `length()`, `charAt()`, `isEmpty()` (1.6), `isBlank()` (11), `codePointAt()` (1.5), `codePointBefore()` (1.5), `codePointCount()` (1.5), `offsetByCodePoints()` (1.5), `chars()` (9), `codePoints()` (9) | JDK 1.0 – JDK 11 |
| **Tìm kiếm** | `indexOf(int/String)`, `lastIndexOf(int/String)`, `contains(CharSequence)` (1.5), `startsWith()`, `endsWith()`, **`indexOf(int, int, int)` (21)**, **`indexOf(String, int, int)` (21)** | JDK 1.0 – **JDK 21** |
| **So sánh** | `equals()`, `equalsIgnoreCase()`, `contentEquals()` (1.4/1.5), `compareTo()`, `compareToIgnoreCase()` (1.2), `regionMatches()`, `matches()` (1.4) | JDK 1.0 – JDK 1.5 |
| **Trích xuất & Biến đổi** | `substring()`, `subSequence()` (1.4), `concat()`, `replace()`, `replaceAll()` (1.4), `replaceFirst()` (1.4), `trim()`, `strip()` (11), `stripLeading()` (11), `stripTrailing()` (11), `repeat()` (11), `indent()` (12), `stripIndent()` (15), `translateEscapes()` (15) | JDK 1.0 – JDK 15 |
| **Tách, Ghép & Định dạng** | `split()`, `join()` (1.8), `format()` (1.5), `formatted()` (15), `transform()` (12), **`splitWithDelimiters()` (21)** | JDK 1.4 – **JDK 21** |
| **Chuyển đổi & Pool** | `valueOf()`, `copyValueOf()`, `toCharArray()`, `getBytes()`, `intern()`, `describeConstable()` (12), `resolveConstantDesc()` (12) | JDK 1.0 – JDK 12 |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### 5.1. Các ví dụ trích xuất trực tiếp từ tài liệu nguồn Oracle Java SE 21
- **[Nội dung từ tài liệu nguồn — `Class String` & `Method Details`]:**

#### Ví dụ 1: Khởi tạo chuỗi, nối chuỗi và trích xuất chuỗi con (`[Nguồn: Class String]`)
```java
String str = "abc";
char data[] = {'a', 'b', 'c'};
String str2 = new String(data);

System.out.println("abc");
String cde = "cde";
System.out.println("abc" + cde);
String c = "abc".substring(2, 3);
String d = cde.substring(1, 2);
```
- **Giải thích từng phần:**
  - `String str = "abc";` và `new String(data)` tạo hai chuỗi có nội dung giống hệt nhau (`"abc"`).
  - `"abc" + cde` sử dụng toán tử nối chuỗi để tạo chuỗi mới `"abccde"`.
  - `"abc".substring(2, 3)`: Lấy chuỗi con bắt đầu từ chỉ số `2` (bao gồm) đến chỉ số `3` (không bao gồm), độ dài là $3 - 2 = 1$ ký tự (`'c'`).
  - `cde.substring(1, 2)`: Lấy chuỗi con từ chỉ số `1` đến `2` của `"cde"`, thu được ký tự `'d'`.
- **Kết quả mong đợi:**
  ```text
  abc
  abccde
  (Giá trị c = "c", giá trị d = "d")
  ```

#### Ví dụ 2: Thay thế ký tự và chuỗi con (`[Nguồn: Method Details - replace]`)
```java
String r1 = "mesquite in your cellar".replace('e', 'o');
String r2 = "JonL".replace('q', 'x');
String r3 = "aaa".replace("aa", "b");
```
- **Giải thích từng phần:**
  - `r1`: Thay thế toàn bộ ký tự `'e'` bằng `'o'`, trả về một đối tượng `String` mới.
  - `r2`: Ký tự `'q'` không tồn tại trong `"JonL"`, theo đặc tả của `replace(char, char)`, phương thức trả về **chính tham chiếu của đối tượng `String` ban đầu** mà không cấp phát đối tượng mới.
  - `r3`: `replace(CharSequence, CharSequence)` thay thế tuần tự từ trái sang phải (`"aa"` đầu tiên thành `"b"`, còn lại `"a"`), tạo thành `"ba"` chứ không phải `"ab"`.
- **Kết quả mong đợi:**
  ```text
  r1 = "mosquito in your collar"
  r2 = "JonL" (cùng tham chiếu với chuỗi gốc)
  r3 = "ba"
  ```

#### Ví dụ 3: Nối nhiều phần tử với `String.join` (`[Nguồn: Method Details - join]`)
```java
String message1 = String.join("-", "Java", "is", "cool");

List<String> strings = List.of("Java", "is", "cool");
String message2 = String.join(" ", strings);
```
- **Giải thích từng phần:**
  - Nạp chồng thứ nhất nhận dấu phân cách `"-"` và danh sách tham số biến thiên (`varargs`).
  - Nạp chồng thứ hai nhận dấu phân cách `" "` và một đối tượng triển khai `Iterable` (`List<String>`). Lưu ý: nếu trong danh sách có phần tử `null`, từ `"null"` sẽ được nối vào.
- **Kết quả mong đợi:**
  ```text
  message1 = "Java-is-cool"
  message2 = "Java is cool"
  ```

---

### 5.2. Các ví dụ minh họa mở rộng do giảng viên biên soạn
- **[Kiến thức bổ sung từ giảng viên]:**

#### Ví dụ 4: Xử lý ký tự bổ sung (Emoji) — `length()` vs. `codePointCount()`
```java
public class UnicodeDemo {
    public static void main(String[] args) {
        String text = "Hi 🚀"; // Ký tự tên lửa U+1F680 là ký tự bổ sung
        System.out.println("Số đơn vị mã (length): " + text.length());
        System.out.println("Số điểm mã thực tế (codePointCount): " + text.codePointCount(0, text.length()));
        System.out.println("charAt(3) là surrogate: " + Integer.toHexString(text.charAt(3)));
        System.out.println("codePointAt(3) hoàn chỉnh: U+" + Integer.toHexString(text.codePointAt(3)).toUpperCase());
    }
}
```
- **Giải thích từng phần:**
  - Chuỗi `"Hi 🚀"` gồm `'H'` (index 0), `'i'` (index 1), `' '` (index 2), và biểu tượng `🚀` (chiếm 2 vị trí index 3 và 4 vì là cặp surrogate `\uD83D\uDE80`).
  - `length()` đếm số `char` nên trả về `5`, trong khi `codePointCount(0, 5)` đếm đúng số ký tự người dùng nhìn thấy là `4`.
  - `charAt(3)` chỉ trả về một nửa cặp surrogate (`d83d` — vô nghĩa nếu đứng một mình), còn `codePointAt(3)` ghép cả cặp surrogate để trả về mã Unicode chuẩn `U+1F680`.
- **Kết quả mong đợi:**
  ```text
  Số đơn vị mã (length): 5
  Số điểm mã thực tế (codePointCount): 4
  charAt(3) là surrogate: d83d
  codePointAt(3) hoàn chỉnh: U+1F680
  ```

#### Ví dụ 5: Sử dụng tính năng Java 21 (`indexOf` theo khoảng và `splitWithDelimiters`)
```java
import java.util.Arrays;

public class Java21StringFeatures {
    public static void main(String[] args) {
        String log = "2026-12-10 | ERROR | Disk full | ERROR";
        // Tìm "ERROR" chỉ trong khoảng index từ 15 đến 35 (Tính năng Java 21)
        int pos = log.indexOf("ERROR", 15, 35);
        System.out.println("Vị trí ERROR trong vùng tìm kiếm: " + pos);

        // Tách biểu thức toán học nhưng giữ lại cả toán tử (Tính năng Java 21)
        String expr = "12+34-5*6";
        String[] tokens = expr.splitWithDelimiters("[+\\-*]", 0);
        System.out.println("Tokens: " + Arrays.toString(tokens));
    }
}
```
- **Giải thích từng phần:**
  - `log.indexOf("ERROR", 15, 35)` giới hạn phạm vi tìm kiếm từ `15` (bao gồm) đến `35` (không bao gồm) mà **không cần tạo chuỗi con trung gian** bằng `substring()`, đồng thời kiểm tra chặt biên chỉ số (ném `StringIndexOutOfBoundsException` nếu biên sai).
  - `expr.splitWithDelimiters("[+\\-*]", 0)` tách chuỗi theo các toán tử `+`, `-`, `*` và giữ nguyên các toán tử này xen kẽ trong mảng kết quả.
- **Kết quả mong đợi:**
  ```text
  Vị trí ERROR trong vùng tìm kiếm: 33
  Tokens: [12, +, 34, -, 5, *, 6]
  ```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Lỗi so sánh nội dung chuỗi bằng toán tử `==` thay vì `.equals()`**
   - **[Nội dung từ tài liệu nguồn — `Method Details: equals()` & `intern()`]:** Toán tử `==` so sánh địa chỉ tham chiếu trong bộ nhớ, chỉ trả về `true` khi hai biến trỏ tới cùng một thực thể (ví dụ cùng nằm trong String Pool). Để so sánh nội dung ký tự, bắt buộc dùng `s1.equals(s2)` (hoặc `Objects.equals(s1, s2)` để tránh `NullPointerException`).
   - **Cách tránh:** Luôn dùng `.equals()` hoặc `.equalsIgnoreCase()` khi kiểm tra giá trị chuỗi.

2. **Lỗi quên gán lại giá trị trả về do nhầm lẫn tính bất biến (Immutability)**
   - **[Nội dung từ tài liệu nguồn — `Class String`]:** Các phương thức như `toUpperCase()`, `trim()`, `strip()`, `replace()`, `concat()` không bao giờ sửa đổi chuỗi gốc mà luôn trả về một đối tượng `String` mới. Viết `s.trim();` đứng độc lập sẽ làm mất kết quả vừa xử lý.
   - **Cách tránh:** Luôn gán kết quả trả về: `s = s.trim();`.

3. **Lỗi phụ thuộc `Locale` mặc định khi chuẩn hóa chữ hoa/thường (`Turkish I bug`)**
   - **[Nội dung từ tài liệu nguồn — `Method Details: toLowerCase()` & `toUpperCase()`]:** Tài liệu nguồn cảnh báo rõ ràng: gọi `"TITLE".toLowerCase()` trên máy chủ đặt cấu hình ngôn ngữ Thổ Nhĩ Kỳ (`tr`) sẽ trả về `"t\u0131tle"` (chữ `ı` không dấu chấm) thay vì `"title"`, gây hỏng việc phân tích từ khóa giao thức, thẻ HTML hoặc tên định danh.
   - **Cách tránh:** Với các chuỗi độc lập ngôn ngữ (tên biến, thẻ HTML, khóa cấu hình), luôn truyền `Locale.ROOT`: `str.toLowerCase(Locale.ROOT)`.

4. **Lỗi dùng `trim()` thay cho `strip()` với dữ liệu Unicode hiện đại**
   - **[Nội dung từ tài liệu nguồn — `Method Details: trim()` vs `strip()`]:** `trim()` chỉ xóa các ký tự có mã $\le \text{U+0020}$, bỏ sót các khoảng trắng Unicode như dấu cách không ngắt (`\u00A0`) thường gặp khi sao chép dữ liệu từ trang web.
   - **Cách tránh:** Ưu tiên dùng `strip()`, `stripLeading()`, `stripTrailing()` và `isBlank()` (từ Java 11).

5. **Lỗi truyền tham số `null` vào phương thức `String` hoặc nối chuỗi kém hiệu quả trong vòng lặp**
   - **[Nội dung từ tài liệu nguồn — `Class String`]:** Hầu hết phương thức của `String` sẽ ném `NullPointerException` ngay lập tức nếu truyền đối số `null` (ví dụ `s.concat(null)` hoặc `s.contains(null)`).
   - **[Kiến thức bổ sung từ giảng viên]:** Nối chuỗi bằng toán tử `+=` bên trong vòng lặp lớn (`for`/`while`) tạo ra hàng nghìn đối tượng `String` trung gian trên Heap, gây áp lực lớn cho Bộ thu gom rác (Garbage Collector). Hãy sử dụng `StringBuilder` trong các vòng lặp.

6. **Lỗi không thoát ký tự đặc biệt Regex trong `replaceAll()`, `split()`, `matches()`**
   - **[Nội dung từ tài liệu nguồn — `Method Details: replaceAll()` & `replace()`]:** `replaceAll(".", "-")` coi dấu chấm `.` là ký tự đại diện Regex khớp với **mọi ký tự**, biến toàn bộ chuỗi thành dấu `-`! Ngoài ra, ký tự `\` và `$` trong chuỗi thay thế của `replaceAll` mang ý nghĩa nhóm bắt (Capture group).
   - **Cách tránh:** Dùng `replace(".", "-")` khi muốn thay thế chuỗi văn bản thuần túy, hoặc dùng `Pattern.quote()` / `Matcher.quoteReplacement()` khi làm việc với Regex.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. So sánh `String` vs. `StringBuilder` vs. `StringBuffer`
- *(Kết hợp thông tin từ `[Nguồn: Class String - Tổng quan & Implementation Note]` và `[Kiến thức bổ sung từ giảng viên]`)*:

| Tiêu chí | `java.lang.String` | `java.lang.StringBuilder` | `java.lang.StringBuffer` |
| :--- | :--- | :--- | :--- |
| **Tính khả biến (Mutability)** | **Bất biến (Immutable)** | Khả biến (Mutable) | Khả biến (Mutable) |
| **An toàn luồng (Thread-safety)** | Tuyệt đối an toàn (do bất biến) | **Không** đồng bộ (Not synchronized) | **Có** đồng bộ (Synchronized) |
| **Hiệu năng khi chỉnh sửa nhiều** | Thấp (tạo đối tượng mới mỗi lần) | **Cao nhất** (tối ưu cho đơn luồng) | Trung bình (tốn chi phí khóa đồng bộ) |
| **Vùng nhớ lưu trữ** | Heap + String Pool | Heap | Heap |
| **Khi nào nên dùng** | Hằng chuỗi, khóa `Map`, truyền tham số, ít thay đổi | Nối/chỉnh sửa chuỗi trong vòng lặp trên 1 luồng | Nối/chỉnh sửa chuỗi chia sẻ giữa nhiều luồng |

### 7.2. So sánh các phương thức kiểm tra và làm sạch chuỗi hiện đại
- **[Nội dung từ tài liệu nguồn — `Method Details`]:**

| Cặp phương thức | Phương thức cũ | Phương thức hiện đại | Khác biệt cốt lõi |
| :--- | :--- | :--- | :--- |
| **Kiểm tra rỗng** | `isEmpty()` (Java 1.6) | `isBlank()` (Java 11) | `"   ".isEmpty()` là `false`; `"   ".isBlank()` là `true`. |
| **Cắt khoảng trắng** | `trim()` (Java 1.0) | `strip()` (Java 11) | `trim()` chỉ cắt mã $\le \text{U+0020}$; `strip()` cắt mọi khoảng trắng Unicode. |
| **Định dạng chuỗi** | `String.format(fmt, args)` (Java 1.5) | `fmt.formatted(args)` (Java 15) | `formatted()` là phương thức thực thể (Instance method), viết chuỗi theo phong cách Fluent API gọn gàng hơn. |
| **Tách chuỗi** | `split(regex, limit)` (Java 1.4) | `splitWithDelimiters(regex, limit)` (Java 21) | `split()` vứt bỏ dấu phân cách; `splitWithDelimiters()` giữ lại cả dấu phân cách xen kẽ trong mảng kết quả. |
| **Tìm kiếm con** | `indexOf(str, fromIndex)` (Java 1.0) | `indexOf(str, beginIndex, endIndex)` (Java 21) | Bản Java 21 giới hạn cả điểm dừng `endIndex` và ném ngoại lệ nếu biên ngoài phạm vi chuỗi. |

---

## 8. 10 câu hỏi ôn tập kèm đáp án

*(Phần này được biên soạn dựa trực tiếp trên đặc tả `String (Java SE 21 & JDK 21)`)*

1. **Câu 1:** Lớp `java.lang.String` triển khai những giao diện (Interfaces) nào trong Java SE 21?
   - **Đáp án:** `Serializable`, `Comparable<String>`, `CharSequence`, `Constable`, và `ConstantDesc` (`[Nguồn: Class String]`).
2. **Câu 2:** Tại sao một ký tự biểu tượng cảm xúc (Emoji) như `"🚀"` lại làm `str.length()` trả về `2` thay vì `1`?
   - **Đáp án:** Vì `String` biểu diễn ký tự theo định dạng UTF-16 và `length()` đếm số đơn vị mã `char` (16-bit). Ký tự bổ sung (Supplementary character) ngoài vùng BMP được lưu bằng một cặp thay thế (Surrogate pair) gồm 2 `char` (`[Nguồn: Class String & length()]`).
3. **Câu 3:** Điều gì xảy ra khi gọi `"abc".replace('z', 'x')`? Một đối tượng `String` mới có được tạo ra trên Heap không?
   - **Đáp án:** Không. Theo đặc tả của `replace(char oldChar, char newChar)`, nếu `oldChar` không xuất hiện trong chuỗi, phương thức trả về **chính tham chiếu của đối tượng `String` hiện tại** (`[Nguồn: Method Details - replace(char, char)]`).
4. **Câu 4:** Sự khác biệt về xử lý byte lỗi giữa `new String(byte[] bytes, Charset charset)` và `new String(byte[] bytes, String charsetName)` là gì?
   - **Đáp án:** Hàm tạo nhận đối tượng `Charset` **luôn thay thế** các chuỗi byte sai định dạng hoặc không ánh xạ được bằng chuỗi thay thế mặc định của `Charset` đó; còn hàm tạo nhận `String charsetName` có hành vi **không xác định (unspecified)** khi gặp byte lỗi (`[Nguồn: Constructor Details]`).
5. **Câu 5:** Kết quả của biểu thức `"boo:and:foo".split("o", 0)` và `"boo:and:foo".split("o", -2)` khác nhau như thế nào?
   - **Đáp án:** Với `limit = 0`, các chuỗi rỗng ở cuối mảng bị loại bỏ, trả về `{"b", "", ":and:f"}`. Với `limit = -2` (nhỏ hơn 0), các chuỗi rỗng ở cuối mảng được giữ nguyên, trả về `{"b", "", ":and:f", "", ""}` (`[Nguồn: Method Details - split(String, int)]`).
6. **Câu 6:** Cho `String s = new String("hello");` và `String t = "hello";`. Biểu thức `s == t` và `s.intern() == t.intern()` trả về gì?
   - **Đáp án:** `s == t` trả về `false` (vì `s` nằm trên Heap ngoài pool, `t` nằm trong String Pool). `s.intern() == t.intern()` trả về `true` vì `s.equals(t)` là `true` nên `intern()` trả về cùng một tham chiếu chuẩn trong pool (`[Nguồn: Method Details - intern()]`).
7. **Câu 7:** Công thức tính `hashCode()` của một đối tượng `String` có độ dài $n$ trong tài liệu đặc tả Java SE 21 là gì?
   - **Đáp án:** $s[0]\cdot 31^{n-1} + s[1]\cdot 31^{n-2} + \dots + s[n-1]$ sử dụng số học `int` (với chuỗi rỗng trả về `0`) (`[Nguồn: Method Details - hashCode()]`).
8. **Câu 8:** Phương thức `translateEscapes()` (từ Java 15) có dịch các chuỗi thoát Unicode như `"\\u2022"` không? Tại sao?
   - **Đáp án:** Không. Theo ghi chú triển khai (Implementation Note), `translateEscapes()` chỉ dịch các chuỗi thoát của chuỗi hằng như `\n`, `\t`, `\"`, `\\`, `\0-\377`; còn chuỗi thoát Unicode (`\uXXXX`) được trình biên dịch Java dịch ở giai đoạn đọc mã nguồn (`[Nguồn: Method Details - translateEscapes()]`).
9. **Câu 9:** Sự khác biệt lớn nhất về hành vi ngoại lệ giữa `s.indexOf("abc", 100)` và `s.indexOf("abc", 100, s.length())` (mới trong Java 21) là gì?
   - **Đáp án:** Nếu `100` lớn hơn độ dài chuỗi, `indexOf("abc", 100)` không ném ngoại lệ mà âm thầm trả về `-1`; ngược lại, `indexOf("abc", 100, s.length())` ném ngoại lệ `StringIndexOutOfBoundsException` (`[Nguồn: API Note - indexOf]`).
10. **Câu 10:** Tại sao tài liệu nguồn khuyên dùng `StringBuilder.toString()` thay vì hàm tạo `new String(StringBuilder builder)`?
    - **Đáp án:** Vì phương thức `toString()` của `StringBuilder` thường chạy nhanh hơn và được ưu tiên sử dụng rộng rãi hơn (`[Nguồn: Constructor Details - String(StringBuilder)]`).

---

## 9. 5 bài tập thực hành tăng dần độ khó

*(Phần bài tập bổ sung do giảng viên biên soạn giúp củng cố kiến thức)*

### Bài 1 (Mức độ: Cơ bản — Làm sạch và chuẩn hóa dữ liệu đầu vào)
Viết phương thức `String normalizeFullName(String rawName)` nhận vào họ tên người dùng nhập lộn xộn có chứa khoảng trắng đầu/cuối (bao gồm cả khoảng trắng Unicode `\u00A0`) và nhiều dấu cách thừa ở giữa (ví dụ: `"\u00A0  nGuYễN   vĂn   aN  \t"`).
- **Yêu cầu:** Sử dụng `strip()`, `split("\\s+")`, `toLowerCase(Locale.ROOT)`, `toUpperCase(Locale.ROOT)` và `String.join()` để trả về chuỗi chuẩn `"Nguyễn Văn An"`.

### Bài 2 (Mức độ: Trung bình — Đếm ký tự thực và đảo ngược chuỗi có chứa Emoji)
Viết phương thức `String reverseUnicodeSafe(String input)` thực hiện đảo ngược một chuỗi bất kỳ có chứa cả tiếng Việt có dấu và biểu tượng cảm xúc (ví dụ: `"Chào Java 21 🚀🔥!"`).
- **Yêu cầu:** Không được làm hỏng cặp surrogate (Surrogate pair) của Emoji (nếu dùng `charAt` đảo ngược từng `char` sẽ tạo ra ký tự lỗi). Hãy sử dụng `codePoints()` hoặc `codePointAt()` / `offsetByCodePoints()` kết hợp `StringBuilder.appendCodePoint()`.

### Bài 3 (Mức độ: Trung bình khá — Bộ phân tích từ vựng đơn giản với tính năng Java 21)
Cho một chuỗi biểu thức hoặc câu văn kèm dấu câu, ví dụ: `"Xin chào, Java 21! Bạn có khỏe không?"`.
- **Yêu cầu:** Sử dụng phương thức mới của Java 21 là `splitWithDelimiters(String regex, int limit)` để tách câu thành danh sách các từ và dấu câu riêng biệt, loại bỏ các khoảng trắng đơn thuần nhưng giữ lại toàn bộ dấu câu (`,`, `!`, `?`) đúng vị trí xuất hiện.

### Bài 4 (Mức độ: Khá — Tìm kiếm từ khóa theo vùng chỉ số và kiểm tra tính bất biến)
Viết chương trình đọc một đoạn văn bản nhiều dòng (Text Block `"""..."""`), dùng `stripIndent()` để loại bỏ thụt lề thừa, sau đó dùng `lines()` kết hợp `indexOf(String str, int beginIndex, int endIndex)` (Java 21) để tìm tất cả các dòng có chứa từ khóa `"WARN"` hoặc `"ERROR"` nằm trong cột từ ký tự thứ 10 đến ký tự thứ 40 của mỗi dòng. Bắt và xử lý an toàn trường hợp dòng ngắn hơn 40 ký tự để không bị lỗi `StringIndexOutOfBoundsException`.

### Bài 5 (Mức độ: Nâng cao — Mô phỏng và đo lường hiệu năng String Pool & Concatenation)
Viết một chương trình thực nghiệm (Benchmark nhỏ) so sánh thời gian chạy và mức tiêu thụ bộ nhớ của 3 phương pháp ghép 50.000 chuỗi trong vòng lặp:
1. Dùng toán tử `+=` trên `String`.
2. Dùng `String.concat()`.
3. Dùng `StringBuilder.append()`.
Đồng thời viết hàm kiểm tra xem với 10.000 chuỗi trùng lặp sinh động từ dữ liệu giả lập, việc gọi `.intern()` giúp tiết kiệm bao nhiêu đối tượng `String` phân biệt trên Heap (kiểm chứng bằng `System.identityHashCode()`).

---

## 10. Một mini project áp dụng kiến thức của chương

### Tên dự án: Hệ thống Phân tích và Chuẩn hóa Nhật ký Máy chủ (Log Sanitizer & Analyzer CLI)

#### 10.1. Bối cảnh và mục tiêu
Trong các hệ thống phần mềm doanh nghiệp, tệp nhật ký (Log files) thường đến từ nhiều nguồn khác nhau với định dạng lộn xộn, chứa khoảng trắng thừa, ký tự thoát chưa giải mã, dữ liệu nhạy cảm (Email, số thẻ, mật khẩu) và các thông báo lỗi đa ngôn ngữ (bao gồm cả Emoji từ ứng dụng di động). Sinh viên hãy xây dựng một ứng dụng Java 21 chạy trên dòng lệnh (CLI) để làm sạch, che giấu thông tin nhạy cảm (Data masking), trích xuất thống kê và xuất báo cáo.

#### 10.2. Yêu cầu chức năng & Ánh xạ kiến thức `java.lang.String`
1. **Chuẩn hóa khối dữ liệu thô (Raw Log Normalization):**
   - Nhận đầu vào là chuỗi nhiều dòng (Text Block), sử dụng `stripIndent()` và `translateEscapes()` để phục hồi các ký tự xuống dòng/tab bị thoát (`\n`, `\t`).
   - Duyệt từng dòng bằng `lines()`, loại bỏ các dòng trống hoặc chỉ toàn khoảng trắng Unicode bằng `isBlank()`, và cắt khoảng trắng hai đầu bằng `strip()`.
2. **Phân tách cấu trúc dòng Log (Log Tokenization — Java 21):**
   - Mỗi dòng log có dạng: `[TIMESTAMP] [LEVEL] [SERVICE] - Message`.
   - Sử dụng `splitWithDelimiters()` để tách các trường thông tin cùng dấu phân cách.
   - Chuẩn hóa trường `LEVEL` (`info`, `warn`, `error`) về chữ in hoa chuẩn bằng `toUpperCase(Locale.ROOT)` (tránh lỗi `Locale` trên máy chủ đa vùng).
3. **Che giấu dữ liệu nhạy cảm (PII Masking):**
   - Sử dụng `replaceAll()` với biểu thức chính quy (Regex) để ẩn địa chỉ email (ví dụ `user@domain.com` $\rightarrow$ `u***@domain.com`) và mã bí mật (`token=...` $\rightarrow$ `token=***`).
4. **Tìm kiếm khoanh vùng tốc độ cao (Scoped Search — Java 21):**
   - Cho phép người dùng tìm kiếm từ khóa lỗi chỉ trong phần nội dung `Message` (bỏ qua phần `TIMESTAMP` và `SERVICE` ở đầu dòng) bằng cách dùng `indexOf(keyword, messageStartIndex, line.length())` mà không tạo chuỗi con dư thừa.
5. **Tối ưu bộ nhớ cho các tên dịch vụ lặp lại (Memory Deduplication):**
   - Vì tên `SERVICE` (như `"auth-service"`, `"payment-gateway"`) lặp lại hàng triệu lần, áp dụng `serviceName.intern()` để chia sẻ cùng một tham chiếu trong String Pool.
6. **Xuất báo cáo tổng hợp:**
   - Đếm tổng số dòng log hợp lệ, số lượng từng mức `INFO`/`WARN`/`ERROR`, và cảnh báo nếu thông báo lỗi vượt quá 140 điểm mã Unicode (`codePointCount()`).
   - Dùng `formatted()` kết hợp `String.join()` để xuất bảng báo cáo đẹp mắt ra màn hình Console.

#### 10.3. Tiêu chí đánh giá (Rubric)
- **Đúng đắn về API Java 21 (40%):** Sử dụng chính xác `strip()`, `isBlank()`, `lines()`, `translateEscapes()`, `formatted()`, `splitWithDelimiters()`, `indexOf(str, begin, end)` và `codePointCount()`.
- **An toàn và phòng ngừa lỗi (30%):** Xử lý tốt chuỗi `null`, biên chỉ số `beginIndex`/`endIndex`, và luôn chỉ định `Locale.ROOT` khi chuyển đổi chữ hoa/thường.
- **Tối ưu hiệu năng (20%):** Dùng `StringBuilder` khi tổng hợp báo cáo lớn, dùng `intern()` hợp lý cho các chuỗi lặp lại tần suất cao.
- **Tổ chức mã nguồn sạch (10%):** Chia tách rõ ràng các lớp/phương thức (`LogCleaner`, `LogMasker`, `LogAnalyzer`), có chú thích Javadoc đầy đủ.

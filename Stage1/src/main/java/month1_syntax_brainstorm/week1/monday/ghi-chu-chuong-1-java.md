# Ghi chú Chương 1: Nhập môn máy tính, chương trình và Java

> **Nguồn:** Y. Daniel Liang, *Introduction to Java Programming and Data Structures, Comprehensive Version, Global Edition*, ấn bản 12, Chương 1: *Introduction to Computers, Programs, and Java*.
>
> **Tài liệu gốc:** [PDF trên Google Drive](https://drive.google.com/file/d/12incszra_K0haVv8ZUedHqQu5s5LaMfk/view).
>
> **Phạm vi:** trang in 23–54, tương ứng trang 24–55 của PDF; gồm các mục 1.1–1.12, phần tổng kết và bài tập.
>
> **Bối cảnh:** ghi chú bám theo tài liệu sử dụng Java SE 11; các tên phiên bản và công cụ được trình bày theo sách.

## 1. Ý chính cần nắm

Mục tiêu của việc học lập trình là **giải quyết vấn đề bằng cách viết chương trình**. Chương này xây dựng nền tảng để hiểu máy tính thực hiện lệnh như thế nào, viết một chương trình Java đơn giản, biên dịch và chạy nó, rồi nhận diện các lỗi thường gặp.

```mermaid
flowchart TD
    A["Chương 1: Máy tính, chương trình và Java"]
    A --> B["Nền tảng máy tính"]
    A --> C["Ngôn ngữ và công cụ"]
    A --> D["Thực hành Java đầu tiên"]
    B --> B1["Phần cứng: CPU, RAM, lưu trữ, vào/ra, mạng"]
    B --> B2["Dữ liệu: bit, byte và mã hóa"]
    B --> B3["Hệ điều hành: quản lý và điều phối tài nguyên"]
    C --> C1["Mã máy, hợp ngữ, ngôn ngữ bậc cao"]
    C --> C2["Đặc tả, API, JDK, JRE, JVM, IDE"]
    D --> D1["Lớp, main, câu lệnh và xuất ra console"]
    D --> D2["Viết mã → biên dịch → chạy → sửa lỗi"]
    D --> D3["Phong cách mã và ba loại lỗi"]
```

## 2. Máy tính và cách lưu trữ dữ liệu (§1.1–1.2, tr. 24–29)

**Máy tính** là thiết bị điện tử lưu trữ và xử lý dữ liệu. **Phần cứng (hardware)** là các thành phần vật lý; **phần mềm (software)** là tập hợp chỉ dẫn điều khiển phần cứng thực hiện nhiệm vụ.

| Thành phần | Vai trò cần nhớ |
| --- | --- |
| CPU — Central Processing Unit | Lấy lệnh từ bộ nhớ và thực thi. Bộ điều khiển phối hợp hoạt động; bộ số học/logic thực hiện tính toán và so sánh. |
| Bộ nhớ chính — RAM | Chứa chương trình và dữ liệu đang được sử dụng. Mỗi byte có địa chỉ riêng; dữ liệu mất khi tắt nguồn. |
| Thiết bị lưu trữ | Giữ chương trình và dữ liệu lâu dài, ví dụ ổ đĩa, CD/DVD, USB; sách cũng giới thiệu lưu trữ đám mây. |
| Thiết bị nhập | Đưa dữ liệu vào máy tính: bàn phím, chuột, màn hình cảm ứng. |
| Thiết bị xuất | Hiển thị hoặc đưa kết quả ra ngoài: màn hình, máy in. |
| Thiết bị truyền thông | Kết nối và trao đổi dữ liệu: modem, card mạng, bộ kết nối không dây. |
| Bus | Kết nối các thành phần để trao đổi dữ liệu. |

Các điểm nền tảng:

- **Bit** là một chữ số nhị phân, có giá trị `0` hoặc `1`; **1 byte = 8 bit**.
- Số, ký tự và lệnh đều được biểu diễn bằng các dãy bit theo quy tắc mã hóa. Ví dụ trong sách: ký tự `C` có mã ASCII `01000011`.
- Theo cách quy đổi gần đúng của sách: KB ≈ nghìn byte, MB ≈ triệu byte, GB ≈ tỷ byte, TB ≈ nghìn tỷ byte.
- **RAM là vùng làm việc; thiết bị lưu trữ là nơi giữ dữ liệu lâu dài.** Chương trình và dữ liệu phải được nạp vào bộ nhớ trước khi CPU sử dụng.
- Xung nhịp CPU đo bằng Hz, MHz, GHz. Một CPU có thể có nhiều lõi để tăng khả năng xử lý.
- Màn hình hiển thị bằng các điểm ảnh (*pixel*); độ phân giải biểu thị số điểm ảnh theo chiều ngang và dọc. Màn hình cảm ứng vừa hỗ trợ nhập vừa hỗ trợ xuất.

## 3. Ngôn ngữ lập trình và hệ điều hành (§1.3–1.4, tr. 29–32)

### Các mức ngôn ngữ

| Loại | Đặc điểm | Cách chuyển đổi để thực thi |
| --- | --- | --- |
| Ngôn ngữ máy — machine language | Các lệnh nhị phân mà CPU hiểu trực tiếp; phụ thuộc loại máy. | CPU thực thi trực tiếp. |
| Hợp ngữ — assembly language | Dùng ký hiệu gợi nhớ như `add`, `sub`; gần với phần cứng. | Assembler chuyển sang mã máy. |
| Ngôn ngữ bậc cao — high-level language | Dễ đọc, dễ viết hơn; ví dụ Java, C++, Python. | Cần công cụ dịch trước hoặc trong quá trình thực thi. |

- **Mã nguồn (source code/source program):** chương trình do lập trình viên viết.
- **Trình biên dịch (compiler):** dịch mã nguồn thành dạng mã đích trước khi chạy. Riêng Java, `javac` tạo **bytecode**, chưa phải mã máy của CPU.
- **Trình thông dịch (interpreter):** theo mô hình nhập môn của sách, dịch và thực thi từng lệnh trong quá trình chạy.

### Vai trò của hệ điều hành

**Hệ điều hành (Operating System — OS)** quản lý hoạt động của máy tính, làm trung gian giữa ứng dụng và phần cứng. Ví dụ trong chương: Windows, Mac OS, Linux.

Ba trách nhiệm chính:

1. **Điều khiển và giám sát:** quản lý vào/ra, tệp, thư mục, thiết bị và bảo vệ hệ thống.
2. **Cấp phát tài nguyên:** phân chia thời gian CPU, bộ nhớ, thiết bị lưu trữ và thiết bị vào/ra cho chương trình.
3. **Lập lịch:** tổ chức hoạt động để sử dụng tài nguyên hiệu quả.

Phân biệt các khái niệm trong sách:

- **Multiprogramming — đa chương trình:** nhiều chương trình chia sẻ CPU; khi một chương trình chờ, chương trình khác có thể sử dụng CPU.
- **Multithreading — đa luồng:** nhiều tác vụ/luồng hoạt động đồng thời trong một chương trình.
- **Multiprocessing — đa xử lý:** sử dụng nhiều bộ xử lý để thực hiện các chương trình đồng thời.

## 4. Java và bộ công cụ phát triển (§1.5–1.6, tr. 32–34)

Java được phát triển bởi nhóm do **James Gosling** dẫn dắt tại Sun Microsystems. Ban đầu ngôn ngữ có tên **Oak** (1991), sau đổi tên thành **Java** (1995); Oracle mua Sun năm 2010.

Java là ngôn ngữ đa dụng, hướng đối tượng, được giới thiệu trong chương với các ứng dụng trên máy tính, máy chủ và thiết bị di động. Ý tưởng nổi bật là **“viết một lần, chạy ở nhiều nơi”**: bytecode có thể chạy trên các nền tảng có JVM phù hợp. Phần lịch sử web đề cập *applet*; sách đồng thời nêu applet không còn được phép chạy trong trình duyệt vì vấn đề bảo mật và nhấn mạnh ứng dụng Java ở phía máy chủ.

| Thuật ngữ | Ý nghĩa | Cách ghi nhớ |
| --- | --- | --- |
| Java Language Specification | Đặc tả cú pháp và ngữ nghĩa của Java. | Quy tắc của ngôn ngữ. |
| API — Application Program Interface | Thư viện các lớp và giao diện có sẵn. | Những thành phần có thể sử dụng lại. |
| JDK — Java Development Toolkit, theo cách gọi của sách | Bộ công cụ để biên dịch, chạy và kiểm tra chương trình. | Dùng để phát triển chương trình. |
| JRE — Java Runtime Environment | Môi trường thực thi chương trình Java. | Phục vụ việc chạy chương trình. |
| JVM — Java Virtual Machine | Máy ảo thực thi bytecode Java. | Nơi bytecode được thực thi. |
| IDE — Integrated Development Environment | Tích hợp soạn thảo, biên dịch, chạy, gỡ lỗi và trợ giúp trong một giao diện. | Nơi làm việc thuận tiện cho lập trình viên. |

**JDK, JRE và JVM có vai trò khác nhau.** JDK cung cấp công cụ phát triển; JRE là môi trường chạy; JVM là thành phần thực thi bytecode. NetBeans và Eclipse là **IDE**, không phải ngôn ngữ khác hay biến thể của Java.

Ba phiên bản công nghệ được sách giới thiệu: **Java SE** là nền tảng cơ bản và là nội dung của sách; **Java EE** phục vụ ứng dụng phía máy chủ; **Java ME** phục vụ thiết bị di động theo cách phân loại trong tài liệu.

## 5. Chương trình Java đầu tiên (§1.7, tr. 34–37)

Lưu ví dụ dưới đây trong tệp **`Welcome.java`**:

```java
public class Welcome {
  public static void main(String[] args) {
    // Hiển thị lời chào trên console
    System.out.println("Welcome to Java!");
  }
}
```

Kết quả:

```text
Welcome to Java!
```

Các bộ phận cần nhận diện:

- `public class Welcome` khai báo lớp tên `Welcome`; theo quy ước trong chương, tên lớp bắt đầu bằng chữ hoa.
- `public static void main(String[] args)` là điểm bắt đầu thực thi của dạng chương trình được học trong chương.
- `System.out.println(...)` xuất nội dung ra **console** rồi xuống dòng; `System.out.print(...)` xuất nội dung nhưng không tự xuống dòng.
- Chuỗi (*string*) là dãy ký tự đặt trong dấu nháy kép `"..."`. Biểu thức nằm ngoài dấu nháy được tính trước khi in.
- `{ ... }` bao quanh một khối (*block*). Khối phương thức nằm bên trong khối lớp; các dấu ngoặc phải ghép cặp.
- Câu lệnh gọi `println` kết thúc bằng `;`. Không đặt `;` sau đầu khai báo lớp hoặc đầu phương thức trong mẫu trên.
- `public`, `class`, `static`, `void` là các **từ khóa (keywords)** có ý nghĩa riêng.
- Java **phân biệt chữ hoa và chữ thường**: `main` khác `Main`, `String` khác `string`.

Ví dụ phân biệt chuỗi và phép tính:

```java
System.out.println("3 + 4"); // In văn bản: 3 + 4
System.out.println(3 + 4);   // In kết quả: 7
```

## 6. Viết, biên dịch và chạy chương trình (§1.8, tr. 37–40)

Sau khi cài đặt và cấu hình JDK, thực hiện trong thư mục chứa `Welcome.java`:

```sh
javac Welcome.java
java Welcome
```

- `javac Welcome.java`: biên dịch mã nguồn thành tệp bytecode **`Welcome.class`** nếu biên dịch thành công.
- `java Welcome`: yêu cầu JVM chạy lớp `Welcome`; trong cách chạy này không thêm đuôi `.class`.
- Tên tệp nguồn phải khớp chính xác với tên lớp `public`: lớp `Welcome` đặt trong `Welcome.java`.
- Sách cũng giới thiệu cách chạy tệp nguồn đơn trực tiếp trong JDK 11 bằng `java Welcome.java`.

```mermaid
flowchart TD
    A["Viết hoặc sửa Welcome.java"] --> B["Biên dịch: javac Welcome.java"]
    B --> C{"Biên dịch thành công?"}
    C -->|"Không: lỗi biên dịch"| A
    C -->|"Có"| D["Welcome.class: bytecode"]
    D --> E["Chạy: java Welcome"]
    E --> F["JVM nạp lớp và kiểm tra bytecode"]
    L["Các lớp trong thư viện Java"] --> F
    F --> G["Thực thi chương trình"]
    G --> H{"Chạy thành công và kết quả đúng?"}
    H -->|"Không: lỗi khi chạy hoặc sai logic"| A
    H -->|"Có"| I["Hoàn thành lần kiểm tra"]
```

**Điểm cốt lõi:** `javac` tạo bytecode; JVM thực thi bytecode trên nền tảng cụ thể. Đây là cơ sở giải thích tính khả chuyển của Java. JVM dùng **class loader** để nạp lớp và **bytecode verifier** để kiểm tra tính hợp lệ của bytecode trước khi thực thi.

## 7. Phong cách mã và chú thích (§1.9, tr. 40–41)

Mã chạy đúng vẫn cần dễ đọc, dễ sửa và dễ kiểm tra.

- Thụt lề nhất quán để thể hiện cấu trúc lồng nhau; sách dùng ít nhất hai dấu cách cho mỗi mức.
- Đặt khoảng trắng quanh toán tử hai ngôi, ví dụ `3 + 4 * 4`.
- Giữ một kiểu đặt ngoặc nhọn xuyên suốt. Sách dùng ngoặc mở ở cuối dòng khai báo.
- Chú thích ngắn gọn về mục đích, các bước quan trọng hoặc phần khó hiểu.

| Kiểu chú thích | Cú pháp | Công dụng |
| --- | --- | --- |
| Một dòng | `// ...` | Giải thích một bước trong mã. |
| Một khối | `/* ... */` | Chú thích trên một hoặc nhiều dòng. |
| Javadoc | `/** ... */` | Đặt trước khai báo lớp/phương thức để công cụ `javadoc` trích xuất thành tài liệu HTML. |

Chú thích không được thực thi; chúng hỗ trợ người đọc và việc tạo tài liệu.

## 8. Ba loại lỗi lập trình (§1.10, tr. 41–45)

| Loại lỗi | Khi phát hiện/biểu hiện | Ví dụ trong chương | Hướng xử lý |
| --- | --- | --- | --- |
| Lỗi cú pháp/biên dịch — syntax/compile error | Trình biên dịch báo lỗi; chưa tạo được phiên bản bytecode mới thành công. | Thiếu `void`, thiếu dấu nháy kép, thiếu ngoặc hoặc dấu `;`. | Sửa từ lỗi xuất hiện đầu tiên, sau đó biên dịch lại. |
| Lỗi khi chạy — runtime error | Chương trình đang chạy thì gặp thao tác không thể thực hiện và có thể dừng bất thường. | Chia số nguyên cho `0`; nhập chuỗi khi chương trình chờ dữ liệu số. | Đọc thông báo và vị trí lỗi; kiểm tra dữ liệu và phép toán gây lỗi. |
| Lỗi logic — logic error | Chương trình chạy được nhưng kết quả không đúng yêu cầu. | Chuyển 35°C sang °F bằng `(9 / 5) * 35 + 32` cho kết quả sai. | Đối chiếu công thức và kết quả mong đợi; lần theo phép tính. |

### Ví dụ đáng nhớ: phép chia số nguyên

```java
System.out.println((9 / 5) * 35 + 32);   // Sai: 67
System.out.println((9.0 / 5) * 35 + 32); // Đúng: 95.0
```

Vì `9` và `5` đều là số nguyên nên `9 / 5` cho kết quả `1`, phần lẻ bị bỏ đi. Dùng `9.0 / 5` tạo phép chia có phần thập phân, cho kết quả `1.8`.

```mermaid
flowchart TD
    A["Kiểm tra chương trình"] --> B{"Biên dịch thành công?"}
    B -->|"Không"| C["Kiểm tra cú pháp và lỗi biên dịch"]
    B -->|"Có"| D{"Chạy bị dừng do lỗi?"}
    D -->|"Có"| E["Lỗi khi chạy: đọc thông báo và vị trí lỗi"]
    D -->|"Không"| F{"Kết quả đúng yêu cầu?"}
    F -->|"Không"| G["Lỗi logic: kiểm tra công thức và phép tính"]
    F -->|"Có"| H["Đạt trường hợp vừa kiểm tra"]
```

Một nguyên nhân có thể tạo nhiều thông báo biên dịch; vì vậy nên sửa lỗi từ trên xuống rồi kiểm tra lại. Các lỗi người mới thường gặp là thiếu `}`, thiếu `;`, thiếu dấu `"` và viết sai tên hoặc sai chữ hoa/thường.

## 9. Thực hành với NetBeans và Eclipse (§1.11–1.12, tr. 45–50)

Cả hai IDE đều tổ chức mã theo **project → class → phương thức/câu lệnh** và hỗ trợ soạn thảo, biên dịch, chạy, gỡ lỗi.

| Bước | NetBeans theo hướng dẫn của sách | Eclipse theo hướng dẫn của sách |
| --- | --- | --- |
| Tạo dự án | Tạo Java Application, ví dụ tên `demo`. | Tạo Java Project, ví dụ tên `demo`. |
| Tạo lớp | Tạo Java Class tên `Welcome`. | Tạo Class tên `Welcome`, có thể chọn sinh sẵn phương thức `main`. |
| Viết mã | Điền chương trình trong `Welcome.java`. | Điền chương trình trong `Welcome.java`. |
| Chạy | Chọn **Run File**; xem kết quả ở **Output**. | Chọn chạy dưới dạng **Java Application**; xem kết quả ở **Console**. |

IDE tự thực hiện bước biên dịch khi chạy mã đã thay đổi. Dù dùng IDE, vẫn cần hiểu luồng `.java → .class → JVM` để biết lỗi xảy ra ở bước nào.

## 10. Ôn tập và hướng luyện tập (tr. 51–54)

### Sáu câu hỏi tự kiểm tra

1. **RAM khác thiết bị lưu trữ ở đâu?** RAM giữ dữ liệu đang dùng và mất nội dung khi tắt nguồn; thiết bị lưu trữ giữ dữ liệu lâu dài.
2. **Compiler Java nhận gì và tạo gì?** Nhận mã nguồn `.java`, tạo bytecode `.class` khi thành công.
3. **Vì sao Java chạy được trên nhiều nền tảng?** Bytecode có thể được JVM phù hợp thực thi trên từng nền tảng.
4. **Biên dịch thành công có bảo đảm đúng kết quả không?** Không; vẫn có thể có lỗi khi chạy hoặc lỗi logic.
5. **Vì sao `9 / 5` khác `9.0 / 5`?** Phép thứ nhất là chia số nguyên; phép thứ hai cho kết quả có phần thập phân.
6. **NetBeans/Eclipse có thay thế Java không?** Không; chúng là môi trường phát triển dùng để viết và chạy Java.

### Các nhóm bài tập cuối chương

- **Xuất dữ liệu:** in thông điệp, mẫu ký tự và bảng số.
- **Tính biểu thức:** tính tổng, xấp xỉ π và quan sát tác động của phép chia số nguyên.
- **Áp dụng công thức:** diện tích/chu vi, tốc độ trung bình, dự báo dân số và giải hệ hai phương trình bằng quy tắc Cramer.

Các bài này chủ yếu luyện dùng `print`/`println` và biểu thức số; chưa cần kiến thức biến, vòng lặp hay nhập dữ liệu của các chương sau.

### Ghi nhớ nhanh

**CPU thực thi lệnh · RAM chứa dữ liệu đang dùng · OS quản lý tài nguyên · JDK cung cấp công cụ phát triển · `javac` tạo bytecode · JVM thực thi bytecode · `main` là điểm bắt đầu của chương trình mẫu · `println` in rồi xuống dòng · chạy được chưa bảo đảm tính đúng.**

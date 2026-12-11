# Tóm tắt Chương 6: Phương thức (Methods)

> **Thông tin tài liệu nguồn & Tính toàn vẹn dữ liệu (Source Integrity Note):**
> * **Tài liệu:** *Introduction to Java Programming and Data Structures* (Y. Daniel Liang) – Chương 6: *Methods* (Mục lục tr. 12–13, VideoNotes tr. 19, Nội dung từ tr. 227 đến tr. 270).
> * **Minh bạch về các phần bị khuyết/không hiển thị trong bản trích xuất nguồn:**
>   1. **Hình ảnh/Sơ đồ đồ họa:** Các hình vẽ minh họa (*Figures 6.1, 6.2, 6.3, 6.4, 6.5, 6.6, 6.7, 6.8, 6.9, 6.10, 6.11*, tr. 229–252) không hiển thị dưới dạng tệp ảnh trong bản trích xuất văn bản (chỉ giữ lại các nhãn văn bản và chú thích hình). Các sơ đồ trong ghi chú này được tái dựng bằng ký tự ASCII dựa trên đúng nhãn văn bản của giáo trình.
>   2. **Các đoạn văn bản/mã nguồn bị cắt bớt khi trích xuất:** Mục tiêu đầu tiên ở đầu trang 227 bị cắt phần đầu; mã nguồn đầy đủ của một số chương trình mẫu (*Listings 6.1, 6.2, 6.3, 6.5, 6.6, 6.7, 6.8, 6.9, 6.10, 6.11, 6.12*), hộp *Caution* về nạp chồng mơ hồ (tr. 245), và các mục 11–12 của *Chapter Summary* (tr. 257) không xuất hiện trọn vẹn. Chỉ có `Listing 6.4` (`Increment.java`, tr. 236) và các đoạn trích ngắn được giữ nguyên văn. Mọi chương trình hoàn chỉnh được viết lại để phục vụ học tập đều được đánh dấu rõ là **[Kiến thức bổ sung]**.
>   3. **Lỗi nhận diện ký tự (OCR) & lỗi in ấn trong nguồn:** Ký hiệu `gcd` bị nhận diện thành `ged` trong *CheckPoint 6.6.1* (tr. 241); tiêu đề nhóm bài tập trang 264 ghi nhầm là `"Sections 6.10-6.12"` trong khi Chương 6 chỉ có 11 mục ($\S\S 6.1\text{--}6.11$); và đề bài `*6.17` (tr. 263) in nhầm dòng đầu là `public static int printMatrix (int year)` trước khi đính chính ngay bên dưới thành `public static void printMatrix (int n)`.

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Mục tiêu học tập (Learning Objectives)
**[Nội dung giáo trình – Chapter 6 Objectives, tr. 227]**

Sau khi hoàn thành Chương 6, sinh viên cần đạt được các mục tiêu sau:
1. Định nghĩa phương thức với các tham số hình thức (*formal parameters*) và gọi phương thức bằng các tham số thực tế (*actual parameters* / *arguments*) ($\S 6.2$). *(Lưu ý: Ý định nghĩa phương thức bị cắt nhẹ ở đầu trang 227 và được bổ sung theo nội dung $\S 6.2$, tr. 228).*
2. Định nghĩa các phương thức có giá trị trả về (*value-returning methods*) ($\S 6.3$).
3. Định nghĩa các phương thức không có giá trị trả về (*void methods*) và phân biệt sự khác nhau giữa phương thức `void` với phương thức trả về giá trị ($\S 6.4$).
4. Hiểu và vận dụng cơ chế truyền tham số theo giá trị (*pass arguments by value*) ($\S 6.5$).
5. Phát triển mã nguồn có tính tái sử dụng cao (*reusable code*), mô-đun hóa (*modular*), dễ đọc, dễ gỡ lỗi (*debug*) và dễ bảo trì ($\S 6.6$).
6. Viết phương thức chuyển đổi số hệ thập lục phân sang hệ thập phân (`Hex2Dec`) ($\S 6.7$).
7. Sử dụng kỹ thuật nạp chồng phương thức (*method overloading*) và hiểu rõ hiện tượng nạp chồng mơ hồ (*ambiguous overloading*) ($\S 6.8$).
8. Xác định chính xác phạm vi hoạt động của biến (*scope of variables*) ($\S 6.9$).
9. Áp dụng khái niệm trừu tượng hóa phương thức (*method abstraction*) trong phát triển phần mềm ($\S 6.10$).
10. Thiết kế và cài đặt các phương thức bằng phương pháp làm mịn từng bước (*stepwise refinement*) ($\S 6.11$).

### 1.2. Kiến thức tiên quyết (Prerequisites)
**[Nội dung giáo trình – Preface, tr. 6 & Chapters 1–5, tr. 23–226]**

Theo sơ đồ phụ thuộc các chương (*Part I: Fundamentals of Programming*, tr. 6), trước khi học Chương 6, người học cần nắm vững:
* **Chương 1 & Chương 2 (tr. 23–91):** Cấu trúc chương trình Java, phương thức `main`, định danh (`identifiers`), quy ước đặt tên (`naming conventions`), kiểu dữ liệu nguyên thủy (`primitive data types`), biến (`variables`), hằng số (`constants`), ép kiểu (`type casting`), và kỹ thuật theo dõi vết chương trình (`tracing a program`).
* **Chương 3 (tr. 99–131):** Cấu trúc rẽ nhánh (`if`, `if-else`, `switch`), biểu thức Boolean và toán tử điều kiện (`conditional operator` `?:`).
* **Chương 4 (tr. 143–172):** Cách gọi các phương thức có sẵn trong thư viện Java (`Math.pow()`, `Math.random()`, `System.out.printf()`), kiểu ký tự (`char`) và chuỗi (`String`).
* **Chương 5 (tr. 181–215):** Thành thạo ba loại vòng lặp (`while`, `do-while`, `for`) và các thuật toán nền tảng như tìm Ước chung lớn nhất (`GCD`), kiểm tra số nguyên tố (`prime numbers`), và chuyển đổi cơ số (`Dec2Hex`).

**[Kiến thức bổ sung từ Giảng viên]**
* Tư duy phân rã chức năng (*functional decomposition*) và hiểu biết sơ bộ về cấu trúc ngăn xếp (*stack* – vào sau ra trước, LIFO) để theo dõi luồng gọi hàm.

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

| Thuật ngữ (Tiếng Việt & Tiếng Anh) | Định nghĩa chính xác | Trích dẫn nguồn |
| :--- | :--- | :--- |
| **Phương thức (`method`)** | Tập hợp các câu lệnh được nhóm lại với nhau để thực hiện một thao tác cụ thể. (Trong một số ngôn ngữ khác, phương thức trả về giá trị gọi là *function*, phương thức `void` gọi là *procedure*). | $\S 6.1$, tr. 228; $\S 6.2$ *Note*, tr. 229 |
| **Định nghĩa phương thức (`method definition`)** | Phần khai báo và cài đặt hoàn chỉnh của phương thức, bao gồm: bổ từ (`modifiers`), kiểu giá trị trả về (`return value type`), tên phương thức (`method name`), danh sách tham số (`parameters`), và thân phương thức (`method body`). | $\S 6.2$, tr. 228 (*Key Point*) |
| **Phần đầu phương thức (`method header`)** | Dòng tiêu đề của định nghĩa phương thức, chỉ rõ các bổ từ (`modifiers`), kiểu trả về (`return value type`), tên phương thức và danh sách tham số. | $\S 6.2$, tr. 228–229; *Summary* mục 2, tr. 257 |
| **Chữ ký phương thức (`method signature`)** | Tổ hợp gồm **tên phương thức (`method name`)** và **danh sách tham số (`parameter list` – xét về số lượng, kiểu và thứ tự)**. *Lưu ý: Kiểu trả về và bổ từ không nằm trong chữ ký phương thức.* | $\S 6.2$, *Figure 6.1*, tr. 229; *Summary* mục 4, tr. 257 |
| **Tham số hình thức (`formal parameter` / `parameter`)** | Biến được khai báo trong `method header`, đóng vai trò như biến giữ chỗ (*placeholder*) nhận giá trị truyền vào khi phương thức được gọi. | $\S 6.2$, tr. 229–230; *CheckPoint 6.2.2*, tr. 230 |
| **Tham số thực tế / Đối số (`actual parameter` / `argument`)** | Giá trị hoặc biểu thức thực tế được truyền cho tham số hình thức tại thời điểm gọi phương thức. | *Objectives*, tr. 227; $\S 6.2$, tr. 229–230 |
| **Bên gọi phương thức (`caller`)** | Chương trình hoặc phương thức thực hiện lệnh gọi (`invoke` / `call`) một phương thức khác. | $\S 6.3$, tr. 230 |
| **Phương thức trả về giá trị (`value-returning method`)** | Phương thức có kiểu trả về cụ thể (ví dụ `int`, `double`) và bắt buộc phải có câu lệnh `return` trả về một giá trị tương thích. | $\S 6.2$, tr. 229; $\S 6.3$ *Caution*, tr. 231 |
| **Phương thức `void` (`void method`)** | Phương thức thực hiện thao tác mà không trả về giá trị nào, sử dụng từ khóa `void` làm kiểu trả về. | $\S 6.2$, tr. 229; $\S 6.4$, tr. 233 (*Key Point*) |
| **Bản ghi kích hoạt (`activation record`) & Ngăn xếp lời gọi (`call stack`)** | Mỗi lần phương thức được gọi, hệ thống tạo một `activation record` lưu trữ các tham số và biến cục bộ của nó, rồi đẩy vào vùng nhớ `call stack` (còn gọi là *execution stack*, *runtime stack*, *machine stack*) theo cơ chế LIFO. | $\S 6.3$, tr. 232 (*Figure 6.3*) |
| **Liên kết thứ tự tham số (`parameter order association`)** | Quy tắc bắt buộc các đối số khi gọi phương thức phải được truyền đúng thứ tự, số lượng và kiểu dữ liệu tương thích với danh sách tham số trong `method signature`. | $\S 6.5$, tr. 235–236 (*Caution*) |
| **Truyền tham trị (`pass-by-value`)** | Cơ chế truyền đối số của Java: giá trị của đối số được sao chép sang tham số. Nếu đối số là biến, giá trị của biến gốc không bị ảnh hưởng bởi bất kỳ thay đổi nào trên tham số bên trong phương thức. | $\S 6.5$, tr. 235–236 (*Key Point*) |
| **Nạp chồng phương thức (`method overloading`)** | Kỹ thuật định nghĩa nhiều phương thức có **cùng tên** trong cùng một lớp nhưng có **danh sách tham số khác nhau** (khác số lượng hoặc kiểu tham số). | $\S 6.8$, tr. 243–244 (*Key Point*) |
| **Nạp chồng mơ hồ (`ambiguous invocation`)** | Tình huống có từ hai phương thức nạp chồng trở lên cùng khớp với lời gọi phương thức, nhưng không có phương thức nào cụ thể hơn (*more specific*) phương thức còn lại, gây lỗi biên dịch. | *Objectives*, tr. 227; $\S 6.8$, tr. 245 |
| **Biến cục bộ (`local variable`) & Phạm vi biến (`scope of a variable`)** | `Local variable` là biến được khai báo bên trong một phương thức. `Scope` là vùng mã nguồn mà biến có thể được tham chiếu (từ dòng khai báo đến hết khối `{ ... }` chứa nó). | $\S 6.9$, tr. 246 (*Key Point*) |
| **Trừu tượng hóa phương thức (`method abstraction`) & Đóng gói thông tin (`information hiding`)** | Việc tách biệt giữa **cách sử dụng** phương thức (thông qua `method header`) với **chi tiết cài đặt** bên trong `method body` (coi thân phương thức như một "hộp đen" – *black box*). | $\S 6.11$, tr. 249 (*Key Point*, *Figure 6.7*) |
| **Chia để trị (`divide and conquer`) & Làm mịn từng bước (`stepwise refinement`)** | Chiến lược giải quyết bài toán phức tạp bằng cách chia nhỏ thành các bài toán con dễ quản lý hơn, sau đó tiếp tục phân rã từng bài toán con cho đến khi dễ dàng cài đặt thành phương thức. | $\S 6.11$, tr. 250 |
| **Hàm khung giả (`stub`)** | Phiên bản cài đặt đơn giản, chưa hoàn chỉnh của một phương thức (ví dụ chỉ in thông báo hoặc trả về hằng số) dùng để kiểm thử khung chương trình trong thiết kế từ trên xuống (`top-down`). | $\S 6.11.2$, tr. 251 |

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Cú pháp định nghĩa phương thức
**[Nội dung giáo trình – $\S 6.2$, tr. 228–229]**

```java
modifier returnValueType methodName(list of parameters) {
    // Method body;
}
```
* **`modifier` (Bổ từ):** Trong Chương 6, tất cả các phương thức đều dùng `public static` để có thể gọi trực tiếp từ phương thức `main` (lý do dùng `static` được giải thích chi tiết ở Chương 9, tr. 361–366).
* **`returnValueType` (Kiểu trả về):** Một kiểu dữ liệu hợp lệ (như `int`, `double`, `String`) hoặc từ khóa `void`.
* **`methodName` (Tên phương thức):** Đặt theo quy ước `camelCase`, bắt đầu bằng chữ thường (ví dụ `max`, `printGrade`, `hexToDecimal`).
* **`list of parameters` (Danh sách tham số):** Khai báo từng tham số kèm kiểu dữ liệu riêng, phân tách bởi dấu phẩy (ví dụ: `int num1, int num2`). Phương thức có thể không có tham số, nhưng cặp ngoặc đơn `()` vẫn bắt buộc phải có ($\S 6.10$, tr. 249; *Summary* mục 4, tr. 257).

### 3.2. Nguyên lý gọi phương thức và cơ chế Ngăn xếp lời gọi (`Call Stack`)
**[Nội dung giáo trình – $\S 6.3$, tr. 230–232 & *Figure 6.3*]**

Khi chương trình thực thi lệnh gọi phương thức `int k = max(i, j);` trong `main` (với `i = 5, j = 2`), quá trình diễn ra theo **5 bước** trên `call stack` (ngăn xếp LIFO – vào sau ra trước):

1. **Bước 1 (Khởi chạy `main`):** JVM gọi `main`, tạo một `activation record` cho `main` và đẩy vào đáy của `call stack`. Bản ghi này lưu trữ các biến cục bộ `i = 5`, `j = 2`, và `k` (chưa có giá trị).
2. **Bước 2 (Chuyển giao quyền điều khiển – `Invoke`):** Khi gặp `max(i, j)`, hệ thống giữ nguyên bản ghi của `main`, tạo một `activation record` mới cho `max` và đẩy lên **đỉnh** của `call stack`. Giá trị của `i` ($5$) và `j` ($2$) được sao chép vào các tham số `num1` và `num2` trong bản ghi của `max`. Luồng điều khiển chuyển sang `max`.
3. **Bước 3 (Thực thi thân phương thức):** Phương thức `max` chạy các câu lệnh bên trong, xác định số lớn hơn và gán `result = 5` ngay trong `activation record` của `max`.
4. **Bước 4 (Trả về kết quả – `Return`):** Khi gặp lệnh `return result;`, giá trị $5$ được trả về cho bên gọi (`caller` là `main`) và gán vào biến `k`. Đồng thời, `activation record` của `max` bị xóa bỏ (*pop*) khỏi đỉnh `call stack`, giải phóng toàn bộ bộ nhớ của `num1`, `num2`, và `result`. Quyền điều khiển quay về `main`.
5. **Bước 5 (Kết thúc chương trình):** Sau khi `main` thực thi xong câu lệnh cuối cùng, `activation record` của `main` cũng bị xóa khỏi `call stack`. Ngăn xếp trở về trạng thái rỗng (`Stack is empty`).

### 3.3. Hai cách gọi phương thức
**[Nội dung giáo trình – $\S 6.3$, tr. 230 & $\S 6.4$, tr. 233]**

1. **Gọi phương thức trả về giá trị (`Value-returning method`):** Lời gọi thường được xử lý như một **giá trị**:
   * Gán cho biến: `int larger = max(3, 4);`
   * Truyền làm đối số cho phương thức khác: `System.out.println(max(3, 4));`
   * *(Lưu ý ở Note tr. 230: Java cũng cho phép gọi phương thức trả về giá trị như một câu lệnh độc lập nếu bên gọi muốn bỏ qua giá trị trả về, tuy nhiên cách này ít dùng).*
2. **Gọi phương thức `void` (`void method`):** Lời gọi **bắt buộc** phải là một **câu lệnh độc lập** kết thúc bằng dấu chấm phẩy `;` (ví dụ: `printGrade(78.5);`).
   * Phương thức `void` kết thúc khi gặp dấu ngoặc nhọn đóng `}` cuối phương thức, hoặc có thể dùng câu lệnh `return;` (không kèm giá trị) để thoát sớm khỏi phương thức (*Summary* mục 5, tr. 257).

### 3.4. Quy tắc phân giải nạp chồng phương thức (`Method Overloading`)
**[Nội dung giáo trình – $\S 6.8$, tr. 243–246]**

Khi gọi một phương thức bị nạp chồng, trình biên dịch Java xác định phương thức được gọi dựa trên `method signature`:
1. Ưu tiên phương thức có kiểu tham số **khớp chính xác** (*exact match*) với kiểu của đối số truyền vào (ví dụ: gọi `max(3, 4)` sẽ chọn `max(int, int)` thay vì `max(double, double)`, tr. 245).
2. Nếu không có khớp chính xác, trình biên dịch tìm phương thức phù hợp thông qua ép kiểu mở rộng tự động (*automatic widening conversion*, ví dụ `int` sang `double`).
3. Nếu có nhiều phương thức cùng phù hợp, trình biên dịch chọn phương thức **cụ thể nhất** (*most specific*). Nếu không phân định được phương thức nào cụ thể hơn, trình biên dịch sẽ báo lỗi `ambiguous invocation`.

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Sơ đồ Ngăn xếp lời gọi (`Call Stack` – Tái dựng từ *Figure 6.3*, tr. 232)
**[Nội dung giáo trình – $\S 6.3$, tr. 232]**

*(Sơ đồ văn bản tái dựng chính xác các trạng thái của Figure 6.3 trong giáo trình)*:
```text
  (1) Goi main()        (2) Goi max(i, j)      (3) Chay max()       (4) max() ket thuc     (5) main() ket thuc
+-----------------+   +-------------------+  +-------------------+  +-----------------+
|                 |   | Activation record |  | Activation record |  |                 |
|                 |   |      for max      |  |      for max      |  |                 |
|                 |   |  result:          |  |  result: 5        |  |                 |
|                 |   |  num2: 2          |  |  num2: 2          |  |                 |
|                 |   |  num1: 5          |  |  num1: 5          |  |                 |
+-----------------+   +-------------------+  +-------------------+  +-----------------+
| Activation      |   | Activation        |  | Activation        |  | Activation      |
| record for main |   | record for main   |  | record for main   |  | record for main |
|  k:             |   |  k:               |  |  k:               |  |  k: 5           |
|  j: 2           |   |  j: 2             |  |  j: 2             |  |  j: 2           |
|  i: 5           |   |  i: 5             |  |  i: 5             |  |  i: 5           |  [Stack is empty]
+-----------------+   +-------------------+  +-------------------+  +-----------------+
```

### 4.2. Bảng theo dõi vết (`Trace Table`) của `Listing 6.1 TestMax.java`
**[Nội dung giáo trình – $\S 6.3$, tr. 230]**

| Dòng lệnh (`line#`) | `i` | `j` | `k` | `num1` | `num2` | `result` | Diễn giải trạng thái |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| 4 | `5` | | | | | | Khởi tạo biến cục bộ `i = 5` trong `main` |
| 5 | `5` | `2` | | | | | Khởi tạo biến cục bộ `j = 2` trong `main` |
| 12 | `5` | `2` | | `5` | `2` | | Gọi `max(i, j)`, truyền giá trị vào `num1`, `num2` |
| 13 | `5` | `2` | | `5` | `2` | `undefined` | Khai báo biến cục bộ `result` trong `max` |
| 16 | `5` | `2` | | `5` | `2` | `5` | Điều kiện `num1 > num2` đúng, gán `result = 5` |
| 6 | `5` | `2` | `5` | | | | `max` trả về `5` gán vào `k` trong `main` |

### 4.3. Kiến trúc Hộp đen (`Black Box`) & Biểu đồ cấu trúc (`Structure Chart`)
**[Nội dung giáo trình – $\S 6.11$, tr. 249–252]**

1. **Mô hình trừu tượng hóa phương thức (*Figure 6.7*, tr. 249):**
```text
  Optional argument for input         Optional return value
               |                                ^
               v                                |
       +------------------------------------------------+
       |                 Method Header                  |
       +------------------------------------------------+
       |                                                |
       |            Method Body (Black Box)             |
       |                                                |
       +------------------------------------------------+
```

2. **Biểu đồ cấu trúc hoàn chỉnh bài toán `PrintCalendar` (*Figures 6.8, 6.9, 6.10, 6.11*, tr. 250–252):**
```text
                             printCalendar (main)
                             /                  \
                        readInput            printMonth
                                            /          \
                               printMonthTitle        printMonthBody
                                     |                 /          \
                               getMonthName     getStartDay   getNumberOfDaysInMonth
                                                     |
                                            getTotalNumberOfDays
                                               /            \
                            getNumberOfDaysInMonth        isLeapYear
```

### 4.4. Các thuật toán trọng tâm trong Case Studies của Chương 6
1. **Chuyển đổi Thập lục phân sang Thập phân (`Hex2Dec` – $\S 6.7$, tr. 241–243):**
   * Cho chuỗi thập lục phân $h_n h_{n-1} h_{n-2} \dots h_2 h_1 h_0$, giá trị thập phân tương đương được tính theo công thức:
     $$\text{decimalValue} = h_n \times 16^n + h_{n-1} \times 16^{n-1} + h_{n-2} \times 16^{n-2} + \dots + h_2 \times 16^2 + h_1 \times 16^1 + h_0 \times 16^0$$
   * Áp dụng lược đồ Horner khi duyệt chuỗi từ trái sang phải: ở mỗi bước đọc ký tự `ch`, cập nhật `decimalValue = decimalValue * 16 + hexCharToDecimal(ch)`.
2. **Sinh ký tự ngẫu nhiên trong đoạn $[ch_1, ch_2]$ (`RandomCharacter` – $\S 6.10$, tr. 247–249):**
   * Dựa trên mã nguyên Unicode của ký tự:
     $$\text{randomChar} = \text{(char)}(ch_1 + \text{Math.random()} \times (ch_2 - ch_1 + 1))$$
   * Cụ thể cho chữ cái thường (`'a'` đến `'z'`): `(char)('a' + Math.random() * ('z' - 'a' + 1))` (tr. 248).
3. **Tính thứ của ngày đầu tiên trong tháng (`getStartDay` – $\S 6.11.1$, tr. 251):**
   * Lấy mốc ngày 01/01/1800 là Thứ Tư (`START_DAY_FOR_JAN_1_1800 = 3`, với Chủ Nhật = $0$, Thứ Hai = $1$, $\dots$, Thứ Bảy = $6$).
   * Tính tổng số ngày `totalNumberOfDays` từ 01/01/1800 đến ngày mùng 1 của tháng/năm cần in, sau đó tính thứ của ngày đầu tháng bằng biểu thức:
     $$\text{startDay} = (\text{totalNumberOfDays} + \text{START\_DAY\_FOR\_JAN\_1\_1800}) \bmod 7$$

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### 5.1. Các đoạn mã trích nguyên văn từ giáo trình

#### Ví dụ 1: Minh họa cơ chế Truyền tham trị (`Pass-by-Value`) – `Listing 6.4 Increment.java`
**[Nội dung giáo trình – $\S 6.5$, tr. 236]**

```java
public class Increment {
    public static void main(String[] args) {
        int x = 1;
        System.out.println("Before the call, x is " + x);
        increment(x);
        System.out.println("After the call, x is " + x);
    }

    public static void increment(int n) {
        n++;
        System.out.println("n inside the method is " + n);
    }
}
```
* **Giải thích từng phần:**
  * Dòng 3: Biến cục bộ `x` trong `main` được khởi tạo bằng $1$.
  * Dòng 5: Gọi `increment(x)`. Giá trị $1$ của `x` được sao chép vào tham số `n` trong `activation record` của `increment`.
  * Dòng 10–11: Bên trong `increment`, `n++` làm tăng `n` từ $1$ lên $2$ và in ra `2`. Khi `increment` kết thúc, vùng nhớ của `n` bị giải phóng.
  * Dòng 6: Quay lại `main`, biến `x` gốc không bị thay đổi nên vẫn in ra `1`.
* **Kết quả mong đợi (tr. 236):**
  ```text
  Before the call, x is 1
  n inside the method is 2
  After the call, x is 1
  ```

#### Ví dụ 2: Đảm bảo mọi nhánh điều kiện đều có câu lệnh `return`
**[Nội dung giáo trình – $\S 6.3$ *Caution*, tr. 231–232]**

```java
public static int sign(int n) {
    if (n > 0)
        return 1;
    else if (n == 0)
        return 0;
    else
        return -1;
}
```
* **Giải thích từng phần:**
  * Nếu viết nhánh cuối cùng là `else if (n < 0) return -1;`, trình biên dịch Java sẽ báo lỗi biên dịch (*compile error*) vì trình biên dịch không phân tích ngữ nghĩa toán học của điều kiện và cho rằng phương thức có thể kết thúc mà không gặp lệnh `return` nào.
  * Sử dụng `else return -1;` ở nhánh cuối đảm bảo chắc chắn luôn trả về một giá trị kiểu `int` trong mọi trường hợp.

### 5.2. Ví dụ code hoàn chỉnh minh họa thuật toán giáo trình

#### Ví dụ 3: Chuyển đổi chuỗi Thập lục phân sang Thập phân (`Hex2Dec.java`)
**[Kiến thức bổ sung – Mã nguồn đầy đủ khôi phục theo mô tả thuật toán và chữ ký phương thức của $\S 6.7$, tr. 241–243]**

```java
import java.util.Scanner;

public class Hex2Dec {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a hex number: ");
        String hex = input.nextLine();

        System.out.println("The decimal value for hex number "
            + hex + " is " + hexToDecimal(hex.toUpperCase()));
    }

    /** Chuyển đổi chuỗi Hex sang giá trị thập phân bằng lược đồ Horner */
    public static int hexToDecimal(String hex) {
        int decimalValue = 0;
        for (int i = 0; i < hex.length(); i++) {
            char hexChar = hex.charAt(i);
            decimalValue = decimalValue * 16 + hexCharToDecimal(hexChar);
        }
        return decimalValue;
    }

    /** Chuyển đổi một ký tự Hex ('0'-'9', 'A'-'F') sang số nguyên 0-15 */
    public static int hexCharToDecimal(char ch) {
        if (ch >= 'A' && ch <= 'F')
            return 10 + ch - 'A';
        else // ch nằm trong đoạn '0'..'9'
            return ch - '0';
    }
}
```
* **Giải thích từng phần:**
  * Bài toán được chia thành hai phương thức chuyên biệt: `hexToDecimal(String)` xử lý toàn chuỗi và `hexCharToDecimal(char)` xử lý từng ký tự đơn lẻ.
  * `hex.toUpperCase()` chuyển các ký tự chữ thường (`'a'`–`'f'`) thành chữ hoa trước khi xử lý.
  * Phép trừ ký tự `ch - 'A'` tận dụng thứ tự liên tiếp trong bảng mã Unicode (`'A'` = $65$, `'B'` = $66$, $\dots$) để tính nhanh khoảng cách từ $0$ đến $5$, rồi cộng thêm $10$.
* **Kết quả mong đợi:**
  ```text
  Enter a hex number: AB8C
  The decimal value for hex number AB8C is 43916
  ```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Thiếu câu lệnh `return` ở một nhánh thực thi của phương thức trả về giá trị ($\S 6.3$ *Caution*, tr. 231–232):**
   * *Nguyên nhân:* Đặt tất cả các lệnh `return` bên trong các câu lệnh `if` / `else if` mà không có nhánh `else` cuối cùng.
   * *Cách tránh:* Luôn đảm bảo nhánh `else` cuối cùng hoặc dòng cuối cùng của phương thức có lệnh `return` trả về giá trị hợp lệ.
2. **Trả về giá trị trong phương thức `void` (*CheckPoint 6.4.3*, tr. 235):**
   * *Nguyên nhân:* Viết `return x + y;` bên trong phương thức khai báo kiểu trả về là `void`.
   * *Cách tránh:* Trong phương thức `void`, chỉ sử dụng `return;` (không kèm biểu thức giá trị) khi muốn kết thúc sớm phương thức.
3. **Hiểu nhầm cơ chế truyền tham trị (`Pass-by-Value`) khi viết hàm hoán đổi (`swap`) ($\S 6.5$, tr. 236–238):**
   * *Nguyên nhân:* Cho rằng việc hoán đổi hai tham số `n1` và `n2` trong `swap(int n1, int n2)` sẽ làm thay đổi giá trị hai biến gốc `num1` và `num2` bên ngoài phương thức.
   * *Cách tránh:* Hiểu rõ Java sao chép giá trị của đối số vào tham số; mọi thay đổi trên tham số nguyên thủy chỉ có hiệu lực bên trong `activation record` của phương thức được gọi.
4. **Truyền sai thứ tự, số lượng hoặc kiểu dữ liệu đối số ($\S 6.5$ *Caution*, tr. 236 & *CheckPoint 6.5.2*, tr. 238):**
   * *Ví dụ lỗi:* Khai báo `nPrintln(String message, int n)` nhưng gọi `nPrintln(5, "Welcome to Java!");`.
   * *Cách tránh:* Tuân thủ quy tắc *parameter order association*: đối chiếu chính xác thứ tự và kiểu dữ liệu của đối số với `method header`.
5. **Khai báo trùng tên biến cục bộ với tên tham số hoặc trong các khối lồng nhau ($\S 6.5$ *CheckPoint 6.5.2*, tr. 238 & $\S 6.9$ *Figure 6.6*, tr. 246–247):**
   * *Ví dụ lỗi:*
     ```java
     public static void nPrintln(String message, int n) {
         int n = 1; // Lỗi biên dịch: trùng tên với tham số n!
     }
     ```
   * *Cách tránh:* Không khai báo lại biến trùng tên với tham số hoặc biến ở khối bao ngoài. Chỉ được dùng lại tên biến trong các khối **không lồng nhau** (*nonnested blocks*, ví dụ hai vòng lặp `for` kế tiếp nhau).
6. **Truy cập biến khai báo trong tiêu đề vòng lặp `for` từ bên ngoài vòng lặp ($\S 6.9$ *Caution*, tr. 246):**
   * *Nguyên nhân:* Biến `i` khai báo trong `for (int i = 0; i < 10; i++)` có phạm vi kết thúc ngay tại dấu `}` của vòng lặp `for`.
   * *Cách tránh:* Khai báo biến `int i;` trước vòng lặp `for` nếu cần sử dụng giá trị của nó sau khi vòng lặp kết thúc.
7. **Nạp chồng phương thức chỉ khác nhau ở kiểu trả về (*CheckPoint 6.8.2*, tr. 245):**
   * *Ví dụ lỗi:* Định nghĩa cả `public static void method(int x)` và `public static int method(int y)` trong cùng một lớp.
   * *Cách tránh:* Các phương thức nạp chồng bắt buộc phải có **danh sách tham số khác nhau** (khác số lượng hoặc kiểu tham số).
8. **Nạp chồng mơ hồ (`Ambiguous Invocation` – *Objectives*, tr. 227 & $\S 6.8$, tr. 245):**
   * *Nguyên nhân:* Định nghĩa hai phương thức `max(int num1, double num2)` và `max(double num1, int num2)`, sau đó gọi `max(1, 2)`. Cả hai phương thức đều yêu cầu ép kiểu mở rộng một đối số nên không phương thức nào cụ thể hơn phương thức còn lại.
   * *Cách tránh:* Tránh tạo các cặp phương thức nạp chồng có thứ tự kiểu tham số đối xứng nhau có thể cùng khớp qua ép kiểu mở rộng.
9. **Quên cặp dấu ngoặc đơn `()` khi gọi phương thức không tham số ($\S 6.10$, tr. 249):**
   * *Cách tránh:* Luôn viết đầy đủ `()` cả khi định nghĩa và khi gọi phương thức không tham số (ví dụ `getRandomLowerCaseLetter()`).
10. **Chỉ tập trung vào kết quả in ra màn hình mà bỏ qua đặc tả chữ ký phương thức (*Programming Exercises Note*, tr. 258):**
    * *Cách tránh:* Luôn viết đúng tên phương thức, danh sách tham số và kiểu trả về theo yêu cầu đề bài thay vì dồn toàn bộ mã nguồn vào `main`.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. So sánh Phương thức `void` và Phương thức trả về giá trị (`Value-Returning`)
**[Nội dung giáo trình – $\S 6.3$ & $\S 6.4$, tr. 230–235]**

| Tiêu chí so sánh | Phương thức `void` (`void Method`) | Phương thức trả về giá trị (`Value-Returning Method`) |
| :--- | :--- | :--- |
| **Khai báo kiểu trả về** | Sử dụng từ khóa `void`. | Sử dụng một kiểu dữ liệu cụ thể (`int`, `double`, `boolean`, `String`, $\dots$). |
| **Câu lệnh `return`** | Không bắt buộc. Có thể dùng `return;` để thoát sớm. | **Bắt buộc** có `return expression;` trên mọi nhánh thực thi. |
| **Cách thức gọi (`Invocation`)** | Gọi như một **câu lệnh độc lập** (ví dụ: `printGrade(78.5);`). | Thường gọi như một **giá trị** trong phép gán, biểu thức hoặc tham số (ví dụ: `char g = getGrade(78.5);`). |
| **Mục đích sử dụng** | Thực hiện một tác vụ/hành động (in kết quả ra console, hiển thị lịch). | Tính toán, xử lý dữ liệu và trả kết quả về cho `caller`. |

### 7.2. So sánh Thiết kế/Cài đặt từ trên xuống (`Top-Down`) và từ dưới lên (`Bottom-Up`)
**[Nội dung giáo trình – $\S 6.11.1$ & $\S 6.11.2$, tr. 250–253]**

| Tiêu chí so sánh | Phương pháp Từ trên xuống (`Top-Down`) | Phương pháp Từ dưới lên (`Bottom-Up`) |
| :--- | :--- | :--- |
| **Hướng triển khai** | Bắt đầu từ phương thức cấp cao nhất (`main`) trên biểu đồ cấu trúc (`structure chart`), đi dần xuống các phương thức chi tiết bên dưới. | Bắt đầu cài đặt các phương thức cơ sở ở tầng thấp nhất trước (ví dụ `isLeapYear`), sau đó ghép dần lên các phương thức cấp cao hơn. |
| **Công cụ kiểm thử** | Sử dụng các **hàm khung giả (`stubs`)** cho các phương thức cấp dưới chưa kịp cài đặt để chạy thử khung chương trình. | Viết các **chương trình kiểm thử độc lập (`test drivers`)** cho từng phương thức cấp thấp ngay khi vừa hoàn thiện. |
| **Ưu điểm chính** | Kiểm chứng sớm kiến trúc tổng thể và luồng điều khiển của toàn bộ chương trình. | Đảm bảo từng mô-đun nền tảng chạy chính xác tuyệt đối trước khi tích hợp. |
| **Khuyến nghị của giáo trình** | Có thể kết hợp linh hoạt cả hai phương pháp (`top-down and/or bottom-up`, *Summary* mục 13, tr. 257), không nên viết toàn bộ chương trình lớn cùng một lúc. | Phù hợp khi chia việc theo nhóm: mỗi thành viên cài đặt và kiểm thử độc lập một nhóm phương thức cấp thấp. |

### 7.3. Liên kết mở rộng với các chương sau trong giáo trình
**[Nội dung giáo trình – Liên kết Chương 6 với Chương 7, 9, 11]**

* **Truyền tham trị với Kiểu nguyên thủy vs. Kiểu tham chiếu/Mảng ($\S 6.5$ tr. 236 vs. $\S 7.6$ tr. 284 & $\S 9.10$ tr. 372):** Java luôn sử dụng `pass-by-value`. Với kiểu nguyên thủy, giá trị dữ liệu được sao chép; với mảng hoặc đối tượng, giá trị của biến tham chiếu (*reference value* – địa chỉ vùng nhớ trên *Heap*) được sao chép (thường gọi về mặt ngữ nghĩa là *pass-by-sharing*), do đó thay đổi nội dung phần tử mảng/thuộc tính đối tượng bên trong phương thức sẽ ảnh hưởng ra bên ngoài.
* **Nạp chồng (`Method Overloading` – $\S 6.8$, tr. 243) vs. Ghi đè (`Method Overriding` – $\S 11.4\text{--}11.5$, tr. 444):** `Overloading` là các phương thức cùng tên nhưng **khác danh sách tham số** (thường trong cùng một lớp); `Overriding` là việc lớp con định nghĩa lại phương thức của lớp cha với **cùng chữ ký phương thức** và cùng kiểu trả về trong quan hệ kế thừa.

---

## 8. 10 câu hỏi ôn tập kèm đáp án

Các câu hỏi dưới đây được biên soạn trực tiếp từ hệ thống *CheckPoint* của Chương 6 trong giáo trình:

**Câu 1 (*CheckPoint 6.1.1*, tr. 228): Nêu các lợi ích chính của việc sử dụng phương thức (`method`) trong lập trình?**
* **Đáp án:** Phương thức giúp: (1) định nghĩa mã nguồn có thể tái sử dụng (`reusable code`) để giảm lặp mã; (2) tổ chức và đơn giản hóa cấu trúc chương trình; và (3) làm cho mã nguồn dễ đọc, dễ gỡ lỗi (`debug`) và dễ bảo trì (`maintain`).

**Câu 2 (*CheckPoint 6.2.1*, tr. 230): Làm thế nào để viết gọn phương thức `max(int num1, int num2)` bằng toán tử điều kiện (`conditional operator`)?**
* **Đáp án:** Có thể rút gọn thân phương thức thành một câu lệnh duy nhất:
  ```java
  public static int max(int num1, int num2) {
      return (num1 > num2) ? num1 : num2;
  }
  ```

**Câu 3 (*CheckPoint 6.2.2*, tr. 230): Định nghĩa chính xác ba thuật ngữ: `parameter`, `argument`, và `method signature`.**
* **Đáp án:**
  * `Parameter` (tham số hình thức) là biến được khai báo trong phần đầu (`method header`) của định nghĩa phương thức.
  * `Argument` (đối số / tham số thực tế) là giá trị thực tế được truyền cho tham số khi phương thức được gọi.
  * `Method signature` (chữ ký phương thức) là tổ hợp gồm tên phương thức và danh sách các tham số (không bao gồm kiểu trả về và bổ từ).

**Câu 4 (*CheckPoint 6.3.2*, tr. 232–233): Định dạng lại đoạn mã sau theo chuẩn phong cách lập trình Java trong Mục 1.9 (sử dụng kiểu ngoặc cuối dòng – *end-of-line brace style*):**
```java
public class Test {
public static double method (double i, double j)
{
while (i < j) {
j--;
}
return j;
}
}
```
* **Đáp án:** Đưa dấu mở ngoặc nhọn `{` lên cùng dòng với `method header` và thụt lề chuẩn cho từng khối lệnh:
  ```java
  public class Test {
      public static double method(double i, double j) {
          while (i < j) {
              j--;
          }
          return j;
      }
  }
  ```

**Câu 5 (*CheckPoint 6.4.1 & 6.4.2*, tr. 235): (a) Đúng hay sai: Một lời gọi phương thức `void` luôn là một câu lệnh độc lập, nhưng một lời gọi phương thức trả về giá trị thì không thể là một câu lệnh độc lập? (b) Kiểu trả về của phương thức `main` là gì?**
* **Đáp án:**
  * (a) **Sai (False).** Lời gọi phương thức `void` luôn phải là một câu lệnh độc lập, nhưng lời gọi phương thức trả về giá trị *cũng có thể* được dùng như một câu lệnh độc lập trong Java (khi đó bên gọi đơn giản là bỏ qua giá trị trả về – *Note*, tr. 230).
  * (b) Kiểu trả về của phương thức `main` luôn là `void`.

**Câu 6 (*CheckPoint 6.4.3*, tr. 235): Điều gì xảy ra nếu không viết câu lệnh `return` trong một phương thức trả về giá trị? Có thể dùng câu lệnh `return` trong phương thức `void` không? Đoạn mã dưới đây có gây lỗi cú pháp không?**
```java
public static void xMethod(double x, double y) {
    System.out.println(x + y);
    return x + y;
}
```
* **Đáp án:**
  * Thiếu lệnh `return` trong phương thức trả về giá trị sẽ gây **lỗi biên dịch** (*compile error*).
  * Có thể dùng câu lệnh `return;` (không kèm giá trị) trong phương thức `void` để kết thúc sớm phương thức.
  * Đoạn mã trên **gây lỗi cú pháp** tại dòng `return x + y;` vì phương thức `xMethod` khai báo kiểu trả về là `void` nên không được phép trả về một giá trị.

**Câu 7 (*CheckPoint 6.5.2*, tr. 238): Xác định và sửa hai lỗi biên dịch trong chương trình sau:**
```java
public class Test {
    public static void main(String[] args) {
        nPrintln(5, "Welcome to Java!");
    }
    public static void nPrintln(String message, int n) {
        int n = 1;
        for (int i = 0; i < n; i++)
            System.out.println(message);
    }
}
```
* **Đáp án:**
  1. Dòng 3 truyền đối số sai thứ tự kiểu dữ liệu so với định nghĩa `(String message, int n)`. Phải sửa thành `nPrintln("Welcome to Java!", 5);`.
  2. Dòng 7 khai báo `int n = 1;` trùng tên với tham số `n` trong cùng phạm vi phương thức, gây lỗi biên dịch. Cần xóa dòng `int n = 1;`.

**Câu 8 (*CheckPoint 6.5.3a*, tr. 238): Cho biết kết quả xuất ra màn hình của chương trình sau:**
```java
public class Test {
    public static void main(String[] args) {
        int max = 0;
        max(1, 2, max);
        System.out.println(max);
    }
    public static void max(int value1, int value2, int max) {
        if (value1 > value2)
            max = value1;
        else
            max = value2;
    }
}
```
* **Đáp án:** Chương trình in ra `0`. Do cơ chế **truyền tham trị (`pass-by-value`)**, giá trị `0` của biến `max` trong `main` được sao chép sang tham số `max` của phương thức `max`. Tham số `max` bên trong phương thức được cập nhật thành `2`, nhưng biến `max` của `main` vẫn giữ nguyên giá trị `0`.

**Câu 9 (*CheckPoint 6.8.3*, tr. 246): Cho hai định nghĩa phương thức:**
* Phương thức 1: `public static double m(double x, double y)`
* Phương thức 2: `public static double m(int x, double y)`
Hãy xác định phương thức nào được gọi cho từng trường hợp:
(a) `double z = m(4, 5);`
(b) `double z = m(4, 5.4);`
(c) `double z = m(4.5, 5.4);`
* **Đáp án:**
  * (a) Gọi **Phương thức 2** (`m(int, double)`), vì đối số thứ nhất `4` khớp chính xác với kiểu `int` (cụ thể hơn Phương thức 1).
  * (b) Gọi **Phương thức 2** (`m(int, double)`), khớp chính xác hoàn toàn.
  * (c) Gọi **Phương thức 1** (`m(double, double)`), khớp chính xác hoàn toàn.

**Câu 10 (*CheckPoint 6.9.1 & 6.9.2*, tr. 247): Biến cục bộ (`local variable`) là gì và phạm vi (`scope`) của nó kéo dài đến đâu?**
* **Đáp án:** `Local variable` là biến được khai báo bên trong một phương thức. Phạm vi của nó bắt đầu từ dòng lệnh khai báo biến đó và kéo dài đến hết khối ngoặc nhọn `{ ... }` bao trực tiếp nó.

---

## 9. 5 bài tập thực hành tăng dần độ khó

*(Các bài tập được chọn lọc và Việt hóa từ mục Programming Exercises của Chương 6, tr. 258–266).*

### Bài 1 (Mức độ: Dễ – Định nghĩa và gọi phương thức trả về giá trị)
* **Tham chiếu giáo trình:** Bài `6.1` (*Math: pentagonal numbers*, tr. 258).
* **Đề bài:** Số ngũ giác (*pentagonal number*) được định nghĩa theo công thức $n(3n - 1)/2$ với $n = 1, 2, \dots$. Hãy viết phương thức có phần đầu sau để trả về số ngũ giác thứ $n$:
  ```java
  public static int getPentagonalNumber(int n)
  ```
  Viết chương trình kiểm thử sử dụng phương thức này để hiển thị $100$ số ngũ giác đầu tiên, mỗi dòng đúng $10$ số, sử dụng định dạng `%7d`.
* **Gợi ý kỹ thuật:** Dùng vòng lặp `for` cho `n` chạy từ $1$ đến $100$ trong `main`, gọi `System.out.printf("%7d", getPentagonalNumber(n))` và xuống dòng mỗi khi `n % 10 == 0`.

### Bài 2 (Mức độ: Trung bình – Xây dựng cặp phương thức chuyển đổi đơn vị)
* **Tham chiếu giáo trình:** Bài `6.8` (*Conversions between mile and kilometer*, tr. 259–260).
* **Đề bài:** Viết một lớp chứa hai phương thức chuyển đổi qua lại giữa dặm (*mile*) và ki-lô-mét (*kilometer*) với công thức $1\text{ mile} = 1.6\text{ kilometers}$:
  ```java
  /** Convert from Mile to Kilometer */
  public static double mileToKilometer(double mile)

  /** Convert from Kilometer to Mile */
  public static double kilometerToMile(double kilometer)
  ```
  Viết chương trình kiểm thử gọi hai phương thức này để hiển thị bảng đối chiếu song song (Dặm từ $1$ đến $10$ sang Ki-lô-mét, và Ki-lô-mét từ $20$ đến $65$ bước nhảy $5$ sang Dặm).
* **Gợi ý kỹ thuật:** Dùng `System.out.printf` để định dạng số chữ số thập phân thẳng hàng theo cột.

### Bài 3 (Mức độ: Khá – Xử lý chuỗi & Kiểm tra điều kiện hợp lệ)
* **Tham chiếu giáo trình:** Bài `**6.18` (*Check password*, tr. 263).
* **Đề bài:** Viết một phương thức kiểm tra xem một chuỗi ký tự có phải là mật khẩu hợp lệ hay không theo 3 quy tắc:
  1. Mật khẩu phải có ít nhất $10$ ký tự.
  2. Mật khẩu chỉ được chứa chữ cái và chữ số.
  3. Mật khẩu phải chứa ít nhất $3$ chữ số.
  Viết chương trình nhắc người dùng nhập một mật khẩu và hiển thị `"Valid Password"` nếu hợp lệ hoặc `"Invalid Password"` nếu không hợp lệ.
* **Gợi ý kỹ thuật:** Định nghĩa phương thức `public static boolean isValidPassword(String password)`. Duyệt từng ký tự bằng `charAt(i)`, kết hợp các phương thức tĩnh của lớp `Character` (`Character.isLetterOrDigit(ch)` và `Character.isDigit(ch)`).

### Bài 4 (Mức độ: Nâng cao – Phân rã mô-đun & Số nguyên tố sinh đôi)
* **Tham chiếu giáo trình:** Bài `**6.29` (*Twin primes*, tr. 266).
* **Đề bài:** Số nguyên tố sinh đôi (*twin primes*) là một cặp số nguyên tố hơn kém nhau đúng $2$ đơn vị (ví dụ: $(3, 5)$, $(5, 7)$, $(11, 13)$). Viết chương trình tìm và hiển thị tất cả các cặp số nguyên tố sinh đôi nhỏ hơn $1,200$ theo định dạng `(p, p + 2)` trên từng dòng.
* **Gợi ý kỹ thuật:** Tái sử dụng phương thức `public static boolean isPrime(int number)` ($\S 6.6$, tr. 240). Duyệt biến `p` từ $2$ đến $1,197$, kiểm tra đồng thời `isPrime(p) && isPrime(p + 2)`.

### Bài 5 (Mức độ: Thử thách – Thuật toán Luhn kiểm tra thẻ tín dụng)
* **Tham chiếu giáo trình:** Bài `**6.31` (*Financial: credit card number validation*, tr. 266).
* **Đề bài:** Số thẻ tín dụng hợp lệ phải có từ $13$ đến $16$ chữ số, bắt đầu bằng `4` (Visa), `5` (MasterCard), `37` (American Express), hoặc `6` (Discover) và thỏa mãn **thuật toán Luhn** (Hans Luhn, IBM, 1954):
  1. Nhân đôi mọi chữ số ở vị trí chẵn tính từ phải sang trái. Nếu kết quả nhân đôi có hai chữ số, cộng hai chữ số đó lại thành một chữ số.
  2. Tính tổng tất cả các chữ số thu được ở Bước 1 (`sumOfDoubleEvenPlace`).
  3. Tính tổng tất cả các chữ số ở vị trí lẻ tính từ phải sang trái (`sumOfOddPlace`).
  4. Cộng hai tổng ở Bước 2 và Bước 3. Nếu tổng chia hết cho $10$, số thẻ hợp lệ.
  Hãy thiết kế chương trình theo đúng kiến trúc mô-đun gồm các phương thức: `isValid(long number)`, `sumOfDoubleEvenPlace(long number)`, `getDigit(int number)`, `sumOfOddPlace(long number)`, `prefixMatched(long number, int d)`, `getSize(long d)`, và `getPrefix(long number, int k)`.
* **Gợi ý kỹ thuật:** Áp dụng quy trình *Stepwise Refinement* ($\S 6.11$): viết và kiểm thử độc lập các phương thức cấp thấp (`getSize`, `getDigit`, `getPrefix`) trước khi tích hợp vào `isValid`.

---

## 10. Một mini project áp dụng kiến thức của chương

**[Kiến thức bổ sung – Dự án tổng hợp kiến thức Chương 1 đến Chương 6]**

### Tên dự án: Bộ Công cụ Tiện ích Số học & Bảo mật Mô-đun (*Modular Math & Security Toolkit*)

#### 10.1. Kiến trúc phân rã chức năng (*Structure Chart*)
Áp dụng nguyên lý **Trừu tượng hóa phương thức (`Method Abstraction`)**, **Nạp chồng phương thức (`Method Overloading`)**, và **Làm mịn từng bước (`Stepwise Refinement`)** của Chương 6, chương trình tách biệt hoàn toàn lớp điều phối giao diện (`main` + `displayMenu`) khỏi các phương thức xử lý nghiệp vụ độc lập:

```text
                                      main()
                       /           |            \              \
            displayMenu()   handlePassword()   handlePrimes()   handleHex()
                             /          \             |              |
               isValidPassword()   generatePwd()   isPrime()    hexToDecimal()
                                        |                            |
                               getRandomCharacter()          hexCharToDecimal()
```

#### 10.2. Mã nguồn mẫu hoàn chỉnh (Thuần kiến thức Chương 1–6)

```java
import java.util.Scanner;

public class ModularToolkit {
    /** Phương thức điều khiển luồng chính */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            displayMenu();
            choice = input.nextInt();
            input.nextLine(); // Xóa ký tự xuống dòng còn dư trong bộ đệm

            switch (choice) {
                case 1:
                    handlePasswordCheck(input);
                    break;
                case 2:
                    handlePasswordGenerator(input);
                    break;
                case 3:
                    handleTwinPrimes(input);
                    break;
                case 4:
                    handleHexConverter(input);
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh. Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);

        input.close();
    }

    /** Phương thức void hiển thị menu chức năng */
    public static void displayMenu() {
        System.out.println("\n=============================================");
        System.out.println("   BO CONG CU TIEN ICH SO HOC & BAO MAT      ");
        System.out.println("=============================================");
        System.out.println("1. Kiem tra do manh mat khau (Bai 6.18)");
        System.out.println("2. Sinh mat khau ngau nhien an toan (Muc 6.10)");
        System.out.println("3. Tim cap so nguyen to sinh doi (Bai 6.29)");
        System.out.println("4. Chuyen doi Hex sang Decimal (Muc 6.7)");
        System.out.println("0. Thoat");
        System.out.print("Chon chuc nang: ");
    }

    // --- NHÓM 1: KIỂM TRA & SINH MẬT KHẨU (Mục 6.10 & Bài 6.18) ---

    public static void handlePasswordCheck(Scanner input) {
        System.out.print("Nhap mat khau can kiem tra: ");
        String pwd = input.nextLine();
        if (isValidPassword(pwd)) {
            System.out.println("-> Ket qua: Valid Password (Mat khau hop le).");
        } else {
            System.out.println("-> Ket qua: Invalid Password (Can >= 10 ky tu, chi gom chu/so, >= 3 chu so).");
        }
    }

    public static boolean isValidPassword(String password) {
        if (password.length() < 10) {
            return false;
        }
        int digitCount = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!Character.isLetterOrDigit(ch)) {
                return false;
            }
            if (Character.isDigit(ch)) {
                digitCount++;
            }
        }
        return digitCount >= 3;
    }

    public static void handlePasswordGenerator(Scanner input) {
        System.out.print("Nhap do dai mat khau mong muon (>= 10): ");
        int len = input.nextInt();
        if (len < 10) {
            len = 10;
            System.out.println("Tu dong dieu chinh do dai toi thieu thanh 10.");
        }
        System.out.println("Mat khau ngau nhien duoc tao: " + generateRandomPassword(len));
    }

    /** Nạp chồng phương thức (Overloading) sinh ký tự ngẫu nhiên trong [ch1, ch2] */
    public static char getRandomCharacter(char ch1, char ch2) {
        return (char) (ch1 + Math.random() * (ch2 - ch1 + 1));
    }

    /** Phiên bản nạp chồng không tham số: sinh ngẫu nhiên chữ hoa, chữ thường hoặc chữ số */
    public static char getRandomCharacter() {
        int type = (int) (Math.random() * 3);
        if (type == 0)
            return getRandomCharacter('a', 'z');
        else if (type == 1)
            return getRandomCharacter('A', 'Z');
        else
            return getRandomCharacter('0', '9');
    }

    public static String generateRandomPassword(int length) {
        String password = "";
        while (!isValidPassword(password)) {
            password = "";
            for (int i = 0; i < length; i++) {
                password += getRandomCharacter();
            }
        }
        return password;
    }

    // --- NHÓM 2: SỐ NGUYÊN TỐ SINH ĐÔI (Mục 6.6 & Bài 6.29) ---

    public static void handleTwinPrimes(Scanner input) {
        System.out.print("Tim cac cap so nguyen to sinh doi nho hon: ");
        int limit = input.nextInt();
        displayTwinPrimes(limit);
    }

    public static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor <= number / 2; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void displayTwinPrimes(int limit) {
        int count = 0;
        for (int p = 2; p < limit - 2; p++) {
            if (isPrime(p) && isPrime(p + 2)) {
                System.out.printf("(%d, %d)  ", p, p + 2);
                count++;
                if (count % 5 == 0) {
                    System.out.println();
                }
            }
        }
        System.out.println("\nTong cong tim thay " + count + " cap so nguyen to sinh doi.");
    }

    // --- NHÓM 3: CHUYỂN ĐỔI HEX SANG DECIMAL (Mục 6.7) ---

    public static void handleHexConverter(Scanner input) {
        System.out.print("Nhap chuoi thap luc phan (Hex): ");
        String hex = input.nextLine().toUpperCase();
        System.out.println("Gia tri thap phan tuong ung: " + hexToDecimal(hex));
    }

    public static int hexToDecimal(String hex) {
        int decimalValue = 0;
        for (int i = 0; i < hex.length(); i++) {
            char hexChar = hex.charAt(i);
            decimalValue = decimalValue * 16 + hexCharToDecimal(hexChar);
        }
        return decimalValue;
    }

    public static int hexCharToDecimal(char ch) {
        if (ch >= 'A' && ch <= 'F') {
            return 10 + ch - 'A';
        } else {
            return ch - '0';
        }
    }
}
```
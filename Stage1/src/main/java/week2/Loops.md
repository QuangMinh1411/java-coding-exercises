# Tóm tắt Chương 5: Vòng lặp (Loops)

> **Thông tin tài liệu nguồn:**
> * **Tài liệu:** *Introduction to Java Programming and Data Structures* (Y. Daniel Liang) – Chương 5: *Loops* (Mục lục tr. 12, Nội dung từ tr. 181 đến tr. 226).
> * **Lưu ý về tính toàn vẹn của dữ liệu nguồn (Source Integrity Note):**
>   1. **Hình ảnh/Lưu đồ bị khuyết:** Các hình vẽ lưu đồ thuật toán (*flowcharts*) được nhắc đến trong giáo trình gồm *Figure 5.1* (tr. 182–183), *Figure 5.2a, 5.2b* (tr. 193), và *Figure 5.3a* (tr. 195) không hiển thị dạng hình ảnh trong bản trích xuất văn bản nguồn.
>   2. **Mã nguồn đầy đủ bị cắt bớt:** Bản trích xuất nguồn chỉ giữ lại các đoạn mã ngắn (*snippets*), bảng theo dõi vết (*trace table*) hoặc kết quả chạy mẫu (*sample run*), trong khi mã nguồn đầy đủ của một số chương trình mẫu (*Listings 5.1, 5.3, 5.4, 5.5, 5.6, 5.7, 5.8, 5.9, 5.10, 5.11, 5.12, 5.13, 5.14, 5.15*) và phần *Chapter Summary* (tr. 215–216) không xuất hiện trọn vẹn. Các đoạn mã đầy đủ được viết lại trong tài liệu này để phục vụ việc học đều được gắn nhãn rõ là **[Kiến thức bổ sung]**.
>   3. **Lỗi nhận diện ký tự (OCR) trong nguồn:** Một số ký hiệu toán học trong bản trích xuất bị lỗi ký tự nhẹ, cụ thể: ký hiệu $h_n$ bị nhận diện thành $\iota_n$ (§5.11.3, tr. 207); biểu thức `i % 3 == 0` bị nhận diện thành `i \div 3 == 0` (*CheckPoint 5.12.1*, tr. 209); công thức tính $\pi$ bị khuyết số `1` thành `(-)^{i+1}` (Bài *5.26, tr. 220); công thức chuỗi căn thức bị lệch dấu ngoặc ở số hạng cuối thành `\frac{1}{\sqrt{999}}+\sqrt{1000}}` (Bài *5.35, tr. 222); và dòng 2 bảng cửu chương có lỗi in `${1^{*}}2=1` (Bài *5.50, tr. 224).

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Mục tiêu học tập (Learning Objectives)
**[Nội dung giáo trình – Chapter 5 Objectives, tr. 181]**

Sau khi hoàn thành Chương 5, người học cần đạt được 14 mục tiêu sau:
1. Viết chương trình thực thi lặp lại các câu lệnh bằng vòng lặp `while` (`while loop`) (§5.2).
2. Viết vòng lặp giải quyết bài toán đoán số (`guessing number problem`) (§5.3).
3. Áp dụng chiến lược thiết kế vòng lặp (`loop design strategy`) để xây dựng vòng lặp (§5.4).
4. Điều khiển vòng lặp thông qua xác nhận của người dùng (`user confirmation`) hoặc một giá trị canh (`sentinel value`) (§5.5).
5. Đọc dữ liệu đầu vào lớn từ tệp bằng kỹ thuật chuyển hướng đầu vào (`input redirection`) thay vì nhập thủ công từ bàn phím (§5.5).
6. Viết vòng lặp sử dụng câu lệnh `do-while` (`do-while statements`) (§5.6).
7. Viết vòng lặp sử dụng câu lệnh `for` (`for statements`) (§5.7).
8. Nhận diện sự tương đồng và khác biệt giữa ba loại câu lệnh vòng lặp (`while`, `do-while`, `for`) (§5.8).
9. Viết các vòng lặp lồng nhau (`nested loops`) (§5.9).
10. Nắm vững kỹ thuật giảm thiểu sai số số học (`minimizing numerical errors`) khi dùng số thực dấu phẩy động (§5.10).
11. Vận dụng vòng lặp qua các nghiên cứu tình huống (`case studies`): tìm ước chung lớn nhất (`GCD`), dự đoán học phí tương lai (`FutureTuition`), và chuyển đổi thập phân sang thập lục phân (`Dec2Hex`) (§5.11).
12. Điều khiển luồng thực thi trong vòng lặp bằng từ khóa `break` và `continue` (§5.12).
13. Xử lý các ký tự trong chuỗi (`String`) bằng vòng lặp qua bài toán kiểm tra chuỗi đối xứng (`palindrome`) (§5.13).
14. Viết chương trình hiển thị danh sách các số nguyên tố (`prime numbers`) (§5.14).

### 1.2. Kiến thức tiên quyết (Prerequisites)
**[Nội dung giáo trình – Preface, tr. 6 & Chapters 1–4, tr. 55–172]**

Theo triết lý *nền tảng trước tiên* (*fundamentals-first*) của giáo trình, trước khi học Chương 5, sinh viên cần nắm vững:
* **Chương 2 (Elementary Programming, tr. 55–91):** Khai báo biến (`variables`), các kiểu dữ liệu nguyên thủy (`primitive data types`: `int`, `long`, `float`, `double`), toán tử số học (`+`, `-`, `*`, `/`, `%`), toán tử gán kết hợp (`+=`, `-=`, ...) và toán tử tăng/giảm (`++`, `--`), cùng kỹ thuật theo dõi vết chương trình (`tracing a program`, tr. 58).
* **Chương 3 (Selections, tr. 99–131):** Kiểu dữ liệu `boolean`, biểu thức Boolean (`Boolean expressions`), toán tử quan hệ (`<`, `<=`, `==`, `!=`, `>`, `>=`), toán tử logic (`!`, `&&`, `||`, `^`) và cấu trúc rẽ nhánh (`if`, `if-else`, `switch`).
* **Chương 4 (Mathematical Functions, Characters, and Strings, tr. 143–172):** Các phương thức lớp `Math` (như `Math.random()`), kiểu ký tự (`char`) và mã Unicode/ASCII, đối tượng chuỗi (`String` – các phương thức như `length()`, `charAt()`), và định dạng xuất dữ liệu ra console (`System.out.printf`).

**[Kiến thức bổ sung từ Giảng viên]**
* Tư duy chia nhỏ bài toán (*problem decomposition*) và khả năng đọc hiểu lưu đồ thuật toán (*flowchart*) để hình dung luồng điều khiển (*control flow*) phi tuyến tính.

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

Dưới đây là hệ thống thuật ngữ cốt lõi được định nghĩa chính xác theo giáo trình:

| Thuật ngữ (Tiếng Việt & Tiếng Anh) | Định nghĩa chính xác | Trích dẫn nguồn |
| :--- | :--- | :--- |
| **Vòng lặp (`loop`)** | Cấu trúc điều khiển dùng để chỉ thị cho chương trình thực thi lặp đi lặp lại một hoặc nhiều câu lệnh. | §5.1, tr. 182 (*Key Point*) |
| **Thân vòng lặp (`loop body`)** | Khối các câu lệnh được đặt bên trong vòng lặp và sẽ được thực thi lặp lại ở mỗi chu kỳ. | §5.2, tr. 182 |
| **Lần lặp (`iteration`)** | Một lần thực thi trọn vẹn của thân vòng lặp (`loop body`). | §5.2, tr. 182 |
| **Điều kiện tiếp tục vòng lặp (`loop-continuation-condition`)** | Một biểu thức Boolean (`Boolean expression`) quyết định việc vòng lặp có tiếp tục chạy hay không. Nếu giá trị là `true`, thân vòng lặp được thực thi; nếu là `false`, vòng lặp chấm dứt. | §5.2, tr. 182; §5.6, tr. 193 |
| **Vòng lặp `while` (`while loop`)** | Vòng lặp kiểm tra `loop-continuation-condition` **trước** khi thực thi `loop body`. | §5.2, tr. 182 |
| **Vòng lặp điều khiển bằng bộ đếm (`counter-controlled loop`)** | Vòng lặp sử dụng một biến đếm (như `count` hoặc `i`) để kiểm soát chính xác số lần thực thi của thân vòng lặp. | §5.2, tr. 184; §5.4, tr. 190 |
| **Vòng lặp vô hạn (`infinite loop`)** | Vòng lặp chạy mãi mãi không bao giờ dừng do `loop-continuation-condition` luôn luôn đúng (`true`) (thường do lỗi logic như quên cập nhật biến điều khiển). | §5.2, tr. 184 |
| **Lỗi lệch một đơn vị (`off-by-one error`)** | Lỗi logic phổ biến khiến vòng lặp thực thi nhiều hơn hoặc ít hơn đúng $1$ lần so với dự định (thường do dùng nhầm `<` thay vì `<=` hoặc ngược lại). | §5.2, tr. 184 |
| **Giá trị canh (`sentinel value`) & Vòng lặp điều khiển bằng giá trị canh (`sentinel-controlled loop`)** | `Sentinel value` là một giá trị đặc biệt báo hiệu kết thúc dữ liệu đầu vào. Vòng lặp đọc dữ liệu liên tục cho đến khi gặp giá trị này được gọi là `sentinel-controlled loop`. | §5.5, tr. 190 |
| **Vòng lặp `do-while` (`do-while loop`)** | Biến thể của vòng lặp `while`, thực thi `loop body` **trước** rồi mới kiểm tra `loop-continuation-condition`. Thân vòng lặp luôn chạy ít nhất $1$ lần. | §5.6, tr. 193 (*Key Point*) |
| **Vòng lặp `for` (`for loop`)** | Cấu trúc vòng lặp gom gọn ba thành phần điều khiển vào một chỗ: hành động khởi tạo (`initial-action`), điều kiện tiếp tục (`loop-continuation-condition`), và hành động sau mỗi lần lặp (`action-after-each-iteration`). | §5.7, tr. 195–196 |
| **Biến điều khiển (`control variable`)** | Biến dùng để điều khiển số lần thực thi của vòng lặp (ví dụ biến đếm `i` trong vòng lặp `for`). | §5.4, tr. 190; §5.7, tr. 196 |
| **Vòng lặp kiểm tra trước (`pretest loop`) & Vòng lặp kiểm tra sau (`posttest loop`)** | `Pretest loop` (`while`, `for`) kiểm tra điều kiện trước khi chạy thân vòng lặp. `Posttest loop` (`do-while`) kiểm tra điều kiện sau khi chạy thân vòng lặp. | §5.8, tr. 198 |
| **Vòng lặp lồng nhau (`nested loops`)** | Cấu trúc gồm một vòng lặp bên ngoài (`outer loop`) và một vòng lặp bên trong (`inner loop`) nằm trọn trong thân của vòng lặp ngoài. | §5.9, tr. 200–201 |
| **Từ khóa `break` & `continue`** | `break` chấm dứt ngay lập tức toàn bộ vòng lặp chứa nó. `continue` chỉ kết thúc lần lặp hiện tại và chuyển luồng điều khiển sang lần lặp kế tiếp. | §5.12, tr. 208–209 |
| **Chuỗi đối xứng (`palindrome`)** | Chuỗi ký tự đọc xuôi từ trái sang phải hay đọc ngược từ phải sang trái đều giống nhau (ví dụ: `"mom"`, `"dad"`, `"noon"`). | §5.13, tr. 211 |
| **Số nguyên tố (`prime number`)** | Số nguyên lớn hơn $1$ mà ước số dương duy nhất của nó chỉ là $1$ và chính nó (ví dụ: $2, 3, 5, 7$). | §5.14, tr. 213 |

**[Kiến thức bổ sung từ Giảng viên]**
* **Chuyển hướng nhập/xuất (`Input/Output Redirection` – nhắc đến ở Mục tiêu tr. 181 & Mục lục §5.5 tr. 192):** Trong dòng lệnh (Command Prompt/Terminal), thay vì nhập dữ liệu thủ công từ bàn phím cho chương trình dùng `Scanner(System.in)`, ta có thể dùng toán tử `<` để đọc dữ liệu từ tệp văn bản (ví dụ: `java SentinelValue < input.txt`) và toán tử `>` để ghi kết quả ra tệp (ví dụ: `java ClassName > output.txt`).

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Nguyên lý hoạt động của vòng lặp `while`
**[Nội dung giáo trình – §5.2, tr. 182]**

* **Cú pháp chuẩn** *(Bổ sung cú pháp tổng quát tương ứng mô tả tr. 182)*:
  ```java
  while (loop-continuation-condition) {
      // Loop body
      Statement(s);
  }
  ```
* **Luồng thực thi từng bước:**
  1. Chương trình đánh giá biểu thức `loop-continuation-condition`.
  2. Nếu kết quả là `true`, chương trình thực thi toàn bộ các câu lệnh trong `loop body`.
  3. Sau khi chạy xong câu lệnh cuối cùng trong `loop body`, luồng điều khiển quay ngược trở lại Bước 1 để kiểm tra lại `loop-continuation-condition`.
  4. Chu trình này lặp lại cho đến khi `loop-continuation-condition` trả về `false`. Lúc này, vòng lặp kết thúc và chương trình chuyển sang thực thi câu lệnh nằm ngay sau khối `while`.
  5. *Hệ quả:* Nếu ngay từ lần đầu tiên điều kiện đã là `false`, `loop body` sẽ không được thực thi lần nào ($0$ lần).

### 3.2. Nguyên lý hoạt động của vòng lặp `do-while`
**[Nội dung giáo trình – §5.6, tr. 193]**

* **Cú pháp chuẩn (tr. 193):**
  ```java
  do {
      // Loop body;
      Statement(s);
  } while (loop-continuation-condition);
  ```
* **Luồng thực thi từng bước:**
  1. Chương trình đi thẳng vào thực thi `loop body` ngay lập tức mà **không** kiểm tra điều kiện.
  2. Sau khi hoàn tất `loop body`, chương trình mới đánh giá `loop-continuation-condition`.
  3. Nếu kết quả là `true`, luồng điều khiển quay lại Bước 1 để thực thi `loop body` thêm một lần nữa.
  4. Nếu kết quả là `false`, vòng lặp `do-while` chấm dứt.
  5. *Lưu ý cú pháp:* Bắt buộc phải có dấu chấm phẩy `;` kết thúc sau cặp ngoặc đơn của `while (loop-continuation-condition);` (§5.8, tr. 199).

### 3.3. Nguyên lý hoạt động của vòng lặp `for`
**[Nội dung giáo trình – §5.7, tr. 195–196]**

* **Cú pháp chuẩn (tr. 195):**
  ```java
  for (initial-action; loop-continuation-condition; action-after-each-iteration) {
      // Loop body;
      Statement(s);
  }
  ```
* **Luồng thực thi từng bước:**
  1. **Khởi tạo (`initial-action`):** Thực thi **duy nhất một lần** khi bắt đầu bước vào vòng lặp (thường dùng để khai báo và gán giá trị ban đầu cho `control variable`).
  2. **Kiểm tra điều kiện (`loop-continuation-condition`):** Đánh giá biểu thức điều kiện. Nếu `false`, thoát khỏi vòng lặp ngay lập tức.
  3. **Thực thi thân vòng lặp (`loop body`):** Nếu điều kiện ở Bước 2 là `true`, thực thi các câu lệnh bên trong thân vòng lặp.
  4. **Cập nhật sau mỗi lần lặp (`action-after-each-iteration`):** Thực thi hành động điều chỉnh (thường là tăng/giảm biến điều khiển như `i++`), sau đó quay lại **Bước 2**.

### 3.4. Nguyên lý vòng lặp lồng nhau (`Nested Loops`)
**[Nội dung giáo trình – §5.9, tr. 200–201]**

* Khi một `inner loop` nằm bên trong `outer loop`:
  * Ở mỗi lần lặp (`iteration`) của `outer loop`, `inner loop` sẽ được khởi tạo lại từ đầu và chạy xuyên suốt toàn bộ các lần lặp của nó cho đến khi điều kiện của `inner loop` sai.
  * Tổng số lần thực thi của câu lệnh nằm sâu nhất bên trong bằng tích số lần lặp của các vòng lặp bao ngoài nó (ví dụ trong *CheckPoint 5.9.1*, tr. 200: `i` chạy từ $0$ đến $9$, `j` chạy từ $0$ đến $i-1$, tổng số lần in là $0 + 1 + 2 + \dots + 9 = 45$ lần).

### 3.5. Nguyên lý điều khiển của `break` và `continue`
**[Nội dung giáo trình – §5.12, tr. 208–209]**

* **`break`:** Khi gặp lệnh `break`, vòng lặp hiện tại (vòng lặp gần nhất bao trực tiếp lệnh `break`) bị phá vỡ và chấm dứt ngay lập tức; chương trình nhảy tới câu lệnh đầu tiên sau vòng lặp đó. Trong vòng lặp lồng nhau, `break` chỉ thoát khỏi `inner loop` chứ không thoát khỏi `outer loop` (*CheckPoint 5.12.4a*, tr. 209).
* **`continue`:** Khi gặp lệnh `continue`, các câu lệnh còn lại phía dưới `continue` trong `loop body` của lần lặp hiện tại bị bỏ qua:
  * Với vòng lặp `while` và `do-while`, luồng điều khiển nhảy thẳng tới bước đánh giá `loop-continuation-condition`.
  * Với vòng lặp `for`, luồng điều khiển nhảy tới phần `action-after-each-iteration` trước, rồi mới kiểm tra `loop-continuation-condition` (*CheckPoint 5.12.2*, tr. 209).

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Sơ đồ luồng thực thi (Flowcharts) & Chuyển đổi tương đương
**[Nội dung giáo trình – §5.2 tr. 182, §5.6 tr. 193, §5.7 tr. 195, §5.8 tr. 198]**

> *Ghi chú:* Các hình lưu đồ gốc (*Figure 5.1, 5.2, 5.3*) không hiển thị trong dữ liệu trích xuất. Dưới đây là sơ đồ tái dựng theo đúng mô tả của giáo trình **[Kiến thức bổ sung minh họa]**:

```text
[Vòng lặp while / for (Pretest)]          [Vòng lặp do-while (Posttest)]
               |                                         |
      (initial-action) [nếu là for]                      v
               |                                +-----------------+
               v                                |    Loop Body    |<---+
      +-----------------+                       +-----------------+    |
      |   Continuation  |                                |             |
+---->|    Condition?   |---- false ---> [Thoát]         v             |
|     +-----------------+                       +-----------------+    |
|              | true                           |   Continuation  |    |
|              v                                |    Condition?   |----+ true
|     +-----------------+                       +-----------------+
|     |    Loop Body    |                                | false
|     +-----------------+                                v
|              |                                      [Thoát]
|     (action-after-iter) [nếu là for]
+--------------+
```

**Sơ đồ chuyển đổi tương đương giữa `for` và `while` (§5.8, tr. 198):**
```java
// Dạng vòng lặp for:
for (initial-action; loop-continuation-condition; action-after-each-iteration) {
    // Loop body;
}

// Tương đương với dạng vòng lặp while (trừ trường hợp đặc biệt có lệnh continue):
initial-action;
while (loop-continuation-condition) {
    // Loop body;
    action-after-each-iteration;
}
```

### 4.2. Chiến lược thiết kế vòng lặp 3 bước (Loop Design Strategies)
**[Nội dung giáo trình – §5.4, tr. 188]**

Giáo trình đề xuất quy trình 3 bước giúp người mới học tránh lúng túng khi viết vòng lặp:
* **Bước 1:** Xác định các câu lệnh cần được lặp đi lặp lại.
* **Bước 2:** Bọc các câu lệnh đó vào một khung vòng lặp vô hạn tạm thời:
  ```java
  while (true) {
      Statements;
  }
  ```
* **Bước 3** *(Bị cắt trong bản trích xuất tr. 188, hoàn thiện theo ngữ cảnh giáo trình)*: Xác định điều kiện dừng/tiếp tục vòng lặp (`loop-continuation-condition`), thay thế `true` bằng điều kiện đó và bổ sung câu lệnh cập nhật biến điều khiển bên trong thân vòng lặp để đảm bảo vòng lặp có thể kết thúc.

### 4.3. Bảng theo dõi vết (Trace Table) bài toán Đoán số (Guessing Numbers)
**[Nội dung giáo trình – §5.3, tr. 185–188]**

* **Chiến lược tìm kiếm tối ưu (tr. 186):** Với số bí mật nằm trong khoảng $[0, 100]$, người chơi nên đoán số ở giữa là $50$ trước. Nếu quá cao, không gian tìm kiếm thu hẹp còn $[0, 49]$; nếu quá thấp, thu hẹp còn $[51, 100]$. Mỗi lần đoán loại bỏ được một nửa số lượng ứng viên (tư tưởng tìm kiếm nhị phân).
* **Bảng theo dõi vết thực tế trong giáo trình (`Listing 5.3`, tr. 187):** Giả sử số ngẫu nhiên máy sinh ra ở dòng 6 là `number = 39`, biến `guess` khởi tạo là `-1` ở dòng 11:

| Dòng lệnh (`line#`) | Giá trị `number` | Giá trị `guess` | Kết quả hiển thị (`output`) / Ghi chú |
| :---: | :---: | :---: | :--- |
| 6 | `39` | | Sinh số ngẫu nhiên bí mật |
| 11 | `39` | `-1` | Khởi tạo ngoài khoảng $[0, 100]$ |
| 15 | `39` | `50` | *Iteration 1:* Người dùng nhập `50` |
| 20 | `39` | `50` | `Your guess is too high` |
| 15 | `39` | `25` | *Iteration 2:* Người dùng nhập `25` |
| 22 | `39` | `25` | `Your guess is too low` |
| 15 | `39` | `42` | *Iteration 3:* Người dùng nhập `42` |
| 20 | `39` | `42` | `Your guess is too high` |
| 15 | `39` | `39` | *Iteration 4:* Người dùng nhập `39` |
| 18 | `39` | `39` | `Yes, the number is 39` (Thoát vòng lặp) |

### 4.4. Các thuật toán trọng tâm trong Case Studies
**[Nội dung giáo trình – §5.11, §5.13, §5.14, tr. 204–215]**

1. **Tìm Ước chung lớn nhất (`GCD` – §5.11.1, tr. 204):**
   * Nhấn mạnh nguyên tắc *"think before you code"* (suy nghĩ thuật toán trước khi viết mã).
   * Giải thuật vét cạn (*brute-force*, xem thêm Chương 22, tr. 873): Giả sử `gcd = 1`, cho biến `k` chạy từ $2$ đến khi $k \le n_1$ và $k \le n_2$. Nếu cả `n1 % k == 0` và `n2 % k == 0` thì cập nhật `gcd = k`.
2. **Dự đoán học phí tương lai (`FutureTuition` – §5.11.2, tr. 205):**
   * Học phí ban đầu $\$10,000$, tăng $7\%$ mỗi năm (`tuition = tuition * 1.07`). Lặp khi `tuition < 20000`, tăng biến đếm `year` lên $1$ sau mỗi vòng lặp. Kết quả sau $11$ năm học phí đạt $\$21048.52$.
3. **Chuyển đổi Thập phân sang Thập lục phân (`Dec2Hex` – §5.11.3, tr. 206–208):**
   * Chia liên tiếp số thập phân $d$ cho $16$, lấy phần dư `hexValue = decimal % 16` ($0 \le \text{hexValue} \le 15$) và ghép vào đầu chuỗi kết quả:
     * Nếu $0 \le \text{hexValue} \le 9$: ký tự Hex là `(char)(hexValue + '0')`.
     * Nếu $10 \le \text{hexValue} \le 15$: ký tự Hex là `(char)(hexValue - 10 + 'A')`.
4. **Kiểm tra chuỗi đối xứng (`Palindrome` – §5.13, tr. 211):**
   * Dùng hai chỉ số `low = 0` (đầu chuỗi) và `high = s.length() - 1` (cuối chuỗi). Lặp khi `low < high`: so sánh `s.charAt(low)` với `s.charAt(high)`. Nếu khác nhau thì không phải palindrome và dừng ngay; nếu giống nhau thì tăng `low++` và giảm `high--`.
5. **Hiển thị 50 số nguyên tố đầu tiên (`PrimeNumber` – §5.14, tr. 213):**
   * Chia bài toán thành các tác vụ nhỏ: kiểm tra một số `number` có chia hết cho các số từ $2$ đến $\text{number}/2$ hay không; dùng biến đếm `count` để đếm đủ $50$ số nguyên tố; và kiểm tra `count % 10 == 0` để xuống dòng sau mỗi $10$ số.

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### 5.1. Các đoạn mã trích trực tiếp từ giáo trình
**[Nội dung giáo trình – §5.2, §5.6, §5.7, §5.12]**

#### Ví dụ 1: Tính tổng các số nguyên từ 1 đến 9 bằng `while` (§5.2, tr. 182)
```java
int sum = 0, i = 1;
while (i < 10) {
    sum = sum + i;
    i++;
}
System.out.println("sum is " + sum); // sum is 45
```
* **Giải thích từng phần:**
  * `int sum = 0, i = 1;`: Khởi tạo biến tích lũy `sum` bằng $0$ và biến điều khiển `i` bằng $1$.
  * `while (i < 10)`: Điều kiện tiếp tục là `i < 10`. Vòng lặp sẽ chạy với các giá trị `i` từ $1$ đến $9$. Khi `i` tăng lên $10$, điều kiện `10 < 10` sai (`false`) nên vòng lặp dừng.
  * `sum = sum + i;`: Cộng dồn giá trị `i` hiện tại vào `sum`.
  * `i++;`: Tăng biến đếm `i` lên $1$ đơn vị để tiến tới trạng thái dừng (tránh vòng lặp vô hạn).
* **Kết quả mong đợi:**
  ```text
  sum is 45
  ```

#### Ví dụ 2: Chuyển đổi tương đương giữa `while` và `do-while` (§5.6, tr. 193)
```java
// Cách 1: Sử dụng vòng lặp while
int count = 0;
while (count < 100) {
    System.out.println("Welcome to Java!");
    count++;
}

// Cách 2: Sử dụng vòng lặp do-while
int count = 0;
do {
    System.out.println("Welcome to Java!");
    count++;
} while (count < 100);
```
* **Giải thích từng phần:**
  * Cả hai đoạn mã đều in chuỗi `"Welcome to Java!"` đúng $100$ lần (với `count` chạy từ $0$ đến $99$).
  * Ở Cách 1, `count < 100` được kiểm tra trước khi in; ở Cách 2, lệnh in được thực thi trước rồi mới kiểm tra `count < 100`. Chú ý dấu `;` ở cuối dòng `while (count < 100);` trong Cách 2.
* **Kết quả mong đợi:** Hiển thị `Welcome to Java!` trên $100$ dòng liên tiếp.

#### Ví dụ 3: Tìm ước số nhỏ nhất (`smallest factor`) của số nguyên `n` (§5.12 Note, tr. 209)
```java
// Cách 1: Dùng while
int factor = 2;
while (n % factor != 0)
    factor++;

// Cách 2: Dùng for với thân vòng lặp rỗng
for (int factor = 2; n % factor != 0; factor++);
```
* **Giải thích từng phần:**
  * Bắt đầu thử từ ước số `factor = 2`. Chừng nào `n` chưa chia hết cho `factor` (`n % factor != 0`), tiếp tục tăng `factor` lên $1$.
  * Ngay khi tìm thấy ước số đầu tiên mà `n % factor == 0`, điều kiện lặp sai và vòng lặp dừng lại, giá trị `factor` chính là ước số nguyên tố nhỏ nhất của `n` (với $n \ge 2$).
* **Kết quả mong đợi:** Nếu `n = 15`, vòng lặp dừng khi `factor = 3`. Nếu `n = 7` (số nguyên tố), vòng lặp dừng khi `factor = 7`.

---

### 5.2. Ví dụ code hoàn chỉnh minh họa Case Study trong giáo trình
**[Kiến thức bổ sung – Mã nguồn đầy đủ biên soạn bám sát mô tả & output của §5.11.3 `Dec2Hex.java`, tr. 208]**

*(Lưu ý: Bản trích xuất giáo trình giải thích chi tiết dòng 21 và dòng 27 của `Listing 5.11` ở tr. 208 nhưng không chứa trọn vẹn tệp mã nguồn; dưới đây là chương trình đầy đủ được khôi phục đúng theo logic của giáo trình).*

```java
import java.util.Scanner;

public class Dec2Hex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Nhập một số nguyên thập phân
        System.out.print("Enter a decimal number: ");
        int decimal = input.nextInt();

        // Chuyển đổi từ thập phân sang thập lục phân
        String hex = "";

        while (decimal != 0) {
            int hexValue = decimal % 16;

            // Chuyển giá trị 0..15 thành ký tự Hex '0'..'9' hoặc 'A'..'F'
            char hexDigit = (hexValue <= 9 && hexValue >= 0) ?
                (char)(hexValue + '0') : (char)(hexValue - 10 + 'A');

            hex = hexDigit + hex; // Ghép ký tự mới tìm được vào bên trái chuỗi
            decimal = decimal / 16;
        }

        System.out.println("The hex number is " + (hex.length() == 0 ? "0" : hex));
    }
}
```
* **Giải thích từng phần:**
  * `int hexValue = decimal % 16;`: Lấy phần dư khi chia cho $16$ để tìm chữ số Hex từ phải sang trái.
  * `(char)(hexValue + '0')`: Nếu `hexValue` từ $0$ đến $9$, cộng với mã Unicode của ký tự `'0'` ($48$) rồi ép kiểu về `char` để thu được ký tự số tương ứng (`'0'` đến `'9'`).
  * `(char)(hexValue - 10 + 'A')`: Nếu `hexValue` từ $10$ đến $15$, tính khoảng cách tới $10$ rồi cộng với mã Unicode của `'A'` ($65$) để thu được `'A'` đến `'F'`.
  * `hex = hexDigit + hex;`: Nối chữ số mới vào **đầu** chuỗi `hex` vì các chữ số dư được tìm ra theo thứ tự từ hàng đơn vị trở lên.
  * `(hex.length() == 0 ? "0" : hex)`: Xử lý trường hợp người dùng nhập số `0` (theo gợi ý của *CheckPoint 5.11.5*, tr. 208).
* **Kết quả mong đợi:**
  ```text
  Enter a decimal number: 1234
  The hex number is 4D2
  ```

---

## 6. Các lỗi phổ biến và cách tránh

Tổng hợp các lỗi lập trình viên mới học thường mắc phải được chỉ ra trong Chương 5:

1. **Vòng lặp vô hạn (`Infinite Loop` – §5.2, tr. 184 & §5.12, tr. 209):**
   * *Nguyên nhân:* Quên cập nhật biến điều khiển trong `while`, viết điều kiện luôn đúng như `for(;;)` (*CheckPoint 5.7.4*, tr. 198), hoặc dùng `continue` trong vòng lặp `while` trước câu lệnh tăng biến đếm `i++` (*CheckPoint 5.12.1*, tr. 209).
   * *Cách tránh:* Luôn kiểm tra xem biến điều khiển có tiến tới điểm làm sai điều kiện sau mỗi lần lặp hay không. Khi dùng `continue` trong `while`, đảm bảo biến đếm được cập nhật trước khi gọi `continue`.

2. **Lỗi lệch một đơn vị (`Off-by-one Error` – §5.2, tr. 184):**
   * *Nguyên nhân:* Nhầm lẫn giữa `<` và `<=` (ví dụ `for (int i = 0; i <= 100; i++)` chạy $101$ lần thay vì $100$ lần).
   * *Cách tránh:* Kiểm tra kỹ giá trị biên đầu và biên cuối bằng phương pháp chạy tay (`hand-tracing`) với số lần lặp nhỏ (ví dụ $n = 1$ hoặc $n = 2$).

3. **Đặt thừa dấu chấm phẩy `;` sau `for` hoặc `while` (§5.8, CheckPoint 5.8.3, tr. 200):**
   * *Ví dụ sai:*
     ```java
     for (int i = 0; i < 10; i++); { // Lỗi: dấu ; kết thúc vòng lặp với thân rỗng!
         sum += i;
     }
     ```
   * *Cách tránh:* Không bao giờ đặt dấu `;` ngay sau dấu ngoặc đóng `)` của câu lệnh `for` hoặc `while` (trừ trường hợp cố ý viết thân rỗng như ví dụ tìm ước số ở tr. 209).

4. **Quên dấu chấm phẩy `;` ở cuối vòng lặp `do-while` (§5.8, tr. 199):**
   * *Nguyên nhân:* Khác với `while` và `for`, `do { ... } while (condition);` bắt buộc phải có dấu `;` ở cuối để kết thúc câu lệnh.

5. **Dùng số thực dấu phẩy động (`float`, `double`) trong điều kiện lặp (§5.10, tr. 202–203):**
   * *Nguyên nhân:* Số thực được biểu diễn xấp xỉ trong bộ nhớ máy tính (ví dụ cộng dồn `0.01` nhiều lần có thể không bao giờ bằng chính xác `1.0`), dẫn đến sai số tích lũy hoặc lặp thiếu/thừa một bước.
   * *Cách tránh:* Sử dụng biến đếm kiểu số nguyên (`int`) để điều khiển vòng lặp, sau đó tính toán giá trị số thực từ biến nguyên đó.

6. **Khởi tạo giá trị biên sai hoặc truy cập biến ngoài phạm vi (`Scope` – §5.3, tr. 188 & §5.7, tr. 198):**
   * *Nguyên nhân:* Khởi tạo `guess = 0` trong bài toán đoán số thuộc đoạn $[0, 100]$ (nếu số bí mật tình cờ là $0$, vòng lặp không bao giờ chạy); hoặc cố tình truy cập biến `i` khai báo trong `for (int i = 0; ...)` sau khi vòng lặp đã thoát (*CheckPoint 5.7.5*, tr. 198).
   * *Cách tránh:* Khởi tạo biến nhận đầu vào bằng giá trị nằm ngoài miền hợp lệ (như `-1`). Nếu cần dùng giá trị biến điều khiển sau khi vòng lặp `for` kết thúc, hãy khai báo biến đó trước vòng lặp `for`.

7. **Quên ép kiểu `(char)` khi chuyển số sang ký tự (`CheckPoint 5.11.2`, tr. 208):**
   * *Nguyên nhân:* Viết `hexValue + '0'` thay vì `(char)(hexValue + '0')`. Trong Java, phép cộng giữa `int` và `char` sẽ trả về kiểu `int` (mã số nguyên Unicode) chứ không phải ký tự.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. So sánh ba cấu trúc vòng lặp trong Java (`while`, `do-while`, `for`)
**[Nội dung giáo trình – §5.6 tr. 193, §5.7 tr. 195, §5.8 tr. 198–200]**

| Tiêu chí so sánh | Vòng lặp `while` | Vòng lặp `do-while` | Vòng lặp `for` |
| :--- | :--- | :--- | :--- |
| **Phân loại kiểm tra** | Kiểm tra trước (`Pretest loop`) | Kiểm tra sau (`Posttest loop`) | Kiểm tra trước (`Pretest loop`) |
| **Số lần chạy tối thiểu** | **$0$ lần** (nếu điều kiện sai ngay từ đầu) | **$1$ lần** (luôn chạy thân vòng lặp ít nhất một lần) | **$0$ lần** (nếu điều kiện sai ngay từ đầu) |
| **Vị trí thành phần điều khiển** | Khởi tạo trước vòng lặp; điều kiện ở đầu; cập nhật nằm rải rác trong thân vòng lặp. | Khởi tạo trước vòng lặp; cập nhật trong thân vòng lặp; điều kiện nằm ở cuối. | Gom gọn cả 3 phần (`initial-action`, `condition`, `action-after-each-iteration`) trên cùng một dòng tiêu đề. |
| **Dấu chấm phẩy `;` cuối khối** | Không có | **Bắt buộc có** sau `while (...);` | Không có |
| **Trường hợp sử dụng tối ưu** | Khi **chưa biết trước** số lần lặp (ví dụ: đọc dữ liệu tới khi gặp `sentinel value`, đoán số). | Khi thân vòng lặp cần chạy **ít nhất một lần** trước khi kiểm tra (ví dụ: hiển thị menu, nhập liệu và kiểm tra tính hợp lệ). | Khi **đã biết trước** số lần lặp cố định (vòng lặp điều khiển bằng bộ đếm – `counter-controlled`), giúp code ngắn gọn và ít lỗi hơn. |

### 7.2. So sánh Vòng lặp (`Iteration`) và Đệ quy (`Recursion`)
**[Nội dung giáo trình – Liên kết Chương 5 với Chương 18, tr. 745 & 762]**

* **Vòng lặp (`Iteration`):** Lặp lại hành động bằng các cấu trúc điều khiển (`while`, `do-while`, `for`) trong cùng một khung ngăn xếp gọi hàm (*call stack*). Tiết kiệm bộ nhớ và hiệu năng cao cho các bài toán lặp tuyến tính (như tính giai thừa, duyệt chuỗi).
* **Đệ quy (`Recursion`):** Phương thức tự gọi lại chính nó (Chương 18, tr. 742). Mỗi lần gọi tạo một bản ghi kích hoạt (*activation record*) mới trên ngăn xếp (*stack*), tốn nhiều bộ nhớ hơn nhưng mang lại lời giải tự nhiên, ngắn gọn cho các bài toán có bản chất đệ quy như Tháp Hà Nội hay duyệt cây.

### 7.3. Mở rộng: Vòng lặp `for-each` và `Stream API` trong Java hiện đại
**[Kiến thức bổ sung từ Giảng viên – Tham chiếu Chương 7 & Chương 30 của giáo trình]**

* Ngoài 3 vòng lặp cơ bản của Chương 5, khi làm việc với mảng (*Arrays* – Chương 7) và tập hợp (*Collections* – Chương 20, 30), Java cung cấp vòng lặp **`for-each`** (`for (ElementType e : collection)`) giúp duyệt tuần tự mà không cần biến chỉ số `i` (loại bỏ hoàn toàn lỗi `off-by-one`), và **`Stream.forEach`** (Java 8+) hỗ trợ lập trình hàm (*functional programming*) và xử lý song song (*parallel streams*).

---

## 8. 10 câu hỏi ôn tập kèm đáp án

Các câu hỏi dưới đây được biên soạn và chọn lọc trực tiếp từ hệ thống *CheckPoint* của Chương 5 trong giáo trình:

**Câu 1 (*CheckPoint 5.3.1*, tr. 188): Trong bài toán đoán số từ $0$ đến $100$ (`Listing 5.3`), điều gì sẽ xảy ra nếu biến `guess` được khởi tạo bằng `0` thay vì `-1`?**
* **Đáp án:** Nếu `guess` khởi tạo bằng `0` và số ngẫu nhiên bí mật `number` máy sinh ra tình cờ cũng bằng `0`, điều kiện vòng lặp `while (guess != number)` sẽ sai ngay từ đầu (`0 != 0` là `false`). Chương trình sẽ kết thúc ngay lập tức mà người dùng chưa kịp đoán lần nào.

**Câu 2 (*CheckPoint 5.7.4*, tr. 198): Câu lệnh `for (;;) { // Do something }` có hợp lệ trong Java không và nó làm gì?**
* **Đáp án:** Hoàn toàn hợp lệ về mặt cú pháp. Khi bỏ trống cả ba thành phần trong ngoặc của `for`, điều kiện tiếp tục mặc định được hiểu là `true`, tạo ra một **vòng lặp vô hạn (`infinite loop`)** tương đương với `while (true)`.

**Câu 3 (*CheckPoint 5.7.5*, tr. 198): Nếu một biến được khai báo bên trong phần khởi tạo của vòng lặp `for` (ví dụ `for (int i = 0; i < 10; i++)`), ta có thể sử dụng biến đó sau khi vòng lặp kết thúc không?**
* **Đáp án:** **Không.** Phạm vi hoạt động (`scope`) của biến được khai báo trong phần điều khiển của vòng lặp `for` chỉ giới hạn bên trong chính vòng lặp `for` đó. Truy cập biến này bên ngoài vòng lặp sẽ gây lỗi biên dịch (*compile error*).

**Câu 4 (*CheckPoint 5.7.7*, tr. 198): Xác định số lần lặp của từng đoạn mã sau (giả sử $n > 5$):**
* (a) `int count = 0; while (count < n) { count++; }`
* (b) `for (int count = 0; count <= n; count++) { }`
* (c) `int count = 5; while (count < n) { count++; }`
* (d) `int count = 5; while (count < n) { count = count + 3; }`
* **Đáp án:**
  * (a) Chạy từ $0$ đến $n-1$: **$n$ lần**.
  * (b) Chạy từ $0$ đến $n$: **$n + 1$ lần**.
  * (c) Chạy từ $5$ đến $n-1$: **$n - 5$ lần**.
  * (d) Mỗi bước tăng $3$ đơn vị từ $5$ tới trước $n$: **$\lceil (n - 5) / 3 \rceil$ lần** (hoặc `(n - 5) / 3 + ((n - 5) % 3 == 0 ? 0 : 1)` lần).

**Câu 5 (*CheckPoint 5.8.3*, tr. 200): Tìm tất cả các lỗi cú pháp trong đoạn mã sau:**
```java
public class Test {
    public void main(String[] args) {
        for (int i = 0; i < 10; i++);
            sum += i;
        if (i < j);
            System.out.println(i)
        else
            System.out.println(j);
        while (j < 10);
        {
            j++;
        }
        do {
            j++
        } while (j < 10)
    }
}
```
* **Đáp án:**
  1. Thiếu từ khóa `static` ở phương thức `main` (`public static void main`).
  2. Chưa khai báo và khởi tạo các biến `sum` và `j`.
  3. Thừa dấu `;` sau `for (int i = 0; i < 10; i++);`, khiến `i` không tồn tại ở dòng `sum += i;` và dòng `if (i < j)`.
  4. Thừa dấu `;` sau `if (i < j);`, làm câu lệnh `else` bị mồ côi (lỗi cú pháp) và thiếu dấu `;` sau `System.out.println(i)`.
  5. Thừa dấu `;` sau `while (j < 10);` (nếu `j < 10` sẽ gây vòng lặp vô hạn).
  6. Thiếu dấu `;` sau lệnh `j++` bên trong `do` và thiếu dấu `;` sau `while (j < 10)` ở cuối khối `do-while`.

**Câu 6 (*CheckPoint 5.9.1*, tr. 200): Câu lệnh `System.out.println(i * j)` dưới đây được thực thi bao nhiêu lần?**
```java
for (int i = 0; i < 10; i++)
    for (int j = 0; j < i; j++)
        System.out.println(i * j);
```
* **Đáp án:** Với mỗi giá trị của `i` từ $0$ đến $9$, vòng lặp trong chạy `i` lần (với `j` từ $0$ đến `i - 1`). Tổng số lần thực thi là: $0 + 1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9 = 45$ lần.

**Câu 7 (*CheckPoint 5.11.1*, tr. 208): Trong bài toán tìm Ước chung lớn nhất (`GCD` – `Listing 5.9`), chương trình có còn hoạt động đúng không nếu ta thay điều kiện lặp `k <= n1 && k <= n2` bằng `k <= n1 / 2 && k <= n2 / 2`?**
* **Đáp án:** **Không đúng trong mọi trường hợp.** Ví dụ nếu `n1 = 4` và `n2 = 2`, ước chung lớn nhất là $2$. Nếu điều kiện chỉ chạy tới `n2 / 2` (tức $2 / 2 = 1$), vòng lặp sẽ bỏ qua giá trị $k = 2$ và trả về kết quả sai là $1$.

**Câu 8 (*CheckPoint 5.12.2*, tr. 209): Tại sao không thể luôn luôn chuyển đổi trực tiếp một vòng lặp `for` sang vòng lặp `while` theo mẫu thông thường khi trong thân vòng lặp có từ khóa `continue`?**
* **Đáp án:** Trong vòng lặp `for`, khi gặp `continue`, chương trình sẽ thực thi phần cập nhật `action-after-each-iteration` (ví dụ `i++`) rồi mới kiểm tra điều kiện. Nếu chuyển sang `while` mà đặt `i++` ở cuối thân vòng lặp, lệnh `continue` sẽ nhảy qua luôn câu lệnh `i++`, khiến biến `i` không bao giờ tăng và gây ra **vòng lặp vô hạn**.

**Câu 9 (*CheckPoint 5.12.4*, tr. 209): Cho biết kết quả xuất ra màn hình của hai đoạn mã (a) dùng `break` và (b) dùng `continue` sau:**
```java
// Đoạn (a)
for (int i = 1; i < 4; i++) {
    for (int j = 1; j < 4; j++) {
        if (i * j > 2)
            break;
        System.out.println(i * j);
    }
    System.out.println(i);
}
```
*(Đoạn (b) giống hệt đoạn (a) nhưng thay `break` bằng `continue`).*
* **Đáp án:**
  * **Đoạn (a) dùng `break`:**
    * `i = 1`: `j = 1` in `1`; `j = 2` in `2`; `j = 3` ($1 \times 3 > 2$) gặp `break` thoát vòng `j`, in `i` là `1`.
    * `i = 2`: `j = 1` in `2`; `j = 2` ($2 \times 2 > 2$) gặp `break` thoát vòng `j`, in `i` là `2`.
    * `i = 3`: `j = 1` ($3 \times 1 > 2$) gặp `break` thoát vòng `j`, in `i` là `3`.
    * Kết quả hiển thị theo từng dòng: `1`, `2`, `1`, `2`, `2`, `3`.
  * **Đoạn (b) dùng `continue`:** `continue` chỉ bỏ qua lần lặp hiện tại của `j` và tiếp tục thử các giá trị `j` còn lại, nhưng vì `i * j` chỉ tăng lên khi `j` tăng nên các giá trị `j` phía sau cũng đều thỏa mãn `i * j > 2` và bị bỏ qua. Do đó, kết quả xuất ra màn hình hoàn toàn giống đoạn (a): `1`, `2`, `1`, `2`, `2`, `3`.

**Câu 10 (*CheckPoint 5.13.1*, tr. 212): Trong bài toán kiểm tra chuỗi đối xứng (`Palindrome`), điều gì xảy ra nếu ta đổi điều kiện lặp `while (low < high)` thành `while (low <= high)`?**
* **Đáp án:** Chương trình vẫn cho kết quả hoàn toàn chính xác, nhưng sẽ thực hiện thừa một phép so sánh ký tự ở chính giữa với chính nó (`s.charAt(low) == s.charAt(high)` khi `low == high`) đối với các chuỗi có độ dài lẻ.

---

## 9. 5 bài tập thực hành tăng dần độ khó

*(Các bài tập được tuyển chọn và Việt hóa từ mục Programming Exercises của Chương 5, tr. 216–226).*

### Bài 1 (Mức độ: Dễ – Vòng lặp `sentinel-controlled`)
* **Tham chiếu giáo trình:** Bài `*5.1` (tr. 216).
* **Đề bài:** Viết chương trình nhắc người dùng nhập điểm thi môn Java (số nguyên). Nếu điểm $\ge 60$, hiển thị `"You pass the exam"`; ngược lại hiển thị `"You don't pass the exam"`. Chương trình lặp lại liên tục cho đến khi người dùng nhập giá trị canh (`sentinel value`) là `-1` thì kết thúc.
* **Gợi ý kỹ thuật:** Dùng vòng lặp `while` hoặc `do-while`; kiểm tra điều kiện `score == -1` trước khi xét đỗ/trượt để tránh in thông báo trượt cho giá trị kết thúc `-1`.

### Bài 2 (Mức độ: Trung bình – Vòng lặp điều khiển bằng bộ đếm & Định dạng bảng)
* **Tham chiếu giáo trình:** Bài `5.10` (tr. 218).
* **Đề bài:** Viết chương trình tìm và hiển thị tất cả các số nguyên trong đoạn từ $100$ đến $1,000$ chia hết cho cả $3$ và $4$. Hiển thị đúng $10$ số trên mỗi dòng, các số cách nhau bởi đúng một dấu cách.
* **Gợi ý kỹ thuật:** Dùng biến đếm `count` để đếm số lượng số thỏa mãn đã in. Mỗi khi `count % 10 == 0`, sử dụng `System.out.println()` để xuống dòng mới.

### Bài 3 (Mức độ: Khá – Thuật toán phân tích số học với `while`)
* **Tham chiếu giáo trình:** Bài `*5.16` (tr. 218).
* **Đề bài:** Viết chương trình đọc một số nguyên dương từ bàn phím và hiển thị tất cả các thừa số nguyên tố nhỏ nhất của nó theo thứ tự tăng dần. Ví dụ: nếu nhập `120`, kết quả xuất ra là `2, 2, 2, 3, 5`.
* **Gợi ý kỹ thuật:** Khởi tạo `factor = 2`. Chừng nào `number > 1`: nếu `number % factor == 0` thì in `factor` và chia `number /= factor`; ngược lại tăng `factor++`.

### Bài 4 (Mức độ: Nâng cao – Vòng lặp lồng nhau `Nested Loops`)
* **Tham chiếu giáo trình:** Bài `**5.17` (tr. 218).
* **Đề bài:** Viết chương trình nhắc người dùng nhập một số nguyên $n$ từ $1$ đến $15$ và hiển thị kim tự tháp số đối xứng gồm $n$ dòng. Ví dụ với $n = 4$:
  ```text
        1
      2 1 2
    3 2 1 2 3
  4 3 2 1 2 3 4
  ```
* **Gợi ý kỹ thuật:** Sử dụng vòng lặp ngoài chạy theo số dòng `row` từ $1$ đến $n$. Bên trong gồm 3 vòng lặp con nối tiếp nhau: (1) in khoảng trắng căn lề trái, (2) in dãy số giảm dần từ `row` về $1$, và (3) in dãy số tăng dần từ $2$ đến `row`.

### Bài 5 (Mức độ: Thử thách – Giảm thiểu sai số số học `Minimizing Numeric Errors`)
* **Tham chiếu giáo trình:** Bài `*5.24` (tr. 220).
* **Đề bài:** Viết chương trình tính tổng chuỗi điều hòa:
  $$S = 1 + \frac{1}{2} + \frac{1}{3} + \dots + \frac{1}{n}$$
  với $n = 50,000$ theo hai hướng: cộng từ trái sang phải ($1 + \frac{1}{2} + \dots + \frac{1}{50000}$) và cộng từ phải sang trái ($\frac{1}{50000} + \frac{1}{49999} + \dots + 1$). So sánh hai kết quả thu được và giải thích nguyên nhân có sự chênh lệch (nếu có).
* **Gợi ý kỹ thuật:** Cộng từ phải sang trái giúp cộng các số rất nhỏ lại với nhau trước khi cộng vào các số lớn, giúp giữ lại phần lẻ thập phân chính xác hơn so với việc cộng một số rất nhỏ vào một tổng đã lớn (hiện tượng mất độ chính xác dấu phẩy động ở §5.10).

---

## 10. Một mini project áp dụng kiến thức của chương

**[Kiến thức bổ sung – Dự án tổng hợp kiến thức Chương 1 đến Chương 5]**

### Tên dự án: Hệ thống Luyện tập & Đánh giá Toán học Console (*Smart Math Quiz & Analytics System*)

#### 10.1. Mô tả bài toán & Mục tiêu áp dụng
Xây dựng một ứng dụng dòng lệnh hoàn chỉnh cho phép sinh viên rèn luyện tư duy toán học và lập trình qua 4 chức năng tích hợp trực tiếp từ các *Case Studies* của Chương 5:
1. **Trò chơi Đoán số Bí mật (`Guessing Numbers` – §5.3):** Đoán số ngẫu nhiên trong $[0, 100]$, đếm số lượt đoán và đánh giá hiệu quả chiến lược tìm kiếm nhị phân.
2. **Kiểm tra Tính nhẩm Tốc độ (`Multiple Subtraction Quiz` – §5.4):** Sinh $5$ câu hỏi phép trừ ngẫu nhiên (đảm bảo số bị trừ $\ge$ số trừ), đo tổng thời gian làm bài bằng `System.currentTimeMillis()`.
3. **Phân tích Số học (`Prime & Factors Analyzer` – §5.14 & Bài 5.16):** Kiểm tra một số có phải số nguyên tố hay không; nếu là hợp số, phân tích ra thừa số nguyên tố.
4. **Thống kê Điểm số Lớp học (`Sentinel-Controlled Statistics` – §5.5):** Nhập danh sách điểm liên tục cho đến khi gặp giá trị canh `-1`, tính điểm trung bình, điểm cao nhất và tỷ lệ đạt ($\ge 60$).

#### 10.2. Mã nguồn mẫu hoàn chỉnh (Thuần kiến thức Chương 1–5)
```java
import java.util.Scanner;

public class SmartMathSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        // Vòng lặp do-while điều khiển Menu chính (chạy ít nhất 1 lần)
        do {
            System.out.println("\n==========================================");
            System.out.println("   HE THONG LUYEN TAP TOAN HOC CONSOLE    ");
            System.out.println("==========================================");
            System.out.println("1. Tro choi Doan so bi mat (0 - 100)");
            System.out.println("2. Kiem tra Tinh nham (5 cau hoi)");
            System.out.println("3. Kiem tra So nguyen to & Thua so");
            System.out.println("4. Thong ke diem so (Nhap -1 de dung)");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Chon chuc nang (0-4): ");
            choice = input.nextInt();

            switch (choice) {
                case 1: {
                    // Case Study 5.3: Guessing Numbers
                    int number = (int) (Math.random() * 101);
                    int guess = -1;
                    int attempts = 0;
                    System.out.println("\n--- DOAN SO BI MAT TU 0 DEN 100 ---");
                    while (guess != number) {
                        System.out.print("Nhap so ban doan: ");
                        guess = input.nextInt();
                        attempts++;
                        if (guess == number) {
                            System.out.println("Chinh xac! So bi mat la " + number +
                                " (Ban doan mat " + attempts + " luot).");
                        } else if (guess > number) {
                            System.out.println("So ban doan qua CAO!");
                        } else {
                            System.out.println("So ban doan qua THAP!");
                        }
                    }
                    break;
                }

                case 2: {
                    // Case Study 5.4: Multiple Subtraction Quiz
                    final int NUMBER_OF_QUESTIONS = 5;
                    int correctCount = 0;
                    int count = 0;
                    long startTime = System.currentTimeMillis();

                    System.out.println("\n--- BAI KIEM TRA TINH NHAM ---");
                    while (count < NUMBER_OF_QUESTIONS) {
                        int num1 = (int) (Math.random() * 10);
                        int num2 = (int) (Math.random() * 10);
                        if (num1 < num2) {
                            int temp = num1;
                            num1 = num2;
                            num2 = temp;
                        }
                        System.out.print("Cau " + (count + 1) + ": " + num1 + " - " + num2 + " = ");
                        int answer = input.nextInt();
                        if (num1 - num2 == answer) {
                            System.out.println("-> Dung!");
                            correctCount++;
                        } else {
                            System.out.println("-> Sai! Dap an dung la " + (num1 - num2));
                        }
                        count++;
                    }
                    long testTime = (System.currentTimeMillis() - startTime) / 1000;
                    System.out.println("Ket qua: Dung " + correctCount + "/" +
                        NUMBER_OF_QUESTIONS + " cau trong " + testTime + " giay.");
                    break;
                }

                case 3: {
                    // Case Study 5.14 & Exercise 5.16: Prime & Factors
                    System.out.print("\nNhap mot so nguyen duong (> 1): ");
                    int n = input.nextInt();
                    if (n <= 1) {
                        System.out.println("Vui long nhap so lon hon 1.");
                        break;
                    }
                    boolean isPrime = true;
                    for (int divisor = 2; divisor <= n / 2; divisor++) {
                        if (n % divisor == 0) {
                            isPrime = false;
                            break; // Thoat som ngay khi tim thay uoc so
                        }
                    }
                    if (isPrime) {
                        System.out.println(n + " LA so nguyen to.");
                    } else {
                        System.out.print(n + " KHONG phai so nguyen to. Phan tich thua so: ");
                        int temp = n;
                        int factor = 2;
                        while (temp > 1) {
                            if (temp % factor == 0) {
                                System.out.print(factor + (temp / factor > 1 ? " * " : ""));
                                temp /= factor;
                            } else {
                                factor++;
                            }
                        }
                        System.out.println();
                    }
                    break;
                }

                case 4: {
                    // Section 5.5: Sentinel-Controlled Loop
                    System.out.println("\n--- THONG KE DIEM SO (Nhap -1 de ket thuc) ---");
                    double sum = 0;
                    double max = -1;
                    int totalStudents = 0;
                    int passCount = 0;

                    System.out.print("Nhap diem sinh vien: ");
                    double score = input.nextDouble();
                    while (score != -1) {
                        if (score >= 0 && score <= 100) {
                            sum += score;
                            totalStudents++;
                            if (score > max) max = score;
                            if (score >= 60) passCount++;
                        } else {
                            System.out.println("Diem khong hop le (chi nhan 0 - 100)!");
                        }
                        System.out.print("Nhap diem sinh vien tiep theo (-1 de dung): ");
                        score = input.nextDouble();
                    }

                    if (totalStudents > 0) {
                        System.out.printf("Tong so SV: %d | Diem TB: %.2f | Cao nhat: %.2f | Ty le dat: %.1f%%\n",
                            totalStudents, (sum / totalStudents), max, (passCount * 100.0 / totalStudents));
                    } else {
                        System.out.println("Khong co du lieu diem nao duoc nhap.");
                    }
                    break;
                }

                case 0:
                    System.out.println("Tam biet! Hen gap lai.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai!");
            }
        } while (choice != 0);

        input.close();
    }
}
```
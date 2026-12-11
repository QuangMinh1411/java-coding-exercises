# Bài Giảng Chuyên Sâu: "Breaking the Surface" (Làm Quen Với Nền Tảng Java)
**Tài liệu tham chiếu:** *Head First Java (3rd Edition)* — Tác giả: Kathy Sierra, Bert Bates, Trisha Gee (Chương 1, Trang 1–26)  
**Vai trò:** Giảng viên Công nghệ Thông tin (CNTT)

---

## 1. Mục Tiêu Học Tập & Các Kiến Thức Tiên Quyết

### 1.1. Kiến thức tiên quyết (Prerequisites)
* **[Nội dung giáo trình Head First Java - Trang xxiv]:**
  * Người học cần có tư duy logic lập trình cơ bản: đã từng tiếp xúc với khái niệm vòng lặp (looping) hoặc cấu trúc điều kiện rẽ nhánh (if/then logic). Giáo trình lưu ý rằng nếu người học mới chỉ có nền tảng về HTML mà chưa từng làm việc với ngôn ngữ kịch bản (scripting language) thì sẽ cần nỗ lực nhiều hơn.
  * Môi trường phát triển tối thiểu: Bộ công cụ phát triển Java (Java Development Kit - JDK, khuyến nghị phiên bản Java 11 trở lên, trang xxxii) và một trình soạn thảo văn bản thuần (plain text editor) như Notepad, TextEdit hoặc các trình soạn thảo mã nguồn hiện đại (trang xxxii).
* **[Kiến thức bổ sung của Giảng viên]:**
  * Hiểu biết cơ bản về giao diện dòng lệnh (Command Line Interface - CLI / Terminal): cách sử dụng lệnh chuyển thư mục (`cd`), xem tệp tin (`dir` hoặc `ls`), và thiết lập biến môi trường hệ thống (`PATH`) để trỏ đến thư mục `bin` của JDK.

### 1.2. Mục tiêu học tập (Learning Objectives)
* **[Nội dung giáo trình Head First Java - Trang 1–3, 7, 9]:**
  1. Nắm bắt bản chất của khẩu hiệu "Viết một lần, chạy mọi nơi" (Write Once, Run Anywhere - WORA) và cơ chế độc lập nền tảng (platform independence).
  2. Phân biệt chính xác vai trò giữa Mã nguồn (Source Code), Trình biên dịch (`javac`), Mã byte (Bytecode) và Máy ảo Java (Java Virtual Machine - JVM).
  3. Hiểu rõ cấu trúc tổ chức mã nguồn: Tệp mã nguồn (Source file) $\rightarrow$ Lớp (Class) $\rightarrow$ Phương thức (Method) $\rightarrow$ Câu lệnh (Statements).
  4. Viết, biên dịch và thực thi được chương trình Java đầu tiên có phương thức khởi động `main()`.
  5. Điều khiển luồng chương trình cơ bản thông qua vòng lặp `while`, câu lệnh rẽ nhánh `if/else`, và các biểu thức kiểm tra logic boolean (boolean tests).
* **[Kiến thức bổ sung của Giảng viên]:**
  * Xây dựng thói quen gỡ lỗi (debugging) khi gặp lỗi biên dịch (compile-time error) và lỗi thực thi (runtime exception), hình thành tư duy lập trình an toàn kiểu dữ liệu (strongly typed discipline).

---

## 2. Các Khái Niệm Quan Trọng & Định Nghĩa Chính Xác

* **Mã nguồn (Source Code - `.java`)** *[Giáo trình - Trang 2, 7]*:  
  Tệp văn bản thuần chứa các câu lệnh được viết theo đúng quy chuẩn cú pháp của ngôn ngữ Java. Tên tệp phải trùng khớp hoàn toàn với tên của lớp công khai (`public class`) được khai báo bên trong.
* **Mã byte (Bytecode - `.class`)** *[Giáo trình - Trang 2–3]*:  
  Tập lệnh nhị phân trung gian được tạo ra sau khi trình biên dịch `javac` xử lý mã nguồn thành công. Bytecode không phụ thuộc vào bất kỳ kiến trúc phần cứng hay hệ điều hành cụ thể nào, mà được thiết kế để chạy trên Máy ảo Java (JVM).
* **Trình biên dịch Java (`javac`)** *[Giáo trình - Trang 2, 10–11]*:  
  Công cụ dòng lệnh chịu trách nhiệm quét, phân tích cú pháp và kiểm tra an toàn kiểu dữ liệu tĩnh (static type safety). `javac` hoạt động như "người gác cổng", chặn đứng đến 99% các lỗi tiềm ẩn trước khi chương trình được đưa vào vận hành.
* **Máy ảo Java (Java Virtual Machine - JVM)** *[Giáo trình - Trang 2, 10–11]*:  
  Một cỗ máy ảo phần mềm được cài đặt đặc thù cho từng hệ điều hành (Windows, macOS, Linux). JVM có nhiệm vụ nạp các tệp bytecode `.class`, thông dịch (interpret) hoặc biên dịch động sang mã máy bản địa (native machine instructions) để CPU của máy chủ thực thi.
* **WORA (Write Once, Run Anywhere)** *[Giáo trình - Trang 2, 4]*:  
  Triết lý kiến trúc của Java: Lập trình viên chỉ cần lập trình và biên dịch mã nguồn một lần duy nhất; tệp bytecode sinh ra có thể phân phối và chạy trực tiếp trên bất kỳ thiết bị nào có cài đặt JVM tương thích.
* **Lớp (Class)** *[Giáo trình - Trang 7, 14]*:  
  Khuôn mẫu hoặc bản thiết kế (blueprint) định nghĩa trạng thái và hành vi của đối tượng. Trong Java, mọi dòng mã đều bắt buộc phải nằm bên trong phạm vi đóng mở ngoặc `{}` của một lớp.
* **Phương thức (Method)** *[Giáo trình - Trang 7]*:  
  Tập hợp các câu lệnh thực thi nằm bên trong một lớp nhằm thực hiện một nhiệm vụ cụ thể (tương đương khái niệm hàm hoặc thủ tục trong lập trình cấu trúc).
* **Phương thức `main()`** *[Giáo trình - Trang 9]*:  
  Điểm vào (entry point) bắt buộc của mọi ứng dụng Java độc lập. Cú pháp bất biến: `public static void main (String[] args)`. Khi khởi động, JVM luôn tìm kiếm chính xác phương thức này để bắt đầu chạy mã lệnh.
* **Biểu thức điều kiện Boolean (Boolean Test)** *[Giáo trình - Trang 13–14]*:  
  Một biểu thức logic chỉ trả về đúng (`true`) hoặc sai (`false`). Java không chấp nhận số nguyên (như `1` hay `0`) thay thế cho giá trị boolean.
* **Mảng (Array)** *[Giáo trình - Trang 18–19]*:  
  Cấu trúc dữ liệu có kích thước cố định dùng để lưu trữ danh sách các phần tử cùng kiểu. Chỉ mục mảng trong Java luôn bắt đầu từ 0 (zero-based index) và kích thước mảng được truy xuất qua thuộc tính `.length`.

---

## 3. Giải Thích Nguyên Lý Hoạt Động Từng Bước

### 3.1. Chu trình từ Mã nguồn đến Thực thi (The Way Java Works)
Dựa trên mô tả tại trang 2–3 và trang 9 của giáo trình, quá trình chuyển đổi một ý tưởng thành ứng dụng thực thi diễn ra qua 4 bước:

1. **Bước 1 — Soạn thảo mã nguồn (Source):**  
   Lập trình viên viết mã trong tệp văn bản và lưu lại với phần mở rộng `.java` (ví dụ: `Party.java` hoặc `MyFirstApp.java`).
2. **Bước 2 — Biên dịch mã nguồn (Compile):**  
   Thực thi lệnh từ terminal:  
   ```bash
   javac MyFirstApp.java
   ```  
   Trình biên dịch `javac` kiểm tra toàn bộ cú pháp, tính nhất quán của kiểu dữ liệu. Nếu phát hiện vi phạm, quá trình biên dịch dừng lại ngay lập tức và đưa ra thông báo lỗi.
3. **Bước 3 — Phát hành Bytecode (Output code):**  
   Nếu mã nguồn hợp lệ, `javac` tạo ra tệp `MyFirstApp.class`. Tệp này chứa mã byte độc lập nền tảng, sẵn sàng để phân phối.
4. **Bước 4 — Khởi chạy trên Máy ảo (Virtual Machine):**  
   Thực thi lệnh khởi động JVM:  
   ```bash
   java MyFirstApp
   ```  
   JVM khởi động, nạp tệp `MyFirstApp.class`, tìm kiếm phương thức `main()` và bắt đầu chuyển đổi bytecode thành lệnh CPU bản địa để vận hành ứng dụng.

### 3.2. Cấu trúc đóng gói mã nguồn (Code Structure)
Dựa trên quy chuẩn tại trang 7 của giáo trình:
* **Tệp mã nguồn (Source file):** Đại diện cho một tệp vật lý lưu trên đĩa cứng (`.java`). Thường chứa một định nghĩa lớp.
* **Lớp (Class):** Nằm trọn vẹn trong cặp ngoặc nhọn `{}`. Lớp chứa một hoặc nhiều phương thức.
* **Phương thức (Method):** Được khai báo trong lớp, nội dung lệnh nằm trong cặp ngoặc nhọn `{}`.
* **Câu lệnh (Statements):** Các chỉ thị hành động (khai báo biến, gán giá trị, gọi hàm, rẽ nhánh, lặp) nằm trong phương thức; **mọi câu lệnh đều bắt buộc kết thúc bằng dấu chấm phẩy (`;`)**.

---

## 4. Thuật Toán, Kiến Trúc, Bảng & Sơ Đồ Quan Trọng

### 4.1. Sơ đồ kiến trúc Java WORA (Write Once, Run Anywhere)

```mermaid
flowchart TD
    subgraph Development [Môi trường phát triển]
        Source["Mã nguồn: MyFirstApp.java"]
        Compiler["Trình biên dịch: javac"]
        Bytecode["Mã byte độc lập nền tảng: MyFirstApp.class"]
        Source -->|javac MyFirstApp.java| Compiler
        Compiler -->|Sinh mã| Bytecode
    end

    subgraph Platform_Windows [Môi trường Windows]
        JVM_Win["JVM Windows"]
        CPU_Win["CPU Intel/AMD x86_64"]
        JVM_Win -->|Mã máy x86| CPU_Win
    end

    subgraph Platform_macOS [Môi trường macOS]
        JVM_Mac["JVM macOS"]
        CPU_Mac["CPU Apple Silicon ARM64"]
        JVM_Mac -->|Mã máy ARM| CPU_Mac
    end

    subgraph Platform_Linux [Môi trường Linux / Cloud / IoT]
        JVM_Linux["JVM Linux"]
        CPU_Linux["CPU Server / RISC-V"]
        JVM_Linux -->|Mã máy bản địa| CPU_Linux
    end

    Bytecode -.->|java MyFirstApp| JVM_Win
    Bytecode -.->|java MyFirstApp| JVM_Mac
    Bytecode -.->|java MyFirstApp| JVM_Linux
```

### 4.2. Sơ đồ luồng rẽ nhánh và vòng lặp trong Java (Flowchart)

```mermaid
flowchart TD
    Start([Bắt đầu thực thi main]) --> Step1[Khai báo biến x = 1]
    Step1 --> LoopTest{Điều kiện lặp<br>x < 4?}
    LoopTest -- Đúng (true) --> InLoop[In: In the loop<br>In giá trị x<br>Tăng x = x + 1]
    InLoop --> LoopTest
    LoopTest -- Sai (false) --> AfterLoop[In: This is after the loop]
    AfterLoop --> BranchTest{Điều kiện rẽ nhánh<br>x == 4?}
    BranchTest -- Đúng (true) --> BranchTrue[In: x bằng 4]
    BranchTest -- Sai (false) --> BranchFalse[In: x khác 4]
    BranchTrue --> Finish([Kết thúc phương thức main])
    BranchFalse --> Finish
```

### 4.3. Bảng đối chiếu: Trình biên dịch (`javac`) vs. Máy ảo Java (JVM)
*Căn cứ cuộc đối thoại chuyên sâu "Fireside Chats" (trang 10–11):*

| Tiêu chí so sánh | Trình biên dịch Java (`javac`) | Máy ảo Java (JVM) |
| :--- | :--- | :--- |
| **Thời điểm hoạt động** | Thời điểm biên dịch (Compile-time). | Thời điểm thực thi (Runtime). |
| **Đầu vào xử lý** | Tệp văn bản mã nguồn thuần `.java`. | Tệp nhị phân mã byte `.class`. |
| **Đầu ra tạo thành** | Tệp mã byte trung gian `.class`. | Ứng dụng chạy trên thiết bị / giao diện người dùng. |
| **Tính phụ thuộc phần cứng** | Độc lập (tạo ra cùng một tập bytecode trên mọi máy). | Phụ thuộc hoàn toàn vào hệ điều hành và phần cứng thiết bị. |
| **Nhiệm vụ cốt lõi** | Kiểm tra cú pháp, an toàn kiểu dữ liệu, ngăn ngừa lỗi rủi ro. | Nạp lớp, thông dịch/JIT sang mã máy CPU, cấp phát bộ nhớ, chạy ứng dụng. |

---

## 5. Ví Dụ Code Giáo Trình: Giải Thích Từng Phần & Kết Quả Mong Đợi

### 5.1. Ứng dụng nhập môn: `MyFirstApp.java` (Trang 9)

```java
public class MyFirstApp {
    public static void main (String[] args) {
        System.out.println("I Rule!");
        System.out.println("The World");
    }
}
```

* **Phân tích chi tiết từng dòng:**
  * `public class MyFirstApp`: Định nghĩa lớp công khai tên là `MyFirstApp`. Khối mã của lớp được đóng gói trong `{}` ngoài cùng.
  * `public static void main (String[] args)`: Khai báo phương thức khởi động của ứng dụng:
    * `public`: Cho phép JVM từ bên ngoài hệ điều hành có thể gọi phương thức này.
    * `static`: Cho phép thực thi phương thức mà không cần tạo đối tượng cụ thể từ trước.
    * `void`: Phương thức hoàn thành nhiệm vụ và không trả lại giá trị dữ liệu nào.
    * `String[] args`: Khai báo tham số nhận vào một mảng các chuỗi ký tự truyền từ dòng lệnh.
  * `System.out.println("I Rule!");`: Gọi phương thức in chuỗi ra màn hình console và tự động ngắt dòng.
  * `System.out.println("The World");`: Tiếp tục in dòng thứ hai và ngắt dòng.
* **Kết quả thực thi dòng lệnh:**
  ```text
  I Rule!
  The World
  ```

---

### 5.2. Vòng lặp kiểm tra: `Loopy.java` (Trang 14)

```java
public class Loopy {
    public static void main(String[] args) {
        int x = 1;
        System.out.println("Before the Loop");
        while (x < 4) {
            System.out.println("In the loop");
            System.out.println("Value of x is " + x);
            x = x + 1;
        }
        System.out.println("This is after the loop");
    }
}
```

* **Phân tích cơ chế chạy:**
  * Khởi tạo biến đếm `x = 1`.
  * Trước khi vào thân vòng lặp, biểu thức boolean `x < 4` được kiểm tra. Lần 1: $1 < 4 \Rightarrow$ `true`, in và tăng $x = 2$.
  * Lần 2: $2 < 4 \Rightarrow$ `true`, in và tăng $x = 3$.
  * Lần 3: $3 < 4 \Rightarrow$ `true`, in và tăng $x = 4$.
  * Lần 4: $4 < 4 \Rightarrow$ `false`, vòng lặp chấm dứt ngay lập tức, chuyển xuống dòng lệnh sau vòng lặp.
* **Kết quả thực thi:**
  ```text
  Before the Loop
  In the loop
  Value of x is 1
  In the loop
  Value of x is 2
  In the loop
  Value of x is 3
  This is after the loop
  ```

---

### 5.3. Rẽ nhánh điều kiện: `IfTest2.java` (Trang 15)

```java
class IfTest2 {
    public static void main(String[] args) {
        int x = 2;
        if (x == 3) {
            System.out.println("x must be 3");
        } else {
            System.out.println("x is NOT 3");
        }
        System.out.println("This runs no matter what");
    }
}
```

* **Phân tích cơ chế chạy:**
  * Biểu thức `x == 3` được đánh giá với $x = 2$, trả về giá trị `false`.
  * Khối lệnh trong `if` bị bỏ qua; JVM thực thi khối lệnh trong `else` và in `"x is NOT 3"`.
  * Dòng lệnh in `"This runs no matter what"` nằm ngoài phạm vi điều kiện nên luôn được thực thi tuần tự.
* **Kết quả thực thi:**
  ```text
  x is NOT 3
  This runs no matter what
  ```

---

### 5.4. Bài toán thực tế: `BottleSong.java` (Trang 16)

```java
public class BottleSong {
    public static void main(String[] args) {
        int bottlesNum = 10;
        String word = "bottles";

        while (bottlesNum > 0) {
            if (bottlesNum == 1) {
                word = "bottle"; // Đổi sang số ít khi chỉ còn 1 chai
            }

            System.out.println(bottlesNum + " green " + word + ", hanging on the wall");
            System.out.println(bottlesNum + " green " + word + ", hanging on the wall");
            System.out.println("And if one green bottle should accidentally fall,");
            bottlesNum = bottlesNum - 1;

            if (bottlesNum > 0) {
                System.out.println("There'll be " + bottlesNum +
                                   " green " + word + ", hanging on the wall");
            } else {
                System.out.println("There'll be no green bottles, hanging on the wall");
            }
        }
    }
}
```

* **Phân tích khiếm khuyết trong giáo trình [Trang 16]:**
  * Tác giả chỉ ra một lỗi logic ngữ pháp nhỏ: Khi vòng lặp chạy ở lần đếm `bottlesNum = 2`, câu đầu in `"2 green bottles"`. Khi rơi 1 chai, `bottlesNum` bị giảm xuống còn 1. Nhưng tại dòng in tiếp theo, câu lệnh vẫn in `"There'll be 1 green bottles"` (vẫn ở số nhiều vì câu lệnh kiểm tra `if (bottlesNum == 1)` chỉ nằm ở đầu vòng lặp tiếp theo).

---

### 5.5. Ứng dụng tổng hợp: `PhraseOMatic.java` (Trang 19)

```java
public class PhraseOMatic {
    public static void main (String[] args) {
        // 1. Tạo ba danh sách từ vựng chuyên môn CNTT
        String[] wordListOne = {
            "agnostic", "opinionated", "voice activated", "haptically driven", 
            "extensible", "reactive", "agent based", "functional", 
            "AI enabled", "strongly typed"
        };
        String[] wordListTwo = {
            "loosely coupled", "six sigma", "asynchronous", "event driven", 
            "pub-sub", "IoT", "cloud native", "service oriented", 
            "containerized", "serverless", "microservices", "distributed ledger"
        };
        String[] wordListThree = {
            "framework", "library", "DSL", "REST API", "repository", 
            "pipeline", "service mesh", "architecture", "perspective", 
            "design", "orientation"
        };

        // 2. Lấy số lượng phần tử của từng mảng
        int oneLength = wordListOne.length;
        int twoLength = wordListTwo.length;
        int threeLength = wordListThree.length;

        // 3. Sinh số ngẫu nhiên tương ứng với chỉ mục của từng mảng
        java.util.Random randomGenerator = new java.util.Random();
        int rand1 = randomGenerator.nextInt(oneLength);
        int rand2 = randomGenerator.nextInt(twoLength);
        int rand3 = randomGenerator.nextInt(threeLength);

        // 4. Ghép các từ thành một câu hoàn chỉnh
        String phrase = wordListOne[rand1] + " " + wordListTwo[rand2] + " " + wordListThree[rand3];

        // 5. In kết quả ra màn hình
        System.out.println("What we need is a " + phrase);
    }
}
```

* **Kết quả ngẫu nhiên mẫu:**
  ```text
  What we need is a AI enabled cloud native architecture
  ```

---

## 6. Các Lỗi Phổ Biến & Cách Tránh (Common Pitfalls)

1. **Nhầm lẫn giữa kiểm tra điều kiện nguyên và boolean [Trang 14]:**
   * *Hiện tượng:* Người học chuyển từ C/C++ sang thường viết `int x = 1; while (x) { ... }`.
   * *Nguyên nhân & Khắc phục:* Trình biên dịch Java sẽ báo lỗi ngay lập tức vì không thể ép kiểu tự động từ `int` sang `boolean`. Luôn phải viết biểu thức so sánh rõ ràng: `while (x == 1)` hoặc `while (x > 0)`.
2. **Nhầm lẫn toán tử gán `=` và toán tử so sánh bằng `==` [Trang 14]:**
   * *Hiện tượng:* Viết `if (x = 3)` thay vì `if (x == 3)`.
   * *Khắc phục:* Nhớ quy tắc: Một dấu `=` là phép gán (assignment); hai dấu `==` là phép so sánh cân bằng (equality test).
3. **Vòng lặp vô tận (Infinite loop) do thiếu lệnh bước nhảy [Trang 21, 25]:**
   * *Hiện tượng:* Viết `while (x < 10)` nhưng trong thân vòng lặp không có lệnh thay đổi giá trị của `x`.
   * *Khắc phục:* Luôn rà soát xem biến kiểm soát vòng lặp có được biến đổi (như `x = x + 1;` hoặc `x++;`) để tiến tới điều kiện dừng hay không.
4. **Viết mã thực thi tự do ngoài phương thức [Trang 21, 25]:**
   * *Hiện tượng:* Đặt vòng lặp hoặc câu lệnh in trực tiếp trong thân `class` mà không bao bọc bởi phương thức.
   * *Khắc phục:* Thân lớp chỉ dùng để khai báo biến thực thể (instance variables) hoặc định nghĩa phương thức (methods). Mọi câu lệnh thực thi bắt buộc phải nằm trong thân của một phương thức.
5. **Thực thi bằng dòng lệnh kèm đuôi `.class` [Trang 9]:**
   * *Hiện tượng:* Gõ `java MyFirstApp.class` trong terminal và bị lỗi `Could not find or load main class`.
   * *Khắc phục:* Khi chạy với `java`, tham số truyền vào là **tên lớp** chứ không phải tên tệp tin: `java MyFirstApp`.
6. **Lỗi ngắt dòng sai quy cách trong chuỗi ký tự [Trang 19]:**
   * *Hiện tượng:* Nhấn phím Enter xuống dòng giữa chừng khi chuỗi ký tự chưa đóng dấu ngoặc kép `"`.
   * *Khắc phục:* Không được ngắt dòng vật lý mã nguồn trong một chuỗi. Nếu muốn in xuống dòng, chèn ký tự `\n` hoặc dùng toán tử nối chuỗi `+`.

---

## 7. So Sánh Các Công Nghệ & Phương Pháp Liên Quan

### 7.1. Java vs. Ngôn ngữ biên dịch mã máy trực tiếp (C / C++ / Rust)
*Dựa trên mục "Speed and memory usage" (trang 4):*

| Tiêu chí | Ngôn ngữ biên dịch trực tiếp (C / C++ / Rust) | Ngôn ngữ chạy trên máy ảo (Java / JVM) |
| :--- | :--- | :--- |
| **Mô hình dịch** | Biên dịch thẳng mã nguồn thành mã máy nhị phân (Native Machine Code) riêng cho kiến trúc phần cứng đó. | Biên dịch thành mã byte trung gian (Bytecode), sau đó JVM dịch sang mã máy thiết bị khi chạy. |
| **Khả năng mang chuyển (Portability)** | Kém; muốn chạy trên CPU hoặc hệ điều hành khác thì phải cấu hình và biên dịch lại từ đầu. | Tuyệt đối; cùng một tệp `.class` có thể chạy trên mọi hệ điều hành có cài JVM (triết lý WORA). |
| **Tốc độ thực thi** | Rất nhanh và ổn định ngay từ mili-giây đầu tiên. | Ban đầu chậm hơn, nhưng trình biên dịch JIT (Just-In-Time) của HotSpot VM sẽ tối ưu hóa mã trong lúc chạy, đưa tốc độ tiệm cận C/Rust. |
| **Quản trị bộ nhớ** | Thủ công (lập trình viên tự cấp phát và giải phóng). Rất nhẹ RAM nhưng tiềm ẩn lỗi tràn bộ đệm, rò rỉ bộ nhớ. | Tự động thông qua Bộ thu gom rác (Garbage Collector). An toàn, tránh lỗi bộ nhớ nhưng tiêu tốn lượng RAM lớn hơn đáng kể. |

### 7.2. Java Bytecode vs. Ngôn ngữ thông dịch thuần (Python / JavaScript)
*Dựa trên thảo luận "Fireside Chats" (trang 10–11):*
* **Thông dịch thuần túy (Pure Interpreted):** Trình thông dịch đọc từng dòng tệp mã nguồn thô tại thời điểm chạy. Nhược điểm là tốc độ chậm và nếu mã nguồn có lỗi cú pháp ở nhánh lệnh ít khi gọi tới thì ứng dụng sẽ bị đổ vỡ bất ngờ trong quá trình vận hành thực tế.
* **Mô hình lai của Java (Compiled Bytecode + JVM):** `javac` sàng lọc sạch sẽ các lỗi cú pháp và kiểm tra an toàn kiểu tĩnh trước khi phát hành. JVM khi chạy chỉ việc xử lý mã byte đã được tối ưu hóa, mang lại hiệu năng cao hơn và độ tin cậy vượt bậc.

---

## 8. 10 Câu Hỏi Ôn Tập (Kèm Đáp Án Chi Tiết)

1. **Câu 1:** Bản chất của triết lý WORA trong Java là gì và được hiện thực hóa như thế nào?  
   * **Đáp án:** Là "Viết một lần, chạy mọi nơi" (Write Once, Run Anywhere). Được hiện thực hóa bằng cách biên dịch mã nguồn thành bytecode độc lập nền tảng, sau đó các JVM riêng biệt trên từng hệ điều hành sẽ dịch bytecode đó thành mã máy tương ứng (trang 2).
2. **Câu 2:** Sự khác biệt cốt lõi giữa hai tệp `.java` và `.class` là gì?  
   * **Đáp án:** Tệp `.java` chứa mã nguồn do con người đọc và viết; tệp `.class` chứa mã byte sau khi được `javac` biên dịch, chỉ dành cho JVM đọc và thực thi (trang 2–3).
3. **Câu 3:** Trình bày ý nghĩa của từng từ khóa trong phương thức `public static void main (String[] args)`.  
   * **Đáp án:** `public` giúp phương thức có thể truy cập từ bên ngoài lớp; `static` cho phép JVM gọi phương thức mà không cần tạo đối tượng; `void` biểu thị phương thức không trả về dữ liệu; `String[] args` là mảng chứa các tham số dòng lệnh truyền vào (trang 9).
4. **Câu 4:** Trong Java, đoạn mã sau có biên dịch được không: `int count = 0; while (count) { count++; }`? Giải thích.  
   * **Đáp án:** Không biên dịch được. Trong Java, kiểu `int` và kiểu `boolean` là hai kiểu dữ liệu tách biệt hoàn toàn. Điều kiện trong vòng lặp bắt buộc phải là một biểu thức logic boolean đánh giá ra `true` hoặc `false` (trang 14).
5. **Câu 5:** Mô tả thứ tự cấu trúc lồng nhau trong một tệp mã nguồn Java.  
   * **Đáp án:** Tệp mã nguồn (Source file) chứa định nghĩa Lớp (Class); trong Lớp chứa các Phương thức (Methods); trong Phương thức chứa các Câu lệnh (Statements) (trang 7).
6. **Câu 6:** Một chương trình Java có cần thiết phải chứa phương thức `main()` trong mọi lớp không?  
   * **Đáp án:** Không. Ứng dụng có thể có hàng trăm lớp, nhưng chỉ cần ít nhất một lớp chứa phương thức `main()` để làm điểm khởi đầu cho toàn bộ chương trình (trang 14).
7. **Câu 7:** Phương thức `System.out.print()` khác gì so với `System.out.println()`?  
   * **Đáp án:** `print()` in văn bản nhưng không xuống dòng; `println()` in văn bản và tự động ngắt dòng con trỏ xuống hàng tiếp theo (trang 15).
8. **Câu 8:** Công nghệ nào trong JVM giúp tăng tốc độ thực thi mã Java tiệm cận với C và Rust?  
   * **Đáp án:** Công nghệ **HotSpot VM** với cơ chế biên dịch Just-In-Time (JIT), tự động nhận diện các đoạn mã được thực thi thường xuyên để biên dịch và tối ưu hóa trực tiếp sang mã máy khi ứng dụng đang chạy (trang 4).
9. **Câu 9:** Thuộc tính nào của mảng trong Java dùng để xác định số lượng phần tử và chỉ mục đầu tiên là bao nhiêu?  
   * **Đáp án:** Thuộc tính `.length` cho biết số phần tử của mảng; chỉ mục của phần tử đầu tiên luôn luôn là số `0` (zero-based index) (trang 18–19).
10. **Câu 10:** Tại sao câu lệnh gọi thực thi `java MyFirstApp.class` lại thất bại trên dòng lệnh?  
    * **Đáp án:** Vì cú pháp chuẩn của trình chạy Java yêu cầu truyền vào tên định danh của lớp chứ không phải tên tệp tin vật lý; cú pháp đúng phải là `java MyFirstApp` (trang 9).

---

## 9. 5 Bài Tập Thực Hành Tăng Dần Độ Khó (Kèm Lời Giải)

### Bài tập 1 (Dễ): Hoàn thiện chương trình đồng dao `DooBee` [Trang 14, 25]
* **Yêu cầu:** Điền các câu lệnh và giá trị còn thiếu vào khung mã để in ra chính xác chuỗi: `DooBeeDooBeeDo`.
* **Lời giải:**
  ```java
  public class DooBee {
      public static void main(String[] args) {
          int x = 1;
          while (x < 3) {
              System.out.print("Doo");
              System.out.print("Bee");
              x = x + 1;
          }
          if (x == 3) {
              System.out.print("Do");
          }
      }
  }
  ```

---

### Bài tập 2 (Trung bình): Xếp nam châm code `Shuffle1` [Trang 20, 25]
* **Yêu cầu:** Sắp xếp các đoạn lệnh rời rạc trên tủ lạnh thành một chương trình hoàn chỉnh in ra kết quả: `a-b c-d`.
* **Lời giải:**
  ```java
  class Shuffle1 {
      public static void main(String[] args) {
          int x = 3;
          while (x > 0) {
              if (x > 2) {
                  System.out.print("a");
              }
              x = x - 1;
              System.out.print("-");
              if (x == 2) {
                  System.out.print("b c");
              }
              if (x == 1) {
                  System.out.print("d");
                  x = x - 1;
              }
          }
      }
  }
  ```

---

### Bài tập 3 (Trung bình - Khá): Đóng vai Trình biên dịch (BE the Compiler) [Trang 21, 25]
* **Đoạn mã đề bài (Đoạn C):**
  ```java
  class Exercise1c {
      int x = 5;
      while (x > 1) {
          x = x - 1;
          if (x < 3) {
              System.out.println("small x");
          }
      }
  }
  ```
* **Chẩn đoán lỗi:** Tệp mã nguồn trên không thể biên dịch thành công. Toàn bộ logic vòng lặp `while` và điều kiện `if` đang nằm trực tiếp trong thân lớp mà không được đặt bên trong bất kỳ phương thức nào.
* **Lời giải chuẩn hóa:**
  ```java
  class Exercise1c {
      public static void main(String[] args) {
          int x = 5;
          while (x > 1) {
              x = x - 1;
              if (x < 3) {
                  System.out.println("small x");
              }
          }
      }
  }
  ```

---

### Bài tập 4 (Khá): Khắc phục lỗi ngữ pháp số ít/số nhiều của `BottleSong` [Trang 16]
* **Yêu cầu:** Cải tiến mã nguồn bài hát `BottleSong` để khi số lượng chai giảm xuống còn đúng 1 chai, câu hát lập tức đổi sang danh từ số ít `"1 green bottle"` thay vì `"1 green bottles"`.
* **Lời giải:**
  ```java
  public class BottleSongFixed {
      public static void main(String[] args) {
          int bottlesNum = 10;
          while (bottlesNum > 0) {
              String currentWord = (bottlesNum == 1) ? "bottle" : "bottles";
              System.out.println(bottlesNum + " green " + currentWord + ", hanging on the wall");
              System.out.println(bottlesNum + " green " + currentWord + ", hanging on the wall");
              System.out.println("And if one green bottle should accidentally fall,");

              bottlesNum = bottlesNum - 1;

              if (bottlesNum > 0) {
                  String nextWord = (bottlesNum == 1) ? "bottle" : "bottles";
                  System.out.println("There'll be " + bottlesNum +
                                     " green " + nextWord + ", hanging on the wall");
              } else {
                  System.out.println("There'll be no green bottles, hanging on the wall");
              }
              System.out.println();
          }
      }
  }
  ```

---

### Bài tập 5 (Khó): Câu đố bể bơi `PoolPuzzleOne` [Trang 24, 26]
* **Yêu cầu:** Chọn lựa các đoạn mã từ danh sách gợi ý để điền vào chỗ trống nhằm biên dịch và in ra chính xác:
  ```text
  a noise
  annoys
  an oyster
  ```
* **Lời giải hoàn chỉnh:**
  ```java
  class PoolPuzzleOne {
      public static void main(String[] args) {
          int x = 0;
          while (x < 4) {
              System.out.print("a");
              if (x < 1) {
                  System.out.print(" ");
              }
              System.out.print("n");
              if (x > 1) {
                  System.out.print(" oyster");
                  x = x + 2;
              }
              if (x == 1) {
                  System.out.print("noys");
              }
              if (x < 1) {
                  System.out.print("oise");
              }
              System.out.println();
              x = x + 1;
          }
      }
  }
  ```

---

## 10. Mini Project Tổng Hợp: "Startup Tech Pitch & Viability Evaluator"

### 10.1. Mục tiêu & Ý tưởng dự án
* **[Nội dung giáo trình Head First Java - Trang 17, 19]:**
  Lấy cảm hứng từ ứng dụng ghép từ tiếp thị `PhraseOMatic` kết hợp với viễn cảnh ngôi nhà thông minh vạn vật kết nối Java (Java-Enabled House), dự án xây dựng một công cụ tự động hóa việc sáng tạo các ý tưởng khởi nghiệp công nghệ thông tin và đánh giá sơ bộ độ khả thi đầu tư.
* **[Kiến thức bổ sung của Giảng viên - Chuẩn kiến trúc]:**
  Chương trình rèn luyện đầy đủ các kỹ năng nền tảng của Chương 1:
  * Khai báo lớp và phương thức khởi động `main()`.
  * Khởi tạo và truy xuất mảng chuỗi nhiều phần tử (`String[]`).
  * Đo lường độ dài mảng bằng thuộc tính `.length`.
  * Tạo số ngẫu nhiên bằng `java.util.Random`.
  * Điều khiển lặp bằng vòng lặp `while`.
  * Phân loại đa tầng với cấu trúc điều kiện `if - else if - else`.

### 10.2. Mã nguồn hoàn chỉnh của Dự án

```java
import java.util.Random;

public class StartupPitchApp {
    public static void main(String[] args) {
        // 1. Ba tập danh sách từ vựng định hướng công nghệ
        String[] domainList = {
            "Trí tuệ nhân tạo (AI Agent)", "Nền tảng thanh toán vi mô (Micropayments)", 
            "Thiết bị đeo y tế thông minh (Wearables)", "Nông nghiệp chính xác (Precision Agriculture)", 
            "Hệ thống logistics xe tự hành (Autonomous Fleet)"
        };

        String[] architectureList = {
            "vận hành trên kiến trúc Microservices", "tối ưu hóa bởi công nghệ Serverless", 
            "dựa trên cơ chế phản ứng luồng dữ liệu (Reactive Streaming)", 
            "đồng thuận thông qua Distributed Ledger", "triển khai trên nền tảng Cloud-Native Container"
        };

        String[] impactList = {
            "nhằm tối ưu hóa năng suất chuỗi cung ứng toàn cầu.", 
            "để giải quyết triệt để vấn đề biến đổi khí hậu.", 
            "nhằm nâng cao chất lượng chẩn đoán bệnh viện tuyến cơ sở.", 
            "để bảo vệ quyền riêng tư dữ liệu người dùng tuyệt đối."
        };

        // 2. Xác định độ dài các danh sách
        int domainLength = domainList.length;
        int archLength = architectureList.length;
        int impactLength = impactList.length;

        // 3. Khởi tạo đối tượng sinh số ngẫu nhiên
        Random random = new Random();

        System.out.println("===============================================================");
        System.out.println("  HỆ THỐNG GỢI Ý & ĐÁNH GIÁ DỰ ÁN KHỞI NGHIỆP CÔNG NGHỆ (PITCH)");
        System.out.println("===============================================================\n");

        int pitchCount = 1;

        // 4. Vòng lặp while sinh ra đúng 5 ý tưởng pitching độc lập
        while (pitchCount <= 5) {
            int randDomain = random.nextInt(domainLength);
            int randArch = random.nextInt(archLength);
            int randImpact = random.nextInt(impactLength);

            // Nối chuỗi bằng toán tử +
            String fullPitch = domainList[randDomain] + " " + 
                               architectureList[randArch] + " " + 
                               impactList[randImpact];

            System.out.println("Ý tưởng khởi nghiệp #" + pitchCount + ":");
            System.out.println(" -> Slogan: \"" + fullPitch + "\"");

            // 5. Rẽ nhánh điều kiện if/else if/else thẩm định mức độ tiềm năng
            int score = random.nextInt(10) + 1; // Điểm ngẫu nhiên từ 1 đến 10
            if (score >= 8) {
                System.out.println(" -> Đánh giá ban đầu: XẾP LOẠI A - Ý tưởng xuất sắc, đề xuất tài trợ hạt giống!");
            } else if (score >= 5) {
                System.out.println(" -> Đánh giá ban đầu: XẾP LOẠI B - Tiềm năng trung bình, cần thẩm định thị trường.");
            } else {
                System.out.println(" -> Đánh giá ban đầu: XẾP LOẠI C - Rủi ro công nghệ cao, cần nghiên cứu lại mô hình.");
            }

            System.out.println("---------------------------------------------------------------");
            pitchCount = pitchCount + 1; // Cập nhật biến đếm bước lặp
        }

        System.out.println("\n[JVM Status]: Quá trình thực thi hoàn tất. Phương thức main() kết thúc an toàn.");
    }
}
```

### 10.3. Hướng dẫn biên dịch và kiểm thử
1. Tạo thư mục làm việc, lưu mã nguồn vào tệp `StartupPitchApp.java`.
2. Mở cửa sổ dòng lệnh và gõ:
   ```bash
   javac StartupPitchApp.java
   ```
3. Sau khi `javac` sinh tệp `StartupPitchApp.class`, chạy ứng dụng:
   ```bash
   java StartupPitchApp
   ```

---

## 11. Báo Cáo Tính Toàn Vẹn Của Nguồn Tư Liệu

* **Khả năng trích xuất nội dung:** Mọi lý thuyết, quy tắc cú pháp, đoạn mã mẫu (`MyFirstApp`, `Loopy`, `IfTest`, `BottleSong`, `PhraseOMatic`) và các bài tập kinh điển trong Chương 1 đều được trích xuất nguyên bản, đối chiếu chính xác với văn bản gốc của *Head First Java (3rd Edition)*.
* **Ghi chú về hình ảnh quét:** Trò chơi ô chữ `JavaCross` tại trang 22 trong tệp PDF gốc có một số ô chữ bị nhòe nét do quá trình quét sách; toàn bộ dữ liệu từ khóa đã được kiểm chứng đối chiếu với trang đáp án 26 để đảm bảo tính chính xác và đầy đủ tuyệt đối cho người học.

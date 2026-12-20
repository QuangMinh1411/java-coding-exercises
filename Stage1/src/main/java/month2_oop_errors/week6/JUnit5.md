# Ghi chú học tập: JUnit 5 User Guide (`JUnit5.md`)

> **Thông tin tài liệu nguồn & Phạm vi đọc được**
> * **Tài liệu nguồn:** *JUnit 5 User Guide* — Phiên bản **5.11.4** (tác giả: Stefan Bechtold, Sam Brannen, Johannes Link, Matthias Merdes, Marc Philipp, Juliette de Rancourt, Christian Stein).
>   * Bản HTML nền: `https://docs.junit.org/5.11.4/user-guide/#writing-tests-assertions` *(có thông báo phiên bản mới hơn đã phát hành trên trang tài liệu chính thức)*.
>   * Bản PDF đang mở: `https://docs.junit.org/5.11.4/user-guide/junit-user-guide-5.11.4.pdf` (tổng cộng **205 trang**, hiển thị ở thanh công cụ trình đọc PDF: `72 / 205`).
> * **Hệ thống dẫn nguồn:** Kết hợp **số mục** (ví dụ: *Mục 1.1*, *Mục 2.1*) và **số trang PDF theo Mục lục / ảnh trang đang xem** (ví dụ: *PDF tr. 6*, *PDF tr. 72*).
> * **Cảnh báo giới hạn nội dung (minh bạch học thuật):**
>   * **Đọc được đầy đủ:**
>     * Toàn bộ **Mục lục PDF từ Chương 1 đến Mục 6.4.11** (tương ứng *tr. 6–192*, trích xuất văn bản bị cắt cụt từ `6.4.11 Configuring the Launcher`).
>     * Nội dung bản HTML ở **Mục 1** (*1.1 – 1.4.3*, *PDF tr. 6–8*), đoạn mở đầu kèm ví dụ code **Mục 2** (*PDF tr. 8*), và phần đầu bảng **Mục 2.1** (11 annotation đầu tiên, *PDF tr. 8–10*).
>     * **Ảnh chụp màn hình PDF trang 72 / 205** (*Mục 2.17.4 — Argument Conversion: Implicit Conversion*): 3 dòng cuối của bảng chuyển đổi kiểu (`Currency`, `Locale`, `UUID`), toàn bộ mục con **Fallback String-to-Object Conversion**, hộp ghi chú thông tin (`i`), và câu mở đầu bị cắt dở nhắc tới ví dụ `Book`.
>   * **Không đọc được / Bị cắt cụt:**
>     * Phần còn lại của bảng **Mục 2.1**, **Mục 2.1.1 – 2.17.3** (bao gồm **2.5 Assertions**, **2.7 Exception Handling**), phần còn lại sau câu mở đầu ví dụ `Book` ở **tr. 72**, **Mục 2.17.5 – 2.22**, **Chương 3 – 10**, và **Mục lục sau Mục 6.4.11 (tr. 192–205)**.
>     * Mã nguồn gốc của lớp `example.util.Calculator` và mọi sơ đồ gốc (như *10.3 Dependency Diagram*).
>     * Không có hình ảnh minh họa hay sơ đồ kiến trúc nào xuất hiện trong ảnh chụp màn hình ngoài biểu tượng chữ `i` của hộp ghi chú trên *PDF tr. 72*.
> * **Quy ước nhãn phân biệt:**
>   * `[Tài liệu nguồn - Mục X.Y | PDF tr. Z]`: Thông tin rút trực tiếp từ phần văn bản hoặc ảnh trang PDF đọc được.
>   * `[Kiến thức bổ sung]`: Giải thích mở rộng, sơ đồ Mermaid minh họa lại, ví dụ code tự biên soạn, bài tập và đồ án nhỏ do giảng viên biên soạn — **không khẳng định xuất hiện trong giáo trình**.

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### Mục tiêu học tập
* **Theo tài liệu nguồn:**
  * Hiểu cấu trúc ba thành phần cốt lõi tạo nên JUnit 5: *JUnit Platform*, *JUnit Jupiter* và *JUnit Vintage* `[Tài liệu nguồn - Mục 1.1 | PDF tr. 6]`.
  * Nắm được yêu cầu phiên bản Java tại thời điểm chạy (runtime) và khả năng kiểm thử mã nguồn biên dịch bằng JDK cũ hơn `[Tài liệu nguồn - Mục 1.2 | PDF tr. 7]`.
  * Xác định được các dự án khởi đầu (starter projects) và luồng tra cứu tài liệu chính thức `[Tài liệu nguồn - Mục 1.3, 1.4.3 | PDF tr. 7–8]`.
  * Viết được ca kiểm thử đầu tiên (first test case) và phân biệt vai trò cùng tính kế thừa (inheritance) của 11 annotation cốt lõi trong gói `org.junit.jupiter.api` `[Tài liệu nguồn - Mục 2, 2.1 | PDF tr. 8–10]`.
  * Hiểu cơ chế chuyển đổi ngầm định (implicit conversion) và cơ chế dự phòng chuyển từ `String` sang đối tượng (*Fallback String-to-Object Conversion*) khi viết kiểm thử tham số hóa (`@ParameterizedTest`) `[Tài liệu nguồn - Mục 2.17.4 | PDF tr. 72]`.
* **Mục tiêu thực hành mở rộng `[Kiến thức bổ sung]`:**
  * Thiết lập được dự án Java (Maven/Gradle) có thể chạy JUnit 5 từ IDE hoặc dòng lệnh (CLI).
  * Thiết kế ca kiểm thử sạch (clean tests), độc lập giữa các lần chạy, bao phủ luồng chuẩn (happy path), giá trị biên (boundary cases) và ngoại lệ (exceptions).

### Kiến thức tiên quyết `[Kiến thức bổ sung]`
* **Java cơ bản (Java 8 trở lên):** Lớp (class), phương thức (method), phạm vi truy cập (`package-private`, `private`, `static`), nhập tĩnh (`static import`), lambda expression và chú thích (annotation).
* **Lập trình hướng đối tượng (OOP):** Kế thừa (inheritance), ghi đè (overriding), hàm khởi tạo (constructor), phương thức nhà máy tĩnh (static factory method) và lớp lồng nhau tĩnh (`static nested class`) — cần thiết để hiểu quy tắc *Mục 2.1* và *PDF tr. 72*.
* **Công cụ build & IDE cơ bản:** Hiểu classpath / module path, Maven hoặc Gradle, và sử dụng một IDE như IntelliJ IDEA, Eclipse, NetBeans hoặc Visual Studio Code (các IDE được liệt kê trong *Mục lục 4.1*, *PDF tr. 105–107*).
* **Tư duy kiểm thử đơn vị (Unit Testing):** Phân biệt giá trị mong đợi (*expected*) và giá trị thực tế (*actual*), khái niệm SUT (*System Under Test*).

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

### A. Các khái niệm từ phần tài liệu đọc được `[Tài liệu nguồn]`

* **JUnit 5** `[Mục 1.1 | PDF tr. 6]`: Khác với các phiên bản JUnit trước đó, JUnit 5 được cấu thành từ nhiều module thuộc ba dự án con (sub-projects): **JUnit 5 = JUnit Platform + JUnit Jupiter + JUnit Vintage**.
* **JUnit Platform** `[Mục 1.1 | PDF tr. 6]`: Nền tảng để khởi chạy các framework kiểm thử (launching testing frameworks) trên JVM. Nó định nghĩa API **`TestEngine`**, cung cấp **Console Launcher** để chạy từ dòng lệnh và **JUnit Platform Suite Engine** để chạy bộ kiểm thử tùy chỉnh (custom test suite) trên một hoặc nhiều engine.
* **`TestEngine`** `[Mục 1.1 | PDF tr. 6]`: API chuẩn do JUnit Platform định nghĩa để phát triển và thực thi các framework kiểm thử trên nền tảng JVM.
* **JUnit Jupiter** `[Mục 1.1 | PDF tr. 6]`: Sự kết hợp giữa mô hình lập trình (programming model) và mô hình mở rộng (extension model) để viết bài kiểm thử và extension trong JUnit 5; đồng thời cung cấp một `TestEngine` chạy các bài test Jupiter trên JUnit Platform.
* **JUnit Vintage** `[Mục 1.1 | PDF tr. 6]`: Cung cấp một `TestEngine` để chạy các bài kiểm thử viết bằng **JUnit 3 và JUnit 4** trên JUnit Platform. Điều kiện bắt buộc: phải có **JUnit 4.12 trở lên** trên classpath hoặc module path.
* **Supported Java Versions** `[Mục 1.2 | PDF tr. 7]`: JUnit 5 yêu cầu **Java 8 (hoặc cao hơn)** tại runtime. Tuy nhiên, vẫn có thể kiểm thử mã nguồn được biên dịch bằng các phiên bản JDK cũ hơn.
* **Module `junit-jupiter-api` & gói `org.junit.jupiter.api`** `[Mục 2.1 | PDF tr. 8]`: Nơi chứa các annotation cốt lõi của JUnit Jupiter (trừ khi có ghi chú riêng).
* **`@Test`** `[Mục 2.1 | PDF tr. 8–10]`: Đánh dấu phương thức là phương thức kiểm thử (test method). Khác với JUnit 4, `@Test` trong Jupiter **không khai báo bất kỳ thuộc tính (attribute) nào**, vì các extension hoạt động dựa trên annotation riêng. Được kế thừa trừ khi bị ghi đè.
* **`@ParameterizedTest`** `[Mục 2.1 | PDF tr. 8–10]`: Đánh dấu phương thức là kiểm thử tham số hóa (parameterized test). Được kế thừa trừ khi bị ghi đè.
* **`@RepeatedTest`** `[Mục 2.1 | PDF tr. 8–10]`: Đánh dấu phương thức là mẫu kiểm thử (test template) cho bài kiểm thử lặp lại nhiều lần. Được kế thừa trừ khi bị ghi đè.
* **`@TestFactory`** `[Mục 2.1 | PDF tr. 8–10]`: Đánh dấu phương thức là nhà máy tạo kiểm thử động (dynamic test factory). Được kế thừa trừ khi bị ghi đè.
* **`@TestTemplate`** `[Mục 2.1 | PDF tr. 8–10]`: Mẫu cho các ca kiểm thử được thiết kế để gọi nhiều lần dựa trên số ngữ cảnh gọi (invocation contexts) do các provider đã đăng ký trả về. Được kế thừa trừ khi bị ghi đè.
* **`@TestClassOrder`** `[Mục 2.1 | PDF tr. 8–10]`: Cấu hình thứ tự thực thi cho các lớp kiểm thử lồng nhau (`@Nested`). Có tính kế thừa.
* **`@TestMethodOrder`** `[Mục 2.1 | PDF tr. 8–10]`: Cấu hình thứ tự thực thi các phương thức trong lớp kiểm thử (tương tự `@FixMethodOrder` của JUnit 4). Có tính kế thừa.
* **`@TestInstance`** `[Mục 2.1 | PDF tr. 8–10]`: Cấu hình vòng đời thực thể (instance lifecycle) của lớp kiểm thử. Có tính kế thừa.
* **`@DisplayName`** `[Mục 2.1 | PDF tr. 8–10]`: Khai báo tên hiển thị tùy chỉnh cho lớp hoặc phương thức kiểm thử. **Không được kế thừa**.
* **`@DisplayNameGeneration`** `[Mục 2.1 | PDF tr. 8–10]`: Khai báo bộ sinh tên hiển thị tự động cho lớp kiểm thử. Có tính kế thừa.
* **`@BeforeEach`** `[Mục 2.1 | PDF tr. 8–10]`: Đánh dấu phương thức chạy *trước mỗi* `@Test`, `@RepeatedTest`, `@ParameterizedTest`, hoặc `@TestFactory` trong lớp hiện tại (tương đương `@Before` của JUnit 4). Được kế thừa trừ khi bị ghi đè.
* **Chuyển đổi ngầm định (*Implicit Conversion*)** `[Mục 2.17.4 | PDF tr. 72]`: Cơ chế JUnit Jupiter tự động chuyển chuỗi (`String`) từ nguồn tham số sang kiểu dữ liệu đích (*target type*), ví dụ `java.util.Currency`, `java.util.Locale`, `java.util.UUID`. *(Lưu ý: phần đầu bảng trên tr. 69–71 không hiển thị nên chỉ trích dẫn 3 kiểu đọc được trên tr. 72.)*
* **Chuyển đổi dự phòng từ String sang Object (*Fallback String-to-Object Conversion*)** `[Mục 2.17.4 | PDF tr. 72]`: Khi kiểu đích không nằm trong bảng chuyển đổi ngầm định, JUnit Jupiter vẫn tự động chuyển từ `String` sang kiểu đích nếu kiểu đó khai báo đúng **một** *factory method* hoặc *factory constructor* phù hợp:
  * ***Factory method***: Phương thức **không `private`**, **`static`**, được khai báo trong kiểu đích, nhận duy nhất **một tham số `String`** và trả về thực thể (instance) của chính kiểu đích. Tên phương thức có thể tùy ý, không bắt buộc theo quy ước cố định nào.
  * ***Factory constructor***: Hàm khởi tạo **không `private`** trong kiểu đích, nhận duy nhất **một tham số `String`**. Kiểu đích phải là **top-level class** hoặc **`static` nested class**.
  * **Quy tắc ưu tiên / xung đột** *(hộp ghi chú `i`)*: Nếu phát hiện **nhiều** *factory method*, tất cả sẽ bị bỏ qua. Nếu có cả một *factory method* và một *factory constructor*, ***factory method* sẽ được ưu tiên sử dụng** thay vì constructor.

### B. Khái niệm nền tảng liên quan `[Kiến thức bổ sung]`
*(Các mục tương ứng trong tài liệu gốc bị cắt cụt nên các định nghĩa dưới đây do giảng viên bổ sung để bài học liền mạch.)*
* **Khẳng định (Assertion):** Lời gọi hàm xác minh điều kiện thực tế (*actual*) khớp với mong đợi (*expected*); nếu sai sẽ ném `AssertionFailedError` để đánh dấu test thất bại.
* **Các annotation vòng đời khác thường đi kèm `@BeforeEach`:** `@AfterEach` (dọn dẹp sau mỗi test), `@BeforeAll` (khởi tạo một lần trước mọi test trong lớp), `@AfterAll` (dọn dẹp một lần sau mọi test trong lớp).
* **Classpath vs Module path:** Hai cơ chế của Java (từ Java 9+) giúp JVM tìm tệp `.jar` và module khi biên dịch và thực thi.
* **Top-level class vs Static nested class:** Top-level class nằm trực tiếp trong file `.java` (không lồng trong lớp khác); `static nested class` được khai báo bằng từ khóa `static` bên trong lớp ngoài và không giữ tham chiếu ngầm đến thực thể lớp ngoài.

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Cơ chế phát hiện và thực thi kiểm thử trên JUnit 5
*(Kết hợp kiến trúc ở `[Tài liệu nguồn - Mục 1.1 | PDF tr. 6]` với quy trình vận hành chi tiết `[Kiến thức bổ sung]`)*

1. **Kích hoạt trình chạy (Test Launcher):** Lập trình viên chạy kiểm thử qua IDE (IntelliJ IDEA, Eclipse, NetBeans, VS Code), công cụ build (Gradle, Maven, Ant) hoặc **Console Launcher** `[Mục 1.1, 4.1–4.3]`.
2. **Nạp `TestEngine` qua JUnit Platform** `[Tài liệu nguồn - Mục 1.1 | PDF tr. 6]`: JUnit Platform quét classpath/module path để nạp các triển khai `TestEngine` sẵn có (như *Jupiter Engine* cho JUnit 5 và *Vintage Engine* cho JUnit 3/4.12+).
3. **Khám phá kiểm thử (Discovery)** `[Kiến thức bổ sung]`: Mỗi `TestEngine` duyệt các lớp kiểm thử, nhận diện các phương thức gắn `@Test`, `@ParameterizedTest`, `@RepeatedTest`, `@TestFactory`, `@TestTemplate` và dựng cây kiểm thử (test tree).
4. **Thực thi từng phương thức `@Test`:**
   * Khởi tạo thực thể (instance) mới cho lớp kiểm thử (chế độ mặc định của Jupiter là một instance cho mỗi test method — *lưu ý Mục 2.12 tr. 39 không hiển thị nên đây là `[Kiến thức bổ sung]`*).
   * Chạy các phương thức `@BeforeEach` trong lớp hiện tại `[Tài liệu nguồn - Mục 2.1 | PDF tr. 8–10]`.
   * Chạy thân phương thức kiểm thử (ví dụ `addition()` ở *Mục 2*).
   * Đánh giá khẳng định (như `assertEquals(2, calculator.add(1, 1))`) và trả kết quả *Passed / Failed / Aborted* về IDE hoặc build tool `[Kiến thức bổ sung]`.

### 3.2. Thuật toán chọn bộ chuyển đổi `String` → `Object` trong `@ParameterizedTest`
*(Mô tả từng bước dựa trên `[Tài liệu nguồn - Mục 2.17.4 | PDF tr. 72]`)*

1. Kiểm tra xem kiểu đích (*target type*) có nằm trong bảng **Implicit Conversion** dựng sẵn không (ví dụ: `Currency` → `Currency.getInstance(...)`, `Locale` → `new Locale(...)`, `UUID` → `UUID.fromString(...)`). Nếu có → áp dụng ngay.
2. Nếu không, kích hoạt cơ chế **Fallback String-to-Object Conversion**:
   * Quét kiểu đích để tìm các *factory method* hợp lệ (`non-private`, `static`, nhận 1 tham số `String`, trả về đúng kiểu đích).
   * Đồng thời kiểm tra *factory constructor* hợp lệ (`non-private`, nhận 1 tham số `String`, với điều kiện lớp là top-level hoặc `static` nested class).
3. Áp dụng quy tắc ưu tiên:
   * Nếu tìm thấy **đúng 1** *factory method* → **dùng *factory method*** (ngay cả khi cũng có *factory constructor*).
   * Nếu tìm thấy **từ 2 trở lên** *factory method* → **bỏ qua tất cả *factory method*** (không tự động đoán phương thức nào).
   * Nếu không có *factory method* phù hợp (hoặc bị bỏ qua) và có *factory constructor* phù hợp → kiểm tra cơ chế fallback còn lại theo tài liệu gốc đầy đủ *(cần đối chiếu bản PDF đầy đủ tr. 72–73 để xác nhận trường hợp vừa có >1 factory method vừa có factory constructor)*.

### 3.3. Quy trình khởi tạo dự án tham chiếu từ tài liệu `[Tài liệu nguồn - Mục 1.4 | PDF tr. 7–8]`
1. Xem thông tin dependency (*Mục 10.2 Dependency Metadata*).
2. Cấu hình build tool theo *Mục 4.2 Build Support* (*PDF tr. 107–115* cho Gradle, Maven, Ant).
3. Tham khảo hoặc sao chép một trong 5 dự án khởi đầu trong kho `junit5-samples` (*Mục 1.4.3*, *PDF tr. 8*).

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

> **Lưu ý về tài liệu gốc:** Không có thuật toán giả mã (pseudocode) hay sơ đồ kiến trúc gốc trong phần văn bản đọc được; sơ đồ gốc *Mục 10.3 Dependency Diagram* không đọc được. Hai sơ đồ Mermaid dưới đây là **sơ đồ minh họa được biên soạn lại từ mô tả văn bản `[Kiến thức bổ sung]`**, không phải hình vẽ gốc của tài liệu.

### 4.1. Sơ đồ kiến trúc ba tầng JUnit 5 `[Kiến thức bổ sung — minh họa lại Mục 1.1 | PDF tr. 6]`

```mermaid
flowchart TB
    Tools["IDE (IntelliJ, Eclipse, NetBeans, VS Code)<br/>Build Tools (Gradle, Maven, Ant)<br/>Console Launcher"]
    Platform["JUnit Platform<br/>(Launcher API & TestEngine API)"]
    Jupiter["JUnit Jupiter<br/>(Programming & Extension Model + Engine)"]
    Vintage["JUnit Vintage<br/>(Engine cho JUnit 3 & JUnit 4.12+)"]
    Custom["Custom TestEngine<br/>(Framework kiểm thử JVM khác)"]

    Tools --> Platform
    Platform --> Jupiter
    Platform --> Vintage
    Platform --> Custom
```

### 4.2. Sơ đồ luồng Fallback String-to-Object Conversion `[Kiến thức bổ sung — minh họa lại PDF tr. 72]`

```mermaid
flowchart TD
    Start["Tham số String đầu vào + Kiểu đích T"] --> Implicit{"T có trong bảng<br/>Implicit Conversion?"}
    Implicit -- "Có" --> RunImp["Chuyển đổi tích hợp<br/>(VD: Currency, Locale, UUID)"]
    Implicit -- "Không" --> Scan["Quét T tìm factory method (FM)<br/>và factory constructor (FC)"]
    Scan --> CountFM{"Số lượng FM hợp lệ?"}
    CountFM -- "Đúng 1 FM" --> UseFM["Ưu tiên dùng Factory Method"]
    CountFM -- "Nhiều hơn 1 FM" --> IgnoreFM["Bỏ qua tất cả Factory Method"]
    CountFM -- "0 FM" --> HasFC{"Có FC hợp lệ?<br/>(top-level / static nested)"}
    IgnoreFM --> Note["Đối chiếu PDF gốc tr. 72–73<br/>nếu đồng thời tồn tại FC"]
    HasFC -- "Có" --> UseFC["Dùng Factory Constructor"]
    HasFC -- "Không" --> Fail["Không thể chuyển đổi ngầm định"]
```

### 4.3. Bảng 11 Annotation nền tảng đọc được `[Tài liệu nguồn - Mục 2.1 | PDF tr. 8–10]`

| Annotation | Vai trò chính | Kế thừa |
| --- | --- | --- |
| `@Test` | Đánh dấu test method (không có attribute) | Có (trừ khi override) |
| `@ParameterizedTest` | Kiểm thử tham số hóa nhiều bộ dữ liệu | Có (trừ khi override) |
| `@RepeatedTest` | Mẫu kiểm thử lặp lại nhiều lần | Có (trừ khi override) |
| `@TestFactory` | Factory tạo kiểm thử động (dynamic tests) | Có (trừ khi override) |
| `@TestTemplate` | Mẫu gọi nhiều lần theo provider | Có (trừ khi override) |
| `@TestClassOrder` | Thứ tự thực thi các lớp `@Nested` | Có |
| `@TestMethodOrder` | Thứ tự thực thi các test method | Có |
| `@TestInstance` | Cấu hình vòng đời instance của lớp test | Có |
| `@DisplayName` | Tên hiển thị tùy chỉnh (lớp / phương thức) | **Không** |
| `@DisplayNameGeneration` | Bộ sinh tên hiển thị tự động cho lớp | Có |
| `@BeforeEach` | Chạy trước mỗi test / template / factory | Có (trừ khi override) |

### 4.4. Bảng trích lục Implicit Conversion đọc được `[Tài liệu nguồn - Mục 2.17.4 | PDF tr. 72]`

*(Chỉ hiển thị 3 dòng cuối của bảng trên ảnh chụp màn hình PDF trang 72; các dòng đầu ở tr. 69–71 không đọc được.)*

| Target Type | Ví dụ chuyển đổi từ `String` |
| --- | --- |
| `java.util.Currency` | `"JPY"` → `Currency.getInstance("JPY")` |
| `java.util.Locale` | `"en"` → `new Locale("en")` |
| `java.util.UUID` | `"d043e930-7b3b-48e3-bdbe-5a3ccfb833db"` → `UUID.fromString("d043e930-7b3b-48e3-bdbe-5a3ccfb833db")` |

### 4.5. Bảng 5 dự án khởi đầu chính thức (`junit5-samples`) `[Tài liệu nguồn - Mục 1.4.3 | PDF tr. 8]`

| Tên dự án mẫu | Công cụ build / Ngôn ngữ |
| --- | --- |
| `junit5-jupiter-starter-gradle` | Gradle + Java |
| `junit5-jupiter-starter-gradle-kotlin` | Gradle + Kotlin |
| `junit5-jupiter-starter-gradle-groovy` | Gradle + Groovy |
| `junit5-jupiter-starter-maven` | Maven |
| `junit5-jupiter-starter-ant` | Ant |

### 4.6. Bản đồ các chương theo Mục lục PDF `[Tài liệu nguồn - Mục lục PDF tr. 1–192]`

*(Cột trang lấy nguyên bản từ Mục lục PDF; nội dung các mục đánh dấu "Chưa đọc được" bị cắt cụt.)*

| Chương | Phạm vi trang PDF | Trạng thái dữ liệu nguồn |
| --- | --- | --- |
| **1. Overview** | tr. 6–8 | Đọc đầy đủ (`1.1–1.4.3`) |
| **2. Writing Tests** | tr. 8–101 | Đọc được phần mở đầu + 11 dòng `2.1` + **ảnh `tr. 72` (`2.17.4`)** |
| **3. Migrating from JUnit 4** | tr. 102–104 | Chỉ đọc được tiêu đề Mục lục |
| **4. Running Tests** | tr. 105–133 | Chỉ đọc được tiêu đề Mục lục |
| **5. Extension Model** | tr. 133–171 | Chỉ đọc được tiêu đề Mục lục |
| **6. Advanced Topics** | tr. 172–192+ | Chỉ đọc được tiêu đề tới `6.4.11` |
| **Chương 7–10 / Phụ lục** | đến tr. 205 | Mục lục bị cắt cụt sau `6.4.11` |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### 5.1. Ví dụ chính thức trong giáo trình `[Tài liệu nguồn - Mục 2 | PDF tr. 8]`

*(Trích nguyên bản từ Mục 2 "A first test case". Tài liệu nguồn không kèm định nghĩa lớp `example.util.Calculator` và không in đầu ra console.)*

```java
import static org.junit.jupiter.api.Assertions.assertEquals;

import example.util.Calculator;

import org.junit.jupiter.api.Test;

class MyFirstJUnitJupiterTests {

    private final Calculator calculator = new Calculator();

    @Test
    void addition() {
        assertEquals(2, calculator.add(1, 1));
    }

}
```

**Giải thích từng phần:**
* `import static org.junit.jupiter.api.Assertions.assertEquals;`: Nhập tĩnh hàm `assertEquals` để gọi trực tiếp mà không cần viết tiền tố `Assertions.`.
* `import example.util.Calculator;`: Nhập lớp cần kiểm thử (SUT).
* `import org.junit.jupiter.api.Test;`: Import `@Test` của JUnit Jupiter (gói `org.junit.jupiter.api`), **không phải** `org.junit.Test` của JUnit 4.
* `class MyFirstJUnitJupiterTests`: Khai báo phạm vi mặc định (*package-private*) — hợp lệ trong JUnit 5, không bắt buộc `public`.
* `private final Calculator calculator = new Calculator();`: Khởi tạo đối tượng `Calculator` cho lớp kiểm thử.
* `@Test void addition()`: Phương thức kiểm thử không cần `public`, trả về `void`, không nhận tham số.
* `assertEquals(2, calculator.add(1, 1));`: So sánh giá trị mong đợi (`2`) với kết quả thực tế từ `calculator.add(1, 1)`.

**Kết quả mong đợi `[Kiến thức bổ sung]`:**
* Nếu `add(1, 1)` trả về `2`: trạng thái **PASSED** (`Tests run: 1, Failures: 0`).
* Nếu `add(1, 1)` trả về giá trị khác (ví dụ `3`): JUnit ném `AssertionFailedError: expected: <2> but was: <3>` và báo **FAILED**.

### 5.2. Ví dụ hoàn chỉnh minh họa `@BeforeEach`, `@DisplayName` và `assertThrows` `[Kiến thức bổ sung]`

*(Code tự biên soạn — **KHÔNG xuất hiện trong trang web nguồn**, giúp thực hành ngay.)*

```java
// File: src/main/java/example/util/Calculator.java
package example.util;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Không thể chia cho 0");
        }
        return a / b;
    }
}
```

```java
// File: src/test/java/example/util/CalculatorTest.java
package example.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Kiểm thử lớp Calculator")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Cộng hai số nguyên dương: 1 + 1 = 2")
    void addition() {
        assertEquals(2, calculator.add(1, 1), "1 + 1 phải bằng 2");
    }

    @Test
    @DisplayName("Chia cho 0 phải ném IllegalArgumentException")
    void divideByZeroThrowsException() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.divide(10, 0)
        );
        assertEquals("Không thể chia cho 0", ex.getMessage());
    }
}
```

**Kết quả mong đợi:**
```text
Kiểm thử lớp Calculator
  ✔ Cộng hai số nguyên dương: 1 + 1 = 2
  ✔ Chia cho 0 phải ném IllegalArgumentException
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
```

### 5.3. Ví dụ minh họa *Fallback String-to-Object Conversion* `[Kiến thức bổ sung — minh họa quy tắc PDF tr. 72]`

*(Đoạn code bên dưới do giảng viên tự viết để minh họa quy tắc đọc được ở PDF tr. 72 — **KHÔNG phải** đoạn code `Book` bị cắt ở cuối trang 72 của giáo trình.)*

```java
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FallbackConversionDemoTest {

    // Static nested class thỏa mãn cả factory method lẫn factory constructor
    static class ProductCode {
        private final String code;

        // Factory constructor: non-private, nhận 1 tham số String
        public ProductCode(String code) {
            this.code = "CTOR:" + code;
        }

        // Factory method: non-private, static, nhận 1 String, trả về ProductCode
        // Quy tắc PDF tr. 72: Factory method được ƯU TIÊN hơn constructor!
        public static ProductCode parse(String raw) {
            return new ProductCode("FACTORY:" + raw.trim().toUpperCase());
        }

        public String getCode() {
            return code;
        }
    }

    @ParameterizedTest
    @ValueSource(strings = { "sp01", "sp02" })
    void shouldUseFactoryMethodInsteadOfConstructor(ProductCode product) {
        assertEquals(true, product.getCode().startsWith("CTOR:FACTORY:"));
    }
}
```

**Giải thích từng phần:**
* `ProductCode` là `static nested class` có cả *factory constructor* (`ProductCode(String)`) lẫn *factory method* (`static ProductCode parse(String)`).
* Theo quy tắc ưu tiên ở **PDF tr. 72**, JUnit Jupiter gọi `ProductCode.parse(raw)` thay vì gọi trực tiếp `new ProductCode(raw)`.
* Bên trong `parse`, việc gọi `new ProductCode("FACTORY:...")` khiến chuỗi kết quả bắt đầu bằng `"CTOR:FACTORY:"` — chứng minh thực tế rằng `parse()` đã được gọi đầu tiên (vì nếu constructor được gọi trực tiếp, chuỗi sẽ chỉ bắt đầu bằng `"CTOR:sp01"`).

**Kết quả mong đợi:** Cả 2 lần gọi (`"sp01"`, `"sp02"`) đều **PASSED**.

---

## 6. Các lỗi phổ biến và cách tránh

1. **Dùng thuộc tính trong `@Test` theo thói quen JUnit 4** `[Tài liệu nguồn - Mục 2.1 | PDF tr. 8–10]`
   * *Lỗi:* Viết `@Test(expected = IllegalArgumentException.class)` hoặc `@Test(timeout = 1000)` → lỗi biên dịch vì `@Test` của Jupiter **không khai báo attribute**.
   * *Cách tránh:* Dùng `assertThrows()` / `assertThrowsExactly()` (*Mục 2.7.3*, *PDF tr. 26–27*) cho ngoại lệ và `@Timeout` (*Mục 2.20*, *PDF tr. 86*) cho giới hạn thời gian.
2. **Import nhầm annotation từ JUnit 4** `[Kiến thức bổ sung — liên hệ Mục 2.1]`
   * *Lỗi:* `import org.junit.Test;` thay vì `import org.junit.jupiter.api.Test;` làm test không chạy trên Jupiter Engine.
   * *Cách tránh:* Kiểm tra import luôn thuộc gói `org.junit.jupiter.api`.
3. **Chạy trên JDK cũ hơn Java 8** `[Tài liệu nguồn - Mục 1.2 | PDF tr. 7]`
   * *Lỗi:* Thiết lập runtime JDK 7 hoặc cũ hơn → lỗi khởi chạy JUnit 5.
   * *Cách tránh:* Dùng **Java 8+** tại runtime (vẫn test được bytecode biên dịch bằng JDK cũ hơn).
4. **Dùng JUnit Vintage với JUnit 4 thấp hơn 4.12** `[Tài liệu nguồn - Mục 1.1 | PDF tr. 6]`
   * *Lỗi:* Tồn tại JUnit 4.10 hoặc 4.11 trên classpath/module path.
   * *Cách tránh:* Nâng dependency JUnit 4 lên **4.12 trở lên**.
5. **Kỳ vọng `@DisplayName` được kế thừa sang lớp con** `[Tài liệu nguồn - Mục 2.1 | PDF tr. 8–10]`
   * *Lỗi:* Đặt `@DisplayName` ở lớp cha và tưởng lớp con dùng lại tên đó.
   * *Cách tránh:* Khai báo lại `@DisplayName` ở lớp con hoặc dùng `@DisplayNameGeneration` (có tính kế thừa).
6. **Khai báo nhiều hơn một *factory method* nhận `String` rồi ngạc nhiên khi chuyển đổi tự động lỗi** `[Tài liệu nguồn - Mục 2.17.4 | PDF tr. 72]`
   * *Lỗi:* Lớp DTO có cả `of(String)` lẫn `from(String)` đều là `static` và không `private` → JUnit Jupiter **bỏ qua toàn bộ** các *factory method* do không rõ chọn hàm nào.
   * *Cách tránh:* Chỉ giữ đúng **1** *factory method* phù hợp, hoặc khai báo `Explicit Conversion` (xem *Mục 2.17.4*, *PDF tr. 73*).
7. **Để lớp lồng nhau (non-static inner class) làm kiểu đích cho *factory constructor*** `[Tài liệu nguồn - Mục 2.17.4 | PDF tr. 72]`
   * *Lỗi:* Inner class không có từ khóa `static` không thể được khởi tạo độc lập từ 1 `String`.
   * *Cách tránh:* Đặt lớp đích là **top-level class** hoặc **`static` nested class**.
8. **Đảo ngược tham số `assertEquals(actual, expected)`** `[Kiến thức bổ sung]`
   * *Lỗi:* Thông báo lỗi bị ngược logic (`expected` in kết quả lỗi, `but was` in đáp án đúng).
   * *Cách tránh:* Ghi nhớ quy tắc: **Expected trước, Actual sau** (`assertEquals(expected, actual)`).
9. **Đặt `private` cho phương thức `@Test` hoặc trả về kiểu khác `void`** `[Kiến thức bổ sung]`
   * *Lỗi:* JUnit bỏ qua phương thức kiểm thử.
   * *Cách tránh:* Dùng phạm vi package-private (hoặc `public`/`protected`) và luôn khai báo `void` (trừ `@TestFactory`).

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. JUnit 4 vs JUnit 5 (JUnit Jupiter)

| Tiêu chí | JUnit 4 | JUnit 5 (Jupiter) |
| --- | --- | --- |
| Kiến trúc | Đơn khối `[Bổ sung]` | 3 sub-project: Platform, Jupiter, Vintage `[Mục 1.1 \| PDF tr. 6]` |
| Annotation `@Test` | Có attributes (`expected`, `timeout`) `[Mục 2.1]` | Không có attributes `[Mục 2.1 \| PDF tr. 8–10]` |
| Chạy trước mỗi test | `@Before` `[Mục 2.1]` | `@BeforeEach` `[Mục 2.1 \| PDF tr. 8–10]` |
| Thứ tự chạy test method | `@FixMethodOrder` `[Mục 2.1]` | `@TestMethodOrder` `[Mục 2.1 \| PDF tr. 8–10]` |
| Phiên bản Java | Java 5+ `[Bổ sung]` | Runtime Java 8+ `[Mục 1.2 \| PDF tr. 7]` |
| Phạm vi lớp / method | Bắt buộc `public` `[Bổ sung]` | Package-private hợp lệ `[Mục 2 \| PDF tr. 8]` |

### 7.2. JUnit Jupiter vs JUnit Vintage `[Tài liệu nguồn - Mục 1.1 | PDF tr. 6]`
* **JUnit Jupiter:** Dùng cho toàn bộ bài kiểm thử viết mới trên JUnit 5; cung cấp programming model và extension model hiện đại.
* **JUnit Vintage:** Lớp tương thích ngược giúp chạy test **JUnit 3 và JUnit 4** trên JUnit Platform (yêu cầu JUnit 4.12+).

### 7.3. *Factory method* vs *Factory constructor* trong Fallback Conversion `[Tài liệu nguồn - Mục 2.17.4 | PDF tr. 72]`

| Tiêu chí | *Factory method* | *Factory constructor* |
| --- | --- | --- |
| Từ khóa / tính chất | Không `private`, `static`, trả về kiểu đích | Không `private` (constructor của kiểu đích) |
| Tham số | Đúng 1 tham số `String` | Đúng 1 tham số `String` |
| Tên gọi | Tùy ý (không bắt buộc theo quy ước) | Trùng tên lớp |
| Điều kiện lớp | Khai báo bên trong kiểu đích | Phải là **top-level** hoặc **`static` nested class** |
| Độ ưu tiên | **Cao hơn** (được chọn trước constructor) | Thấp hơn (dùng khi không có 1 factory method) |

### 7.4. Công cụ bổ trợ trong hệ sinh thái kiểm thử Java `[Kiến thức bổ sung]`
* **AssertJ / Hamcrest:** Thư viện assertion bên thứ ba (được nhắc tên mục ở *Mục 2.5.2*, *PDF tr. 22*), cung cấp cú pháp mượt (*fluent API*) và thông điệp lỗi dễ đọc.
* **Mockito:** Không thay thế JUnit mà **kết hợp** với JUnit 5 để tạo mock/stub cho database, HTTP client hay service phụ thuộc.
* **TestNG:** Framework cạnh tranh trực tiếp với JUnit, nổi bật ở kiểm thử tích hợp/End-to-End; JUnit 5 thu hẹp khoảng cách nhờ `@ParameterizedTest`, `@Nested`, `@Tag` và Parallel Execution.

---

## 8. 10 câu hỏi ôn tập kèm đáp án

**Câu 1.** Theo *Mục 1.1 (PDF tr. 6)*, JUnit 5 được cấu thành từ ba dự án con nào?
**Đáp án:** `[Mục 1.1 | PDF tr. 6]` Gồm **JUnit Platform**, **JUnit Jupiter** và **JUnit Vintage**.

**Câu 2.** *JUnit Platform* cung cấp API và công cụ gì?
**Đáp án:** `[Mục 1.1 | PDF tr. 6]` Định nghĩa API `TestEngine`, cung cấp **Console Launcher** (chạy từ dòng lệnh) và **JUnit Platform Suite Engine** (chạy suite tùy chỉnh).

**Câu 3.** Điều kiện phiên bản tối thiểu để *JUnit Vintage* chạy được test JUnit 4 là gì?
**Đáp án:** `[Mục 1.1 | PDF tr. 6]` Phải có **JUnit 4.12 trở lên** trên classpath hoặc module path.

**Câu 4.** *JUnit 5* yêu cầu phiên bản Java tối thiểu nào khi chạy? Có thể test mã biên dịch bằng JDK cũ hơn không?
**Đáp án:** `[Mục 1.2 | PDF tr. 7]` Yêu cầu **Java 8 (hoặc cao hơn)** tại runtime. **Có** — vẫn kiểm thử được mã biên dịch từ các JDK cũ hơn.

**Câu 5.** Tất cả annotation cốt lõi của JUnit Jupiter nằm trong module và gói nào?
**Đáp án:** `[Mục 2.1 | PDF tr. 8]` Module `junit-jupiter-api`, gói `org.junit.jupiter.api` (trừ khi có ghi chú riêng).

**Câu 6.** Vì sao `@Test` của JUnit Jupiter không có thuộc tính (attribute) như JUnit 4?
**Đáp án:** `[Mục 2.1 | PDF tr. 8–10]` Vì các extension hoạt động dựa trên annotation chuyên biệt riêng của chúng.

**Câu 7.** Giữa `@DisplayName` và `@DisplayNameGeneration`, annotation nào **không** được kế thừa?
**Đáp án:** `[Mục 2.1 | PDF tr. 8–10]` **`@DisplayName`** không được kế thừa; `@DisplayNameGeneration` có tính kế thừa.

**Câu 8.** Phương thức gắn `@BeforeEach` chạy trước những loại phương thức nào?
**Đáp án:** `[Mục 2.1 | PDF tr. 8–10]` Chạy trước mỗi phương thức `@Test`, `@RepeatedTest`, `@ParameterizedTest` hoặc `@TestFactory` trong lớp hiện tại.

**Câu 9.** Trong cơ chế *Fallback String-to-Object Conversion* (*PDF tr. 72*), điều gì xảy ra nếu kiểu đích có cả một *factory method* hợp lệ lẫn một *factory constructor* hợp lệ? Và nếu có nhiều *factory method*?
**Đáp án:** `[Mục 2.17.4 | PDF tr. 72]` Nếu có cả hai, ***factory method* sẽ được ưu tiên sử dụng** thay vì constructor. Nếu phát hiện **nhiều** *factory method*, tất cả đều **bị bỏ qua**.

**Câu 10.** Khi viết `assertEquals(a, b)`, giá trị nào đặt trước để thông báo lỗi hiển thị chính xác?
**Đáp án:** `[Kiến thức bổ sung]` Đặt **giá trị mong đợi (`expected`)** trước, **giá trị thực tế (`actual`)** sau: `assertEquals(expected, actual)`.

---

## 9. 5 bài tập thực hành tăng dần độ khó `[Kiến thức bổ sung]`

*(Toàn bộ bài tập do giảng viên thiết kế bám sát phạm vi Mục 1.1, 1.2, 2, 2.1 và PDF tr. 72; không nằm trong tài liệu gốc.)*

1. **Bài 1 (Cơ bản — Khởi tạo dự án đầu tiên):** Tạo project Maven hoặc Gradle (tham chiếu `junit5-jupiter-starter-maven` hoặc `junit5-jupiter-starter-gradle` ở *Mục 1.4.3*, *PDF tr. 8*) trên JDK 8+. Cài đặt `example.util.Calculator` với hàm `add(int, int)` và chạy lại nguyên vẹn class `MyFirstJUnitJupiterTests` ở *Mục 2*.
2. **Bài 2 (Cơ bản – Trung bình — Vòng đời & Tên hiển thị):** Mở rộng `Calculator` với `subtract`, `multiply`, `divide`. Viết `CalculatorTest` sử dụng `@BeforeEach` để tạo mới đối tượng trước mỗi test và gắn `@DisplayName` tiếng Việt rõ nghĩa cho lớp và từng phương thức.
3. **Bài 3 (Trung bình — Kiểm thử biên & ngoại lệ):** Viết test cho giá trị biên (cộng số âm, cộng/nhân với `0`, chia cho `0` phải ném `IllegalArgumentException` bằng `assertThrows`). Cố ý sửa thông điệp lỗi trong code để quan sát báo cáo *Failed* của JUnit.
4. **Bài 4 (Khá — Tham số hóa & *Fallback Conversion*):** Áp dụng `@ParameterizedTest` cùng *Implicit Conversion* (thử `Currency`, `Locale`, `UUID` như bảng *PDF tr. 72*) và viết 1 lớp DTO `EmailAddress` (`static nested class` hoặc top-level class) chỉ có **1** *factory method* `parse(String)`. Sau đó thử thêm *factory method* thứ hai để xác minh quy tắc bỏ qua của JUnit Jupiter.
5. **Bài 5 (Nâng cao — Tổ chức `@Nested` & tương thích JUnit 4):** Tách nhóm kiểm thử bằng `@Nested` kết hợp `@TestClassOrder` và `@TestMethodOrder`. Thêm một lớp test kiểu JUnit 4 (`org.junit.Test`, JUnit 4.12+) và cấu hình `junit-vintage-engine` để chạy song song cả test Jupiter lẫn Vintage trong một lần build duy nhất.

---

## 10. Mini Project áp dụng kiến thức của chương `[Kiến thức bổ sung]`

### Tên đồ án: `OrderCalculator` — Bộ kiểm thử đơn vị cho mô-đun tính giá đơn hàng
**Mục tiêu:** Vận dụng JUnit Platform + JUnit Jupiter (và tùy chọn Vintage) để thiết kế bộ kiểm thử có cấu trúc sạch, bao phủ nghiệp vụ thực tế và dễ mở rộng.

### Cấu trúc dự án chuẩn (Maven)
```text
order-calculator/
├── pom.xml                       (khai báo junit-jupiter-api, engine, params)
├── src/main/java/com/shop/
│   ├── OrderItem.java            (name, unitPrice, quantity)
│   ├── CouponCode.java           (tùy chọn: áp dụng factory method cho @ParameterizedTest)
│   └── OrderCalculator.java      (tính tạm tính, giảm giá, VAT, tổng cuối)
└── src/test/java/com/shop/
    ├── OrderCalculatorTest.java  (test chính dùng @BeforeEach, @DisplayName, @Nested)
    └── LegacyDiscountTest.java   (tùy chọn: JUnit 4.12+ chạy qua JUnit Vintage)
```

### Đặc tả nghiệp vụ cần cài đặt và kiểm thử
1. `calculateSubtotal(List<OrderItem> items)`: Cộng `unitPrice * quantity` cho toàn bộ sản phẩm; trả `0` nếu danh sách rỗng; ném `IllegalArgumentException` nếu giá hoặc số lượng âm.
2. `applyDiscount(double subtotal, String couponCode)`:
   * `"SAVE10"`: giảm **10%** nếu `subtotal >= 100_000`.
   * `"VIP50K"`: giảm cố định `50_000` (tổng sau giảm không nhỏ hơn `0`).
   * Mã rỗng hoặc không hợp lệ: không giảm (hoặc ném ngoại lệ nếu ghi rõ quy ước trong Javadoc).
3. `calculateFinalTotal(List<OrderItem> items, String couponCode, double vatRate)`:
   * Áp dụng giảm giá trước rồi mới cộng thuế VAT (`vatRate` hợp lệ trong `[0.0, 0.2]`).
   * Ném `IllegalArgumentException` nếu `vatRate` nằm ngoài khoảng hợp lệ.
   * *Lưu ý thực tế (mức độ nâng cao):* Trong phần mềm tài chính/thương mại thực thụ nên ưu tiên `BigDecimal` thay vì `double` để tránh sai số dấu phẩy động.

### Yêu cầu áp dụng JUnit 5
* Tách bước khởi tạo dữ liệu mẫu vào `@BeforeEach`.
* Sử dụng `@DisplayName` mô tả quy tắc nghiệp vụ rõ ràng (ví dụ theo mẫu *Given–When–Then*).
* Chia nhóm kiểm thử bằng `@Nested` kết hợp `@TestClassOrder` (*Subtotal*, *Discount*, *FinalTotal*).
* Sử dụng tối thiểu 1 `@ParameterizedTest` kiểm tra ít nhất 4 kịch bản mã giảm giá khác nhau (khuyến khích tích hợp *factory method* cho lớp `CouponCode` theo *PDF tr. 72*).
* Sử dụng `assertThrows` cho tối thiểu 3 trường hợp dữ liệu không hợp lệ (giá âm, số lượng âm, VAT sai).
* Chạy thành công lệnh `mvn test` từ terminal và đính kèm kết quả tổng hợp *Tests run / Failures / Errors*.

### Tiêu chí đánh giá (Rubric)
* **Thiết kế code kiểm thử (30%):** Test độc lập, không phụ thuộc trạng thái sót lại từ test trước, tên `@DisplayName` dễ hiểu.
* **Độ bao phủ nghiệp vụ (35%):** Bao phủ luồng chuẩn (*happy path*), giá trị biên (giỏ hàng rỗng, tổng tiền đúng ngưỡng `100_000`, giảm vượt quá giá trị đơn) và ngoại lệ.
* **Cấu trúc & kỹ thuật JUnit 5 (25%):** Đúng gói `org.junit.jupiter.api`, áp dụng hợp lý `@BeforeEach`, `@Nested`, `@TestClassOrder`, `@ParameterizedTest` (và *Fallback Conversion*).
* **Tự động hóa & tài liệu (10%):** Chạy xanh trên JDK 8+ (hoặc JDK 17/21/25), có file `README.md` ghi rõ lệnh build/test.

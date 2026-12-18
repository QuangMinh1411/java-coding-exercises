# Ghi chú học tập: JUnit 5 User Guide (Phiên bản 5.11.4)

> **Vai trò biên soạn:** Giảng viên CNTT (Chuyên đề Kiểm thử phần mềm & Kỹ thuật lập trình Java)  
> **Nguồn tài liệu gốc:** [JUnit 5 User Guide – Version 5.11.4](https://docs.junit.org/5.11.4/user-guide/#writing-tests-assertions)  
> **Tác giả tài liệu gốc:** Stefan Bechtold, Sam Brannen, Johannes Link, Matthias Merdes, Marc Philipp, Juliette de Rancourt, Christian Stein  
> **Lưu ý phiên bản trên trang gốc:** Trang tài liệu có thông báo *"There is a newer version available"* — khi triển khai dự án sản xuất mới, nên đối chiếu thêm trang tài liệu phiên bản ổn định mới nhất của JUnit.  
> **Ghi chú phạm vi trích xuất:** Nội dung trực tiếp từ ngữ cảnh trang web đang mở bao gồm banner cảnh báo phiên bản, **toàn bộ Mục lục (Chương 1–10)**, **Chương 1 (Overview)**, ví dụ đầu tiên ở **Chương 2 (Writing Tests)** và bảng **2.1. Annotations** đến hết `@BeforeEach`. Các nội dung chuyên sâu ở phần dưới trang (bao gồm `#writing-tests-assertions`, các annotation vòng đời còn lại, parameterized tests, lifecycle, extension model, v.v.) bị cắt do giới hạn kích thước trang. Trong tài liệu ghi chú này, các phần đó được **[Bổ sung sư phạm]** dựa trên đặc tả chuẩn của JUnit 5.11.x để đảm bảo bài giảng đầy đủ, liền mạch và chính xác về mặt học thuật.

---

## Mục lục ghi chú

1. [Mục tiêu học tập và các kiến thức tiên quyết](#1-mục-tiêu-học-tập-và-các-kiến-thức-tiên-quyết)
2. [Các khái niệm quan trọng và định nghĩa chính xác](#2-các-khái-niệm-quan-trọng-và-định-nghĩa-chính-xác)
3. [Giải thích nguyên lý hoạt động từng bước](#3-giải-thích-nguyên-lý-hoạt-động-từng-bước)
4. [Thuật toán, kiến trúc, bảng và sơ đồ quan trọng](#4-thuật-toán-kiến-trúc-bảng-và-sơ-đồ-quan-trọng)
5. [Ví dụ code có giải thích từng phần và kết quả mong đợi](#5-ví-dụ-code-có-giải-thích-từng-phần-và-kết-quả-mong-đợi)
6. [Các lỗi phổ biến và cách tránh](#6-các-lỗi-phổ-biến-và-cách-tránh)
7. [So sánh các công nghệ hoặc phương pháp liên quan](#7-so-sánh-các-công-nghệ-hoặc-phương-pháp-liên-quan)
8. [Bài tập thực hành đề xuất & Tài liệu tham khảo](#8-bài-tập-thực-hành-đề-xuất--tài-liệu-tham-khảo)

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Mục tiêu học tập (Learning Objectives)

Sau khi đọc và thực hành theo tài liệu ghi chú này, người học sẽ có thể:

1. **Hiểu kiến trúc mô-đun của JUnit 5:** Giải thích chính xác công thức `JUnit 5 = JUnit Platform + JUnit Jupiter + JUnit Vintage`, vai trò của từng phân hệ và `TestEngine` API.
2. **Nắm vững mô hình lập trình JUnit Jupiter:** Sử dụng thành thạo các annotation cốt lõi (`@Test`, `@DisplayName`, `@BeforeEach`, `@AfterEach`, `@BeforeAll`, `@AfterAll`, `@ParameterizedTest`, v.v.) và nắm rõ quy tắc kế thừa annotation.
3. **Viết assertions & assumptions chính xác:** Áp dụng `assertEquals`, `assertAll`, `assertThrows`, `assertThrowsExactly`, `assertDoesNotThrow`, `assertTimeout` và lazy failure message bằng Lambda để kiểm chứng hành vi mã nguồn an toàn.
4. **Giải thích và kiểm soát vòng đời kiểm thử:** Phân biệt `TestInstance.Lifecycle.PER_METHOD` và `PER_CLASS`, cơ chế cô lập giữa các bài kiểm thử và thứ tự thực thi callback.
5. **Tích hợp và chạy kiểm thử đúng chuẩn:** Cấu hình JUnit 5 bằng Maven/Gradle (sử dụng BOM để đồng bộ phiên bản) và vận hành trên các IDE phổ biến (IntelliJ IDEA, Eclipse, NetBeans, VS Code).
6. **Phân tích lỗi và lựa chọn công cụ phù hợp:** Tránh được các lỗi kinh điển khi viết unit test, phân biệt JUnit 5 với JUnit 4 / TestNG, và biết khi nào nên kết hợp thư viện assertion bên thứ ba (AssertJ, Hamcrest).

### 1.2. Kiến thức tiên quyết (Prerequisites)

| Nhóm kiến thức | Mức độ yêu cầu | Nội dung cụ thể cần nắm |
| :--- | :--- | :--- |
| **Ngôn ngữ Java (Java 8+)** | Bắt buộc | OOP (class, method, kế thừa, interface, default method), access modifiers (`public`, package-private, `private`, `static`), exception handling (`try-catch`, checked vs unchecked exceptions), Annotations, `static import`, và **Lambda Expressions / Functional Interfaces** (đặc biệt cho assertions và dynamic tests). |
| **Nền tảng kiểm thử phần mềm** | Bắt buộc | Khái niệm Unit Testing, Test Case, Test Suite, Expected vs Actual result, Pass / Fail / Skip (Abort), nguyên lý **F.I.R.S.T** (nhất là tính cô lập – *Isolated*). |
| **Công cụ Build & IDE** | Nên có | Đọc/hiểu file cấu hình cơ bản của **Maven** (`pom.xml`) hoặc **Gradle** (`build.gradle` / `build.gradle.kts`), thao tác chạy test trên IDE (**IntelliJ IDEA**, **Eclipse**, **NetBeans**, hoặc **VS Code** — theo mục 4.1 & 4.2 của tài liệu gốc). |
| **Kiến thức chuyển tiếp (JUnit 4)** | Tùy chọn | Hiểu cơ bản `@Test`, `@Before`, `@Ignore`, `@FixMethodOrder`, `@RunWith`, `@Rule` nếu làm việc với hệ thống cũ cần chạy **JUnit Vintage** hoặc thực hiện di trú (Chương 3). |

> **Lưu ý về phiên bản Java (từ mục 1.2 tài liệu gốc):** JUnit 5 yêu cầu **Java 8 (hoặc cao hơn) tại runtime**. Tuy nhiên, bạn vẫn có thể sử dụng JUnit 5 để kiểm thử mã nguồn được biên dịch bằng các phiên bản JDK cũ hơn.

---

## 2. Các khái niệm quan trọng và định nghĩa chính xác

### 2.1. Ba trụ cột tạo nên JUnit 5 *(Trực tiếp từ mục 1.1)*

Khác với các phiên bản JUnit trước đây (đóng gói thành một thư viện đơn khối), JUnit 5 được cấu thành từ nhiều mô-đun thuộc **ba dự án con (sub-projects)**:

$$\text{JUnit 5} = \text{JUnit Platform} + \text{JUnit Jupiter} + \text{JUnit Vintage}$$

| Phân hệ | Định nghĩa chính xác theo tài liệu gốc | Thành phần nổi bật |
| :--- | :--- | :--- |
| **JUnit Platform** | Nền tảng cốt lõi để khởi chạy các framework kiểm thử (*launching testing frameworks*) trên JVM. | Định nghĩa **`TestEngine` API** (cho phép xây dựng framework test chạy trên Platform); cung cấp **Console Launcher** (chạy từ dòng lệnh) và **JUnit Platform Suite Engine** (chạy custom test suite gồm một hoặc nhiều engine). Hỗ trợ hạng nhất (*first-class support*) trên IntelliJ IDEA, Eclipse, NetBeans, VS Code, Gradle, Maven, Ant. |
| **JUnit Jupiter** | Sự kết hợp giữa **mô hình lập trình (*programming model*)** và **mô hình mở rộng (*extension model*)** để viết test và extension trong JUnit 5. | Cung cấp một **`TestEngine`** để chạy các bài kiểm thử dựa trên Jupiter trên JUnit Platform. API cốt lõi nằm ở gói `org.junit.jupiter.api` (mô-đun `junit-jupiter-api`). |
| **JUnit Vintage** | Phân hệ tương thích ngược cho phép chạy các bài kiểm thử cũ dựa trên **JUnit 3 và JUnit 4** trên JUnit Platform. | Cung cấp một **`TestEngine`** dành cho JUnit 3/4. **Yêu cầu bắt buộc:** phải có **JUnit 4.12 trở lên** trên classpath hoặc module path. |

### 2.2. Các khái niệm cốt lõi trong viết kiểm thử (Chương 2)

#### A. Từ phần hiển thị trực tiếp của trang gốc (Mục 2 & 2.1)

- **Test Class (Lớp kiểm thử):** Trong JUnit Jupiter, lớp kiểm thử **không cần** khai báo `public` (có thể là package-private như `class MyFirstJUnitJupiterTests`), giúp mã kiểm thử gọn gàng hơn JUnit 4. Miễn là không phải `private`, và là top-level class, `static` member class, hoặc `@Nested` class có ít nhất một phương thức test.
- **Test Method (Phương thức kiểm thử):** Phương thức được đánh dấu trực tiếp hoặc meta-annotated với `@Test`, `@RepeatedTest`, `@ParameterizedTest`, `@TestFactory`, hoặc `@TestTemplate`. Không cần `public`, không được `private` hoặc `static`, và phải trả về `void` (ngoại trừ `@TestFactory`).
- **Meta-Annotation & Composed Annotation (Mục 2.1.1):** JUnit Jupiter cho phép dùng các annotation có sẵn làm meta-annotation để tạo ra annotation tùy chỉnh (composed annotation) — ví dụ tạo `@FastTest` kết hợp `@Tag("fast")` và `@Test`.
- **Tính kế thừa của Annotation (Annotation Inheritance):** Trong bảng 2.1 của tài liệu gốc, cần đặc biệt nhớ sự khác biệt:
  - Các annotation **được kế thừa** (như `@Test`, `@BeforeEach`, `@ParameterizedTest`, `@RepeatedTest`, `@TestFactory`, `@TestTemplate` — trừ khi phương thức bị override; hoặc `@TestClassOrder`, `@TestMethodOrder`, `@TestInstance`, `@DisplayNameGeneration`).
  - Riêng **`@DisplayName` KHÔNG được kế thừa**.

#### B. Các khái niệm bổ sung sư phạm (tương ứng các mục bị cắt trong TOC, gồm `#writing-tests-assertions`)

- **Assertions (`org.junit.jupiter.api.Assertions`) `[Bổ sung sư phạm – mục 2.5]`:** Tập hợp các phương thức tĩnh (`static`) dùng để khẳng định điều kiện đúng/sai hoặc so sánh kết quả thực tế với kết quả kỳ vọng. Khi thất bại, Assertion ném ra `AssertionFailedError` (một lớp con của `AssertionError`), làm bài test mang trạng thái **FAILED**.
  - *Grouped Assertions (`assertAll`):* Thực thi toàn bộ các executable assertions trong nhóm và báo cáo **tất cả** lỗi cùng lúc qua `MultipleFailuresError`.
  - *Exception Assertions (`assertThrows`, `assertThrowsExactly`, `assertDoesNotThrow`):* Xác minh một đoạn code có ném đúng kiểu ngoại lệ kỳ vọng hay không ném ngoại lệ nào.
  - *Timeout Assertions (`assertTimeout`, `assertTimeoutPreemptively`):* Kiểm tra thời gian thực thi không vượt ngưỡng quy định.
- **Assumptions (`org.junit.jupiter.api.Assumptions`) `[Bổ sung sư phạm – mục 2.6]`:** Các điều kiện tiên quyết tại runtime (ví dụ chỉ chạy test khi đang ở môi trường CI hoặc OS Linux). Nếu assumption sai, bài test bị **ABORTED (Skipped)** — *không bị tính là FAILED* — bằng ngoại lệ `TestAbortedException`.
- **Test Instance Lifecycle (`@TestInstance`) `[Bổ sung sư phạm – mục 2.12]`:**
  - `Lifecycle.PER_METHOD` (*mặc định*): Tạo một instance **mới** của test class cho *mỗi* test method để đảm bảo cô lập tuyệt đối trạng thái.
  - `Lifecycle.PER_CLASS`: Chỉ tạo **một** instance duy nhất cho toàn bộ test class; cho phép `@BeforeAll` và `@AfterAll` không cần khai báo `static`, đồng thời cho phép chia sẻ trạng thái (cẩn trọng khi dùng).
- **Dynamic Test (`@TestFactory`) `[Bổ sung sư phạm – mục 2.19]`:** Khác với `@Test` (khai báo tĩnh lúc compile-time), `@TestFactory` sinh ra các bài kiểm thử `DynamicTest` tại runtime. Lưu ý: `@BeforeEach` / `@AfterEach` chỉ chạy cho phương thức factory, **không** chạy quanh từng `DynamicTest` đơn lẻ.
- **Test Template (`@TestTemplate`) `[Trực tiếp định nghĩa bảng 2.1]`:** Khuôn mẫu test được thiết kế để gọi nhiều lần dựa trên số lượng *invocation contexts* do các provider đã đăng ký trả về (cơ sở kỹ thuật của `@RepeatedTest` và `@ParameterizedTest`).
- **Extension Model (`org.junit.jupiter.api.extension`) `[Bổ sung sư phạm – Chương 5]`:** Mô hình mở rộng thống nhất của JUnit 5, thay thế cho hai cơ chế tách biệt `@RunWith` (Runner) và `@Rule` / `@ClassRule` của JUnit 4. Một lớp kiểm thử có thể gắn **nhiều extension** thông qua `@ExtendWith`, `@RegisterExtension` hoặc tự động đăng ký (*ServiceLoader*).
- **Trạng thái API (`@API`) `[Bổ sung sư phạm – mục 7.1–7.4]`:** JUnit sử dụng annotation `@API(status = ...)` để đánh dấu mức độ ổn định của từng API: `INTERNAL` (nội bộ), `DEPRECATED` (ngưng dùng), `EXPERIMENTAL` (thử nghiệm, có thể đổi), `MAINTAINED` (ổn định tương thích ngược trong cùng bản minor/major), `STABLE` (cam kết tương thích ngược lâu dài).

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Cơ chế phát hiện và chạy test trên JUnit Platform

Khi bạn nhấn "Run Tests" trong IntelliJ IDEA, gõ `mvn test`, `gradle test`, hoặc chạy `Console Launcher`, quy trình diễn ra qua **5 bước tuần tự**:

1. **Khởi tạo Launcher (Launcher Initialization):** Build tool hoặc IDE tương tác với **JUnit Platform Launcher API** (`LauncherFactory.openSession()`). Launcher quét classpath/module path để phát hiện các `TestEngine` thông qua cơ chế `java.util.ServiceLoader` (thường gồm `junit-jupiter-engine`, `junit-vintage-engine`, `junit-platform-suite-engine`).
2. **Tạo yêu cầu phát hiện (Discovery Request):** Launcher đóng gói các **Discovery Selectors** (chọn theo package, class, method, classpath root, file...) cùng các **Filters** (ví dụ lọc theo tên class hoặc tag expression như `fast & !slow` — mục 4.5 & 4.7) và **Configuration Parameters** (mục 4.6).
3. **Phát hiện kiểm thử (Test Discovery Phase):** Mỗi `TestEngine` nhận request và quét mã nguồn để xây dựng cây phân cấp `TestDescriptor` (Engine → Class → Nested Class → Method). Sau đó các `PostDiscoveryFilter` có thể lọc lại cây này lần nữa.
4. **Thực thi kiểm thử (Execution Phase):** Launcher kích hoạt từng `TestEngine` thực thi cây `TestDescriptor`. Engine chạy các test, quản lý callback, extension, parallel execution (nếu bật ở mục 2.21), và bắt kết quả pass/fail/abort.
5. **Báo cáo & Quan sát (Reporting Phase):** Suốt quá trình chạy, các `TestExecutionListener` nhận sự kiện (started, finished, skipped, failed) để hiển thị cây kết quả xanh/đỏ trên IDE, xuất console, hoặc ghi báo cáo XML (**Legacy XML** hoặc **Open Test Reporting XML** — mục 6.1).

### 3.2. Vòng đời thực thi một Test Class trong JUnit Jupiter *(Mặc định: `PER_METHOD`)*

Giả sử lớp `CalculatorTest` có 2 phương thức kiểm thử `testAdd()` và `testDivide()`:

1. **Bước 1 – Chạy `@BeforeAll` (1 lần duy nhất):** Phải là `static` (với `PER_METHOD`). Thường dùng để khởi tạo tài nguyên nặng dùng chung (kết nối DB test, container, đọc file cấu hình tĩnh).
2. **Bước 2 – Chuẩn bị Test 1:**
   - Khởi tạo **instance #1** của `CalculatorTest`.
   - Tiêm phụ thuộc constructor/method nếu có (Parameter Resolution – mục 2.14 & 5.8).
   - Chạy **`@BeforeEach`** trên instance #1 (tạo đối tượng `Calculator` mới, reset dữ liệu).
3. **Bước 3 – Thực thi `testAdd()`:** Chạy logic kiểm tra và gọi các `Assertions`. Ghi nhận kết quả (`PASSED` / `FAILED` / `ABORTED`).
4. **Bước 4 – Dọn dẹp Test 1:** Chạy **`@AfterEach`** trên instance #1 (ngay cả khi `testAdd()` bị failed hoặc ném exception — tương tự khối `finally`!).
5. **Bước 5 – Lặp lại cho Test 2 (Cô lập hoàn toàn):** Khởi tạo **instance #2** hoàn toàn mới (mọi biến instance không bị ảnh hưởng bởi `testAdd()`) → chạy `@BeforeEach` → chạy `testDivide()` → chạy `@AfterEach`.
6. **Bước 6 – Chạy `@AfterAll` (1 lần duy nhất):** Đóng/giải phóng tài nguyên nặng đã mở ở bước 1.

> **Cơ chế Wrapping của Extensions (Mục 5.16 trong TOC):** Nếu có extension tham gia, các callback sẽ bọc (*wrap*) mã người dùng theo mô hình đồng tâm: `BeforeAllCallback` → `@BeforeAll` → `BeforeEachCallback` → `@BeforeEach` → `BeforeTestExecutionCallback` → **`@Test`** → `AfterTestExecutionCallback` → `@AfterEach` → `AfterEachCallback` → `@AfterAll` → `AfterAllCallback`.

### 3.3. Nguyên lý xử lý của Assertions, Assumptions và Exceptions

- **Khi assertion thỏa mãn:** Không có gì xảy ra, luồng thực thi tiếp tục sang dòng kế tiếp. Nếu kết thúc phương thức mà không có exception nào thoát ra → **PASSED**.
- **Khi assertion đơn thất bại (ví dụ `assertEquals(2, 3)`):** Ném ngay `AssertionFailedError` (chứa `expected`, `actual`, `message`). Các dòng assertion phía dưới **không** được chạy nữa → **FAILED**.
- **Khi dùng `assertAll(...)`:** JUnit chạy *từng* lambda bên trong bất chấp lỗi giữa chừng, gom mọi lỗi vào một danh sách; sau khi chạy xong tất cả, nếu danh sách không rỗng → ném `MultipleFailuresError` hiển thị trọn vẹn mọi chỗ sai.
- **Cơ chế Lazy Message (`() -> "Chi tiết: " + compute()`):** Tham số thông điệp dạng `Supplier<String>` chỉ được gọi **khi assertion thất bại**. Khi test pass, chuỗi thông điệp không hề được cấp phát hay tính toán.
- **Khi assumption thất bại (`assumeTrue(false)`):** Ném `TestAbortedException`. JUnit Platform bắt ngoại lệ này và đánh dấu test là **ABORTED / SKIPPED** thay vì **FAILED** (rất hữu ích cho môi trường không phù hợp).
- **Khi có ngoại lệ không bắt (Uncaught Exception):** Bất kỳ `Throwable` nào thoát khỏi test method (không phải `AssertionError` hay `TestAbortedException`) sẽ làm test kết thúc với trạng thái **FAILED (Error)** kèm stack trace (có hỗ trợ *Stack Trace Pruning* ở mục 4.10).

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Sơ đồ kiến trúc tổng thể JUnit 5

```mermaid
flowchart TB
    subgraph Tools["Công cụ phát triển & Build Tools"]
        IDE["IDE Support<br/>(IntelliJ, Eclipse, NetBeans, VS Code)"]
        Build["Build Tools<br/>(Gradle, Maven, Ant, Spring Boot)"]
        CLI["Console Launcher"]
    end

    subgraph Platform["JUnit Platform"]
        Launcher["Launcher API & Discovery/Filter"]
        TEAPI["TestEngine API"]
        Reports["Reporting<br/>(Legacy XML / Open Test Reporting)"]
    end

    subgraph Engines["Các TestEngine triển khai"]
        Jupiter["JUnit Jupiter Engine<br/>(Programming + Extension Model)"]
        Vintage["JUnit Vintage Engine<br/>(Yêu cầu JUnit 4.12+)"]
        Suite["JUnit Platform Suite Engine<br/>(@Suite)"]
        Custom["Custom / 3rd-party Engines<br/>(jqwik, Spock 2, ...)"]
    end

    subgraph Tests["Mã kiểm thử người dùng"]
        T5["JUnit 5 Tests<br/>(org.junit.jupiter.api)"]
        T4["JUnit 3 / 4 Tests<br/>(org.junit / junit.framework)"]
    end

    IDE --> Launcher
    Build --> Launcher
    CLI --> Launcher
    Launcher --> TEAPI
    Launcher --> Reports
    TEAPI --> Jupiter
    TEAPI --> Vintage
    TEAPI --> Suite
    TEAPI --> Custom
    Jupiter --> T5
    Vintage --> T4
```

**Bản vẽ ASCII tương đương (hiển thị ổn định ở mọi trình đọc Markdown):**

```text
+-----------------------------------------------------------------------+
|  IDE (IntelliJ, Eclipse, NetBeans, VS Code) | Gradle/Maven/Ant | CLI  |
+-----------------------------------+-----------------------------------+
                                    |
                                    v
+-----------------------------------------------------------------------+
|                           JUnit Platform                              |
|        [ Launcher API | Discovery Selectors | Filters | Reports ]     |
|                          [ TestEngine API ]                           |
+--------------+---------------------+-------------------+--------------+
               |                     |                   |
               v                     v                   v
     +-------------------+  +-----------------+  +---------------+
     |   JUnit Jupiter   |  |  JUnit Vintage  |  |  Suite /      |
     | (Programming +    |  | (JUnit 3 & 4;   |  |  Custom       |
     |  Extension Model) |  |  cần >= 4.12)   |  |  TestEngines  |
     +---------+---------+  +--------+--------+  +-------+-------+
               |                     |                   |
               v                     v                   v
        JUnit 5 Tests         JUnit 3/4 Tests      Custom Tests
```

### 4.2. Sơ đồ vòng đời thực thi (`PER_METHOD`) và Wrapping Callback

```mermaid
sequenceDiagram
    participant E as Jupiter TestEngine
    participant Ext as Extensions
    participant TC as Test Class Instance

    E->>Ext: BeforeAllCallback.beforeAll()
    E->>TC: @BeforeAll (static)
    loop Mỗi phương thức @Test
        E->>TC: new TestClass() (Constructor DI)
        E->>Ext: TestInstancePostProcessor
        E->>Ext: BeforeEachCallback.beforeEach()
        E->>TC: @BeforeEach
        E->>Ext: BeforeTestExecutionCallback
        E->>TC: @Test (Assertions / Assumptions)
        E->>Ext: AfterTestExecutionCallback
        E->>TC: @AfterEach (luôn chạy cả khi fail)
        E->>Ext: AfterEachCallback.afterEach()
    end
    E->>TC: @AfterAll (static)
    E->>Ext: AfterAllCallback.afterAll()
```

### 4.3. Thuật toán / Quy trình giả mã (Pseudocode) cốt lõi

#### A. Pipeline thực thi kiểm thử trên JUnit Platform

```text
FUNCTION runTestSuite(selectors, filters, configParams):
    session = LauncherFactory.openSession()
    engines = ServiceLoader.load(TestEngine.class)
    request = buildDiscoveryRequest(selectors, filters, configParams)

    testPlan = {}
    FOR EACH engine IN engines:
        rootDescriptor = engine.discover(request, uniqueId)
        filteredTree = applyPostDiscoveryFilters(rootDescriptor, filters)
        testPlan.add(engine, filteredTree)

    listener = attachExecutionListeners(IDE/Console/XMLReporter)
    listener.testPlanExecutionStarted(testPlan)

    FOR EACH (engine, descriptorTree) IN testPlan:
        engine.execute(ExecutionRequest(descriptorTree, listener, configParams))

    listener.testPlanExecutionFinished(testPlan)
    session.close()
```

#### B. Logic đánh giá `assertAll` và `assertThrows`

```text
FUNCTION assertAll(heading, executables):
    failures = []
    FOR EACH exec IN executables:
        TRY:
            exec.execute()
        CATCH Throwable t:
            failures.append(t)
    IF failures is NOT empty:
        THROW MultipleFailuresError(heading, failures)

FUNCTION assertThrows(expectedType, executable):
    TRY:
        executable.execute()
    CATCH Throwable actualException:
        IF expectedType.isInstance(actualException):
            RETURN actualException      // Cho phép kiểm tra tiếp message/cause
        ELSE:
            THROW AssertionFailedError("Unexpected exception type thrown",
                                       expectedType, actualException.class)
    THROW AssertionFailedError("Expected " + expectedType + " to be thrown, but nothing was thrown")
```

### 4.4. Các bảng tổng hợp quan trọng

#### Bảng 1: Core Annotations trong `org.junit.jupiter.api` *(Trực tiếp từ Bảng 2.1 trang gốc)*

| Annotation | Mô tả chính xác theo tài liệu gốc | Có kế thừa? | Tương đương JUnit 4 |
| :--- | :--- | :---: | :--- |
| `@Test` | Đánh dấu phương thức kiểm thử. **Không** có thuộc tính (khác JUnit 4), vì extension xử lý qua annotation riêng. | Có *(trừ khi override)* | `@Test` *(có thuộc tính)* |
| `@ParameterizedTest` | Đánh dấu phương thức kiểm thử tham số hóa (mục 2.17). | Có *(trừ khi override)* | `@RunWith(Parameterized.class)` |
| `@RepeatedTest` | Đánh dấu template cho bài test lặp lại nhiều lần (mục 2.16). | Có *(trừ khi override)* | Không có sẵn |
| `@TestFactory` | Đánh dấu factory sinh ra các **dynamic tests** tại runtime (mục 2.19). | Có *(trừ khi override)* | Không có sẵn |
| `@TestTemplate` | Template test gọi nhiều lần theo số lượng invocation context từ provider (mục 2.18). | Có *(trừ khi override)* | Không có sẵn |
| `@TestClassOrder` | Cấu hình thứ tự chạy các lớp `@Nested` bên trong lớp hiện tại (mục 2.11.2). | Có | Không có sẵn |
| `@TestMethodOrder` | Cấu hình thứ tự chạy các test method trong lớp (mục 2.11.1). | Có | `@FixMethodOrder` |
| `@TestInstance` | Cấu hình vòng đời instance (`PER_METHOD` / `PER_CLASS`) (mục 2.12). | Có | Không có sẵn |
| `@DisplayName` | Khai báo tên hiển thị tùy chỉnh cho lớp hoặc phương thức test (mục 2.4). | **Không** | Không có sẵn |
| `@DisplayNameGeneration` | Khai báo bộ sinh tên hiển thị tự động cho lớp test (mục 2.4.1). | Có | Không có sẵn |
| `@BeforeEach` | Chạy **trước mỗi** `@Test`, `@RepeatedTest`, `@ParameterizedTest`, hoặc `@TestFactory`. | Có *(trừ khi override)* | `@Before` |

#### Bảng 2: Các Annotation vòng đời và bổ trợ thường dùng *(`[Bổ sung sư phạm]` – phần sau `@BeforeEach` bị cắt)*

| Annotation | Vai trò chính | Lưu ý quan trọng | Tương đương JUnit 4 |
| :--- | :--- | :--- | :--- |
| `@AfterEach` | Chạy **sau mỗi** phương thức kiểm thử. | Luôn chạy dù test fail/error để dọn tài nguyên. | `@After` |
| `@BeforeAll` | Chạy **một lần** trước toàn bộ test trong lớp. | Phải là `static` khi dùng `PER_METHOD`. | `@BeforeClass` |
| `@AfterAll` | Chạy **một lần** sau khi toàn bộ test kết thúc. | Phải là `static` khi dùng `PER_METHOD`. | `@AfterClass` |
| `@Disabled` | Tạm vô hiệu hóa lớp hoặc phương thức test (mục 2.8). | Nên kèm chuỗi lý do rõ ràng, tránh bỏ quên test lỗi. | `@Ignore` |
| `@Nested` | Gom nhóm test theo ngữ cảnh hành vi bằng inner class (không `static`). | Tạo báo cáo dạng cây dễ đọc theo BDD (*Given/When/Then*). | `Enclosed` Runner |
| `@Tag` | Gắn nhãn (ví dụ `"fast"`, `"integration"`) để lọc khi chạy. | Hỗ trợ biểu thức logic: `fast & !slow`. | `@Category` |
| `@Timeout` | Thiết lập thời gian tối đa cho test/lifecycle method (mục 2.20). | Có 2 chế độ thread mode (`SAME_THREAD` / `SEPARATE_THREAD`). | `@Test(timeout=...)` / Rule |
| `@TempDir` | Extension dựng sẵn tạo thư mục tạm tự dọn sau test (mục 2.22.1). | Thay thế `TemporaryFolder` Rule. | `@Rule TemporaryFolder` |

#### Bảng 3: Các phương thức Assertions trọng tâm *(Ghi chú chuyên sâu cho `#writing-tests-assertions` – `[Bổ sung sư phạm]`)*

| Phương thức (`Assertions.*`) | Mục đích sử dụng | Lưu ý chuyên môn |
| :--- | :--- | :--- |
| `assertEquals(expected, actual [, msg])` | So sánh bằng nhau (dùng `equals()`). | **Luôn đặt `expected` trước, `actual` sau.** Hỗ trợ `delta` cho số thực `double`/`float`. |
| `assertNotEquals(unexpected, actual)` | Khẳng định hai giá trị khác nhau. | Hữu ích khi test ID sinh ngẫu nhiên hoặc sau cập nhật. |
| `assertTrue(cond)` / `assertFalse(cond)` | Kiểm tra biểu thức boolean. | Nên kèm message mô tả rõ điều kiện mong đợi. |
| `assertNull(obj)` / `assertNotNull(obj)` | Kiểm tra tham chiếu có `null` hay không. | Rõ nghĩa hơn `assertEquals(null, obj)`. |
| `assertSame(exp, act)` / `assertNotSame(...)` | So sánh tham chiếu (`==`), cùng trỏ 1 object. | **Không** dùng thay cho `assertEquals` với `String` hoặc `Integer`. |
| `assertArrayEquals(exp[], act[])` | So sánh từng phần tử của hai mảng. | `assertEquals` trên mảng chỉ so sánh địa chỉ tham chiếu! |
| `assertIterableEquals(exp, act)` | So sánh 2 `Iterable` theo thứ tự và phần tử sâu. | Hỗ trợ tốt cho `List`, `Queue`, v.v. |
| `assertAll(heading, executables...)` | Gom nhiều assertions chạy hết trước khi báo lỗi. | Tránh bị "mù lỗi thứ 2, 3" khi lỗi thứ 1 fail sớm. |
| `assertThrows(Class<T>, executable)` | Bắt ngoại lệ đúng kiểu **hoặc lớp con**. | Trả về đối tượng ngoại lệ `T` để assert tiếp message/cause. |
| `assertThrowsExactly(Class<T>, executable)` | Bắt ngoại lệ **đúng chính xác kiểu** (không nhận lớp con). | Strict hơn `assertThrows` (xuất hiện từ JUnit 5.8). |
| `assertDoesNotThrow(executable)` | Khẳng định code chạy không ném ngoại lệ nào. | Có thể trả về giá trị nếu truyền `ThrowingSupplier`. |
| `assertTimeout(Duration, executable)` | Chạy xong trên cùng thread rồi kiểm tra thời gian. | An toàn với `ThreadLocal` / Spring transaction nhưng không ngắt sớm nếu bị treo vô hạn. |
| `assertTimeoutPreemptively(Duration, exec)` | Chạy trên thread khác và **ngắt ngay** khi quá hạn. | Cẩn thận: **không** chia sẻ `ThreadLocal` (có thể làm hỏng cơ chế rollback transaction). |

#### Bảng 4: Nguồn dữ liệu cho `@ParameterizedTest` *(Theo mục 2.17.3 TOC của JUnit 5.11.4)*

| Annotation nguồn | Mô tả & Trường hợp dùng |
| :--- | :--- |
| `@ValueSource` | Cung cấp mảng giá trị đơn (nguyên thủy, `String`, `Class`). |
| `@NullSource` / `@EmptySource` / `@NullAndEmptySource` | Truyền giá trị `null`, rỗng (`""`, `[]`), hoặc cả hai — rất tốt để test biên (*edge cases*). |
| `@EnumSource` | Lặp qua các hằng số của một `enum` (có thể lọc bằng `names` / `mode`). |
| `@MethodSource` | Gọi phương thức factory trả về `Stream<Arguments>` hoặc collection — linh hoạt nhất. |
| `@FieldSource` | *(Mới từ JUnit 5.11)* Tham chiếu trực tiếp tới trường (`static` field) chứa `Collection`/`Iterable`/array/`Supplier` dữ liệu test! |
| `@CsvSource` | Truyền nhiều bộ tham số dạng dòng CSV ngay trong code test. |
| `@CsvFileSource` | Đọc dữ liệu kiểm thử từ file `.csv` trong `src/test/resources`. |
| `@ArgumentsSource` | Tự cài đặt provider tùy biến triển khai `ArgumentsProvider`. |

#### Bảng 5: Bản đồ tổng thể 10 chương của JUnit 5.11.4 User Guide *(Trực tiếp từ TOC trang gốc)*

| Chương | Tên chương | Trọng tâm chính cần chú ý |
| :---: | :--- | :--- |
| **1** | **Overview** | Kiến trúc Platform/Jupiter/Vintage, Java 8+, link `junit5-samples`. |
| **2** | **Writing Tests** | Annotations, Display Names, Assertions, Assumptions, Exceptions, Conditions, Tags, Order, Lifecycle, Nested, DI, Repeated, Parameterized, Dynamic, Timeouts, Parallel, `@TempDir`/`@AutoClose`. |
| **3** | **Migrating from JUnit 4** | Chạy JUnit 4 trên Vintage, mẹo di trú, hỗ trợ hạn chế Rule & `@Ignore`, thứ tự tham số message lỗi. |
| **4** | **Running Tests** | IDE, Gradle/Maven/Ant/Spring Boot, Console Launcher, Discovery Selectors, Configuration Parameters, Tags, Listeners/JFR, Stack Trace Pruning. |
| **5** | **Extension Model** | Đăng ký Extension (Declarative/Programmatic/Auto), Callbacks, Parameter Resolution, Exception Handling, Invocation Interception, Store/State, Execution Order. |
| **6** | **Advanced Topics** | XML Reporting (Legacy & Open Test Reporting), Suite Engine (`@Suite`), Engine Test Kit, Launcher API, Custom Test Engines. |
| **7** | **API Evolution** | Chính sách versioning, `@API` status (Experimental/Deprecated/Stable). |
| **8–9** | **Contributors & Release Notes** | Đội ngũ đóng góp và lịch sử thay đổi các phiên bản. |
| **10** | **Appendix** | Reproducible Builds, Dependency Metadata (Platform/Jupiter/Vintage/BOM), Dependency Diagram. |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### Ví dụ 1: Test Case đầu tiên *(Nguyên văn từ mục 2 – Writing Tests trên trang gốc)*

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
- `import static org.junit.jupiter.api.Assertions.assertEquals;`: Import tĩnh để gọi thẳng `assertEquals(...)` mà không cần tiền tố `Assertions.`.
- `class MyFirstJUnitJupiterTests`: Không cần từ khóa `public` (mặc định package-private). Điều này tuân thủ triết lý tối giản của JUnit Jupiter.
- `private final Calculator calculator = new Calculator();`: Đối tượng được kiểm thử (*SUT – System Under Test*). Với vòng đời mặc định `PER_METHOD`, mỗi test method sẽ nhận một `calculator` mới sạch.
- `@Test void addition()`: Phương thức kiểm thử không `public`, trả về `void`. **Lưu ý:** import `@Test` từ `org.junit.jupiter.api.Test` (không phải `org.junit.Test`).
- `assertEquals(2, calculator.add(1, 1));`: Tham số 1 là **giá trị kỳ vọng (`2`)**, tham số 2 là **giá trị thực tế** do `calculator.add(1, 1)` trả về.

**Kết quả mong đợi (khi `Calculator.add(a, b)` trả về `a + b`):**

```text
✔ MyFirstJUnitJupiterTests
  └─ ✔ addition()

Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
```

---

### Ví dụ 2: Trọng tâm Assertions, Grouped Assertions & Exceptions *(`[Bổ sung sư phạm]` cho `#writing-tests-assertions`)*

```java
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BankAccountAssertionsTest {

    record Account(String owner, double balance) {} // Java 16+; trên Java 8–15 dùng class thường

    static double withdraw(double balance, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền rút phải lớn hơn 0");
        }
        if (amount > balance) {
            throw new IllegalStateException("Số dư không đủ");
        }
        return balance - amount;
    }

    @Test
    @DisplayName("Kiểm tra nhóm thuộc tính tài khoản bằng assertAll")
    void groupedAssertions() {
        Account acc = new Account("Minh", 1_000_000.0);

        assertAll("Thông tin tài khoản",
            () -> assertNotNull(acc, "Tài khoản không được null"),
            () -> assertEquals("Minh", acc.owner(), () -> "Sai tên chủ tài khoản"),
            () -> assertEquals(1_000_000.0, acc.balance(), 0.001,
                    () -> "Sai số dư kỳ vọng của " + acc.owner())
        );
    }

    @Test
    @DisplayName("Kiểm tra ngoại lệ chính xác khi rút số tiền âm")
    void withdrawNegativeAmountThrows() {
        IllegalArgumentException ex = assertThrowsExactly(
            IllegalArgumentException.class,
            () -> withdraw(500_000, -10_000),
            "Phải ném đúng IllegalArgumentException khi rút số âm"
        );
        assertTrue(ex.getMessage().contains("lớn hơn 0"));
    }

    @Test
    @DisplayName("Rút tiền hợp lệ không ném ngoại lệ và hoàn thành nhanh")
    void withdrawValidWithinTimeout() {
        double remaining = assertDoesNotThrow(() -> withdraw(500_000, 200_000));
        assertEquals(300_000, remaining, 0.001);

        assertTimeout(Duration.ofMillis(100), () -> withdraw(500_000, 100_000));
    }
}
```

**Giải thích từng phần:**
- `assertAll(...)`: Cả 3 lambda bên trong đều được đánh giá. Nếu `owner()` và `balance()` đều sai, JUnit vẫn báo **cả 2 lỗi** cùng lúc thay vì dừng lại ở lỗi đầu.
- `() -> "Sai số dư..."`: Lazy message — biểu thức nối chuỗi chỉ được thực thi nếu assertion thất bại.
- `assertThrowsExactly(IllegalArgumentException.class, ...)`: Bắt đúng kiểu `IllegalArgumentException` (nếu code ném lớp con thì test sẽ fail!). Giá trị trả về `ex` được dùng để assert tiếp nội dung message.
- `assertDoesNotThrow(...)`: Đảm bảo gọi hàm hợp lệ không phát sinh bất kỳ lỗi nào đồng thời trả về luôn giá trị `remaining`.
- `assertTimeout(Duration.ofMillis(100), ...)`: Kiểm tra thời gian chạy không vượt 100ms trên cùng thread.

**Kết quả mong đợi (tất cả Pass):**

```text
✔ BankAccountAssertionsTest
  ├─ ✔ Kiểm tra nhóm thuộc tính tài khoản bằng assertAll
  ├─ ✔ Kiểm tra ngoại lệ chính xác khi rút số tiền âm
  └─ ✔ Rút tiền hợp lệ không ném ngoại lệ và hoàn thành nhanh

Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
```

**Minh họa output nếu 2 lambda trong `assertAll` cùng sai** (ví dụ `acc = new Account("Lan", 500_000)`):

```text
org.opentest4j.MultipleFailuresError: Thông tin tài khoản (2 failures)
    org.opentest4j.AssertionFailedError: Sai tên chủ tài khoản ==> expected: <Minh> but was: <Lan>
    org.opentest4j.AssertionFailedError: Sai số dư kỳ vọng của Lan ==> expected: <1000000.0> but was: <500000.0>
```

---

### Ví dụ 3: Minh họa Vòng đời Kiểm thử (`@BeforeAll`, `@BeforeEach`, `@AfterEach`, `@AfterAll`, `@Disabled`) *(`[Bổ sung sư phạm]`)*

```java
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

class LifecycleDemoTest {

    private int counter;

    @BeforeAll
    static void initAll() {
        System.out.println("1. @BeforeAll - Khởi tạo tài nguyên dùng chung");
    }

    @BeforeEach
    void initEach() {
        counter = 10;
        System.out.println("  2. @BeforeEach - Reset counter = " + counter + " | instance=" + this.hashCode());
    }

    @Test
    void incrementTest() {
        counter += 5;
        System.out.println("    3. @Test incrementTest -> counter = " + counter);
        assertEquals(15, counter);
    }

    @Test
    void decrementTest() {
        counter -= 3;
        System.out.println("    3. @Test decrementTest -> counter = " + counter);
        assertEquals(7, counter);
    }

    @Disabled("Chờ hoàn tất đặc tả tính năng nhân")
    @Test
    void multiplyTest() {
        // Sẽ không được thực thi
    }

    @AfterEach
    void tearDownEach() {
        System.out.println("  4. @AfterEach - Dọn dẹp sau test");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("5. @AfterAll - Đóng tài nguyên dùng chung");
    }
}
```

**Kết quả mong đợi trên Console** *(Lưu ý hai giá trị `hashCode()` khác nhau do `PER_METHOD` tạo 2 object riêng biệt; thứ tự `incrementTest` / `decrementTest` có thể thay đổi nếu không gắn `@TestMethodOrder`)*:

```text
1. @BeforeAll - Khởi tạo tài nguyên dùng chung
  2. @BeforeEach - Reset counter = 10 | instance=118352462
    3. @Test incrementTest -> counter = 15
  4. @AfterEach - Dọn dẹp sau test
  2. @BeforeEach - Reset counter = 10 | instance=1550089733
    3. @Test decrementTest -> counter = 7
  4. @AfterEach - Dọn dẹp sau test
5. @AfterAll - Đóng tài nguyên dùng chung

Tests run: 3, Failures: 0, Errors: 0, Skipped: 1
```

---

### Ví dụ 4: Kiểm thử tham số hóa (`@ParameterizedTest`), `@Nested` và `Assumptions` *(`[Bổ sung sư phạm]`)*

```java
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

@DisplayName("Kiểm thử tiện ích chuỗi")
class StringUtilsTest {

    @Nested
    @DisplayName("Khi kiểm tra độ dài và viết hoa")
    class FormattingTests {

        @ParameterizedTest(name = "\"{0}\" -> \"{1}\"")
        @CsvSource({
            "hello, HELLO",
            "junit5, JUNIT5",
            "' java ', ' JAVA '"
        })
        void toUpperCaseConversion(String input, String expected) {
            assertEquals(expected, input.toUpperCase());
        }

        @ParameterizedTest
        @NullAndEmptySource
        void blankOrNullCheck(String value) {
            boolean isEmptyOrNull = (value == null || value.isEmpty());
            assertTrue(isEmptyOrNull);
        }
    }

    @Test
    @DisplayName("Test chỉ chạy trên môi trường CI")
    void onlyOnCi() {
        assumeTrue("true".equals(System.getenv("CI")),
                () -> "Bỏ qua vì không chạy trên CI");
        // Mã kiểm thử chỉ dành cho CI...
    }
}
```

**Kết quả mong đợi (khi chạy local không có biến môi trường `CI=true`):**

```text
✔ Kiểm thử tiện ích chuỗi
  └─ ✔ Khi kiểm tra độ dài và viết hoa
       ├─ ✔ toUpperCaseConversion(String, String)
       │    ├─ ✔ "hello" -> "HELLO"
       │    ├─ ✔ "junit5" -> "JUNIT5"
       │    └─ ✔ " java " -> " JAVA "
       └─ ✔ blankOrNullCheck(String)
            ├─ ✔ [1] null
            └─ ✔ [2] ""
  └─ ⊘ Test chỉ chạy trên môi trường CI (Aborted: Bỏ qua vì không chạy trên CI)

Tests run: 6, Failures: 0, Errors: 0, Skipped: 1
```

---

### Ví dụ 5: Cấu hình Build chuẩn đồng bộ phiên bản 5.11.4 *(Maven & Gradle – theo mục 4.2 & 10.2.4 BOM)*

**Gradle (`build.gradle` – Groovy DSL):**

```groovy
plugins {
    id 'java'
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation platform('org.junit:junit-bom:5.11.4')
    testImplementation 'org.junit.jupiter:junit-jupiter'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}

test {
    useJUnitPlatform() // Bắt buộc để Gradle chạy qua JUnit Platform
}
```

**Maven (`pom.xml` – phần cấu hình liên quan):**

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.junit</groupId>
            <artifactId>junit-bom</artifactId>
            <version>5.11.4</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>

<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-surefire-plugin</artifactId>
            <version>3.2.5</version> <!-- Bản Surefire mới hỗ trợ đầy đủ JUnit 5 -->
        </plugin>
    </plugins>
</build>
```

> **Mẹo giảng viên:** Dùng `junit-bom` (Bill of Materials) đảm bảo mọi artifact `junit-jupiter-api`, `junit-jupiter-engine`, `junit-jupiter-params`, và `junit-platform-*` luôn khớp đúng phiên bản tương thích, tránh lỗi `NoSuchMethodError` hoặc `ClassNotFoundException` khó hiểu.

---

## 6. Các lỗi phổ biến và cách tránh

Dưới đây là các lỗi mà sinh viên và lập trình viên Java thực tế thường xuyên mắc phải nhất khi chuyển sang hoặc mới học JUnit 5:

| # | Lỗi phổ biến | Hậu quả | Cách tránh đúng chuẩn |
| :-: | :--- | :--- | :--- |
| **1** | **Đảo ngược tham số `assertEquals(actual, expected)`** | Khi fail, IDE/log in ngược (*expected: 5 but was: 4* trong khi thực tế ngược lại), gây mất thời gian debug. | Ghi nhớ quy tắc bất biến của JUnit: **`(expected, actual)`** — kỳ vọng trước, thực tế sau. *(Mẹo: AssertJ viết `assertThat(actual).isEqualTo(expected)` giúp khó nhầm hơn.)* |
| **2** | **Import nhầm JUnit 4 và JUnit 5** (`org.junit.Test` vs `org.junit.jupiter.api.Test`) | Annotation `@BeforeEach` không chạy cho `@Test` của JUnit 4, hoặc IDE không nhận diện test; dễ gặp lỗi không có thuộc tính `@Test(expected = ...)`. | Kiểm tra kỹ dòng `import`. Nếu dự án mới hoàn toàn, loại bỏ dependency JUnit 4/Vintage để tránh IDE gợi ý nhầm. |
| **3** | **Khai báo `@BeforeAll` / `@AfterAll` không phải `static`** | Ném `JUnitException: @BeforeAll method must be static unless the test instance lifecycle is per-class`. | Thêm `static` cho cả 2 phương thức, **hoặc** gắn `@TestInstance(Lifecycle.PER_CLASS)` trên class nếu thực sự cần truy cập biến instance. |
| **4** | **Đặt `@Test` trên phương thức `private` hoặc `static` hoặc có kiểu trả về khác `void`** | JUnit Jupiter bỏ qua (không chạy) phương thức đó kèm cảnh báo log. | Dùng **package-private** (không cần ghi `public`), không `static`, kiểu trả về `void` (riêng `@TestFactory` trả về collection/stream `DynamicNode`). |
| **5** | **Dùng `try-catch` thủ công để test exception mà quên `fail()`** | Nếu hàm không ném ngoại lệ, khối `catch` không chạy → **Test luôn Pass giả (False Positive)!** | Luôn dùng **`assertThrows()`** hoặc **`assertThrowsExactly()`** để đảm bảo chắc chắn ngoại lệ đã được ném ra. |
| **6** | **Chia sẻ biến `static` / mutable state giữa các test và phụ thuộc thứ tự chạy** | Test pass khi chạy lẻ nhưng fail ngẫu nhiên khi chạy cả suite hoặc chạy song song (flaky test). | Giữ mỗi test độc lập (*Isolated*), reset state trong `@BeforeEach`. Không dựa vào thứ tự mặc định của method. |
| **7** | **Nối chuỗi/tính toán trực tiếp trong failure message** (`assertEquals(a, b, buildHeavyLog())`) | Giảm hiệu năng bộ test vì `buildHeavyLog()` luôn chạy ngay cả khi 100% test pass. | Truyền **Lambda `() -> buildHeavyLog()`** để trì hoãn việc tạo chuỗi đến khi thực sự fail. |
| **8** | **Dùng `assertSame` thay vì `assertEquals` khi so sánh giá trị object** | Fail bất ngờ với `new String("abc")` hoặc `Integer` ngoài khoảng cache (`-128` đến `127`). | Dùng `assertEquals` cho so sánh giá trị logic; chỉ dùng `assertSame` khi cố ý xác minh hai biến trỏ cùng 1 vùng nhớ. |
| **9** | **Quên `useJUnitPlatform()` trong Gradle (hoặc Surefire cũ trong Maven)** | Lệnh build báo thành công nhưng hiển thị **`Tests run: 0`**, không chạy bài test nào. | Bổ sung `test { useJUnitPlatform() }` trong `build.gradle` và nâng `maven-surefire-plugin` lên bản hỗ trợ JUnit Platform. |
| **10** | **Lạm dụng `assertTimeoutPreemptively` trong test tích hợp (Spring / Transaction)** | Thread khác không kế thừa `ThreadLocal` (SecurityContext, Hibernate session, Transaction) → rollback không chạy, làm bẩn DB test! | Ưu tiên **`assertTimeout`** nếu mã kiểm thử cần `ThreadLocal` hoặc transaction của thread hiện tại. |
| **11** | **Dùng `assertEquals` cho mảng (`int[]`, `String[]`)** | Báo fail dù 2 mảng có nội dung giống hệt nhau (vì so sánh địa chỉ tham chiếu). | Dùng **`assertArrayEquals(expectedArray, actualArray)`**. |
| **12** | **Thiếu JUnit 4.12+ khi dùng JUnit Vintage** *(mục 1.1 trang gốc)* | Vintage engine không tương thích hoặc lỗi khi phát hiện test JUnit 3/4 cũ. | Đảm bảo version `junit:junit` tối thiểu là **4.12** khi chạy song song dự án di trú. |

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. JUnit 5 vs JUnit 4

| Tiêu chí | JUnit 4 | JUnit 5 (5.11.4) |
| :--- | :--- | :--- |
| **Kiến trúc** | Một file JAR đơn khối (`junit-4.x.jar`). | Mô-đun hóa: `Platform + Jupiter + Vintage`. |
| **Phiên bản Java tối thiểu** | Java 5. | **Java 8+** (tận dụng Lambda, Stream, Default Methods). |
| **Package cốt lõi** | `org.junit.*` | `org.junit.jupiter.api.*` |
| **Visibility của Test Class/Method** | Bắt buộc **`public`**. | **Package-private** (gọn hơn, không bắt buộc `public`). |
| **Annotation vòng đời** | `@BeforeClass`, `@AfterClass`, `@Before`, `@After`, `@Ignore`. | `@BeforeAll`, `@AfterAll`, `@BeforeEach`, `@AfterEach`, `@Disabled`. |
| **Thứ tự tham số thông điệp lỗi** | `assertEquals(message, expected, actual)` *(đứng đầu)*. | `assertEquals(expected, actual, message)` *(đứng cuối, hỗ trợ Lambda)*. |
| **Kiểm tra ngoại lệ** | `@Test(expected = ...)` hoặc `ExpectedException` Rule. | `assertThrows(...)` / `assertThrowsExactly(...)` (trả về đối tượng ngoại lệ). |
| **Grouped Assertions** | Không có sẵn. | Có sẵn `assertAll(...)`. |
| **Tên hiển thị báo cáo** | Không hỗ trợ. | `@DisplayName` & `@DisplayNameGeneration`. |
| **Mô hình mở rộng** | Tách biệt: `@RunWith` (tối đa 1 Runner) & `@Rule`. | **Thống nhất & linh hoạt:** Extension Model (`@ExtendWith`, gắn được nhiều extension). |
| **Parameterized / Dynamic Tests** | Khó dùng qua `@RunWith(Parameterized.class)`. | Tích hợp hạng nhất qua `junit-jupiter-params` (nhiều nguồn dữ liệu) & `@TestFactory`. |
| **Chạy lại test cũ** | Chạy trực tiếp. | Qua **JUnit Vintage** (yêu cầu JUnit ≥ 4.12). |

### 7.2. So sánh các thư viện Assertion *(Liên hệ mục 2.5.2 – Third-party Assertion Libraries)*

Tài liệu JUnit 5 chủ động khuyến khích sử dụng thêm thư viện assertion chuyên biệt nếu cần cú pháp dễ đọc hơn (đặc biệt khi test JSON/Collection/Object phức tạp):

| Thư viện | Ví dụ cú pháp kiểm tra `list` | Ưu điểm nổi bật | Hạn chế / Khi nào chọn |
| :--- | :--- | :--- | :--- |
| **JUnit Jupiter `Assertions`** | `assertEquals(2, list.size());`<br>`assertTrue(list.contains("a"));` | Có sẵn, nhẹ, zero extra dependency, có `assertAll`, `assertThrows`, `assertTimeout`. | Kém trôi chảy với chuỗi điều kiện phức tạp. **Phù hợp:** dự án nhỏ, bài học nền tảng, kết hợp với kiểm tra exception/timeout. |
| **AssertJ** *(Khuyên dùng cho dự án lớn)* | `assertThat(list).hasSize(2).contains("a");` | API kiểu **fluent** cực dễ đọc, IDE auto-complete mạnh, thông báo lỗi rất chi tiết, có `SoftAssertions`. | Thêm 1 dependency test. **Phù hợp:** hầu hết dự án Java / Spring Boot chuyên nghiệp. |
| **Hamcrest** | `assertThat(list, hasSize(2));` | Hệ thống Matcher tái sử dụng, từng rất phổ biến cùng JUnit 4. | Cú pháp lồng nhau khó đọc hơn AssertJ; IDE gợi ý kém hơn. **Phù hợp:** dự án cũ hoặc tích hợp với Mockito/Spring MockMvc cũ. |

### 7.3. JUnit 5 vs TestNG

| Tiêu chí | JUnit 5 | TestNG |
| :--- | :--- | :--- |
| **Hệ sinh thái & Mức độ phổ biến** | Chuẩn mặc định của cộng đồng Java, tích hợp sâu nhất với **Spring Boot**, IntelliJ, Maven/Gradle. | Phổ biến trong **QA Automation / Selenium** và một số hệ thống kiểm thử tích hợp lớn cũ. |
| **Cấu hình Test Suite** | `@Suite` (Suite Engine), Tag expressions, Launcher API. | Mạnh về cấu hình file `testng.xml` linh hoạt. |
| **Phụ thuộc giữa các test (`dependsOnMethods`)** | Không khuyến khích mặc định (ưu tiên cô lập từng unit test). | Hỗ trợ trực tiếp `dependsOnMethods`, `dependsOnGroups` (tiện cho E2E flow). |
| **Mô hình mở rộng** | Extension Model rất mạnh và hiện đại. | Listeners & Interceptors (`ITestListener`, `IHookable`). |
| **Khuyến nghị chọn** | **Unit test & Spring Boot / Backend microservices.** | Kịch bản E2E / UI Automation cần phụ thuộc bước tuần tự & XML suite sẵn có. |

### 7.4. So sánh các cơ chế viết test trong nội bộ JUnit Jupiter

| Cơ chế | Thời điểm sinh test | Số lần chạy | Dùng khi nào? |
| :--- | :--- | :---: | :--- |
| **`@Test`** | Compile-time (tĩnh) | 1 lần | Trường hợp kiểm thử đơn lẻ tiêu chuẩn. |
| **`@RepeatedTest(n)`** | Compile-time (tĩnh) | `n` lần giống nhau | Kiểm tra tính ổn định (phát hiện flaky test) hoặc chạy mô phỏng lặp. |
| **`@ParameterizedTest`** | Compile-time + data provider | 1 lần / bộ dữ liệu | Cùng 1 logic kiểm thử, chạy trên nhiều đầu vào & đầu ra kỳ vọng (giá trị biên, CSV, enum, `@FieldSource`). |
| **`@TestFactory`** | **Runtime (động)** | Tùy biến tại runtime | Sinh test động dựa trên dữ liệu đọc từ file/DB khi chương trình chạy. *(Chú ý: `@BeforeEach`/`@AfterEach` không chạy cho từng `DynamicTest`.)* |
| **`@TestTemplate`** | Provider điều khiển | N contexts | Dành cho tác giả thư viện/extension muốn xây dựng kiểu test tùy biến mới. |

---

## 8. Bài tập thực hành đề xuất & Tài liệu tham khảo

### 8.1. Lộ trình bài tập Lab tự luyện

1. **Lab 1 – Khởi động & Assertions:** Dựng dự án Maven/Gradle với `junit-bom:5.11.4`. Viết class `TemperatureConverter` (C ↔ F, kiểm tra dưới độ không tuyệt đối `-273.15°C` phải ném `IllegalArgumentException`) và viết test dùng `@DisplayName`, `assertEquals` (có `delta`), `assertAll`, và `assertThrowsExactly`.
2. **Lab 2 – Parameterized Tests & Lifecycle:** Viết class `PasswordValidator` kiểm tra độ mạnh mật khẩu. Áp dụng `@Nested`, `@ParameterizedTest` với `@CsvSource`, `@NullAndEmptySource`, và `@FieldSource` (tính năng JUnit 5.11) để kiểm thử ít nhất 10 trường hợp biên.
3. **Lab 3 – Tags & Lọc chạy kiểm thử:** Gắn `@Tag("fast")` cho unit test và `@Tag("slow")` cho bài test có độ trễ nhỏ; cấu hình Gradle/Maven chỉ chạy nhóm `fast` và đo kiểm thời gian bằng `assertTimeout`.

### 8.2. Câu hỏi tự kiểm tra nhanh (Review Checklist)

- [ ] Nêu chính xác 3 phân hệ của JUnit 5 và điều kiện phiên bản tối thiểu của JUnit Vintage?
- [ ] Vì sao `@DisplayName` khác với `@DisplayNameGeneration` về tính kế thừa?
- [ ] Khác biệt giữa **FAILED** (`AssertionFailedError`) và **ABORTED** (`TestAbortedException`) là gì?
- [ ] Khi nào `assertTimeout` an toàn hơn `assertTimeoutPreemptively`?
- [ ] Tại sao không nên viết `assertEquals(actual, expected)`?

### 8.3. Tài liệu tham khảo

- **Tài liệu gốc đã tóm tắt:** [JUnit 5 User Guide – Version 5.11.4](https://docs.junit.org/5.11.4/user-guide/#writing-tests-assertions) (mục lục Chương 1–10, tải bản PDF trực tiếp từ trang gốc).
- **Dự án mẫu chính thức (đề cập tại mục 1.4.3):** Kho lưu trữ `junit5-samples` trên GitHub (`junit5-jupiter-starter-gradle`, `junit5-jupiter-starter-gradle-kotlin`, `junit5-jupiter-starter-gradle-groovy`, `junit5-jupiter-starter-maven`, `junit5-jupiter-starter-ant`).
- **Kênh hỗ trợ cộng đồng (đề cập tại mục 1.3):** Stack Overflow (tag `junit5`) và cộng đồng Gitter của JUnit 5.

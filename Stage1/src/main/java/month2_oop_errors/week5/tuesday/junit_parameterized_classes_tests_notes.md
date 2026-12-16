# Ghi chú học tập: Parameterized Classes and Tests trong JUnit Jupiter 6.1.3

> **Nguồn chính:** [JUnit User Guide 6.1.3 --- Parameterized Classes and
> Tests](https://docs.junit.org/6.1.3/writing-tests/parameterized-classes-and-tests.html)\
> **Chủ đề:** kiểm thử tham số hóa trong Java với JUnit Jupiter.\
> **Lưu ý phiên bản:** `@ParameterizedClass` được tài liệu 6.1.3 đánh
> dấu là **tính năng thử nghiệm (experimental)**.

## 1. Mục tiêu học tập và kiến thức tiên quyết

### Sau bài này, người học có thể

-   Phân biệt kiểm thử tham số hóa ở cấp **phương thức** và cấp **lớp**.
-   Chọn nguồn dữ liệu phù hợp: `@ValueSource`, `@EnumSource`,
    `@MethodSource`, `@FieldSource`, `@CsvSource`, `@CsvFileSource`,
    `@ArgumentsSource`.
-   Truyền dữ liệu vào test bằng tham số phương thức, constructor hoặc
    field.
-   Hiểu chuyển đổi/ghép nhóm tham số, đặt tên lần chạy, vòng đời và
    cách đọc kết quả.
-   Viết test dễ bảo trì, có thông báo lỗi và tên lần chạy rõ ràng.

### Kiến thức tiên quyết

-   Java cơ bản: class, method, constructor, record, enum, generic và
    Stream.
-   Unit testing: arrange--act--assert, assertion và test độc lập.
-   JUnit Jupiter: `@Test`, `@BeforeEach`, `@AfterEach`, `@BeforeAll`.
-   Maven hoặc Gradle và cách thêm dependency.

**Thiết lập:** cần dependency `org.junit.jupiter:junit-jupiter-params`
tương thích với phiên bản JUnit Jupiter đang dùng. Hãy theo phần
Dependency Metadata trong tài liệu chính thức để chọn cấu hình
Maven/Gradle đúng.

## 2. Các khái niệm quan trọng

  -----------------------------------------------------------------------
  Khái niệm                           Định nghĩa
  ----------------------------------- -----------------------------------
  Parameterized test                  Một phương thức kiểm thử được thực
                                      thi nhiều lần, mỗi lần nhận bộ đối
                                      số khác nhau; khai báo bằng
                                      `@ParameterizedTest`.

  Parameterized class                 Một lớp kiểm thử được khởi tạo/thực
                                      thi nhiều lần với bộ đối số khác
                                      nhau; khai báo bằng
                                      `@ParameterizedClass`. Mỗi lần chạy
                                      lớp sẽ chạy các test method bên
                                      trong lớp đó.

  Argument source                     Nguồn cung cấp dữ liệu cho mỗi lần
                                      chạy, thường được khai báo bằng
                                      annotation như `@ValueSource` hoặc
                                      `@CsvSource`.

  Invocation                          Một lần thực thi test hoặc một lần
                                      chạy của lớp tham số hóa ứng với
                                      một bộ dữ liệu.

  Argument conversion                 Chuyển dữ liệu nguồn sang kiểu tham
                                      số mà test yêu cầu, ví dụ chuỗi
                                      `"42"` thành `int`.

  Argument aggregation                Ghép nhiều đối số nguồn thành một
                                      đối tượng hoặc một tham số tổng
                                      hợp.

  Constructor injection               Đưa đối số vào constructor của
                                      parameterized class.

  Field injection                     Gán đối số vào các field có
                                      annotation `@Parameter`.

  `ParameterResolver`                 Cơ chế mở rộng JUnit dùng để cung
                                      cấp thêm tham số như `TestInfo`
                                      hoặc `TestReporter`.
  -----------------------------------------------------------------------

### Khác biệt cốt lõi

-   Dùng `@ParameterizedTest` khi **chỉ một phương thức** cần chạy với
    nhiều dữ liệu.
-   Dùng `@ParameterizedClass` khi **nhiều phương thức trong cả lớp**
    cần dùng chung từng bộ dữ liệu.
-   Với parameterized class, nếu lớp hoặc lớp cha có field gắn
    `@Parameter`, JUnit dùng field injection; nếu không, JUnit dùng
    constructor injection.
-   Constructor injection chỉ dùng được với vòng đời mặc định
    `PER_METHOD`; với `PER_CLASS`, hãy dùng field injection.

## 3. Nguyên lý hoạt động từng bước

1.  **Khai báo nguồn dữ liệu.** Chọn annotation nguồn hoặc provider tùy
    dữ liệu.
2.  **JUnit khám phá test.** JUnit nhận diện `@ParameterizedTest` hoặc
    `@ParameterizedClass`.
3.  **Tạo từng invocation.** Mỗi giá trị hoặc bộ đối số từ nguồn tạo ra
    một lần chạy.
4.  **Truyền đối số.** Test method nhận tham số trực tiếp; parameterized
    class nhận qua constructor hoặc field.
5.  **Chuyển đổi/ghép dữ liệu nếu cần.** JUnit có thể chuyển đổi kiểu
    hoặc dùng `ArgumentsAccessor`/`@AggregateWith`.
6.  **Chạy vòng đời và test.** Các callback phù hợp như
    `@BeforeEach`/`@AfterEach` được gọi theo vòng đời JUnit.
7.  **Ghi kết quả riêng từng invocation.** IDE/Console Launcher hiển thị
    từng bộ dữ liệu để dễ xác định trường hợp lỗi.

``` mermaid
flowchart TD
    A["Khai báo test và nguồn dữ liệu"] --> B["JUnit khám phá test"]
    B --> C["Đọc bộ đối số tiếp theo"]
    C --> D["Tạo invocation"]
    D --> E{"Kiểu kiểm thử"}
    E -->|ParameterizedTest| F["Truyền đối số vào method"]
    E -->|ParameterizedClass| G["Tạo instance: constructor/field"]
    F --> H["Chạy lifecycle và assertions"]
    G --> I["Chạy các test method trong lớp"]
    I --> H
    H --> J["Ghi kết quả cho invocation"]
    J --> K{"Còn dữ liệu?"}
    K -->|Có| C
    K -->|Không| L["Tổng hợp kết quả"]
```

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1 Chọn nguồn dữ liệu

  -----------------------------------------------------------------------
  Nguồn                   Dùng khi nào            Ghi chú
  ----------------------- ----------------------- -----------------------
  `@ValueSource`          Một tham số đơn giản    Gọn cho chuỗi, số,
                          thuộc kiểu được hỗ trợ  boolean, v.v.

  `@NullSource`,          Kiểm tra `null`, rỗng   Hữu ích cho biên đầu
  `@EmptySource`,         hoặc cả hai             vào.
  `@NullAndEmptySource`                           

  `@EnumSource`           Duyệt toàn bộ hoặc một  Có thể lọc các hằng
                          tập giá trị enum        enum.

  `@MethodSource`         Dữ liệu được tạo bằng   Linh hoạt; có thể trả
                          method                  về `Stream<Arguments>`.

  `@FieldSource`          Dữ liệu nằm trong field Tiện cho bộ dữ liệu cố
                          tĩnh/field phù hợp      định, có thể tái sử
                                                  dụng.

  `@CsvSource`            Dữ liệu nhỏ, nhiều cột  Mỗi dòng tương ứng một
                          ngay trong code         bộ đối số; chú ý dấu
                                                  phẩy và dấu nháy.

  `@CsvFileSource`        Dữ liệu CSV ngoài file  Phù hợp bộ dữ liệu dài
                                                  hoặc do nhóm duy trì.

  `@ArgumentsSource`      Cần provider tùy chỉnh  Dùng khi nguồn dữ liệu
                                                  có logic riêng.
  -----------------------------------------------------------------------

Có thể kết hợp nhiều annotation nguồn lặp lại khi phù hợp. Hãy kiểm tra
quy tắc cụ thể của nguồn và phiên bản JUnit đang sử dụng.

### 4.2 Thứ tự tham số của parameterized test

Các tham số phương thức cần theo thứ tự: 1. Không hoặc nhiều **indexed
parameters** nhận trực tiếp đối số nguồn. 2. Không hoặc nhiều
**aggregators** như `ArgumentsAccessor` hoặc tham số có
`@AggregateWith`. 3. Không hoặc nhiều tham số do `ParameterResolver`
cung cấp, ví dụ `TestReporter`.

Đối với parameterized class, dữ liệu từ nguồn được truyền qua
constructor hoặc field; các tham số do `ParameterResolver` cung cấp vẫn
phải tuân theo quy tắc tương thích tương ứng.

### 4.3 Sơ đồ quyết định cách truyền dữ liệu vào lớp

``` mermaid
flowchart TD
    A["Parameterized class"] --> B{"Có field @Parameter<br/>trong lớp hoặc lớp cha?"}
    B -->|Có| C["Field injection"]
    B -->|Không| D["Constructor injection"]
    D --> E{"Lifecycle là PER_METHOD?"}
    E -->|Có| F["Có thể dùng constructor injection"]
    E -->|Không, PER_CLASS| G["Chuyển sang field injection"]
```

### 4.4 Chuyển đổi và aggregation

-   **Widening conversion:** chuyển đổi mở rộng kiểu số khi Java cho
    phép, ví dụ `int` sang `long`.
-   **Implicit conversion:** JUnit tự chuyển đổi một số dạng văn bản
    sang kiểu đích được hỗ trợ.
-   **Explicit conversion:** lập trình viên chỉ định converter khi cần
    quy tắc chuyển đổi riêng.
-   **Aggregation:** nhiều cột được ghép thành một tham số như `Person`;
    dùng `ArgumentsAccessor` để truy cập theo vị trí hoặc triển khai
    `ArgumentsAggregator` và gắn `@AggregateWith`.

### 4.5 Tên hiển thị

Các placeholder hữu ích: - `{displayName}`: tên hiển thị của test
method. - `{index}`: chỉ số invocation, bắt đầu từ 1. - `{arguments}`:
toàn bộ danh sách đối số. - `{argumentsWithNames}`: đối số kèm tên tham
số khi có metadata. - `{0}`, `{1}`, ...: đối số tại vị trí tương ứng.

Tên hiển thị có thể đặt bằng `name` của
`@ParameterizedTest`/`@ParameterizedClass`; nếu không, JUnit có thể dùng
cấu hình mặc định `junit.jupiter.params.displayname.default`, rồi đến
mẫu mặc định của framework. Với Java, bật compiler flag `-parameters`
nếu muốn tên tham số có mặt trong bytecode.

## 5. Ví dụ code, giải thích và kết quả mong đợi

### 5.1 Parameterized test với `@ValueSource`

``` java
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PalindromeTests {

    @ParameterizedTest
    @ValueSource(strings = {
        "racecar",
        "radar",
        "able was I ere I saw elba"
    })
    void palindromes(String candidate) {
        assertTrue(isPalindrome(candidate), candidate);
    }

    private static boolean isPalindrome(String text) {
        String normalized = text.replaceAll("\\s+", "")
                                .toLowerCase();
        return normalized.equals(
            new StringBuilder(normalized).reverse().toString()
        );
    }
}
```

**Giải thích** - `@ParameterizedTest` báo cho JUnit chạy method nhiều
lần. - `@ValueSource` cung cấp ba chuỗi, mỗi chuỗi tạo một invocation. -
`candidate` nhận giá trị hiện tại. - `assertTrue` xác nhận chuỗi sau khi
bỏ khoảng trắng và chuyển về chữ thường bằng chuỗi đảo ngược. - Tham số
thông điệp `candidate` giúp nhận diện dữ liệu khi assertion thất bại.

**Kết quả mong đợi:** ba invocation đều thành công; báo cáo sẽ liệt kê
từng giá trị như `candidate = "racecar"`, `candidate = "radar"` và
`candidate = "able was I ere I saw elba"`.

### 5.2 `@CsvSource` cho nhiều tham số

``` java
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class StringLengthTests {

    @ParameterizedTest
    @CsvSource({
        "cat, 3",
        "hello, 5",
        "'lemon, lime', 11"
    })
    void reportsExpectedLength(String text, int expectedLength) {
        assertEquals(expectedLength, text.length());
    }
}
```

**Giải thích** - Mỗi dòng CSV tạo một bộ đối số. - Cột thứ nhất truyền
vào `text`, cột thứ hai được chuyển thành `int expectedLength`. - Chuỗi
chứa dấu phẩy phải được đặt trong dấu nháy theo cú pháp CSV của JUnit. -
Ví dụ này kiểm tra `String.length()` của Java; chuỗi `lemon, lime` dài
11 ký tự nếu tính cả dấu phẩy và khoảng trắng.

**Kết quả mong đợi:** cả ba invocation thành công.

### 5.3 Parameterized class: nhiều test dùng cùng dữ liệu

``` java
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedClass;
import org.junit.jupiter.params.Parameter;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

@ParameterizedClass
@ValueSource(strings = {"racecar", "radar", "level"})
class PalindromeClassTests {

    @Parameter
    String candidate;

    @Test
    void isPalindrome() {
        assertTrue(isPalindrome(candidate));
    }

    @Test
    void reversingKeepsPalindromeProperty() {
        String reversed = new StringBuilder(candidate).reverse().toString();
        assertTrue(isPalindrome(reversed));
    }

    private static boolean isPalindrome(String text) {
        return text.equals(new StringBuilder(text).reverse().toString());
    }
}
```

**Giải thích** - `@ParameterizedClass` làm cả lớp chạy một lần cho mỗi
chuỗi. - Field `candidate` có `@Parameter`, nên JUnit dùng field
injection. - Mỗi invocation của lớp chạy cả hai test method. - Đây là
tính năng experimental trong JUnit 6.1.3; hãy cân nhắc trạng thái API
trước khi dùng trong hệ thống yêu cầu ổn định dài hạn.

**Kết quả mong đợi:** 3 invocation của lớp × 2 test method = 6 lần thực
thi test; tất cả thành công nếu môi trường được cấu hình đúng.

### 5.4 Luồng xử lý khái quát

``` mermaid
sequenceDiagram
    participant J as JUnit
    participant S as Argument Source
    participant T as Test/Class
    J->>S: Yêu cầu bộ đối số
    S-->>J: Trả về bộ đối số
    J->>T: Truyền đối số / tạo instance
    J->>T: Chạy lifecycle và test
    T-->>J: Assertion pass/fail
    J->>S: Lấy bộ tiếp theo
```

## 6. Lỗi phổ biến và cách tránh

  ------------------------------------------------------------------------
  Lỗi                      Vì sao xảy ra           Cách tránh
  ------------------------ ----------------------- -----------------------
  Thiếu                    Runtime không có các    Thêm dependency đúng
  `junit-jupiter-params`   annotation/provider     phiên bản JUnit.
                           tham số hóa             

  Số cột CSV không khớp    Bộ dữ liệu thiếu/thừa   Đối chiếu từng cột với
  tham số                  đối số                  chữ ký
                                                   method/constructor.

  Sai thứ tự tham số       Tham số do nguồn,       Đặt indexed parameters
                           aggregator và resolver  trước, aggregators tiếp
                           đặt không đúng quy tắc  theo, resolver
                                                   parameters cuối.

  Chuỗi CSV chứa dấu phẩy  Parser hiểu nhầm thành  Quote trường dữ liệu có
  nhưng không quote        nhiều cột               dấu phẩy và kiểm tra
                                                   quy tắc escape.

  Mong `null` hoặc chuỗi   Nguồn đang dùng không   Dùng nguồn null/empty
  rỗng được cung cấp tự    phát sinh các trường    chuyên dụng hoặc nguồn
  động                     hợp đó                  tùy chỉnh.

  Dùng constructor         Constructor injection   Dùng field injection
  injection với            chỉ hỗ trợ lifecycle    cho `PER_CLASS`.
  `PER_CLASS`              `PER_METHOD`            

  Tên test khó đọc         Chỉ dùng tên mặc định   Tùy chỉnh `name`, đặt
                           hoặc thiếu tên tham số  tên đối số, bật
                           trong bytecode          `-parameters` khi phù
                                                   hợp.

  Test phụ thuộc trạng     Dữ liệu hoặc tài nguyên Khởi tạo và dọn dẹp
  thái giữa các invocation bị chia sẻ ngoài ý muốn theo lifecycle; tránh
                                                   mutable state dùng
                                                   chung.

  Dùng                     API có thể thay đổi     Khóa phiên bản, đọc
  `@ParameterizedClass` mà trong các bản sau       release notes và đánh
  quên tính chất                                   giá rủi ro nâng cấp.
  experimental                                     

  Tạo quá nhiều bộ dữ liệu Test chậm và báo cáo    Ưu tiên ca bình thường,
  không có mục tiêu        khó đọc                 biên, dữ liệu không hợp
                                                   lệ và ca hồi quy có giá
                                                   trị.
  ------------------------------------------------------------------------

## 7. So sánh công nghệ/phương pháp liên quan

  ------------------------------------------------------------------------------
  Phương pháp             Mục đích          Ưu điểm           Hạn chế / khi
                                                              không nên dùng
  ----------------------- ----------------- ----------------- ------------------
  `@Test` thông thường    Một test method   Đơn giản, dễ hiểu Dễ lặp code nếu
                          với dữ liệu được                    nhiều ca tương tự
                          viết trực tiếp                      

  `@ParameterizedTest`    Một method chạy   Ít trùng lặp, mỗi Chỉ các assertion
                          với nhiều bộ dữ   ca có kết quả     của method đó được
                          liệu              riêng             lặp

  `@ParameterizedClass`   Cả lớp test chạy  Nhiều test có thể Experimental ở
                          lại với mỗi bộ dữ dùng chung        JUnit 6.1.3; phạm
                          liệu              fixture/đối số    vi tác động rộng
                                                              hơn

  `@RepeatedTest`         Lặp lại cùng test Hữu ích cho kiểm  Không tự cung cấp
                          nhiều lần         tra lặp hoặc tính các bộ dữ liệu
                                            không ổn định     khác nhau như
                                                              parameterized test

  `@TestFactory` /        Tạo test động lúc Linh hoạt cho tập Lifecycle và cấu
  dynamic tests           chạy              test phát sinh từ trúc khác test
                                            dữ liệu           thông thường; cần
                                                              cẩn thận với trạng
                                                              thái

  `@MethodSource`         Nguồn dữ liệu từ  Biểu đạt dữ liệu  Có thêm mã tạo dữ
                          method            phức tạp tốt      liệu; phải chú ý
                                                              chữ ký và
                                                              static/lifecycle
                                                              theo ngữ cảnh

  `@CsvSource`            Dữ liệu dạng bảng Dễ nhìn và ngắn   Khó bảo trì khi dữ
                          nhỏ, inline       gọn               liệu dài/phức tạp

  `@CsvFileSource`        Dữ liệu CSV ngoài Tách dữ liệu khỏi Cần quản lý file,
                          mã nguồn          logic test        encoding và cấu
                                                              trúc dữ liệu
  ------------------------------------------------------------------------------

**Quy tắc chọn nhanh:** dữ liệu đơn giản → `@ValueSource`; nhiều cột nhỏ
→ `@CsvSource`; dữ liệu phức tạp/tạo động → `@MethodSource`; nhiều test
cùng cần một bộ đầu vào → cân nhắc `@ParameterizedClass`; chỉ cần lặp
cùng một kịch bản → `@RepeatedTest`.

## 8. Mười câu hỏi ôn tập kèm đáp án

1.  **Parameterized test là gì?**\
    **Đáp án:** Một test method được chạy nhiều lần với các bộ đối số
    khác nhau, thường khai báo bằng `@ParameterizedTest`.

2.  **Parameterized test khác parameterized class ở điểm nào?**\
    **Đáp án:** Test tham số hóa lặp một method; class tham số hóa lặp
    toàn bộ lớp test và các test method bên trong cho từng bộ dữ liệu.

3.  **Dependency nào cần cho parameterized tests/classes?**\
    **Đáp án:** `junit-jupiter-params`, với phiên bản tương thích với
    JUnit Jupiter đang dùng.

4.  **Khi nào nên dùng `@ValueSource`?**\
    **Đáp án:** Khi mỗi invocation chỉ cần một giá trị đơn giản thuộc
    kiểu được hỗ trợ.

5.  **Nên dùng nguồn nào cho dữ liệu có nhiều cột?**\
    **Đáp án:** Thường dùng `@CsvSource` cho dữ liệu nhỏ inline hoặc
    `@CsvFileSource` cho dữ liệu nằm trong file; `@MethodSource` phù hợp
    dữ liệu phức tạp hơn.

6.  **Parameterized class nhận dữ liệu bằng những cách nào?**\
    **Đáp án:** Constructor injection hoặc field injection. Nếu có field
    `@Parameter` trong lớp hoặc lớp cha thì dùng field injection; nếu
    không thì dùng constructor injection.

7.  **Vì sao constructor injection không phù hợp với lifecycle
    `PER_CLASS`?**\
    **Đáp án:** Theo tài liệu JUnit 6.1.3, constructor injection chỉ
    dùng với lifecycle mặc định `PER_METHOD`; `PER_CLASS` nên dùng field
    injection.

8.  **Thứ tự tham số trong parameterized test cần tuân theo quy tắc
    nào?**\
    **Đáp án:** Indexed parameters trước, aggregators tiếp theo, tham số
    do `ParameterResolver` cung cấp ở cuối.

9.  **`ArgumentsAccessor` và `@AggregateWith` giải quyết vấn đề gì?**\
    **Đáp án:** Cho phép gom hoặc truy cập nhiều giá trị nguồn như một
    tham số tổng hợp, giúp test làm việc với đối tượng giàu ý nghĩa hơn.

10. **`@ParameterizedClass` trong JUnit 6.1.3 có trạng thái gì và cần
    lưu ý gì?**\
    **Đáp án:** Đây là tính năng experimental; cần đọc tài liệu/release
    notes của phiên bản đang dùng và đánh giá khả năng thay đổi API
    trước khi phụ thuộc vào nó.

## Tóm tắt cuối bài

-   Dùng parameterization để kiểm tra nhiều đầu vào mà không nhân bản
    logic test.
-   Chọn nguồn dữ liệu dựa trên độ đơn giản, số cột và mức độ động của
    dữ liệu.
-   Kiểm tra kỹ kiểu dữ liệu, số lượng/thứ tự tham số, quoting của CSV
    và lifecycle.
-   Tạo tên invocation rõ ràng để chẩn đoán lỗi nhanh.
-   Đối với JUnit 6.1.3, ghi nhớ `@ParameterizedClass` vẫn là
    experimental.

## Tài liệu tham khảo

-   [JUnit User Guide 6.1.3 --- Parameterized Classes and
    Tests](https://docs.junit.org/6.1.3/writing-tests/parameterized-classes-and-tests.html)
-   [JUnit User Guide --- Test Instance
    Lifecycle](https://docs.junit.org/6.1.3/writing-tests/test-instance-lifecycle.html)
-   [JUnit User Guide --- Repeated
    Tests](https://docs.junit.org/6.1.3/writing-tests/repeated-tests.html)
-   [JUnit User Guide --- Dynamic
    Tests](https://docs.junit.org/6.1.3/writing-tests/dynamic-tests.html)

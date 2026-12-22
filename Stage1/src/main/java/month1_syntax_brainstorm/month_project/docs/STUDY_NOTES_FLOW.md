# Ghi chú học tập: Bộ tiện ích Java trên dòng lệnh

Phạm vi: `..`. Tài liệu được lập theo `AGENT.md` tại gốc repository, có tiêu đề nội dung là AGENTS.md. Chỉ phân tích và tạo tài liệu, không sửa mã nguồn.

**Quy ước dẫn chứng:** Các trích dẫn `TênFile.java:tênHàm (dòng)` bên dưới là đường dẫn tương đối từ thư mục phạm vi trên. Riêng đường dẫn bắt đầu bằng `../../../../../..` hoặc `pom.xml` tính từ gốc repository. Với khai báo kiểu hoặc cấu hình không có hàm, trích tên kiểu/phần tử cấu hình. `[Kiến thức bổ sung]` chỉ giải thích hoặc đề xuất, không mô tả tính năng đã có. Các lần chạy nháp là suy diễn từ mã, không phải nhật ký thực thi mới.

## 1. Tổng quan, môi trường và bản đồ class

Ứng dụng dòng lệnh (command-line interface, CLI) phục vụ ba việc: tính một biểu thức hai toán hạng với `+ - * / % ^`, thống kê một mảng số nguyên, và phân tích một dòng văn bản. Menu nhận `1`, `2`, `3`, thoát bằng `0` hoặc `exit` không phân biệt hoa/thường. Nguồn: `CliUtilityApp.java:showMenu (95)`, `dispatchChoice (104)`, `run (51)`.

### Môi trường và cách khởi chạy

- Có công cụ dựng (build tool) Maven: `pom.xml:project/modules (12)` khai báo module `Stage1`; `pom.xml:project/properties (16)` đặt source/target Java **25**, encoding UTF-8. `Stage1/pom.xml:dependencies (16)` khai báo JUnit Jupiter 5.11.4 và `build/plugins (25)` khai báo Surefire 3.5.4.
- Kiểm tra trực tiếp bằng `java -version` trong phiên phân tích: OpenJDK Temurin **25.0.5.1+2-LTS**. Có `javac` trong PATH. Không tìm thấy lệnh `mvn` hoặc `mmdc` trong PATH. Đây là kết quả kiểm tra môi trường, không phải kết luận về mọi công cụ đã cài trên máy.
- Điểm vào (entry point): `CliUtilityApp.java:main (36)`. `args` không được dùng trong ứng dụng.
- Bộ kiểm thử của riêng project có `main()` và các assertion tự viết, không dùng annotation JUnit: `Stage1/src/test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java:main (38)`, `assertEquals (567)`, `assertThrows (579)`. Vì vậy cần gọi lớp test này trực tiếp để chắc chắn chạy bộ kiểm thử đó; không mặc định coi `mvn test` là đã chạy nó.

[Kiến thức bổ sung] Các lệnh PowerShell sau chạy từ gốc repository, chỉ biên dịch phạm vi project vào `target`, không đặt `.class` trong source. Đây là hướng dẫn để tự chạy, **chưa thực thi trong phiên lập ghi chú**:

```powershell
New-Item -ItemType Directory -Force Stage1/target/month-project-classes | Out-Null
javac -encoding UTF-8 -d Stage1/target/month-project-classes Stage1/src/main/java/month1_syntax_brainstorm/month_project/*.java Stage1/src/test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java
java -cp Stage1/target/month-project-classes month1_syntax_brainstorm.month_project.CliUtilityApp
java -cp Stage1/target/month-project-classes month1_syntax_brainstorm.month_project.CliUtilityAppTest
```

### Bản đồ file và kiến thức cần có

| File | Trách nhiệm và điểm đọc chính |
| --- | --- |
| [CliUtilityApp.java](../CliUtilityApp.java) | `main (36)` mở luồng UTF-8, `run (51)` điều khiển menu, `handleCalculator (118)` / `handleArrayStats (143)` / `handleStringAnalyzer (166)` đọc và in, `parseInt (198)` / `parseDouble (217)` / `parseIntArray (242)` kiểm tra đầu vào |
| [ArithmeticCalculator.java](../ArithmeticCalculator.java) | `calculate (28)` chọn phép toán, `power (81)` và `integerPower (113)` xử lý lũy thừa, `formatNumber (152)` định dạng |
| [ArrayStatsCalculator.java](../ArrayStatsCalculator.java) | `analyze (49)` tổng hợp, `sum (102)` / `min (115)` / `max (130)` / `average (144)` / `range (153)` tính riêng, record `ArrayStats (21)` mang kết quả |
| [StringAnalyzer.java](../StringAnalyzer.java) | `analyze (47)` phân loại, `countWords (90)`, `normalizeWhitespace (109)`, `reverse (134)`, `isPalindrome (148)`; record `StringAnalysis (16)` mang kết quả |
| [CliUtilityAppTest.java](../../../../../test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java) | `main (38)` gọi các nhóm test và 18 ca từ `buildCases (224)`; `executeCase (459)` chạy tiến trình Java con |
| [README.md](../README.md) | Hướng dẫn chạy và bảng ví dụ, mục 1–5; dùng để đối chiếu, ưu tiên hành vi trong mã nguồn |
| [expected-io.md](expected-io.md) | 18 ca input/output có sẵn, mục Ca 1–18; không phải kết quả vừa chạy lại |

[Kiến thức bổ sung] Nên nắm kiểu nguyên thủy (primitive), ép kiểu, mảng, vòng lặp, biểu thức `switch`, phương thức `static`, ngoại lệ (exception), `Scanner`, `StringBuilder` và kiểu mang dữ liệu `record`. Các điểm thực hành tương ứng: `ArrayStatsCalculator.java:analyze (49)`, `ArithmeticCalculator.java:calculate (28)`, `CliUtilityApp.java:run (51)`, `StringAnalyzer.java:normalizeWhitespace (109)` và khai báo `StringAnalysis (16)`.

## 2. Luồng chạy đầu-cuối và chạy nháp

### Luồng tổng thể

1. `main()` tạo `PrintStream` UTF-8 bọc `System.out`, tạo `Scanner` UTF-8 đọc `System.in` trong khối tự đóng tài nguyên (try-with-resources), gọi `run()`. **Không có bước nạp file dữ liệu** trong luồng này. Nguồn: `CliUtilityApp.java:main (36)`.
2. `run()` từ chối `input/out == null`, đặt `running = true`, lặp hiển thị menu. Trước khi đọc dùng `hasNextLine()`. Hết đầu vào (end of file, EOF) tại menu thì báo lỗi rồi thoát vòng lặp. Nguồn: `CliUtilityApp.java:run (51–63)`.
3. Đọc trọn dòng, `trim()`. Nếu bằng `exit` thì `break`. Nếu không, gọi `parseInt()`: lỗi thì in thông báo và `continue`; `0` đặt `running = false`; lựa chọn khác chuyển đến `dispatchChoice()`. Nguồn: `CliUtilityApp.java:run (65–86)`, `parseInt (198)`.
4. Handler đọc thêm đúng một dòng qua `readRequiredLine()`, tách/phân tích dữ liệu (parse), kiểm tra hợp lệ (validate), gọi lớp xử lý và in kết quả. Không có Collection hay file được cập nhật, chỉ có biến cục bộ, `int[]`, chuỗi và record kết quả. Nguồn: `CliUtilityApp.java:handleCalculator (118)`, `handleArrayStats (143)`, `handleStringAnalyzer (166)`, `readRequiredLine (259)`.
5. Sai đầu vào hoặc phép toán gây `IllegalArgumentException` / `ArithmeticException` thì bắt trong từng lượt, in lỗi rồi trở lại menu. EOF giữa thao tác gây `NoSuchElementException`, được bắt ngoài vòng lặp, sau đó in lời kết thúc. Nguồn: `CliUtilityApp.java:run (81–92)`.

### Nhánh xử lý của từng tiện ích

| Chức năng | Chuyển đổi và kết quả |
| --- | --- |
| Số học | `trim` và `split("\\s+")`, bắt buộc đúng 3 token, parse hai `double` hữu hạn, gọi `calculate`, in qua `formatNumber`. Vì vậy `1+2` không hợp lệ. Nguồn: `CliUtilityApp.java:handleCalculator (118)`, `parseDouble (217)` |
| Mảng | Dòng trống thành `new int[0]`; token khác phải parse được thành `int`. `analyze` trả record, handler kiểm tra `isEmpty()` trước khi in các chỉ số có thể null. Nguồn: `CliUtilityApp.java:parseIntArray (242)`, `handleArrayStats (143)`, `ArrayStatsCalculator.java:analyze (49)` |
| Chuỗi | Giữ nguyên dòng gốc, không `trim` trước phân tích; đếm/phân loại rồi tạo chuỗi chuẩn hóa, đảo ngược và kết quả đối xứng (palindrome). Nguồn: `CliUtilityApp.java:handleStringAnalyzer (166)`, `StringAnalyzer.java:analyze (47)` |

### Chạy nháp 1 — luồng thành công (happy path)

Đầu vào theo dòng: `2`, `-4 0 4 8`, `0`. Nguồn cho toàn bộ diễn tiến: `CliUtilityApp.java:run (51)`, `handleArrayStats (143)`, `parseIntArray (242)`, `ArrayStatsCalculator.java:analyze (49)`, `sum (102)`, `min (115)`, `max (130)`.

| Bước | Biến và nhánh rẽ |
| --- | --- |
| 1 | `running=true`, `rawChoice="2"`, `choice=2`; không rẽ vào thoát, gọi handler mảng |
| 2 | `tokens=["-4","0","4","8"]`; tạo `numbers` dài 4, điền lần lượt thành `[-4,0,4,8]` |
| 3 | `sum`: `total` lần lượt `0 → -4 → -4 → 0 → 8`. `minValue=-4`, `maxValue=8`, `avg=8.0/4=2.0`, `span=12L` |
| 4 | Bộ đếm `(âm,zero,dương,chẵn,lẻ)` bắt đầu `(0,0,0,0,0)`, sau mỗi phần tử: `(1,0,0,1,0) → (1,1,0,2,0) → (1,1,1,3,0) → (1,1,2,4,0)` |
| 5 | Record có `count=4`, `sum=8L`, `average=2.0`. `isEmpty=false`, in mảng và chỉ số, số trung bình hiển thị `2` qua `ArithmeticCalculator.java:formatNumber (152)` |
| 6 | Menu lặp lại, đọc `choice=0`, đặt `running=false`, thoát và in `Kết thúc chương trình.` |

### Chạy nháp 2 — luồng lỗi (error path) và phục hồi

Đầu vào theo dòng: `1`, `10 / 0`, `1`, `8 * 9`, `exit`. Nguồn: `CliUtilityApp.java:run (51)`, `handleCalculator (118)`, `ArithmeticCalculator.java:calculate (28)`, `divide (57)`.

| Bước | Biến và nhánh rẽ |
| --- | --- |
| 1 | `running=true`, `choice=1`, đọc biểu thức; `tokens=["10","/","0"]`, `a=10.0`, `operator="/"`, `b=0.0` |
| 2 | `calculate` chọn nhánh `/`, `divide` thấy `b == 0.0`, ném `ArithmeticException("Không thể chia cho 0.")` |
| 3 | Phép gán `result` trong handler chưa hoàn tất, không in dòng kết quả. `run` bắt lỗi ở dòng 83, in `Lỗi: Không thể chia cho 0.`; `running` vẫn `true` |
| 4 | Chọn lại `1`; parse `a=8.0`, `operator="*"`, `b=9.0`; nhận `result=72.0`, in `Kết quả: 8 * 9 = 72` |
| 5 | Đọc `rawChoice="exit"`, so sánh không phân biệt hoa/thường thành công, `break` dù `running` chưa bị đổi thành false; in lời kết thúc |

Lưu ý: `exit` chỉ được hiểu là lệnh ở menu. Trong handler số học nó là biểu thức sai, trong handler chuỗi nó là văn bản bình thường. Nguồn: `CliUtilityApp.java:run (65–68)`, `handleCalculator (118)`, `handleStringAnalyzer (166)`.

## 3. Sơ đồ trực quan Mermaid

### Kiến trúc và chiều dữ liệu

Sơ đồ có 10 node, thể hiện hai tầng console và tính toán; không có kho lưu trữ. Nguồn: `CliUtilityApp.java:main (36)`, ba hàm `handleCalculator (118)`, `handleArrayStats (143)`, `handleStringAnalyzer (166)` và ba hàm `calculate/analyze` được gọi tại đó.

```mermaid
flowchart TD
    User["Người dùng"]
    subgraph Console["Tầng nhập và xuất console"]
        Main["CliUtilityApp main"]
        Input["Scanner UTF-8"]
        Menu["run và các handler"]
        Output["PrintStream UTF-8"]
    end
    subgraph Logic["Tầng xử lý"]
        Arithmetic["ArithmeticCalculator"]
        Arrays["ArrayStatsCalculator"]
        Strings["StringAnalyzer"]
        Stats["ArrayStats"]
        Analysis["StringAnalysis"]
    end
    User -->|"Dòng nhập"| Input
    Main --> Input
    Main --> Menu
    Main --> Output
    Input --> Menu
    Menu --> Arithmetic
    Arithmetic -->|"double"| Menu
    Menu --> Arrays
    Arrays --> Stats
    Stats --> Menu
    Menu --> Strings
    Strings --> Analysis
    Analysis --> Menu
    Menu --> Output
    Output -->|"Kết quả hoặc lỗi"| User
```

### Trình tự tính toán với nhánh chia cho 0

Một lượt xử lý menu chọn `1`, giả định có đủ dòng và biểu thức đã parse hợp lệ; nhánh lỗi chọn `/` với mẫu số 0. Nguồn: `CliUtilityApp.java:run (51)`, `dispatchChoice (104)`, `handleCalculator (118)`, `ArithmeticCalculator.java:calculate (28)`, `divide (57)`, `formatNumber (152)`.

```mermaid
sequenceDiagram
    autonumber
    participant U as "Người dùng"
    participant I as "Scanner"
    participant C as "CliUtilityApp"
    participant A as "ArithmeticCalculator"
    participant O as "PrintStream"
    C->>O: "In menu"
    U->>I: "Nhập 1 và dòng biểu thức"
    C->>I: "Đọc lựa chọn và biểu thức"
    I-->>C: "Các dòng dữ liệu"
    C->>C: "Parse lựa chọn và hai toán hạng"
    C->>A: "calculate với a, operator, b"
    alt "Phép toán hợp lệ và kết quả hữu hạn"
        A-->>C: "Trả double result"
        C->>A: "formatNumber cho a, b, result"
        A-->>C: "Chuỗi số đã định dạng"
        C->>O: "In kết quả"
    else "Chia cho 0"
        A-->>C: "Ném ArithmeticException"
        C->>O: "In lỗi từ catch trong run"
    end
    C->>O: "In menu của lượt kế tiếp"
```

| Bước trên sơ đồ | File:hàm |
| --- | --- |
| 1 | `CliUtilityApp.java:run (59)` → `showMenu (95)` |
| 2–4 | `CliUtilityApp.java:run (60–65)`, `readRequiredLine (259)` được gọi từ `handleCalculator (119)` |
| 5 | `CliUtilityApp.java:parseInt (198)`, `handleCalculator (121–134)`, `parseDouble (217)` |
| 6–7 | `ArithmeticCalculator.java:calculate (28)` và các hàm phép toán tương ứng |
| 8–10 | `ArithmeticCalculator.java:formatNumber (152)`, `CliUtilityApp.java:handleCalculator (137)` |
| 11–12 | `ArithmeticCalculator.java:divide (57)`, `CliUtilityApp.java:run (83–84)` |
| 13 | `CliUtilityApp.java:run (58–59)` |

### Quan hệ class và record

Các mũi tên phụ thuộc thể hiện gọi hàm/sử dụng kết quả, không phải kế thừa. `ArrayStats` và `StringAnalysis` là record lồng trong lớp tiện ích tương ứng. Nguồn: `ArrayStatsCalculator.java:ArrayStats (21)`, `StringAnalyzer.java:StringAnalysis (16)`, các handler của `CliUtilityApp.java (118–188)`.

```mermaid
classDiagram
    class CliUtilityApp {
        +main(String[] args)$ void
        +run(Scanner input, PrintStream out)$ void
        +parseInt(String token, String fieldName)$ int
        +parseDouble(String token, String fieldName)$ double
        +parseIntArray(String line)$ int[]
    }
    class ArithmeticCalculator {
        +calculate(double a, String operator, double b)$ double
        +power(double base, double exponent)$ double
        -integerPower(double base, long exponent)$ double
        +formatNumber(double value)$ String
    }
    class ArrayStatsCalculator {
        +analyze(int[] numbers)$ ArrayStats
        +sum(int[] numbers)$ long
        +range(int[] numbers)$ long
    }
    class ArrayStats {
        <<record>>
        +int count
        +long sum
        +Integer min
        +Integer max
        +Double average
        +Long range
        +isEmpty() boolean
    }
    class StringAnalyzer {
        +analyze(String text)$ StringAnalysis
        +countWords(String text)$ int
        +normalizeWhitespace(String text)$ String
        +reverse(String text)$ String
        +isPalindrome(String text)$ boolean
    }
    class StringAnalysis {
        <<record>>
        +int length
        +int nonWhitespaceCount
        +int wordCount
        +String normalized
        +String reversed
        +boolean palindrome
        +isEmpty() boolean
        +isBlank() boolean
    }
    CliUtilityApp ..> ArithmeticCalculator : calls
    CliUtilityApp ..> ArrayStatsCalculator : calls
    CliUtilityApp ..> StringAnalyzer : calls
    CliUtilityApp ..> ArrayStats : reads
    CliUtilityApp ..> StringAnalysis : reads
    ArrayStatsCalculator ..> ArrayStats : creates
    StringAnalyzer ..> StringAnalysis : creates
```

Sơ đồ lược bớt các bộ đếm để dễ đọc; danh sách đầy đủ nằm trong khai báo hai record. Không thêm `erDiagram` vì luồng hiện tại không dùng các file dữ liệu liên kết theo ID. Nguồn: `ArrayStatsCalculator.java:ArrayStats (21–33)`, `StringAnalyzer.java:StringAnalysis (16–27)`, `CliUtilityApp.java:main (36)` và các handler.

## 4. Cấu trúc dữ liệu, OOP, xử lý lỗi và bẫy console

### Cấu trúc dữ liệu và độ phức tạp

Mã dùng `int[]` và `String[]` cho mảng và token; không dùng `ArrayList`/`HashMap`. Kích thước mảng được biết sau khi tách dòng nên `new int[tokens.length]` đủ cho cách nhập hiện tại. Nguồn: `CliUtilityApp.java:parseIntArray (242–256)`.

[Kiến thức bổ sung] `ArrayList` phù hợp nếu cần thêm/xóa phần tử qua nhiều lượt; `HashMap` phù hợp nếu cần tra cứu theo khóa. Project hiện tại chưa có hai nhu cầu này. Đây là lý giải về sự phù hợp của thiết kế, không khẳng định động cơ tác giả.

Độ phức tạp tiệm cận (Big O) dưới đây được suy ra từ vòng lặp; `n` là số phần tử mảng, `L` là độ dài dòng/chuỗi theo đơn vị `char`, `k` là trị tuyệt đối số mũ nguyên:

| Thao tác | Thời gian | Bộ nhớ phụ | Dẫn chứng và lý do |
| --- | --- | --- | --- |
| Parse mảng | O(L) | O(L+n) | `CliUtilityApp.java:parseIntArray (242)`: tách token và tạo mảng, parse từng số |
| `sum`, `min`, `max`, `average`, `range` | O(n) | O(1) | `ArrayStatsCalculator.java:sum (102)`, `min (115)`, `max (130)`, `average (144)`, `range (153)`; một hoặc vài lượt duyệt |
| `analyze` mảng | O(n) | O(1), không tính đầu vào | `ArrayStatsCalculator.java:analyze (49)`: gọi sum/min/max rồi một lượt phân loại, tức khoảng bốn lượt, không phải một lượt duy nhất |
| Số học `+ - * / %` | O(1) theo mô hình số máy | O(1) | `ArithmeticCalculator.java:calculate (28)`, `divide (57)`, `modulo (67)` |
| Lũy thừa nguyên trong ngưỡng an toàn | O(log k), k>0 | O(1) | `ArithmeticCalculator.java:integerPower (113)`: mỗi lượt dịch `remaining` sang phải một bit; mũ 0 trả sớm |
| Nhánh `Math.pow` | Không suy ra thuật toán nội bộ từ repo | — | `ArithmeticCalculator.java:power (103)` chỉ gọi thư viện |
| `countWords`, `isPalindrome` | O(L) trường hợp xấu nhất | O(1) | `StringAnalyzer.java:countWords (90)`, `isPalindrome (148)`; palindrome có thể trả false sớm |
| Chuẩn hóa, đảo ngược, phân tích tổng hợp | O(L) | O(L) | `StringAnalyzer.java:normalizeWhitespace (109)`, `reverse (134)`, `analyze (47)` tạo chuỗi kết quả qua `StringBuilder` |

### Thiết kế hướng đối tượng

- Lập trình hướng đối tượng (object-oriented programming, OOP) ở đây chủ yếu là chia trách nhiệm: lớp CLI giữ I/O, ba lớp tiện ích giữ thuật toán và không gọi `System.out`/`Scanner`. `run(Scanner, PrintStream)` cho phép truyền luồng giả lập khi test. Nguồn: `CliUtilityApp.java:run (51)`, các handler; `Stage1/src/test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java:runInProcess (210)`.
- Các lớp tiện ích `final`, constructor `private`, phương thức `static` và không có trạng thái nghiệp vụ dùng chung thay đổi. [Kiến thức bổ sung] Cách này hợp với hàm tính toán độc lập; chưa có dấu hiệu cần đa hình hoặc biến toàn cục. Nếu cần thay thế thuật toán/kho dữ liệu khi test thì interface và đối tượng có thể phù hợp hơn. Nguồn: `ArithmeticCalculator.java:ArithmeticCalculator (15)`, `calculate (28)`, `ArrayStatsCalculator.java:ArrayStatsCalculator (39)`, `StringAnalyzer.java:StringAnalyzer (37)`.
- Hai `record` gom các kết quả có tên rõ ràng, không phải trả về mảng chỉ số khó nhớ. [Kiến thức bổ sung] Java tự cung cấp accessor, `equals()`/`hashCode()` theo thành phần record. Các thành phần hiện tại là scalar, wrapper hoặc `String`; không chứa mảng mutable. Repo không tự ghi đè `equals/hashCode`, không khai báo `Comparable`, interface hay enum riêng trong bốn file này. Nguồn: `ArrayStatsCalculator.java:ArrayStats (21)`, `StringAnalyzer.java:StringAnalysis (16)` và toàn bộ khai báo lớp trong phạm vi.

### Những điểm đã bảo vệ và giới hạn cần nhớ

| Chủ đề | Hành vi thực tế và ý nghĩa |
| --- | --- |
| Trôi dòng Scanner | Chỉ dùng `nextLine()` rồi parse riêng, không trộn `nextInt/nextDouble`; tránh tồn dư ký tự xuống dòng. Nguồn: `CliUtilityApp.java:run (65)`, `readRequiredLine (259)`, `parseInt (198)`, `parseDouble (217)` |
| Đóng `System.in` | `main` đóng scanner khi `run` kết thúc, đồng thời đóng `System.in`; `run` không đóng luồng do bên gọi truyền vào. [Kiến thức bổ sung] Phù hợp tiến trình CLI độc lập; cần cân nhắc nếu gọi `main` nhiều lần trong cùng JVM. Nguồn: `CliUtilityApp.java:main (38)`, `run (51–93)` |
| UTF-8 và tài nguyên | Scanner dùng try-with-resources, cả Scanner và PrintStream chọn UTF-8. PrintStream bọc output không được đóng trong `main`. Không có luồng file trong chức năng hiện tại để kết luận thiếu quản lý file. Nguồn: `CliUtilityApp.java:main (36–40)` |
| So sánh chuỗi | `COMMAND_EXIT.equalsIgnoreCase(rawChoice)` kiểm tra nội dung, không dùng `==` cho chuỗi; phép `==` ở `choice`, số 0 hoặc `char` là so sánh giá trị. Nguồn: `CliUtilityApp.java:run (66–78)`, `StringAnalyzer.java:isPalindrome (163)` |
| Null và mảng rỗng | Các API chính kiểm tra null và ném lỗi có nghĩa. `ArrayStats` của mảng rỗng có `min/max/average/range=null`; handler kiểm tra `isEmpty` rồi return nên không tự mở hộp null (unboxing). Bên gọi khác phải giữ điều kiện đó. Nguồn: `ArrayStatsCalculator.java:analyze (49–52)`, `requireNonNull (158)`, `CliUtilityApp.java:handleArrayStats (150–153)` |
| Nhập số sai | Không có đường đọc số bằng Scanner gây `InputMismatchException`. `NumberFormatException` được đổi thành `IllegalArgumentException`, in lỗi rồi tiếp tục menu; các catch hiện tại không im lặng bỏ lỗi. Nguồn: `CliUtilityApp.java:parseInt (206–210)`, `parseDouble (225–234)`, `run (73–75,83–89)` |
| Tràn số nguyên | Tổng là `long`; range ép sang `long` **trước** khi trừ. `min/max` khởi tạo từ phần tử đầu, đúng cả mảng toàn âm. Nguồn: `ArrayStatsCalculator.java:sum (102)`, `analyze (59)`, `min (117)`, `max (132)` |
| Số thực | Chặn NaN/Infinity, chia và dư cho `0.0` kể cả `-0.0`, kiểm tra kết quả hữu hạn, chuẩn hóa âm zero. `double` vẫn có sai số biểu diễn và không chặn mọi trường hợp hụt số về 0 (underflow). Không có chức năng tính tiền. [Kiến thức bổ sung] Nếu mở rộng sang tiền tệ thì cân nhắc `BigDecimal` và quy tắc làm tròn. Nguồn: `CliUtilityApp.java:parseDouble (217)`, `ArithmeticCalculator.java:calculate (28)`, `divide (57)`, `modulo (67)`, `normalizeZero (166)` |
| Nối chuỗi | Xử lý chuỗi dài trong vòng lặp dùng `StringBuilder`, không lặp `result = result + ch`. Dấu `+` trong các dòng in chỉ nối một số lượng hữu hạn trường mỗi lần. Nguồn: `StringAnalyzer.java:normalizeWhitespace (111–128)`, `reverse (136–140)`, `CliUtilityApp.java:handleStringAnalyzer (178–188)` |

### Hai giới hạn thuật toán đáng chú ý

**Unicode:** Độ dài và các vòng lặp dựa trên `String.length()/charAt()`, tức đơn vị mã UTF-16 (code unit), không phải ký tự người dùng nhìn thấy. `reverse()` append từng `char` theo thứ tự ngược nên với emoji ngoài BMP có thể đảo sai cặp surrogate. Chữ có dấu như `à` không được tính là nguyên âm ASCII mà vào nhóm `other`; chữ số chỉ là `'0'..'9'`. Palindrome bỏ khoảng trắng theo `Character.isWhitespace`, đổi hoa/thường từng `char`, nhưng **không bỏ dấu câu hay chuẩn hóa Unicode**. Nguồn: `StringAnalyzer.java:analyze (56–74)`, `reverse (134)`, `isPalindrome (148)`, `isAsciiVowel (176)`, `isAsciiLetter (181)`. [Kiến thức bổ sung] Vì thế việc chạy được ví dụ tiếng Việt chưa chứng minh xử lý đúng mọi Unicode.

**Lũy thừa:** `[Kiến thức bổ sung: phân tích tĩnh, chưa chạy ca mới]` `isSafeInteger()` chỉ nhận số mũ nguyên có trị tuyệt đối ≤ 1 tỷ. Vì vậy `power(-1, 1000000001)` đi qua nhánh từ chối cơ số âm với thông báo “số mũ không nguyên”, dù số mũ thực sự nguyên. Ngoài ra `power(1e200, -2)` có thể trả sớm `0.0` khi bình phương cơ số bị overflow, trong khi `power(1e200, -3)` ném lỗi lúc nhân `result`, trước khi lấy nghịch đảo; hai trường hợp đều có giá trị toán học rất nhỏ. Không nên khẳng định xử lý mọi mũ âm là nhất quán. Nguồn: `ArithmeticCalculator.java:isSafeInteger (162)`, `power (95–103)`, `integerPower (119–143)`.

## 5. Câu hỏi tự kiểm tra

1. Vì sao nhập `abc` ở menu vẫn có thể chọn chức năng tiếp sau đó?

<details><summary>Xem đáp án</summary>

`parseInt` đổi lỗi parse thành `IllegalArgumentException`; catch bên trong vòng lặp in lỗi và `continue`, không đặt `running=false`. Nguồn: `CliUtilityApp.java:parseInt (198)`, `run (70–75)`.

</details>

2. Mảng rỗng khác `null` thế nào? Gọi `analyze([])` và `min([])` có cùng kết quả không?

<details><summary>Xem đáp án</summary>

`null` bị từ chối. `analyze` mảng rỗng trả record count=0, sum=0, bốn chỉ số min/max/average/range=null; `min` gọi `requireNonEmpty` và ném lỗi. Nguồn: `ArrayStatsCalculator.java:analyze (49)`, `min (115)`, `requireNonEmpty (164)`.

</details>

3. Vì sao `(long) maxValue - (long) minValue` tốt hơn ép `long` sau phép trừ?

<details><summary>Xem đáp án</summary>

Ép trước cho phép tính trừ diễn ra ở kiểu long. Với hai biên int, range đúng là `4294967295`; ép sau có thể nhận giá trị int đã tràn. Nguồn: `ArrayStatsCalculator.java:analyze (59)`, `range (153)`. [Kiến thức bổ sung] Ép kiểu sau phép tính không khôi phục phần giá trị đã mất.

</details>

4. `countWords("a,b")` bằng mấy? `isPalindrome("a!")` có bỏ `!` không?

<details><summary>Xem đáp án</summary>

Số từ bằng 1 vì từ là cụm liên tiếp không phải khoảng trắng. Palindrome không bỏ dấu câu nên `a!` trả false. Nguồn: `StringAnalyzer.java:countWords (90)`, `isPalindrome (148)`.

</details>

5. `0 ^ 0` và `0 ^ -2` đi vào nhánh nào?

<details><summary>Xem đáp án</summary>

Mũ bằng 0 được kiểm tra trước cơ số bằng 0 nên `0 ^ 0` trả 1. Với `0 ^ -2`, nhánh cơ số 0 phát hiện mũ âm và ném `ArithmeticException`. Đây là quy ước thực tế của code. Nguồn: `ArithmeticCalculator.java:power (85–92)`.

</details>

6. Vì sao đảo ngược emoji bằng hàm hiện tại có thể sai, dù ứng dụng dùng UTF-8?

<details><summary>Xem đáp án</summary>

UTF-8 quy định mã hóa khi đọc/in. Thuật toán nội bộ vẫn duyệt từng `char` UTF-16 rồi đảo từng đơn vị, có thể đảo thứ tự hai surrogate của một code point. Nguồn: `CliUtilityApp.java:main (36)`, `StringAnalyzer.java:reverse (134)`. [Kiến thức bổ sung] Cần phân biệt encoding I/O với cách duyệt chuỗi trong bộ nhớ.

</details>

## 6. Bài tập tự mở rộng theo bốn cấp độ

Tất cả bài tập dưới đây là **[Kiến thức bổ sung — đề xuất cho lần thực hành sau]**, chưa được triển khai trong lần tóm tắt này. Các đường dẫn chỉ nơi cần làm trong tương lai, không phải file mới đã tạo.

### Mức 1 — nhập liệu an toàn và định dạng rõ ràng

- **Mục tiêu:** Cho phép nhập lại biểu thức ngay trong chức năng máy tính khi sai, quy định lệnh quay về menu ở prompt này.
- **File cần chỉnh:** `../CliUtilityApp.java`; bổ sung ca trong `Stage1/src/test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java`.
- **Gợi ý:** Bắt đầu từ `CliUtilityApp.java:handleCalculator (118)`, giữ cách đọc trọn dòng của `readRequiredLine (259)`; phân biệt dữ liệu lỗi, quay về menu và EOF. Không tạo scanner thứ hai cho `System.in`.
- **Tiêu chí hoàn thành (Acceptance Criteria):** Nhập sai hai lần rồi đúng vẫn tính được; lệnh quay lại không bị parse thành số; EOF kết thúc có thông báo; không nuốt dòng khi chuyển sang nhập chuỗi; kết quả nguyên và `-0.0` vẫn có định dạng như `ArithmeticCalculator.java:formatNumber (152)`.

### Mức 2 — thêm tính năng menu với Java hiện đại

- **Mục tiêu:** Thêm lựa chọn sắp xếp mảng tăng dần và trả thống kê kèm một record kết quả mới.
- **File cần chỉnh/tạo:** Chỉnh `CliUtilityApp.java`, `ArrayStatsCalculator.java` trong thư mục phạm vi; có thể tạo `SortedArrayResult.java` cùng package; bổ sung ca trong `CliUtilityAppTest.java` ở thư mục test tương ứng.
- **Gợi ý:** Mở rộng `CliUtilityApp.java:showMenu (95)`, `dispatchChoice (104)`. Tận dụng record và biểu thức `switch` đã có ở `ArrayStatsCalculator.java:ArrayStats (21)` và `ArithmeticCalculator.java:calculate (37)`. Sao chép mảng trước khi sort; nếu record chứa mảng, xem xét sao chép phòng vệ (defensive copy).
- **Tiêu chí hoàn thành:** Menu mới chạy được với mảng rỗng, âm, trùng; trả mảng tăng dần và thống kê đúng; mảng gốc không đổi; sửa mảng bên ngoài không làm biến đổi dữ liệu đã cam kết bất biến; các lựa chọn cũ và thông báo phạm vi lựa chọn vẫn đúng.

### Mức 3 — tách phần parse biểu thức và kiểm thử độc lập

- **Mục tiêu:** Tách quy tắc biểu thức khỏi phần console để kiểm thử mà không dựng Scanner/PrintStream.
- **File cần chỉnh/tạo:** Tạo `ExpressionParser.java` và record `ParsedExpression.java` cùng package; chỉnh `CliUtilityApp.java`; tạo `Stage1/src/test/java/month1_syntax_brainstorm/month_project/ExpressionParserTest.java`.
- **Gợi ý:** Chuyển quy tắc từ `CliUtilityApp.java:handleCalculator (121–134)` thành hàm nhận String trả dữ liệu. Giữ xử lý lỗi menu ở `run (83)`. Có thể dùng JUnit 5 đã khai báo trong `Stage1/pom.xml:dependencies (16)` hoặc bộ test độc lập hiện tại.
- **Tiêu chí hoàn thành:** Parse được số âm và số thực; từ chối thiếu/thừa token, NaN, Infinity, null; lớp parser không phụ thuộc console; test phân biệt lỗi parse và lỗi toán học; chạy lại 18 ca hiện có qua `CliUtilityAppTest.java:main (38)` không đổi hành vi mong đợi.

### Mức 4 — lưu lịch sử có thể thay thế kho dữ liệu

- **Mục tiêu:** Thêm lưu/đọc lịch sử tính toán qua interface kho dữ liệu (Repository), với bản lưu file UTF-8 và bản trong bộ nhớ cho test.
- **File cần chỉnh/tạo:** Tạo `HistoryRepository.java`, `FileHistoryRepository.java`, `HistoryEntry.java` trong package hiện tại; chỉnh `CliUtilityApp.java`; thêm test repository trong package test tương ứng.
- **Gợi ý:** Điểm tích hợp là sau tính thành công ở `CliUtilityApp.java:handleCalculator (135–140)`. Dùng `java.nio.file.Files` với UTF-8, try-with-resources cho reader/writer hoặc stream có sở hữu tài nguyên; xác định định dạng và hành vi khi file thiếu/hỏng. Giữ lỗi I/O tách khỏi lỗi toán học.
- **Tiêu chí hoàn thành:** Sau khởi động lại đọc được lịch sử có tiếng Việt; file chưa có được xử lý rõ ràng; dòng hỏng có thông báo hoặc chính sách bỏ qua có ghi nhận; luồng được đóng cả khi lỗi; test không chạm dữ liệu thật; xử lý trong bộ nhớ có thể chạy mà không cần filesystem.

## 7. Phần chưa xác nhận, giới hạn đọc và kiểm tra đầu ra

- Đã đọc bốn file Java chính, README, cấu hình Maven, các phần liên quan trong test và các ca đầu vào/đầu ra mẫu. Không có file dữ liệu runtime bắt buộc được tham chiếu trong `CliUtilityApp.java:main (36)` hoặc ba handler; `expected-io.md` là tài liệu ví dụ, không phải file chương trình nạp.
- Không phân tích nội dung nhị phân `.class`/`.jar`, không suy diễn hành vi từ chúng. Không biên dịch hoặc chạy lại ứng dụng/bộ test trong lần lập tài liệu này. Các nhãn PASS trong README/expected-io là thông tin có sẵn; không coi đó là kết quả kiểm chứng mới. Nguồn về cách test chạy: `Stage1/src/test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java:main (38)`, `executeCase (459)`.
- JDK chạy `java` đã xác nhận trực tiếp ở phần 1; Maven build toàn repository chưa được xác nhận. README hướng dẫn JDK 21+, trong khi cấu hình Maven yêu cầu source/target 25: đây là hai ngữ cảnh khác nhau, không phải bảo đảm build Maven bằng JDK 21. Nguồn: `README.md:mục 2`, `pom.xml:project/properties (16–19)`.
- Không tìm thấy `mmdc` trong PATH, nên không chạy trình kiểm tra/render Mermaid. Đã kiểm tra tĩnh số khối sơ đồ, cặp `subgraph/end`, `alt/else/end`, định danh ASCII và nhãn đặc biệt. Chưa xác nhận hiển thị bằng một Mermaid renderer cụ thể.
- Đầu ra duy nhất của công việc là file ghi chú này. Kiểm tra trạng thái Git và hash các file trong thư mục project trước/sau để xác nhận không đổi source/tài liệu mẫu và không phát sinh `.class` trong thư mục đó. Các file chưa theo dõi đã có trước ở `../../../../../../../AGENT.md` và package `month2_oop_errors/week6/review/` nằm ngoài thay đổi của tác vụ.

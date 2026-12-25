# Ghi chú học Java qua luồng chạy của Library Console

## 1. Tổng quan, môi trường và bản đồ class

Ứng dụng hỗ trợ người thao tác trên bảng điều khiển (console) quản lý sách, thành viên, lượt mượn đang mở, phí trả muộn và thông báo trong một phiên. [Suy đoán] Vai trò ngoài đời gần nhất là người phụ trách thư viện. Menu dùng chung cho mọi thao tác và mã khởi động đưa thẳng người dùng vào menu. Nguồn theo `LibraryApp.java:main:14–17`, `view/ConsoleView.java:readChoice:21–32`, `controller/LibraryController.java:execute:44–65`.

**Cách đọc dẫn chứng.** Đường dẫn tới mã ứng dụng trong tài liệu tính từ [thư mục `project`](..). Ví dụ, `model/LibraryService.java:borrow:61` là hàm `borrow()` ở dòng 61 của `model/LibraryService.java`. Đường dẫn bắt đầu bằng `../../../../../../..` và `pom.xml` tính từ thư mục gốc của repo. Với trường, khai báo kiểu và cấu hình, ký hiệu sau tên file là tên khai báo hoặc mục XML.

### Cấu hình biên dịch

- **Maven** quản lý module `Stage1`. POM cha đặt mức mã nguồn (source) và đầu ra (target) là Java 25, mã hóa nguồn UTF-8. Module dùng JUnit Jupiter 5.11.4 với phạm vi kiểm thử và Maven Surefire 3.5.4. Nguồn theo `pom.xml:modules:12–14`, `pom.xml:properties:16–20`, `Stage1/pom.xml:parent:7–11`, `Stage1/pom.xml:dependencies:16–23`, `Stage1/pom.xml:build:25–33`.
- Đã tìm tệp cấu hình trong repo, kể cả tệp bị bỏ qua, ngoài `.git/`. Không thấy `build.gradle`, `build.gradle.kts` hay `module-info.java`. Các phiên bản kiểm tra tại máy là Maven 3.9.9 và Java/Javac 25.0.2.
- Mã ứng dụng chỉ dùng các lớp Java chuẩn và lớp trong package của nó. Điểm khởi chạy (entry point) là `public static void main(String[] args)`. Tham số `args` không được đọc trong thân hàm. Đối chiếu khai báo `import` ở các file trong bảng bên dưới. Nguồn theo `LibraryApp.java:main:14–17`, `Stage1/pom.xml:dependencies:16–23`.

Từ thư mục gốc, lệnh Maven sau là cách chạy được repo hướng dẫn. Thư mục gốc đường dẫn lớp (classpath) là `../../../../../../../target/classes`. Tên lớp đầy đủ (fully qualified class name) gồm cả package.

~~~sh
mvn -pl Stage1 compile
java -cp Stage1/target/classes month2_oop_errors.week6.project.LibraryApp
~~~

Muốn chạy riêng nhóm lớp này, có thể biên dịch với `javac` và chuyển toàn bộ đầu ra sang thư mục tạm. Cách này đã dùng để kiểm tra các kịch bản ở mục 2. Nguồn theo `README.md:3–8`, `LibraryApp.java:package:1`, `LibraryApp.java:main:14–17`.

~~~sh
study_tmp="$(mktemp -d)"
mkdir -p "$study_tmp/classes"
find Stage1/src/main/java/month2_oop_errors/week6/project -name '*.java' -print > "$study_tmp/sources.txt"
javac --release 25 -encoding UTF-8 -d "$study_tmp/classes" @"$study_tmp/sources.txt"
java -cp "$study_tmp/classes" month2_oop_errors.week6.project.LibraryApp
~~~

### Java Core cần nắm

- [Kiến thức bổ sung] Phân biệt kiểu nguyên thủy (primitive type) `int`, `boolean` với biến tham chiếu (reference variable) như `Book book`. Biến tham chiếu giữ một tham chiếu đến đối tượng (object), và hai biến có thể cùng tham chiếu một đối tượng. `var` suy ra kiểu tại lúc biên dịch (compile time). Đọc thử `LibraryApp.java:main:15–16`, `model/LibraryService.java:borrow:61–71`, `model/Loan.java:Loan:8–11`.
- [Kiến thức bổ sung] Biết constructor, bản ghi (record), giao diện (interface), ghi đè phương thức (method overriding) và tham chiếu phương thức (method reference). Các cơ chế này nối chính sách phí và đầu ra vào service. Đọc thử `model/Book.java:Book:4–8`, `model/fee/FeePolicy.java:calculateFee:7`, `model/fee/GraceFeePolicy.java:calculateFee:10–12`, `model/Sender.java:send:5`, `LibraryApp.java:main:16`.
- [Kiến thức bổ sung] Nắm luồng điều khiển (control flow) `while`, `switch`, `break`, `throw`, `try/catch`, đọc dòng bằng `Scanner` và cách tra cứu theo khóa trong `Map`. Đọc thử `controller/LibraryController.java:run:23–42`, `controller/LibraryController.java:execute:44–65`, `view/ConsoleView.java:readDaysLate:55–66`, `model/LibraryService.java:requireBook:116–121`.

### Bản đồ file

Các dòng trong bảng dùng đường dẫn tương đối với package gốc `month2_oop_errors.week6.project`. Vai trò và định danh Java được đối chiếu tại các dòng ghi ở cột cuối.

| Package / File (.java / dữ liệu) | Class / Interface / Record / Enum | Vai trò | Hàm chính hoặc dòng khai báo |
|---|---|---|---|
| Gốc · `LibraryApp.java` | class `LibraryApp` | Kết nối console, service và controller | `LibraryApp.java:main:14` |
| `controller/LibraryController.java` | class `LibraryController` | Điều phối menu, xử lý lỗi nghiệp vụ và EOF | `controller/LibraryController.java:run:23`, `controller/LibraryController.java:execute:44`, `controller/LibraryController.java:changePolicy:69` |
| `view/ConsoleView.java` | class `ConsoleView` | Đọc, kiểm tra dữ liệu và in kết quả | `view/ConsoleView.java:readChoice:21`, `view/ConsoleView.java:read:43`, `view/ConsoleView.java:readDaysLate:55`, `view/ConsoleView.java:show:69` |
| `model/LibraryService.java` | class `LibraryService` | Giữ dữ liệu phiên và xử lý nghiệp vụ | `model/LibraryService.java:addBook:27`, `model/LibraryService.java:registerMember:36`, `model/LibraryService.java:borrow:61`, `model/LibraryService.java:returnBook:74`, `model/LibraryService.java:notifyMembers:106` |
| `model/Book.java` | record `Book` | Mô tả một bản sách vật lý theo mã và tên | `model/Book.java:Book:5` |
| `model/Member.java` | record `Member` | Mô tả thành viên theo mã và tên | `model/Member.java:Member:4` |
| `model/Loan.java` | class `Loan` | Liên kết sách với người mượn và giữ trạng thái đã trả | `model/Loan.java:Loan:8`, `model/Loan.java:isReturned:21`, `model/Loan.java:markReturned:25` |
| `model/ReturnReceipt.java` | record `ReturnReceipt` | Gói tham chiếu phiếu và phí thành kết quả trả sách | `model/ReturnReceipt.java:ReturnReceipt:3`, accessor sinh tự động `loan()`, `lateFee()` |
| `model/Sender.java` | interface `Sender` | Cung cấp hợp đồng gọi đầu ra thông báo | `model/Sender.java:send:5` |
| `model/Text.java` | class `Text` | Kiểm tra và chuẩn hóa chuỗi bắt buộc | `model/Text.java:required:7` |
| `model/fee/FeePolicy.java` | interface `FeePolicy` | Quy định tên, phép tính phí và kiểm tra số ngày | `model/fee/FeePolicy.java:name:4`, `model/fee/FeePolicy.java:calculateFee:7`, `model/fee/FeePolicy.java:validateDays:9` |
| `model/fee/StandardFeePolicy.java` | class `StandardFeePolicy` | Tính 2 đơn vị mỗi ngày trễ | `model/fee/StandardFeePolicy.java:calculateFee:10` |
| `model/fee/GraceFeePolicy.java` | class `GraceFeePolicy` | Miễn 3 ngày đầu rồi tính 2 đơn vị mỗi ngày | `model/fee/GraceFeePolicy.java:calculateFee:10` |
| `model/fee/ChildrenFeePolicy.java` | class `ChildrenFeePolicy` | Miễn phí sau khi kiểm tra số ngày | `model/fee/ChildrenFeePolicy.java:calculateFee:10` |
| `model/fee/FeeReceiptFormatter.java` | class `FeeReceiptFormatter` | Thêm nhãn cho khoản phí | `model/fee/FeeReceiptFormatter.java:format:10` |
| `model/fee/FeeAmountFormatter.java` | class `FeeAmountFormatter` | Đổi số phí thành chuỗi kèm đơn vị | `model/fee/FeeAmountFormatter.java:format:4` |
| Dữ liệu phiên | Ba `LinkedHashMap` và một `ArrayList` | Lưu sách, thành viên, phiếu mở và thông báo trong RAM | `model/LibraryService.java:books/members/activeLoans/messages:14–17` |

## 2. Luồng chạy từ đầu đến cuối và chạy nháp

1. **Khởi tạo.** `main()` tạo `Scanner(System.in)` và truyền nó cùng `System.out` cho view. Dòng `var library = new LibraryService(new GraceFeePolicy(), view::show)` tạo service với chính sách Ân hạn và ba map, một list ban đầu rỗng. Tham chiếu phương thức `view::show` được gán theo kiểu `Sender` và viết dưới dạng biểu thức lambda (lambda expression) là `message -> view.show(message)`. Constructor lưu tham chiếu và chính sách. Vì vậy, khi service gọi `sender.send(text)` ở bước thông báo, console mới in `text`. Nguồn theo `LibraryApp.java:main:14–17`, `model/LibraryService.java:LibraryService:14–25`, `model/LibraryService.java:setFeePolicy:90–92`, `model/LibraryService.java:notifyMembers:106–109`, `model/Sender.java:send:5`.
2. **Đọc lựa chọn.** `LibraryController.run()` in cảnh báo dữ liệu theo phiên rồi vào vòng lặp menu (menu loop) `while (true)`. Nó đọc tên chính sách hiện tại để view in menu. `read()` gọi `nextLine().strip()` rồi lặp đến khi dòng chứa nội dung. Mục `4` và `8` dùng thêm `readDaysLate()`, phân tích chuỗi (parse) bằng `Integer.parseInt()` và kiểm tra hợp lệ (validation) với `days >= 0`. Nguồn theo `controller/LibraryController.java:run:23–39`, `model/LibraryService.java:feePolicyName:94–96`, `view/ConsoleView.java:readChoice:21–32`, `view/ConsoleView.java:read:43–52`, `view/ConsoleView.java:readDaysLate:55–66`.
3. **Điều phối.** `execute()` phân nhánh theo chuỗi lựa chọn. Các mục ghi dữ liệu thay đổi trực tiếp bộ sưu tập (collection) trong RAM. Các mục xem lấy danh sách qua `List.copyOf()`. Mục `8` chỉ định dạng kết quả tính thử. Phí khi tính thử và trả sách đều dùng chính sách đang được service giữ lúc tính. Nguồn theo `controller/LibraryController.java:execute:44–65`, `model/LibraryService.java:books:45–46`, `model/LibraryService.java:members:49–50`, `model/LibraryService.java:activeLoans:53–54`, `model/LibraryService.java:messages:112–113`, `model/LibraryService.java:calculateLateFee:98–99`, `model/LibraryService.java:previewLateFee:102–103`.
4. **Xuất và kết thúc.** View dùng `print`, `println` hoặc `printf` trên luồng `System.out` đã truyền vào. Cả lỗi bắt tại controller cũng đi qua `view.show()`. Chọn `0` hoặc gặp hết dữ liệu nhập (end of file, EOF) làm `break`. Sau dòng “Đã thoát thư viện.”, `run()` trả về và `main()` kết thúc. Luồng hiện tại không đóng `Scanner` tường minh và không có bước lưu cuối phiên. Nguồn theo `view/ConsoleView.java:read:43–52`, `view/ConsoleView.java:show:69–70`, `view/ConsoleView.java:showBooks:73–80`, `controller/LibraryController.java:run:23–42`, `LibraryApp.java:main:14–18`.

| Mục | Xử lý chính | Kết quả hoặc nơi cập nhật | Dẫn chứng |
|---|---|---|---|
| 1, 2 | Đọc mã và tên, tạo `Book` hoặc `Member` | `putIfAbsent` vào map tương ứng, in xác nhận | `controller/LibraryController.java:execute:46–55`, `model/LibraryService.java:addBook:27–34`, `model/LibraryService.java:registerMember:36–43` |
| 3 | Đọc mã sách và mã thành viên, kiểm tra rồi mượn | Thêm phiếu mở, lưu và in thông báo | `controller/LibraryController.java:execute:56`, `model/LibraryService.java:borrow:61–72`, `model/LibraryService.java:notifyMembers:106–110` |
| 4 | Đọc mã sách và số ngày, tính phí rồi đóng phiếu | Xóa khỏi map phiếu mở, cập nhật phiếu, lưu và in thông báo, tạo `ReturnReceipt` | `controller/LibraryController.java:execute:57`, `model/LibraryService.java:returnBook:74–87` |
| 5, 6, 7 | Lấy danh sách sách, thành viên, phiếu mở | In từng hàng hoặc thông báo danh sách trống | `controller/LibraryController.java:execute:58–60`, `view/ConsoleView.java:showBooks:73–81`, `view/ConsoleView.java:showMembers:83–90`, `view/ConsoleView.java:showLoans:92–100` |
| 8, 9 | Tính thử với chính sách hiện tại, hoặc chọn chính sách mới | In mức phí thử, hoặc gán lại trường `feePolicy` và in xác nhận | `controller/LibraryController.java:execute:61–62`, `controller/LibraryController.java:changePolicy:69–77`, `model/LibraryService.java:setFeePolicy:90–92`, `model/LibraryService.java:previewLateFee:102–104` |
| 10, 11 | Nhập thông báo hoặc xem lịch sử | Mục 10 thêm vào list và in, mục 11 in lịch sử theo thứ tự ghi | `controller/LibraryController.java:execute:63–64`, `model/LibraryService.java:notifyMembers:106–110`, `model/LibraryService.java:messages:112–114`, `view/ConsoleView.java:showMessages:102–109` |

### Chạy nháp A — Thêm sách, mượn rồi trả thành công

Mỗi giá trị giữa các dấu phẩy trong cột nhập là một dòng riêng. Bảng ghi các đầu ra chính bên cạnh lời nhắc và menu lặp lại. Các đầu ra này đã được đối chiếu qua console trên JDK 25.0.2.

| Bước và file:hàm | Dữ liệu vào | Biến, đối tượng và nhánh | Đầu ra chính |
|---|---|---|---|
| A1 · `LibraryApp.java:main:14–17` → `model/LibraryService.java:LibraryService:14–25` → `controller/LibraryController.java:run:23–27` | Khởi động | `view`, `library` là biến tham chiếu. Ba map và list rỗng, chính sách là đối tượng `GraceFeePolicy`. Vào `while (true)`. | Cảnh báo dữ liệu theo phiên và menu “Ân hạn”. |
| A2 · `view/ConsoleView.java:read:43–52` → `controller/LibraryController.java:execute:46–49` → `model/Book.java:Book:5–8` → `model/LibraryService.java:addBook:27–34` | `1`, ` B1 `, `Core Java` | `strip()` cho `B1`. `read()` trả chuỗi. `case "1"` tạo `Book`, `putIfAbsent` trả `null` và map có khóa `B1`. | “Đã thêm sách B1.” |
| A3 · `controller/LibraryController.java:execute:51–54` → `model/Member.java:Member:4–7` → `model/LibraryService.java:registerMember:36–43` | `2`, `M1`, `An` | `case "2"` tạo `Member`. Nhánh báo trùng bỏ qua vì chưa có khóa `M1`. | “Đã đăng ký thành viên M1.” |
| A4 · `controller/LibraryController.java:execute:56` → `model/LibraryService.java:borrow:61–71` → `model/Loan.java:Loan:8–11` → `model/LibraryService.java:notifyMembers:106–109` | `3`, `B1`, `M1` | Tìm được hai tham chiếu. `isBorrowed("B1")` trả `false`. Tạo `Loan` có `returned=false`, ghi `activeLoans["B1"]`. `messages.size()` tăng từ 0 lên 1. | “Đã ghi nhận M1 mượn B1.” |
| A5 · `controller/LibraryController.java:execute:58,60` → `view/ConsoleView.java:showBooks:73–80`, `view/ConsoleView.java:showLoans:92–99` | `5`, `7` | Hai nhánh `switch` chỉ đọc. Với `B1`, predicate `isBorrowed.test(...)` trả `true`. Danh sách phiếu có một phần tử. | “B1 \| Core Java \| Đang cho mượn” và “An (M1) đang mượn Core Java (B1)”. |
| A6 · `view/ConsoleView.java:readDaysLate:55–66` → `controller/LibraryController.java:execute:61` → `model/LibraryService.java:previewLateFee:102–104` → `model/fee/GraceFeePolicy.java:calculateFee:10–12` | `8`, `5` | `int days=5` qua điều kiện `>= 0`. Phép tính trả `max(0,5-3) × 2 = 4`. Phiếu và lịch sử giữ nguyên. | “Phí trả muộn: 4 đơn vị” |
| A7 · `controller/LibraryController.java:execute:57` → `model/LibraryService.java:returnBook:74–87` → `model/Loan.java:markReturned:25–26` | `4`, `B1`, `5` | `loan != null`, `int fee=4`. Xóa khóa `B1` khỏi `activeLoans`, đặt `returned=true` trên chính đối tượng phiếu, rồi ghi thông báo thứ hai. Service trả `ReturnReceipt(loan, 4)` và nhánh menu gọi hàm mà không giữ kết quả. | “Đã nhận trả B1 từ M1. Phí trả muộn: 4 đơn vị.” |
| A8 · `controller/LibraryController.java:execute:58,60,64` → `view/ConsoleView.java:showBooks:73–80`, `view/ConsoleView.java:showLoans:92–99`, `view/ConsoleView.java:showMessages:102–108` | `5`, `7`, `11` | `B1` còn trong `books` nhưng vắng khỏi map phiếu. `loans.isEmpty()` là `true`. Vòng `for` in lịch sử có `i=0,1`. | Sách “Có sẵn”, “Không có lượt mượn đang mở.” và đúng hai thông báo được đánh số. |
| A9 · `controller/LibraryController.java:run:27–41` → `view/ConsoleView.java:show:69–70` | `0` | `choice.equals("0")` là `true`, `break` trước `execute()`, in rồi trả về. | “Đã thoát thư viện.” |

### Chạy nháp B — Lỗi định dạng, số âm và tràn phí trong cùng một lượt trả

Bắt đầu phiên riêng với các dòng `1`, `B1`, `Core Java`, `2`, `M1`, `An`, `3`, `B1`, `M1`. Chạy lại các bước A1–A4 tạo một phiếu mở và đúng một thông báo, tiếp tục bằng các dòng dưới đây. Đầu ra đã được đối chiếu qua console.

| Bước và file:hàm | Dữ liệu vào | Biến, đối tượng và nhánh | Đầu ra chính |
|---|---|---|---|
| B1 · `controller/LibraryController.java:execute:57` → `view/ConsoleView.java:read:43–52` → `view/ConsoleView.java:readDaysLate:55–66` | `4`, `B1`, `abc` | `case "4"` đọc `bookId`, rồi chờ tính xong đối số ngày trễ. `parseInt("abc")` ném `NumberFormatException` trước khi gán `days`. View bắt lỗi và lặp để nhập lại. Service chưa được gọi. | “Vui lòng nhập số nguyên từ 0 đến 2147483647.” |
| B2 · `view/ConsoleView.java:readDaysLate:55–66` | `-1` | `days=-1` và điều kiện `days >= 0` sai, in lỗi rồi bắt đầu vòng lặp tiếp theo. | “Số ngày trễ không được âm.” |
| B3 · `view/ConsoleView.java:readDaysLate:58–60` → `model/LibraryService.java:returnBook:74–87` → `model/LibraryService.java:calculateLateFee:98–99` → `model/fee/GraceFeePolicy.java:calculateFee:10–12` → `controller/LibraryController.java:run:34–35` | `2147483647` | Đọc được `int` lớn nhất, tìm được phiếu. `(2147483647 - 3) × 2 = 4294967288` vượt `int` và `multiplyExact()` ném `ArithmeticException` trước khi gán `fee`. Controller bắt và quay về menu. `activeLoans`, `returned=false` và lịch sử giữ nguyên. | “Phí vượt giới hạn số nguyên. Vui lòng kiểm tra số ngày trễ.” |
| B4 · `controller/LibraryController.java:execute:60,64` → `model/LibraryService.java:activeLoans:53–54`, `model/LibraryService.java:messages:112–113` → `view/ConsoleView.java:showLoans:92–99`, `view/ConsoleView.java:showMessages:102–108` | `7`, `11` | Các danh sách chụp tại lúc gọi có mỗi danh sách một phần tử. Vòng lặp in phiếu và thông báo mượn. | Vẫn thấy An đang mượn `B1` và mục “1. Đã ghi nhận M1 mượn B1.” |
| B5 · `controller/LibraryController.java:run:27–41` | `0` | `break` và kết thúc. | “Đã thoát thư viện.” |

## 3. Sơ đồ trực quan bằng Mermaid

### 3.1. Luồng điều khiển và dữ liệu

~~~mermaid
flowchart TD
    Start["LibraryApp khởi tạo và gọi run"] --> Menu
    subgraph UI["Điều phối và giao diện console"]
        Menu["Controller yêu cầu View in menu"] --> Pick{"Lựa chọn từ System.in"}
        Pick -->|"0 hoặc hết dữ liệu"| Stop["In thông báo thoát"]
        Pick -->|"Lựa chọn khác"| Dispatch["Controller chọn nhánh execute"]
        Dispatch --> Read["View đọc và kiểm tra trường cần nhập"]
        Read -->|"Sai định dạng hoặc rỗng"| Read
        Read -->|"Hết dữ liệu"| Stop
        Catch["Controller hoặc View tạo thông báo lỗi"] --> Out["View in ra System.out"]
    end
    subgraph Model["Nghiệp vụ và dữ liệu trong RAM"]
        Service["LibraryService xử lý nghiệp vụ"] -->|"Đọc hoặc cập nhật"| Memory["Ba map và lịch sử thông báo"]
        Memory -->|"Kết quả hoặc trạng thái"| Result["Dữ liệu hiển thị hoặc gọi Sender"]
    end
    Read -->|"Dữ liệu hợp lệ"| Service
    Service -->|"Lỗi nghiệp vụ hoặc tràn phí"| Catch
    Service -->|"Tính thử hoặc đổi chính sách"| Result
    Dispatch -->|"Mục xem hoặc lựa chọn sai"| NoInput["Gọi hàm xem hoặc báo sai lựa chọn"]
    NoInput -->|"Mục xem"| Service
    NoInput -->|"Sai lựa chọn"| Catch
    Result --> Out
    Out --> Menu
    Stop --> End["main kết thúc"]
~~~

Đường “sai định dạng hoặc rỗng” áp dụng cho các trường đọc bằng view. Mục 1–4 và 8–10 đi qua nhập thêm, mục 5–7 và 11 lấy dữ liệu ngay. Menu chính sai in cảnh báo trực tiếp, lựa chọn chính sách sai ném lỗi. Nguồn theo `LibraryApp.java:main:14–17`, `controller/LibraryController.java:run:23–42`, `controller/LibraryController.java:execute:44–65`, `controller/LibraryController.java:changePolicy:69–77`, `view/ConsoleView.java:read:43–52`, `view/ConsoleView.java:readDaysLate:55–66`, `model/LibraryService.java:notifyMembers:106–110`.

### 3.2. Trả sách khi có phiếu đang mở

Giả sử mã sách và phiếu tồn tại, chính sách là Ân hạn. Mỗi lần chạy chỉ đi qua một trong hai nhánh. Sơ đồ gộp bước định dạng thông báo vào lời gọi `Sender`.

~~~mermaid
sequenceDiagram
    autonumber
    actor User as "Người dùng (Console)"
    participant Menu as "Main/Menu"
    participant View as "ConsoleView"
    participant Service as "LibraryService"
    participant Store as "Collection trong RAM"
    participant Policy as "GraceFeePolicy"
    User->>Menu: "Chọn mục 4 qua ConsoleView"
    Menu->>View: "Yêu cầu mã sách và số ngày trễ"
    View->>User: "In lời nhắc"
    User->>View: "Nhập B1 và số ngày trễ"
    View-->>Menu: "Trả mã và số ngày hợp lệ"
    Menu->>Service: "Gọi returnBook"
    Service->>Store: "Tra sách và phiếu mở"
    Store-->>Service: "Tìm thấy sách và phiếu"
    Service->>Policy: "Gọi calculateFee"
    alt "Phí nằm trong phạm vi int"
        Policy-->>Service: "Trả phí 4 khi trễ 5 ngày"
        Service->>Store: "Xóa phiếu mở rồi lưu thông báo"
        Service->>View: "Gọi show qua Sender"
        View-->>User: "In xác nhận trả sách và phí"
        Service-->>Menu: "Trả ReturnReceipt"
    else "Phí vượt phạm vi int"
        Policy-->>Service: "Ném ArithmeticException"
        Service-->>Menu: "Ngoại lệ lan tới run"
        Menu->>View: "Yêu cầu in lỗi tràn phí"
        View-->>User: "In lỗi rồi trở lại menu"
    end
~~~

| Bước trên sơ đồ | File:hàm |
|---|---|
| 1–5 | `controller/LibraryController.java:run:23–31`, `controller/LibraryController.java:execute:57` · `view/ConsoleView.java:readChoice:21–32`, `view/ConsoleView.java:read:43–52`, `view/ConsoleView.java:readDaysLate:55–66` |
| 6–8 | `controller/LibraryController.java:execute:57` → `model/LibraryService.java:returnBook:74–79` → `model/LibraryService.java:requireBook:116–121` |
| 9–10 | `model/LibraryService.java:calculateLateFee:98–100` → `model/fee/GraceFeePolicy.java:calculateFee:10–12` |
| 11 | `model/LibraryService.java:returnBook:82–86` → `model/Loan.java:markReturned:25–27` → `model/LibraryService.java:notifyMembers:106–109` |
| 12–14 | `model/fee/FeeReceiptFormatter.java:format:10–12` · `model/Sender.java:send:5` · `LibraryApp.java:main:16` · `view/ConsoleView.java:show:69–71` · `model/LibraryService.java:returnBook:87` |
| 15–18 | `model/fee/GraceFeePolicy.java:calculateFee:10–12` → `model/LibraryService.java:returnBook:82` → `controller/LibraryController.java:run:34–35` → `view/ConsoleView.java:show:69–71` |

### 3.3. Cấu trúc lớp

Các mũi tên nét đứt biểu diễn phụ thuộc (dependency) hoặc triển khai giao diện (realization). Tham chiếu `view::show` là đối tượng đích cho `Sender`, còn `ConsoleView` là lớp có phương thức đích. Hình thoi đặc dùng cho formatter do service tự tạo. Các liên kết thẳng diễn đạt việc giữ tham chiếu. Nguồn theo `LibraryApp.java:main:15–17`, `model/Sender.java:send:5`, `model/LibraryService.java:receiptFormatter:18`, `model/LibraryService.java:LibraryService:22–25`, `model/fee/FeeReceiptFormatter.java:FeeReceiptFormatter:6–8`.

~~~mermaid
classDiagram
    class LibraryApp {
        +main(String[] args)$
    }
    class LibraryController {
        -LibraryService library
        -ConsoleView view
        +run()
        -execute(String choice)
        -changePolicy()
    }
    class ConsoleView {
        -Scanner input
        -PrintStream output
        +readChoice(String policy) String
        +read(String label) String
        +readDaysLate() int
        +show(String message)
    }
    class LibraryService {
        -Map books
        -Map members
        -Map activeLoans
        -List messages
        -FeePolicy feePolicy
        -Sender sender
        -FeeReceiptFormatter receiptFormatter
        +borrow(String bookId, String memberId)
        +returnBook(String bookId, int daysLate) ReturnReceipt
        +setFeePolicy(FeePolicy policy)
        +calculateLateFee(int daysLate) int
        +notifyMembers(String message)
    }
    class Book {
        -String id
        -String title
        +id() String
        +title() String
    }
    class Member {
        -String id
        -String name
        +id() String
        +name() String
    }
    class Loan {
        -Book book
        -Member member
        -boolean returned
        +isReturned() boolean
        ~markReturned()
    }
    class ReturnReceipt {
        -Loan loan
        -int lateFee
        +loan() Loan
        +lateFee() int
    }
    class Sender {
        <<interface>>
        +send(String message)
    }
    class Text {
        ~required(String value, String field) String$
    }
    class FeePolicy {
        <<interface>>
        +name() String
        +calculateFee(int daysLate) int
        +validateDays(int daysLate)$
    }
    class StandardFeePolicy {
        +calculateFee(int daysLate) int
    }
    class GraceFeePolicy {
        +calculateFee(int daysLate) int
    }
    class ChildrenFeePolicy {
        +calculateFee(int daysLate) int
    }
    class FeeReceiptFormatter {
        -FeeAmountFormatter amountFormatter
        +format(int fee) String
    }
    class FeeAmountFormatter {
        +format(int fee) String
    }
    LibraryApp ..> LibraryController
    LibraryApp ..> LibraryService
    LibraryApp ..> ConsoleView
    LibraryApp ..> GraceFeePolicy
    LibraryController --> LibraryService
    LibraryController --> ConsoleView
    LibraryService --> FeePolicy
    LibraryService --> Sender
    LibraryService *-- FeeReceiptFormatter
    FeeReceiptFormatter --> FeeAmountFormatter
    LibraryService --> Book
    LibraryService --> Member
    LibraryService --> Loan
    LibraryService ..> ReturnReceipt
    Loan --> Book
    Loan --> Member
    ReturnReceipt --> Loan
    Book ..> Text
    Member ..> Text
    LibraryService ..> Text
    FeePolicy <|.. StandardFeePolicy
    FeePolicy <|.. GraceFeePolicy
    FeePolicy <|.. ChildrenFeePolicy
~~~

Đối chiếu các liên kết lưu dữ liệu và các triển khai. Nguồn theo `controller/LibraryController.java:LibraryController:18–21`, `model/LibraryService.java:books/members/activeLoans:14–16`, `model/LibraryService.java:returnBook:74–87`, `model/Loan.java:Loan:8–11`, `model/ReturnReceipt.java:ReturnReceipt:3`, `model/Book.java:Book:5–8`, `model/Member.java:Member:4–7`, `model/LibraryService.java:notifyMembers:106–110`, `model/fee/StandardFeePolicy.java:calculateFee:10–12`, `model/fee/GraceFeePolicy.java:calculateFee:10–12`, `model/fee/ChildrenFeePolicy.java:calculateFee:10–12`. Bảng ở mục 1 phân biệt ba record với các class thường.

## 4. Cấu trúc dữ liệu, OOP, xử lý lỗi và bẫy Java console

### Dữ liệu và độ phức tạp

[Kiến thức bổ sung] Độ phức tạp thời gian (Big O) bên dưới lấy `n` là số phần tử của collection liên quan, bỏ qua độ dài của từng mã hoặc thông báo. Các phép tra cứu map giả định khóa được phân bố tốt.

| Cấu trúc | Thao tác và chi phí | Vì sao cách chọn này hữu ích | Dẫn chứng |
|---|---|---|---|
| `LinkedHashMap<String, Book>` và `LinkedHashMap<String, Member>` | Tra `get` và thêm `putIfAbsent` thường `O(1)` trung bình. Tạo danh sách và duyệt để in `O(n)`. | [Kiến thức bổ sung] Tra trực tiếp theo mã và giữ thứ tự thêm. So với `HashMap`, thứ tự ổn định dễ theo dõi hơn và cần thêm liên kết cho mỗi mục. | `model/LibraryService.java:books/members:14–15`, `model/LibraryService.java:addBook:27–34`, `model/LibraryService.java:registerMember:36–43`, `model/LibraryService.java:books:45–46`, `model/LibraryService.java:members:49–50`, `model/LibraryService.java:borrow:61–66`, `model/LibraryService.java:requireBook:116–121` |
| `LinkedHashMap<String, Loan>` | `containsKey`, `get`, `put`, `remove` thường `O(1)` trung bình. Liệt kê phiếu mở `O(n)`. | [Kiến thức bổ sung] Mã sách là khóa nên một map biểu diễn được bất biến nghiệp vụ (invariant) một phiếu mở cho mỗi bản. | `model/LibraryService.java:activeLoans:16,53–54`, `model/LibraryService.java:isBorrowed:57–58`, `model/LibraryService.java:borrow:61–71`, `model/LibraryService.java:returnBook:74–87` |
| `ArrayList<String>` | Thêm cuối `O(1)` khấu hao (amortized). Sao chép và in hết lịch sử `O(n)`. | [Kiến thức bổ sung] Lịch sử cần thứ tự ghi và có thể trùng nội dung. List đáp ứng cả hai và truy cập theo chỉ số khi đánh số dòng. | `model/LibraryService.java:messages:17,112–113`, `model/LibraryService.java:notifyMembers:106–109`, `view/ConsoleView.java:showMessages:102–108` |

Xem kho sách thực hiện một lần kiểm tra map phiếu cho mỗi sách nên tổng cộng `O(n)` trung bình, tính cả chụp danh sách và duyệt. Các mục xem không gọi hàm sắp xếp. Nguồn theo `controller/LibraryController.java:execute:58–60,64`, `model/LibraryService.java:books:45–46`, `model/LibraryService.java:isBorrowed:57–58`, `view/ConsoleView.java:showBooks:73–80`, `view/ConsoleView.java:showMembers:83–89`, `view/ConsoleView.java:showLoans:92–99`, `view/ConsoleView.java:showMessages:102–108`.

### Các lựa chọn OOP và lý do

- **Tách lớp.** View giữ `Scanner` và `PrintStream`, controller điều phối, service giữ dữ liệu và nhận `Sender`. [Kiến thức bổ sung] Truyền phụ thuộc qua constructor (constructor injection) cho phép test service bằng `sent::add` và test menu bằng đầu vào chuỗi cùng đầu ra bộ nhớ. Việc chọn chính sách cụ thể vẫn nằm ở controller. Nguồn theo `view/ConsoleView.java:ConsoleView:16–19`, `model/LibraryService.java:LibraryService:22–25`, `controller/LibraryController.java:changePolicy:69–77`, `Stage1/src/test/java/month2_oop_errors/week6/project/LibraryConsoleTest.java:run:19–24`, `Stage1/src/test/java/month2_oop_errors/week6/project/LibraryServiceTest.java:library:23–24`.
- **Đa hình (polymorphism) và kết hợp đối tượng (composition).** [Kiến thức bổ sung] `FeePolicy` cho phép thay phép tính trong lúc chạy (strategy) mà giữ nguyên đường gọi `calculateLateFee()`. Hai formatter tách nhãn phí khỏi đơn vị. Cấu trúc này thuận lợi nếu định dạng cần tái sử dụng, và một chuỗi ngắn phải đi qua thêm một lớp. Nguồn theo `model/fee/FeePolicy.java:calculateFee:7`, `model/LibraryService.java:setFeePolicy:90–92`, `model/LibraryService.java:calculateLateFee:98–100`, `model/LibraryService.java:receiptFormatter:18`, `model/fee/FeeReceiptFormatter.java:format:10–12`, `model/fee/FeeAmountFormatter.java:format:4–6`.
- **Record và đối tượng có trạng thái.** [Kiến thức bổ sung] `record` sinh accessor, `equals()` và `hashCode()` theo các thành phần, thích hợp cho `Book`, `Member` và kết quả `ReturnReceipt`. Constructor rút gọn (compact constructor) của sách và thành viên chuẩn hóa dữ liệu trước khi gán. `Loan` có cờ thay đổi theo thời gian nên dùng class với `markReturned()`. `ReturnReceipt.loan()` vẫn giữ tham chiếu đến `Loan` đó. Nguồn theo `model/Book.java:Book:4–8`, `model/Member.java:Member:3–7`, `model/ReturnReceipt.java:ReturnReceipt:3`, `model/Loan.java:markReturned:25–27`, `model/LibraryService.java:returnBook:74–87`.
- **Định danh và so sánh.** Map dùng khóa `String` theo nội dung, phân biệt hoa thường. Hai record cùng loại, cùng mã và khác tên sẽ khác nhau theo `equals()`, nhưng việc chặn mã trùng dựa trên khóa `id()`. `Loan` dùng hành vi bình đẳng mặc định của `Object` và nằm ở vị trí giá trị trong map. Menu so sánh lựa chọn thoát bằng `choice.equals("0")`. Luồng hiện tại không dựa vào `Comparable` hay comparator. Nguồn theo `model/Book.java:Book:4–8`, `model/Member.java:Member:3–7`, `model/Loan.java:Loan:3–28`, `model/LibraryService.java:addBook:27–34`, `model/LibraryService.java:registerMember:36–43`, `model/LibraryService.java:borrow:61–71`, `controller/LibraryController.java:run:27–31`, `controller/LibraryController.java:execute:58–64`.
- **`static` và vòng đời tài nguyên.** [Kiến thức bổ sung] `main` là điểm vào có thể gọi mà không cần tạo `LibraryApp`. `Text.required()` và `FeePolicy.validateDays()` chỉ kiểm tra đối số nên phù hợp với hàm `static`. Dữ liệu phiên và chính sách là trường của đối tượng service, nên mỗi service có trạng thái riêng. Việc không đóng `Scanner(System.in)` ở menu tránh đóng luồng vào chuẩn nếu menu được gọi lại trong cùng tiến trình, còn luồng hiện tại chạy đến khi `main()` kết thúc. Nguồn theo `LibraryApp.java:main:14–18`, `model/Text.java:required:7–12`, `model/fee/FeePolicy.java:validateDays:9–13`, `model/LibraryService.java:LibraryService:14–25`, `controller/LibraryController.java:run:23–42`.

### Kiểm tra đầu vào và bắt ngoại lệ

| Tình huống | Nơi xử lý và hành vi |
|---|---|
| Dòng rỗng hoặc chỉ có khoảng trắng | `view/ConsoleView.java:read:43–52` dùng `strip()` rồi yêu cầu nhập lại. `model/Text.java:required:7–12` chặn `null` và chuỗi trắng khi gọi model trực tiếp qua constructor sách, thành viên hoặc `notifyMembers()`. |
| Ngày trễ sai kiểu, vượt `int` hoặc âm | `view/ConsoleView.java:readDaysLate:55–66` bắt `NumberFormatException` hoặc kiểm tra ngày âm rồi lặp. `model/fee/FeePolicy.java:validateDays:9–13` chặn ngày âm ở tầng model khi gọi từng chính sách. |
| Mã trùng, không tìm thấy mã hoặc phiếu ở trạng thái sai | `model/LibraryService.java:addBook:27–34`, `model/LibraryService.java:registerMember:36–43`, `model/LibraryService.java:requireBook:116–121`, `model/LibraryService.java:borrow:61–71`, `model/LibraryService.java:returnBook:74–79` ném `IllegalArgumentException` hay `IllegalStateException`. `controller/LibraryController.java:run:32–33` in tiền tố “Lỗi: ” rồi vòng lặp trở lại menu. |
| Chọn sai chức năng hoặc sai chính sách | `controller/LibraryController.java:execute:65` tự in cảnh báo. `controller/LibraryController.java:changePolicy:69–77` ném `IllegalArgumentException` ở nhánh `default`, trước khi gán chính sách. |
| Phí vượt `int` | `model/fee/StandardFeePolicy.java:calculateFee:10–12`, `model/fee/GraceFeePolicy.java:calculateFee:10–12` dùng `Math.multiplyExact()`. `controller/LibraryController.java:run:34–35` bắt `ArithmeticException` và trở lại menu. |
| EOF giữa thao tác | `view/ConsoleView.java:read:47` gọi `nextLine()`, có thể ném `NoSuchElementException` khi không còn dòng. `controller/LibraryController.java:run:36–41` bắt, `break` rồi in thông báo thoát. |

### Năm bẫy đáng chú ý

1. **Kiểu dữ liệu nhập và kiểu dữ liệu kết quả có hai biên khác nhau.** Một số nguyên hợp lệ vẫn có thể làm tràn phí. Với Tiêu chuẩn, `1_073_741_823` ngày còn tính ra `2_147_483_646`, còn thêm một ngày làm tràn. Cách tính trước khi xóa phiếu giữ nguyên trạng thái khi lỗi thuộc phép tính phí. Nguồn theo `view/ConsoleView.java:readDaysLate:55–66`, `model/fee/StandardFeePolicy.java:calculateFee:10–12`, `model/LibraryService.java:returnBook:81–87`.
2. **Đọc dòng nhất quán tránh bẫy trôi dòng (newline consumption).** [Kiến thức bổ sung] Kiểu đọc `nextInt()` rồi `nextLine()` có thể để lại phần cuối dòng. View hiện tại luôn lấy dòng bằng `nextLine()`, sau đó parse. EOF ở lần nhập lại ngày vẫn đi tới controller và kết thúc phiên. Nguồn theo `view/ConsoleView.java:read:43–52`, `view/ConsoleView.java:readDaysLate:55–66`, `controller/LibraryController.java:run:36–41`.
3. **Bản chụp danh sách (snapshot) chỉ đóng băng cấu trúc danh sách.** [Kiến thức bổ sung] `List.copyOf()` không sao chép sâu (deep copy) từng phần tử. Nếu caller đã giữ phần tử `Loan` từ `activeLoans()`, nó sẽ thấy `isReturned()` đổi sau khi người dùng trả sách, dù bản chụp cũ vẫn chứa phần tử đó. Nguồn theo `model/LibraryService.java:activeLoans:53–55`, `model/LibraryService.java:returnBook:74–87`, `model/Loan.java:isReturned:21–23`, `model/Loan.java:markReturned:25–27`.
4. **Chuẩn hóa mã khác nhau giữa console và lời gọi service trực tiếp.** Console loại khoảng trắng hai đầu và constructor record cũng chuẩn hóa chuỗi. Các hàm tra cứu service lại dùng khóa như nhận được. Do đó console nhập ` B1 ` tìm được `B1`, còn `borrow(" B1 ", "M1")` từ mã Java sẽ báo thiếu sách nếu khóa là `B1`. Nguồn theo `view/ConsoleView.java:read:43–52`, `model/Book.java:Book:5–8`, `model/Text.java:required:7–12`, `model/LibraryService.java:borrow:61–66`, `model/LibraryService.java:requireBook:116–121`.
5. **Đổi chính sách sau khi mượn ảnh hưởng phí lúc trả.** `Loan` giữ sách, thành viên và cờ đã trả. Số ngày do người dùng nhập, chính sách được tra từ service lúc tính phí. Ví dụ đang Ân hạn rồi đổi sang Tiêu chuẩn, một phiếu mở trả trễ 5 ngày sẽ có phí 10 thay vì 4. Nguồn theo `model/Loan.java:Loan:4–11`, `controller/LibraryController.java:execute:57`, `controller/LibraryController.java:changePolicy:69–77`, `model/LibraryService.java:calculateLateFee:98–100`, `model/fee/StandardFeePolicy.java:calculateFee:10–12`, `model/fee/GraceFeePolicy.java:calculateFee:10–12`.

## 5. Câu hỏi tự kiểm tra

1. **Khi `main()` truyền `view::show`, thông báo được in vào lúc nào?**

   <details><summary>Xem đáp án</summary>

   Constructor lưu một tham chiếu kiểu `Sender`. Khi thông báo được ghi, `notifyMembers()` gọi `sender.send(text)` và lúc đó `view.show(text)` mới in dòng thông báo. Nguồn theo `LibraryApp.java:main:15–16`, `model/LibraryService.java:LibraryService:22–25`, `model/LibraryService.java:notifyMembers:106–110`, `view/ConsoleView.java:show:69–71`.

   </details>

2. **Tại sao thêm lại mã `B1` với tên sách khác vẫn bị từ chối?**

   <details><summary>Xem đáp án</summary>

   `books.putIfAbsent(book.id(), book)` so khóa `String` chứ không dùng toàn bộ record làm khóa. Khi khóa `B1` đã có, hàm trả sách cũ, service ném lỗi và mục cũ vẫn còn. Nguồn theo `model/Book.java:Book:4–8`, `model/LibraryService.java:addBook:27–34`.

   </details>

3. **Khi trả sách, nhập `2147483648` khác gì với nhập `2147483647` ở chính sách Ân hạn?**

   <details><summary>Xem đáp án</summary>

   Dòng đầu vượt `int` nên view bắt `NumberFormatException` và yêu cầu nhập lại số ngày. Dòng thứ hai parse được, nhưng nếu sách có phiếu mở thì phép nhân phí ném `ArithmeticException`. Controller quay về menu và phiếu vẫn mở. Nguồn theo `view/ConsoleView.java:readDaysLate:55–66`, `model/fee/GraceFeePolicy.java:calculateFee:10–12`, `model/LibraryService.java:returnBook:74–87`, `controller/LibraryController.java:run:34–35`.

   </details>

4. **Chọn mục `8` khi kho còn trống có tính được phí không? So với mục `4` thì khác gì?**

   <details><summary>Xem đáp án</summary>

   Mục `8` chỉ nhận số ngày và dùng chính sách hiện tại để trả chuỗi phí, nên kho trống vẫn tính được. Mục `4` cần một sách có phiếu đang mở, rồi mới tính phí và cập nhật dữ liệu. Nguồn theo `controller/LibraryController.java:execute:57,61`, `model/LibraryService.java:previewLateFee:102–104`, `model/LibraryService.java:returnBook:74–87`.

   </details>

5. **Giữ `List<Loan> before` từ `activeLoans()` rồi trả sách. Danh sách cũ và đối tượng đầu tiên thay đổi thế nào?**

   <details><summary>Xem đáp án</summary>

   [Kiến thức bổ sung] Danh sách cũ vẫn chứa cùng phần tử và caller không thể thêm hoặc xóa qua bản chụp. Cờ `returned` trên đối tượng được đổi thành `true`. Gọi mới `activeLoans()` sẽ không thấy phiếu đã xóa. Nguồn theo `model/LibraryService.java:activeLoans:53–55`, `model/LibraryService.java:returnBook:82–87`, `model/Loan.java:isReturned:21–23`, `model/Loan.java:markReturned:25–27`.

   </details>

6. **Chọn `2`, nhập `M1` rồi hết đầu vào trước khi nhập tên. `M1` có được đăng ký không?**

   <details><summary>Xem đáp án</summary>

   `nextLine()` ném `NoSuchElementException` trong lúc chuẩn bị đối số cho constructor. `registerMember()` chưa được gọi. `run()` thoát vòng lặp và in thông báo kết thúc. Đây cũng là ca được mã test bao phủ. Nguồn theo `controller/LibraryController.java:execute:51–54`, `view/ConsoleView.java:read:43–52`, `controller/LibraryController.java:run:36–41`, `Stage1/src/test/java/month2_oop_errors/week6/project/LibraryConsoleTest.java:endOfInputDuringRegistrationExitsCleanly:59–63`.

   </details>

## 6. Bài tập tự mở rộng tăng dần

[Kiến thức bổ sung] Bốn bài dưới đây là đề xuất thực hành. Tên file mới và hành vi kỳ vọng trong bài tập là thiết kế cho lần chỉnh sửa sau.

### Mức 1 — Thông báo nhập ngày trễ rõ hơn

- **Mục tiêu.** Phân biệt dòng trắng, chuỗi sai định dạng, số âm và số vượt phạm vi `int` trong lúc nhập số ngày.
- **File cần chỉnh hoặc tạo.** `view/ConsoleView.java`. Có thể mở rộng `../../../../../../test/java/month2_oop_errors/week6/project/LibraryConsoleTest.java`.
- **Gợi ý hướng làm.** Giữ cách đọc trọn dòng. Dựa vào thứ tự kiểm tra trong `view/ConsoleView.java:read:43–52` và `readDaysLate:55–66`, kiểm tra cú pháp số nguyên có dấu rồi mới phân biệt giá trị âm và lỗi phạm vi. Giữ hành vi EOF của `controller/LibraryController.java:run:36–41`.
- **Tiêu chí hoàn thành (acceptance criteria).** Một lượt nhập bỏ trống, `abc`, `-1`, `2147483648`, rồi `0` nhận đúng bốn phản hồi và chấp nhận `0`. Nếu hết dòng giữa lúc thử lại, ứng dụng thoát như hiện tại.

### Mức 2 — Lọc sách theo tên

- **Mục tiêu.** Thêm mục `12` để tìm một phần tên sách, không phân biệt hoa thường.
- **File cần chỉnh hoặc tạo.** `view/ConsoleView.java`, `controller/LibraryController.java`, `model/LibraryService.java`.
- **Gợi ý hướng làm.** Nối thêm nhánh theo `controller/LibraryController.java:execute:58–65`, cập nhật `view/ConsoleView.java:readChoice:21–32` và thông báo phạm vi menu. Dùng `Locale.ROOT` khi chuẩn hóa chuỗi tìm kiếm và tận dụng cách in trạng thái của `view/ConsoleView.java:showBooks:73–81`. Giữ quy tắc khóa mã hiện tại ở `model/LibraryService.java:requireBook:116–121`.
- **Tiêu chí hoàn thành.** Tìm `java` khớp tên `Core Java`. Kết quả giữ thứ tự thêm và hiển thị đúng trạng thái. Từ khóa rỗng được hỏi lại. Truy vấn vắng kết quả có thông báo riêng và không sửa kho sách.

### Mức 3 — Tách parser ngày trễ và kiểm thử biên

- **Mục tiêu.** Tách quy tắc parse và kiểm tra ngày khỏi thao tác nhắc nhập để kiểm thử cả đầu vào hợp lệ và không hợp lệ mà không cần `Scanner`.
- **File cần chỉnh hoặc tạo.** `view/ConsoleView.java`, lớp parser mới trong package phù hợp và một lớp test cùng package dưới `../../../../../../test/java/month2_oop_errors/week6/project`.
- **Gợi ý hướng làm.** Từ `view/ConsoleView.java:readDaysLate:55–66`, tách hàm thuần nhận chuỗi và trả giá trị hoặc loại lỗi có ý nghĩa. View giữ vòng lặp và chọn thông báo. Có thể dùng JUnit 5 `@ParameterizedTest` cùng `@CsvSource` để mô tả đầu vào và kỳ vọng, triển khai dựa trên cấu hình `Stage1/pom.xml:dependencies:16–23`. Repo đã có ví dụ kiểm thử tham số dùng `@MethodSource` tại `Stage1/src/test/java/month2_oop_errors/week6/project/LibraryServiceTest.java:policiesRespectTheSameContract:112–119`.
- **Tiêu chí hoàn thành.** Test độc lập kiểm tra ít nhất `0`, `3`, `2147483647`, `2147483648`, `-1`, `5.0`, chuỗi trắng và `abc`. Luồng console vẫn báo đúng lỗi, nhập lại được và thoát khi EOF.

### Mức 4 — Lưu và nạp danh mục sách qua CSV

- **Mục tiêu.** Giữ danh mục sách qua nhiều phiên. Bài này giới hạn lưu bền vững ở sách để chưa phải thiết kế liên kết với thành viên và phiếu mượn.
- **File cần chỉnh hoặc tạo.** `LibraryApp.java`, `model/LibraryService.java`, một interface kho sách và lớp cài đặt CSV mới, cùng test dùng thư mục tạm.
- **Gợi ý hướng làm.** Dùng repository làm ranh giới đọc/ghi. Nạp trước khi gọi menu và tái sử dụng `model/Book.java:Book:5–8` cùng `model/LibraryService.java:addBook:27–34` để kiểm tra bất biến. Dùng `java.nio.file.Files`, `StandardCharsets.UTF_8` và `try-with-resources` để tự đóng tài nguyên. Quy định rõ cách xử lý dấu phẩy và dấu ngoặc kép trong tên sách. Ghi bản mới vào tệp tạm cùng thư mục và chỉ thay bản chính sau khi ghi thành công.
- **Tiêu chí hoàn thành.** Với tệp thiếu, phiên bắt đầu bằng kho trống. Sau khi lưu và chạy lại, tên tiếng Việt và mã sách giữ nguyên. Dòng lỗi hoặc mã trùng có số dòng và thông báo rõ. Nếu lưu thất bại, bản hợp lệ cũ còn nguyên.

## 7. Phần chưa xác nhận và không đọc được

- **Đã đọc** toàn bộ 16 file Java của ứng dụng, hai file kiểm thử JUnit tương ứng, hai POM và tài liệu chạy ứng dụng. Hai kịch bản ở mục 2 và trường hợp EOF giữa đăng ký đã chạy trực tiếp với đầu ra biên dịch trong thư mục tạm. Bộ 12 test JUnit trên bản sao tạm chạy thành công bằng Maven offline. Phiên bản đã xác nhận là Java/Javac 25.0.2 và Maven 3.9.9.
- **Đầu ra biên dịch và báo cáo kiểm thử có sẵn**. Tìm thấy các file `.class` và báo cáo trong `../../../../../../../target`, bị bỏ qua theo `.gitignore:1`. Các file này không dùng làm dẫn chứng cho phiên hiện tại. Không thấy JAR trong repo hoặc thư mục đầu ra `bin/`, `out/` của ứng dụng. Các JAR ở bản cài Maven và kho phụ thuộc cục bộ nằm ngoài phạm vi đọc source.
- **Tệp bị ignore ngoài phạm vi**. Git liệt kê `../../../../../../../../.idea/compiler.xml`, `.idea/jarRepositories.xml`, `.idea/workspace.xml`, `Stage1/src/main/java/.DS_Store` và `skills/`. Chúng được bỏ qua cùng đầu ra build khi phân tích hành vi ứng dụng. Không gặp file nguồn cần đọc bị từ chối quyền đọc hoặc quá lớn.
- **Dữ liệu mẫu**. Không thấy tệp `.txt`, `.csv` hay `.json` thuộc package ứng dụng. Các ví dụ `B1` và `M1` được người dùng nhập trong phiên. Nguồn theo `README.md:12–27`, `controller/LibraryController.java:execute:46–57`, `model/LibraryService.java:books/members/activeLoans/messages:14–17`.
- **Kiểm tra sơ đồ**. Đã rà ba khối Mermaid, định danh, nhãn, cặp mở/đóng và giới hạn số nút, thành phần tham gia và thông điệp. `mmdc` không có trong PATH, nên chưa xác nhận hiển thị bằng Mermaid CLI.
- **Đối chiếu vùng chỉ đọc**. Danh sách đường dẫn và SHA-256 của các file `.java`, `.txt`, `.csv`, `.json` và `.class` trong `../../../../../..` khớp trước và sau. Tài liệu này là file mới trong `` ở thư mục gốc.

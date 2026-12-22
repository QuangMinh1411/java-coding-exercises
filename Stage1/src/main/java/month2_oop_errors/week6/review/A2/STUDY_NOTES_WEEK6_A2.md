# Phân tích A2 — Kế thừa, composition và mượn/trả sách

Ngày phân tích: 22/12/2026. Tuân thủ `../../../../../../../../AGENT.md` ở gốc repository: chỉ đọc mã nguồn, chỉ tạo tài liệu này.

## 1. Tổng quan, môi trường và bản đồ class

### Phạm vi và quy ước dẫn chứng

Phạm vi chính là ``, mở rộng sang các lớp được import và hai lớp kiểm thử A2. Đây là phân tích sâu bài A2 trong project bài tập Java, không phải kiểm toán toàn bộ các bài khác. A2 dùng lại mã của tuần 5 và tuần 6 thay vì tự chứa toàn bộ nghiệp vụ. Căn cứ: `A2/A2Demo.java:main():3–13,20–56`.

Để dẫn chứng ngắn nhưng vẫn xác định được file:

| Tiền tố trong tài liệu | Đường dẫn tính từ gốc repository |
|---|---|
| `A2/` | `` |
| `W5/` | `../../../week5` |
| `W6/` | `../..` |
| `T/` | `../../../../../../test/java/month2_oop_errors/week6/review/A2` |

**Logic thật:** bài minh họa kế thừa (inheritance), kết hợp đối tượng (composition), ghi đè (override), nạp chồng (overload), đa hình (polymorphism), và chuyển trạng thái mượn/trả theo mã bản sách. Không có menu, nhập bàn phím, đọc file hay ghi file trong luồng A2. Dữ liệu được viết sẵn tại `A2/A2Demo.java:main():21–56`.

### Môi trường và cách chạy

- Gốc project dùng Maven với `packaging=pom`, khai báo module `Stage1`, cấu hình mức nguồn/đích Java 25 và UTF-8. Dẫn chứng: `pom.xml:<packaging>,<modules>,<properties>`.
- `Stage1` kế thừa POM gốc, có JUnit Jupiter 5.11.4 ở phạm vi test và Surefire 3.5.4. Dẫn chứng: `Stage1/pom.xml:<parent>,<dependencies>,<build>`.
- Quan sát trực tiếp: `java -version` trả OpenJDK Temurin `25.0.5.1+2-LTS`, máy ảo 64 bit. `mvn -version` không chạy được vì PowerShell không tìm thấy lệnh `mvn`; chưa kết luận Maven không được cài ở vị trí khác.
- Chưa biên dịch hoặc thực thi test trong lần phân tích này. Các kết quả bên dưới là suy diễn từng bước từ mã nguồn, không phải log chạy thực tế.

**[Kiến thức bổ sung]** Khi Maven và JDK 25 đã được cấu hình, có thể chạy từ gốc repository:

```powershell
mvn -pl Stage1 -am compile
java -cp Stage1/target/classes month2_oop_errors.week6.review.A2.A2Demo
mvn -pl Stage1 '-Dtest=CompositionOverrideTest,BorrowReturnTest' test
```

Các lệnh trên chỉ là hướng dẫn, chưa được thực hiện. Maven biên dịch cả module nên lỗi ở bài khác cũng có thể ngăn chạy A2; lần phân tích này chưa xác nhận tình trạng đó. Căn cứ phạm vi module: `pom.xml:<modules>`; điểm vào: `A2/A2Demo.java:main():20`.

Kiến thức tiên quyết: constructor, trường `private/final`, `extends/implements`, kiểu khai báo và kiểu thực tế, interface, `List/Map`, ngoại lệ, và kiểm thử JUnit. Những khái niệm này xuất hiện tại `A2/InheritedFeeReceiptFormatter.java:format():6–10`, `W6/wednesday/LibraryFeeService.java:LibraryFeeService():8–11`, `W6/thursday/LibraryService.java:borrow():30–38`, `T/CompositionOverrideTest.java:compositionMatchesInheritance():27–32`.

### Bản đồ class

| File/class | Vai trò và điểm đọc quan trọng |
|---|---|
| `A2/A2Demo.java` | Điểm vào `main():20–56`; constructor riêng `A2Demo():17` ngăn tạo đối tượng demo từ bên ngoài. |
| `A2/InheritedFeeReceiptFormatter.java` | `format():9–10` ghi đè `format(int)`, thêm nhãn sau khi gọi `super.format()`. |
| `A2/counterexamples/OverloadedFeeReceiptFormatter.java` | `format():11–12` nhận `Integer`, là phản ví dụ có chủ đích. |
| `W6/wednesday/FeeAmountFormatter.java` | `format():4–5` chuyển phí thành chuỗi đơn vị. |
| `W6/wednesday/FeeReceiptFormatter.java` | Constructor `:8–9` nhận formatter; `format():12–13` ủy quyền rồi thêm nhãn. |
| `W6/tuesday/FeePolicy.java` | `calculateFee():11` là hợp đồng tính phí. |
| `W6/tuesday/StandardFeePolicy.java` | `calculateFee():6–10`: phí bằng hai lần số ngày trễ. |
| `W6/tuesday/GraceFeePolicy.java` | `calculateFee():6–11`: miễn ba ngày đầu. |
| `W6/tuesday/ChildrenFeePolicy.java` | `calculateFee():6–10`: miễn phí, vẫn từ chối ngày âm. Chỉ được test A2 dùng, không được demo gọi. |
| `W6/wednesday/LibraryFeeService.java` | `calculateLateFee():14–15` chuyển tiếp sang policy được truyền qua constructor. |
| `W6/thursday/LibraryService.java` | `borrow():30–38`, `returnBook():47–54`; chứa catalog tuần 5 và map lượt mượn đang mở. |
| `W5/thursday/LibraryService.java` | `addBook():18–25`, `registerMember():33–40`, `findById():58–64`, `findMemberById():44–50`: danh mục trong bộ nhớ. |
| `W5/monday/Book.java` | Hai constructor `:10–25`, `requireText():50–55`, `setTitle():37–38`. ID không đổi, tiêu đề có thể đổi. |
| `W5/wednesday/Member.java` | Constructor `:7–12`, getter `:15–20`; chứa mã và tên thành viên. |
| `W5/wednesday/Loan.java` | Constructor `:11–19`, `markReturned():34–35`; `calculateLoanDays():38–45` không được demo A2 gọi. |
| `T/CompositionOverrideTest.java` | Test định dạng, delegation, policy và lỗi: `compositionMatchesInheritance()`, `delegatesToAnAlternativeAmountFormatter()`, `policyVariantsThroughTheSameService()`, `rejectsInvalidInputs()`, `counterexampleLosesReceiptLabelThroughBaseType()`. |
| `T/BorrowReturnTest.java` | Test độc lập các bản cùng ISBN, mượn trùng, trả sai, mã không hợp lệ và đăng ký sai: `sameIsbnCopiesRemainIndependent()` đến `oneMemberMayBorrowBothCopies()`. |

## 2. Luồng chạy end-to-end và dry-run

### Luồng tổng thể

1. `main()` tạo formatter kế thừa và formatter composition. Đối tượng composition nhận một `FeeAmountFormatter` riêng qua constructor. Dẫn chứng: `A2/A2Demo.java:main():21–22`.
2. Lặp qua mảng gồm Standard và Grace. Mỗi lượt tạo `LibraryFeeService`, tính phí với `daysLate=5`, in hai cách định dạng cạnh nhau. Đây là vòng lặp policy, không phải vòng lặp menu. Dẫn chứng: `A2/A2Demo.java:main():23–27`.
3. Gán đối tượng phản ví dụ vào biến kiểu cha và gọi `format(4)`, sau đó in kết quả override đúng. Dẫn chứng: `A2/A2Demo.java:main():29–31`.
4. Tạo thư viện mới, đăng ký B1/B2 cùng ISBN và M1/M2; mượn cả hai bản. Catalog giữ sách/thành viên, map giữ lượt đang mở. Dẫn chứng: `A2/A2Demo.java:main():33–41`; `W6/thursday/LibraryService.java:addBook():16–17,registerMember():20–21,borrow():30–38`.
5. Thử mượn trùng và trả hai lần; bắt `IllegalStateException` ở console. Trả xong B1 thì M2 được mượn lại; cuối cùng trả cả hai bản. Dẫn chứng: `A2/A2Demo.java:main():42–56`.

Không có bước parse từ chuỗi nhập liệu, nạp file hoặc lưu dữ liệu. Validation diễn ra tại constructor và service nhận tham số. Dẫn chứng: `A2/A2Demo.java:main():20–56`; `W5/monday/Book.java:Book():18–25`; `W6/thursday/LibraryService.java:borrow():30–38`.

### Dry-run 1 — Thành công

Kịch bản kết hợp tính phí và một chu kỳ mượn/trả. Đây là mô phỏng đọc code.

| Bước | Biến/trạng thái và nhánh rẽ | Kết quả | Dẫn chứng |
|---|---|---|---|
| 1 | `policy=Standard`, `daysLate=5`; kiểm tra âm là false | `fee=10`; cả hai formatter trả `Phí trả muộn: 10 đơn vị` | `W6/tuesday/StandardFeePolicy.java:calculateFee():6–10`; `A2/A2Demo.java:main():24–26` |
| 2 | Đổi sang Grace; `chargeableDays=max(0,5-3)=2` | `fee=4`; cả hai formatter trả `Phí trả muộn: 4 đơn vị` | `W6/tuesday/GraceFeePolicy.java:calculateFee():6–11` |
| 3 | Tạo catalog có B1/B2, M1/M2; `activeLoans={}` | Chưa có lượt mượn | `A2/A2Demo.java:main():33–37`; `W6/thursday/LibraryService.java:<khởi tạo trường>:12–14` |
| 4 | `borrow(B1,M1)`: sách có, thành viên có, `containsKey(B1)=false` | `{B1 → L1}`, L1 chứa M1, `returned=false` mặc định | `W6/thursday/LibraryService.java:borrow():31–38`; `W5/wednesday/Loan.java:Loan():7–19` |
| 5 | `borrow(B2,M2)` vượt qua cùng ba kiểm tra | `{B1 → L1, B2 → L2}` dù cùng ISBN | `A2/A2Demo.java:main():34–40`; `W6/thursday/LibraryService.java:borrow():30–38` |
| 6 | `returnBook(B1)` tìm được sách, `remove(B1)` trả L1 | Map còn B2; L1 `returned=true`, trả chính L1 về caller | `W6/thursday/LibraryService.java:returnBook():48–54` |
| 7 | `borrow(B1,M2)`: không còn khóa B1 | Tạo L3 mới cho M2; L1 vẫn chứa M1 và đã trả | `W6/thursday/LibraryService.java:borrow():38`; `T/BorrowReturnTest.java:sameIsbnCopiesRemainIndependent():34–43` |
| 8 | Trả B1 rồi B2 | Map rỗng, hai lời gọi trả về phiếu thuộc M2 | `A2/A2Demo.java:main():55–56`; `W6/thursday/LibraryService.java:returnBook():47–54` |

**[Kiến thức bổ sung]** Trường `boolean` của đối tượng Java mặc định là `false`, giải thích trạng thái ban đầu khi constructor không gán `returned`. Trường liên quan: `W5/wednesday/Loan.java:Loan():9–20`.

### Dry-run 2 — Lỗi nhưng giữ trạng thái

Tiền điều kiện: B1 đang có L1 của M1, B2 có L2 của M2; các thành viên đều hợp lệ.

1. `borrow("B1","M2")` gọi `requireBook()`: tìm thấy B1, không ném lỗi. Dẫn chứng: `W6/thursday/LibraryService.java:borrow():31,requireBook():57–60`.
2. `findMemberById("M2")` trả thành viên, nhánh lỗi thành viên bị bỏ qua. Dẫn chứng: `W6/thursday/LibraryService.java:borrow():32–34`; `W5/thursday/LibraryService.java:findMemberById():44–50`.
3. `activeLoans.containsKey("B1")=true`; ném `IllegalStateException` trước `put()`. Map vẫn là `{B1→L1, B2→L2}`, không thay M1 bằng M2. Dẫn chứng: `W6/thursday/LibraryService.java:borrow():35–38`; `T/BorrowReturnTest.java:duplicateBorrowKeepsOriginalBorrower():48–52`.
4. `main()` bắt lỗi và in `Mượn trùng B1: IllegalStateException`, rồi tiếp tục trả B1. Dẫn chứng: `A2/A2Demo.java:main():42–48`.
5. Trả B1 lần hai: sách tồn tại nhưng `remove(B1)=null`; ném `IllegalStateException`, map vẫn chỉ còn B2. `main()` in thông báo rồi tiếp tục mượn lại B1. Dẫn chứng: `W6/thursday/LibraryService.java:returnBook():48–54`; `A2/A2Demo.java:main():49–55`.

## 3. Sơ đồ trực quan Mermaid

### Kiến trúc và chiều dữ liệu

Sơ đồ có 14 node, gom các policy/model thành nhóm để dễ đọc. Các quan hệ dựa trên import và lời gọi thật tại `A2/A2Demo.java:main():21–56`, `W6/wednesday/LibraryFeeService.java:calculateLateFee():14–15`, `W6/wednesday/FeeReceiptFormatter.java:format():12–13`, `W6/thursday/LibraryService.java:borrow():30–38,returnBook():47–54`.

```mermaid
flowchart TD
    subgraph Console["Tầng chạy demo"]
        Main["A2Demo.main"]
        Out["Console: System.out"]
    end
    subgraph Phi["Tính phí và định dạng"]
        FeeSvc["LibraryFeeService"]
        Policy["FeePolicy: Standard / Grace"]
        Inherited["InheritedFeeReceiptFormatter"]
        Receipt["FeeReceiptFormatter"]
        Amount["FeeAmountFormatter"]
        Wrong["OverloadedFeeReceiptFormatter"]
    end
    subgraph MuonTra["Nghiệp vụ và trạng thái trong bộ nhớ"]
        Library["LibraryService tuần 6"]
        Catalog["LibraryService tuần 5"]
        Books["ArrayList sách"]
        Members["ArrayList thành viên"]
        Active["HashMap: bookId sang Loan"]
        Model["Book / Member / Loan"]
    end
    Main --> FeeSvc
    FeeSvc --> Policy
    Main --> Inherited
    Inherited -->|"super.format"| Amount
    Main --> Receipt
    Receipt -->|"amountFormatter.format"| Amount
    Main --> Wrong
    Wrong -->|"Kế thừa format với int"| Amount
    Main --> Library
    Library --> Catalog
    Catalog --> Books
    Catalog --> Members
    Library --> Active
    Active --> Model
    Main --> Out
```

### Trình tự mượn sách: thành công và lỗi mượn trùng

Giả sử sách/thành viên đã đăng ký. Nhánh lỗi sách hoặc thành viên được giải thích ở phần 4; sơ đồ tập trung lỗi mượn trùng.

```mermaid
sequenceDiagram
    autonumber
    participant Main as "A2Demo"
    participant Service as "LibraryService tuần 6"
    participant Catalog as "Catalog tuần 5"
    participant Active as "Map lượt đang mở"
    participant Loan as "Đối tượng Loan"
    Main->>Service: "borrow(B1, M2)"
    Service->>Catalog: "findById(B1) qua requireBook"
    Catalog-->>Service: "Book đã đăng ký"
    Service->>Catalog: "findMemberById(M2)"
    Catalog-->>Service: "Member đã đăng ký"
    Service->>Active: "containsKey(B1)"
    Active-->>Service: "Có hoặc không có khóa B1"
    alt "B1 đã có lượt mượn"
        Service-->>Main: "Ném IllegalStateException"
        Note over Main: "Bắt lỗi và in tên ngoại lệ"
    else "B1 chưa có lượt mượn"
        Service->>Loan: "new Loan(B1, M2)"
        Service->>Active: "put(B1, loan)"
        Service-->>Main: "Hoàn tất hàm void"
    end
```

| Bước trong sơ đồ | File:hàm |
|---|---|
| 1 | `A2/A2Demo.java:main():43` ở nhánh lỗi, `:54` ở lần mượn lại thành công |
| 2–3 | `W6/thursday/LibraryService.java:requireBook():57–60`; `W5/thursday/LibraryService.java:findById():58–64` |
| 4–5 | `W6/thursday/LibraryService.java:borrow():32`; `W5/thursday/LibraryService.java:findMemberById():44–50` |
| 6–7 | `W6/thursday/LibraryService.java:borrow():35` |
| 8, nhánh lỗi | `W6/thursday/LibraryService.java:borrow():36`; `A2/A2Demo.java:main():44–45` |
| 9–11, nhánh thành công | `W6/thursday/LibraryService.java:borrow():38–39`; `W5/wednesday/Loan.java:Loan():11–19` |

### Quan hệ class

`LibraryW5` và `LibraryW6` dưới đây là bí danh cho hai lớp cùng tên `LibraryService` ở hai package khác nhau. Mũi tên phụ thuộc từ `Loan` đến model chỉ thể hiện tham chiếu bằng ID, không phải giữ đối tượng trực tiếp. Dẫn chứng: `W6/thursday/LibraryService.java:<khởi tạo trường>:12–14`; `W5/wednesday/Loan.java:Loan():7–19`.

```mermaid
classDiagram
    class A2Demo {
        +main(String[] args)$ void
    }
    class FeeAmountFormatter {
        +format(int fee) String
    }
    class InheritedFeeReceiptFormatter {
        +format(int fee) String
    }
    class OverloadedFeeReceiptFormatter {
        +format(Integer fee) String
    }
    class FeeReceiptFormatter {
        -FeeAmountFormatter amountFormatter
        +format(int fee) String
    }
    class FeePolicy {
        <<interface>>
        +calculateFee(int daysLate) int
    }
    class StandardFeePolicy
    class GraceFeePolicy
    class ChildrenFeePolicy
    class LibraryFeeService {
        -FeePolicy feePolicy
        +calculateLateFee(int daysLate) int
    }
    class LibraryW6 {
        +borrow(String bookId, String memberId) void
        +returnBook(String bookId) Loan
    }
    class LibraryW5 {
        +findById(String id) Book
        +findMemberById(String id) Member
    }
    class Book
    class Member
    class Loan {
        -String bookId
        -String memberId
        -boolean returned
        +markReturned() void
    }
    FeeAmountFormatter <|-- InheritedFeeReceiptFormatter
    FeeAmountFormatter <|-- OverloadedFeeReceiptFormatter
    FeeReceiptFormatter o-- FeeAmountFormatter : "Nhận qua constructor"
    FeePolicy <|.. StandardFeePolicy
    FeePolicy <|.. GraceFeePolicy
    FeePolicy <|.. ChildrenFeePolicy
    LibraryFeeService o-- FeePolicy : "Nhận qua constructor"
    LibraryW6 *-- LibraryW5 : "Tự tạo catalog"
    LibraryW6 --> Loan : "Lưu lượt đang mở"
    LibraryW5 --> Book : "Danh sách sách"
    LibraryW5 --> Member : "Danh sách thành viên"
    Loan ..> Book : "Lưu bookId"
    Loan ..> Member : "Lưu memberId"
    A2Demo ..> LibraryW6
    A2Demo ..> LibraryFeeService
    A2Demo ..> FeeReceiptFormatter
    A2Demo ..> InheritedFeeReceiptFormatter
    A2Demo ..> OverloadedFeeReceiptFormatter
```

**[Kiến thức bổ sung]** Bài gọi việc chứa và ủy quyền cho đối tượng khác là composition. Trên sơ đồ UML, dùng hình thoi rỗng cho dependency được truyền từ ngoài để không khẳng định sở hữu vòng đời độc quyền. Trường liên quan: `W6/wednesday/FeeReceiptFormatter.java:FeeReceiptFormatter():6–9`; `W6/wednesday/LibraryFeeService.java:LibraryFeeService():8–11`.

Không thêm ER diagram vì luồng này không có các file dữ liệu liên kết theo ID. Căn cứ: toàn bộ `A2/A2Demo.java:main():20–56` và trạng thái ở `W6/thursday/LibraryService.java:<khởi tạo trường>:12–14`.

## 4. Cấu trúc dữ liệu, OOP, xử lý lỗi và bẫy Java console

### Cấu trúc dữ liệu và độ phức tạp

Gọi B là số sách, M là số thành viên, L là số lượt đang mở. Bảng Big O dưới đây bỏ qua độ dài mã và thông báo, xem thao tác so sánh/băm ID là chi phí hằng số.

| Thao tác | Cách thực hiện thật | Big O và lý do |
|---|---|---|
| Tìm sách/thành viên | Duyệt `ArrayList`, so sánh `getId().equals(id)` | O(B) / O(M). `W5/thursday/LibraryService.java:findById():58–64,findMemberById():44–50` |
| Đăng ký | Kiểm tra null, tìm trùng, rồi `add()` | O(B) / O(M) khấu hao; phần tìm trùng chi phối. `W5/thursday/LibraryService.java:addBook():18–25,registerMember():33–40` |
| Mượn | Tìm sách, tìm thành viên, `containsKey()`, tạo và `put()` Loan | O(B+M) trung bình, không phải O(1) cho cả hàm. `W6/thursday/LibraryService.java:borrow():30–38` |
| Trả | Tìm sách, `remove()`, đổi cờ và trả Loan | O(B) trung bình. `W6/thursday/LibraryService.java:returnBook():47–54` |
| Lấy snapshot sách | `List.copyOf(books)` | O(B) thời gian/bộ nhớ; không được A2 gọi. `W5/thursday/LibraryService.java:booksSnapshot():68–69` |
| Tính/định dạng phí | Phép tính số nguyên, chuyển tiếp và tạo chuỗi ngắn | O(1) với miền `int` cố định. `W6/tuesday/StandardFeePolicy.java:calculateFee():6–10`; `W6/wednesday/FeeReceiptFormatter.java:format():12–13` |

**[Kiến thức bổ sung]** `HashMap` thường có thời gian trung bình O(1) cho tra cứu/cập nhật khi băm phân bố tốt; đây không phải bảo đảm worst-case O(1). Trạng thái lưu trữ là O(B+M+L), cộng dữ liệu chuỗi và các tham chiếu mà caller còn giữ. Map được khai báo tại `W6/thursday/LibraryService.java:<khởi tạo trường>:14`.

**[Suy đoán]** `ArrayList` ở catalog có thể phục vụ mục tiêu bài học duyệt danh sách; code không nêu lý do tác giả chọn nó. Với nhu cầu tìm theo ID nhiều, đổi catalog sang `Map` có thể giảm chi phí tra cứu trung bình. Ngược lại, map lượt mượn hiện tại biểu diễn tự nhiên quy tắc “một khóa bookId, tối đa một lượt đang mở”. Căn cứ cấu trúc hiện tại: `W5/thursday/LibraryService.java:<khởi tạo trường>:10–11`; `W6/thursday/LibraryService.java:borrow():35–38`.

### OOP và lý do kỹ thuật

- Kế thừa tái sử dụng `FeeAmountFormatter.format()` qua `super`, nhưng gắn lớp con với lớp cha. Composition nhận formatter qua constructor nên có thể thay cách định dạng bằng một đối tượng khác. Test đã tiêm formatter trả đơn vị “điểm” và đếm đúng một lần gọi. Dẫn chứng: `A2/InheritedFeeReceiptFormatter.java:format():9–10`; `W6/wednesday/FeeReceiptFormatter.java:FeeReceiptFormatter():8–9,format():12–13`; `T/CompositionOverrideTest.java:delegatesToAnAlternativeAmountFormatter():37–48`.
- `LibraryFeeService` phụ thuộc hợp đồng `FeePolicy`, không viết nhánh `if` cho từng policy. Thay policy ở constructor thay đổi cách tính. Đây là tiêm phụ thuộc qua hàm dựng (constructor dependency injection). Dẫn chứng: `W6/wednesday/LibraryFeeService.java:LibraryFeeService():10–11,calculateLateFee():14–15`; `A2/A2Demo.java:main():23–24`.
- Kiểu khai báo `FeeAmountFormatter wrong` chỉ cung cấp `format(int)`. Overload được chọn khi biên dịch; đối tượng phản ví dụ không override chữ ký này. Vì vậy `wrong.format(4)` trả `4 đơn vị`. Với biến kiểu lớp con, `format(Integer.valueOf(4))` mới chọn overload có nhãn. Dẫn chứng: `A2/A2Demo.java:main():29–30`; `A2/counterexamples/OverloadedFeeReceiptFormatter.java:format():11–12`; `T/CompositionOverrideTest.java:counterexampleLosesReceiptLabelThroughBaseType():88–96`.
- `@Override` ở bản đúng giúp trình biên dịch xác nhận chữ ký; thêm nó vào `format(Integer)` của phản ví dụ sẽ không hợp lệ vì lớp cha nhận `int`. Dẫn chứng: `A2/InheritedFeeReceiptFormatter.java:format():8–10`; `W6/wednesday/FeeAmountFormatter.java:format():4`; lời giải thích có sẵn tại `A2/counterexamples/OverloadedFeeReceiptFormatter.java:<Javadoc>:5–8`.
- Console I/O nằm ở `main()`; service không đọc `Scanner` hay in `System.out`, nên test nghiệp vụ trực tiếp được. Dẫn chứng: `A2/A2Demo.java:main():20–56`; `W6/thursday/LibraryService.java:borrow():30–38,returnBook():47–54`; `T/BorrowReturnTest.java:setUp():21–26`.
- Không thấy lạm dụng `static` trong phần này: `main` là điểm chạy; `Book.requireText()` không cần trạng thái đối tượng; `Loan.calculateLoanDays()` chỉ dùng hai tham số ngày. `var` trong demo vẫn là kiểu cố định được suy luận khi biên dịch. Dẫn chứng: `A2/A2Demo.java:main():20–22`; `W5/monday/Book.java:requireText():50–55`; `W5/wednesday/Loan.java:calculateLoanDays():38–45`.
- `final` ở tham chiếu catalog/map ngăn gán lại tham chiếu, không làm collection bất biến. `synchronized` ở các API tuần 6 khóa cùng đối tượng service, giữ liền mạch việc kiểm tra rồi cập nhật khi gọi qua các API đó. Chưa có test đa luồng A2 để xác nhận rộng hơn. Dẫn chứng: `W6/thursday/LibraryService.java:<khởi tạo trường>:12–14,addBook():16,registerMember():20,borrow():30,returnBook():47`.
- `Book`, `Member`, `Loan` không tự định nghĩa `equals()/hashCode()` hoặc `Comparable`. Luồng hiện tại so ID bằng `String.equals()` và dùng khóa map kiểu `String`, nên không dựa vào giá trị bằng nhau của model. Dẫn chứng: toàn bộ `W5/monday/Book.java`, `W5/wednesday/Member.java`, `W5/wednesday/Loan.java`; `W5/thursday/LibraryService.java:findById():60,findMemberById():46`.
- Không có `enum` hoặc `record` trong phạm vi mã A2 và các dependency đã đọc; không có quyết định thiết kế tương ứng cần gán cho tác giả. Căn cứ: các khai báo class/interface trong bản đồ phần 1.

### Các giới hạn và bẫy có thật

| Điểm cần chú ý | Hành vi và ảnh hưởng có căn cứ |
|---|---|
| ISBN khác mã bản sách | Hai đối tượng B1/B2 cùng ISBN được mượn độc lập; khóa là bookId. Đây là chủ ý của bài. `A2/A2Demo.java:main():34–40`; `W6/thursday/LibraryService.java:borrow():35–38` |
| `copies` không tham gia kiểm tra mượn | Book có `copies=0` vẫn có thể đăng ký và được mượn một lượt theo ID; `copies>1` cũng không mở thêm lượt đồng thời trên cùng ID. Đây là giới hạn mô hình cần thống nhất khi mở rộng, không phải lỗi của bài minh họa mỗi ID là một bản vật lý. `W5/monday/Book.java:Book():10–25`; `W6/thursday/LibraryService.java:borrow():30–38` |
| Chuẩn hóa ID chưa đồng nhất | Book trim ID khi tạo; Member chỉ chặn null/blank, giữ nguyên khoảng trắng; service tra cứu khớp chính xác, không trim đầu vào. `Book(" B1 ",...)` lưu B1, nhưng `Member(" M1 ",...)` lưu cả khoảng trắng. `W5/monday/Book.java:requireText():50–55`; `W5/wednesday/Member.java:Member():7–12`; `W5/thursday/LibraryService.java:findById():58–64,findMemberById():44–50` |
| Tên thành viên | Có thể null/rỗng vì constructor chỉ validate ID. Demo dùng tên hợp lệ nên chưa bộc lộ vấn đề. `W5/wednesday/Member.java:Member():7–12`; `A2/A2Demo.java:main():36–37` |
| Chưa nối phí vào trả sách | `returnBook()` chỉ xóa map, đổi cờ và trả Loan; không tính ngày trễ hoặc gọi fee service. Hàm ngày của Loan không lưu ngày vào phiếu. `W6/thursday/LibraryService.java:returnBook():47–54`; `W5/wednesday/Loan.java:calculateLoanDays():38–45` |
| Không giữ lịch sử trong service | Phiếu đã trả bị xóa khỏi map; caller vẫn có thể giữ phiếu trả về. Khởi tạo service mới tạo trạng thái rỗng. `W6/thursday/LibraryService.java:<khởi tạo trường>:12–14,returnBook():49–54`; `A2/A2Demo.java:main():47` |
| Formatter không validate số âm | Gọi trực tiếp `format(-1)` tạo chuỗi phí âm. Policy thật chặn ngày âm nên demo không tạo phí âm theo đường này. `W6/wednesday/FeeAmountFormatter.java:format():4–5`; `W6/tuesday/StandardFeePolicy.java:calculateFee():7–10` |
| Unboxing null ở phản ví dụ | `format((Integer)null)` trên lớp con đi vào overload rồi tự mở hộp (unboxing) để gọi `super.format(int)`, gây `NullPointerException`. Demo không gọi nhánh này. `A2/counterexamples/OverloadedFeeReceiptFormatter.java:format():11–12` |

### Ngoại lệ và bẫy console

- Dữ liệu sai hoặc ID không tồn tại → `IllegalArgumentException`; trạng thái mượn/trả không hợp lệ → `IllegalStateException`. Thứ tự kiểm tra là sách → thành viên → đang mượn, nên sách thiếu được báo trước. Dẫn chứng: `W6/thursday/LibraryService.java:borrow():30–38,requireBook():57–60,returnBook():47–54`.
- Dependency null → `NullPointerException` ngay trong constructor nhờ `Objects.requireNonNull()`, giúp lỗi xuất hiện tại nơi cấu hình thay vì lúc sử dụng. Dẫn chứng: `W6/wednesday/FeeReceiptFormatter.java:FeeReceiptFormatter():8–9`; `W6/wednesday/LibraryFeeService.java:LibraryFeeService():10–11`.
- Ngày âm → `IllegalArgumentException`; Standard/Grace dùng `Math.multiplyExact()` để báo `ArithmeticException` khi vượt `int`. Standard nhận `1_073_741_824` sẽ tràn; Grace nhận `1_073_741_827` cũng tràn sau khi trừ 3. Dẫn chứng: `W6/tuesday/StandardFeePolicy.java:calculateFee():6–10`; `W6/tuesday/GraceFeePolicy.java:calculateFee():6–11`; `T/CompositionOverrideTest.java:rejectsInvalidInputs():74–83`.
- Hai `catch` trong demo in tên ngoại lệ, không nuốt lỗi im lặng; nhưng không phải bộ xử lý tất cả lỗi nghiệp vụ vì chỉ bắt lỗi trạng thái được dự kiến. Dẫn chứng: `A2/A2Demo.java:main():42–52`.
- Không có `Scanner`, nên không phát sinh trôi dòng, `InputMismatchException` hoặc đóng `System.in` sớm trong luồng này. Không có tài nguyên file để cần `try-with-resources`; cấu hình UTF-8 của Maven không đủ để khẳng định mọi terminal sẽ hiển thị tiếng Việt đúng. Dẫn chứng: `A2/A2Demo.java:main():20–56`; `pom.xml:<project.build.sourceEncoding>`.
- So sánh ID dùng `.equals()`, không dùng `==`. Vì ID lưu trong model không null theo constructor, `.equals(null)` ở tra cứu trả false rồi service báo không tìm thấy thay vì NPE. Dẫn chứng: `W5/thursday/LibraryService.java:findById():60,findMemberById():46`; `W5/monday/Book.java:requireText():50–55`; `W5/wednesday/Member.java:Member():7–12`.
- Phí dùng đơn vị nguyên `int`, không có bẫy làm tròn `double`. Vòng lặp demo có nối chuỗi từng dòng nhưng không tích lũy chuỗi dài qua các lượt. Dẫn chứng: `W6/tuesday/FeePolicy.java:calculateFee():5–11`; `A2/A2Demo.java:main():23–26`.

### Kiểm thử hiện có và khoảng trống

Đã đọc test bao phủ định dạng biên, delegation, ba policy, null/âm/tràn số, overload; mượn trùng, trả sai, nhiều bản cùng ISBN và ID không hợp lệ. Đây là phạm vi được viết trong test, chưa phải tuyên bố test pass. Dẫn chứng: `T/CompositionOverrideTest.java:compositionMatchesInheritance():24–33` đến `counterexampleLosesReceiptLabelThroughBaseType():86–97`; `T/BorrowReturnTest.java:sameIsbnCopiesRemainIndependent():29–44` đến `oneMemberMayBorrowBothCopies():102–109`.

Trong hai file test A2 chưa thấy kiểm thử đa luồng, chuẩn hóa ID khi khởi tạo Member, quy tắc `copies=0`, hoặc tích hợp trả sách với tính phí. Phần phí tích hợp hiện chưa có trong production code nên đây là hướng bổ sung yêu cầu, không phải khẳng định thiếu một tính năng đã cam kết. Căn cứ: toàn bộ hai file test trên; `W6/thursday/LibraryService.java:returnBook():47–54`.

## 5. Câu hỏi tự kiểm tra

1. Vì sao Standard và Grace cùng nhận 5 ngày nhưng in phí khác nhau?

<details><summary>Xem đáp án</summary>

Standard tính `5*2=10`. Grace chỉ tính `max(0,5-3)*2=4`. Service chuyển tiếp cho policy, formatter không tính phí. Dẫn chứng: `W6/tuesday/StandardFeePolicy.java:calculateFee():6–10`; `W6/tuesday/GraceFeePolicy.java:calculateFee():6–11`; `W6/wednesday/LibraryFeeService.java:calculateLateFee():14–15`.

</details>

2. Vì sao `wrong.format(4)` thiếu nhãn dù đối tượng là lớp con?

<details><summary>Xem đáp án</summary>

Lời gọi chọn `format(int)`; lớp con chỉ thêm `format(Integer)`, không override `format(int)`. Vì vậy bản lớp cha chạy. Dẫn chứng: `A2/A2Demo.java:main():29–30`; `A2/counterexamples/OverloadedFeeReceiptFormatter.java:format():11–12`; `T/CompositionOverrideTest.java:counterexampleLosesReceiptLabelThroughBaseType():88–96`.

</details>

3. Vì sao hai sách cùng ISBN vẫn mượn đồng thời được? Nếu một Book có `copies=2` thì sao?

<details><summary>Xem đáp án</summary>

Khóa lượt mượn là ID B1/B2, không phải ISBN. `copies` không được `borrow()` dùng; một ID vẫn chỉ có một lượt đang mở. Dẫn chứng: `A2/A2Demo.java:main():34–40`; `W6/thursday/LibraryService.java:borrow():30–38`.

</details>

4. Mượn trùng có thay người mượn cũ không? Trả xong mượn lại có dùng lại Loan cũ không?

<details><summary>Xem đáp án</summary>

Không thay: lỗi được ném trước `put()`. Sau khi trả, lượt cũ bị xóa; lần mượn lại tạo `new Loan`. Dẫn chứng: `W6/thursday/LibraryService.java:borrow():35–38,returnBook():49–54`; `T/BorrowReturnTest.java:duplicateBorrowKeepsOriginalBorrower():48–52,sameIsbnCopiesRemainIndependent():38–42`.

</details>

5. Có HashMap thì tại sao `borrow()` vẫn không có độ phức tạp trung bình O(1)?

<details><summary>Xem đáp án</summary>

Trước khi truy cập map, service tìm sách và thành viên bằng cách duyệt hai danh sách, nên tổng trung bình là O(B+M). Dẫn chứng: `W6/thursday/LibraryService.java:borrow():31–38`; `W5/thursday/LibraryService.java:findById():58–64,findMemberById():44–50`.

</details>

6. Gọi `returnBook()` đã tự động tính phí chưa? Vì sao service không giữ phiếu đã trả?

<details><summary>Xem đáp án</summary>

Chưa tính phí: hàm chỉ kiểm tra sách, xóa lượt đang mở, đánh dấu rồi trả Loan. Map chỉ lưu lượt đang mở nên phiếu đã trả không còn trong map, nhưng caller có thể giữ tham chiếu được trả về. Dẫn chứng: `W6/thursday/LibraryService.java:returnBook():47–54`; `A2/A2Demo.java:main():47–48`.

</details>

## 6. Bài tập tự mở rộng — Bốn cấp độ

Toàn bộ phần này là **[Kiến thức bổ sung]**, đề xuất luyện tập, chưa được triển khai và không sửa mã trong lần phân tích này. Gốc mở rộng là `A2/A2Demo.java:main():20–56`, service ở `W6/thursday/LibraryService.java:borrow():30–38,returnBook():47–54` và test A2 hiện có.

### Mức 1 — Nhập liệu và validation

- **Mục tiêu:** Tạo console tương tác cho mượn/trả; thống nhất quy tắc ID và báo lỗi dễ hiểu.
- **File cần chỉnh/tạo:** tạo `A2/A2Console.java`; cân nhắc chỉnh `W5/wednesday/Member.java` và thêm test tương ứng nếu quyết định chuẩn hóa dữ liệu ngay trong model.
- **Gợi ý:** Dùng một `Scanner`, đọc cả dòng rồi parse lựa chọn; quyết định rõ trim/case của ID; xử lý EOF; console bắt lỗi nghiệp vụ và tiếp tục. Tách việc sở hữu/đóng luồng nhập để không đóng `System.in` sớm. Căn cứ bất nhất hiện tại: `W5/monday/Book.java:requireText():50–55`; `W5/wednesday/Member.java:Member():7–12`.
- **Tiêu chí hoàn thành:** Nhập chữ vào lựa chọn số không làm dừng ứng dụng; ID trống/không tồn tại được báo rõ; lỗi không thay lượt đang mở; thoát/EOF kết thúc sạch; tiếng Việt hiển thị đúng trên terminal đã cấu hình UTF-8.

### Mức 2 — Tính năng menu và Java hiện đại

- **Mục tiêu:** Thêm lựa chọn xem lượt đang mở, lọc theo thành viên và sắp xếp theo bookId.
- **File cần chỉnh/tạo:** `A2/A2Console.java`, `W6/thursday/LibraryService.java`; tạo `A2/LoanView.java` dạng `record` cho dữ liệu hiển thị nếu phù hợp.
- **Gợi ý:** Dùng `switch` expression để chọn hành động; service trả snapshot thay vì lộ map thật; không dựa vào thứ tự duyệt `HashMap`. Căn cứ trạng thái: `W6/thursday/LibraryService.java:<khởi tạo trường>:14,borrow():38`.
- **Tiêu chí hoàn thành:** Danh sách rỗng có thông báo; lọc đúng người; thứ tự tăng dần ổn định theo bookId; trả sách làm lượt đó biến mất; caller không thể sửa map nội bộ qua dữ liệu trả về.

### Mức 3 — Tách lớp và kiểm thử

- **Mục tiêu:** Đưa điều phối console vào lớp dễ test, giữ nghiệp vụ tách I/O như service hiện tại.
- **File cần chỉnh/tạo:** tạo `A2/LibraryConsoleController.java`, test `T/LibraryConsoleControllerTest.java`; điều chỉnh `A2/A2Console.java` để chỉ ghép các dependency.
- **Gợi ý:** Nhận reader/writer hoặc abstraction tương đương qua constructor; tái dùng service thật cho kiểm thử trạng thái. JUnit 5 đã có trong `Stage1/pom.xml:<dependencies>`. Tham khảo kiểm thử lỗi giữ nguyên người mượn tại `T/BorrowReturnTest.java:duplicateBorrowKeepsOriginalBorrower():48–52`.
- **Tiêu chí hoàn thành:** Test tự động mô phỏng nhập sai → nhập lại → mượn → trả → thoát; không cần bàn phím thật; kiểm tra thông báo quan trọng và trạng thái nghiệp vụ, không khóa test vào mọi khoảng trắng của menu; test A2 cũ tiếp tục pass sau khi môi trường build sẵn sàng.

### Mức 4 — Lưu trữ bền vững và Repository

- **Mục tiêu:** Khôi phục danh mục và lượt đang mở sau khi tắt ứng dụng; có thể lưu thêm lịch sử nếu định nghĩa yêu cầu.
- **File cần chỉnh/tạo:** tạo `A2/persistence/LibraryRepository.java`, `A2/persistence/FileLibraryRepository.java` và test lưu/nạp; chỉnh service/controller để nhận repository. Không đổi file dữ liệu thật trong khi thử nghiệm, dùng thư mục tạm trong test.
- **Gợi ý:** Dùng `java.nio.file.Files`, charset UTF-8 tường minh, `try-with-resources` cho reader/writer hoặc stream cần đóng. Định nghĩa cách escape dữ liệu, kiểm tra trùng/thiếu ID khi nạp, nạp vào trạng thái tạm trước khi thay trạng thái đang dùng. Điểm xuất phát hiện chỉ có bộ nhớ tại `W6/thursday/LibraryService.java:<khởi tạo trường>:12–14`.
- **Tiêu chí hoàn thành:** Lưu rồi nạp giữ đúng sách, thành viên và người đang mượn; dữ liệu tiếng Việt round-trip đúng; lỗi định dạng không làm mất trạng thái đang dùng; báo lỗi I/O rõ ràng; bản sách đang mượn sau khi nạp vẫn bị từ chối mượn trùng; không rò tài nguyên file.

## 7. Phần chưa xác nhận / không đọc được

- Đã xác nhận JDK đang được lệnh `java` sử dụng là Temurin 25.0.5.1. Chưa xác nhận Project SDK trong IntelliJ hoặc `javac` có trỏ cùng bản đó hay không. Nguồn kiểm chứng: đầu ra `java -version`; cấu hình yêu cầu: `pom.xml:<maven.compiler.source>,<maven.compiler.target>`.
- Chưa xác nhận build/test thành công vì `mvn` không có trong PATH và không chạy compiler để giữ chế độ chỉ đọc mã. Hai file test đã được đọc, chưa được thực thi; lệnh chạy gợi ý có ở phần 1.
- Không thấy `.class`, `.jar`, `.txt`, `.csv`, `.json` trong thư mục A2 khi liệt kê. Không có dữ liệu mẫu cần thiết bị thiếu cho demo vì dữ liệu được tạo ở `A2/A2Demo.java:main():33–37`. Không đọc hay suy diễn nội dung binary của phần khác trong repository.
- Không phân tích toàn bộ bài ở tháng 1, A1, các buổi khác hoặc toàn bộ test suite; chỉ đọc dependency cần thiết cho A2 theo bản đồ phần 1. Vì thế tài liệu không khẳng định chất lượng/build của toàn repository.
- Không tìm thấy `mmdc` trong PATH. Đã rà soát thủ công ba khối Mermaid: hai `subgraph` nghiệp vụ cùng một `subgraph` console đều đóng `end`; nhánh `alt/else` đóng `end`; ID không dấu; nhãn quan hệ và nhãn tiếng Việt có dấu ngoặc kép; không dùng HTML hoặc dấu chấm phẩy trong sơ đồ. Chưa xác nhận bằng renderer Mermaid thực tế.
- Mã nguồn, dữ liệu và file `.class` không được tạo/sửa bởi lần phân tích này. Tài liệu Markdown này là đầu ra duy nhất; các thay đổi có sẵn trong working tree được giữ nguyên.

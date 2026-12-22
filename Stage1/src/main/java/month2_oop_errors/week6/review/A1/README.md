# A1 — Module nền tảng: thông báo và chính sách phí trễ

[LibraryService.java](LibraryService.java) ghép hai bài bằng composition và
constructor dependency injection. Bài “NotificationSender và dependency injection”
đã dùng tên interface `Sender` trong package `monday`; A1 tái sử dụng interface
này cùng các implementation có sẵn để giữ một hợp đồng chung.

| Thành phần | Trách nhiệm |
| --- | --- |
| `monday.Sender` | Hợp đồng `void send(String message)` cho kênh thông báo. |
| `monday.ConsoleSender` | In ra console. |
| `monday.RecordingSender` | Mở rộng bài thông báo: lưu mỗi lời gọi, đúng thứ tự, kể cả trùng; trả snapshot chỉ đọc. |
| `tuesday.FeePolicy` | Hợp đồng `int calculateFee(int daysLate)`, ngày không âm, phí không tràn `int`. |
| `tuesday.StandardFeePolicy` | `daysLate * 2` đơn vị. |
| `tuesday.GraceFeePolicy` | `max(0, daysLate - 3) * 2` đơn vị. |
| `tuesday.ChildrenFeePolicy` | Mở rộng bài phí trễ: miễn toàn bộ phí với ngày không âm. |
| `review.A1.LibraryService` | Giữ sender và policy được tiêm vào; tính phí và điều phối gửi. |

Phía tạo service chọn chính sách; service không suy luận tuổi hoặc chọn policy
bằng `instanceof`/`switch`. Các implementation sender hiện tại chỉ dùng console
và bộ nhớ. Đơn vị phí là đơn vị quy ước, chưa quy đổi thành VND.

## Specs — Đặc tả dự án

### Mục tiêu và phạm vi

Module cung cấp ba thao tác cho ứng dụng thư viện: gửi thông báo tự do, tính phí
trả sách muộn và tính phí kèm gửi thông báo. Ứng dụng chọn kênh gửi và chính sách
phí lúc tạo service, rồi sử dụng cùng API cho mọi implementation hợp lệ.

| Vai trò / dữ liệu | Đặc tả |
| --- | --- |
| Bên gọi | Ứng dụng thư viện hoặc demo; chuẩn bị số ngày trễ, chọn policy và sender, xử lý kết quả/ngoại lệ. |
| `daysLate` | Số nguyên `int`, không âm; bên gọi đã tính số ngày trễ trước khi gọi module. |
| `fee` | Số nguyên `int` không âm theo đơn vị quy ước. |
| `message` | Chuỗi Unicode khác `null`; giữ nguyên khoảng trắng, cho phép chuỗi rỗng và nội dung trùng. |
| Trạng thái service | Hai dependency giữ bằng trường `final`; service không lưu lịch sử phí hoặc thông báo. |
| Trạng thái sender | `RecordingSender` lưu thông báo trong bộ nhớ theo thứ tự gọi; `ConsoleSender` ghi ra stdout. |

Phạm vi A1 chưa gồm quản lý sách/thành viên, mượn/trả, tính ngày từ lịch,
xác định tuổi hoặc điều kiện hưởng chính sách, thu tiền và lưu dữ liệu lâu dài.
`notifyMembers` gọi một sender cho một chuỗi; module không duyệt danh sách thành
viên hay xác nhận từng người đã nhận được thông báo.

### Quy tắc nghiệp vụ

| Mã | Quy tắc |
| --- | --- |
| BR-01 | Một service dùng đúng một policy và một sender được tiêm qua constructor. Dependency `null` bị từ chối ngay. |
| BR-02 | Mọi policy đều từ chối ngày âm, kể cả chính sách miễn phí Children. |
| BR-03 | Standard: `fee = daysLate * 2`. |
| BR-04 | Grace: `fee = max(0, daysLate - 3) * 2`; chỉ thu phần vượt 3 ngày. |
| BR-05 | Children: `fee = 0` với mọi ngày không âm. Bên gọi quyết định khi nào áp dụng. |
| BR-06 | Phí vượt miền `int` gây `ArithmeticException`; không trả về giá trị bị tràn. |
| BR-07 | `calculateLateFee` chỉ tính phí, không gọi sender. |
| BR-08 | Một lần `notifyMembers` hợp lệ gọi `send` đúng một lần với nguyên văn thông báo; không lọc trùng. |
| BR-09 | `notifyLateFee` tính phí một lần, gửi một thông báo `Phí trả muộn: N đơn vị`, rồi trả phí; phí 0 vẫn gửi. |
| BR-10 | Tính phí thất bại thì không gửi. Gửi thất bại thì truyền nguyên ngoại lệ, không retry và không trả phí cho bên gọi. |
| BR-11 | Snapshot từ `RecordingSender.getMessages()` không sửa được và không thay đổi theo các lần gửi tiếp theo. |

### Giá trị biên và tiêu chí nghiệm thu

| Tình huống | Kết quả yêu cầu |
| --- | --- |
| `daysLate = 0` | Cả ba policy trả `0`. |
| Grace ở ngày 3 / 4 / 5 | Phí lần lượt `0` / `2` / `4`. |
| Standard ở ngày `1_073_741_823` / `1_073_741_824` | Trả `2_147_483_646` / ném `ArithmeticException`. |
| Grace ở ngày `1_073_741_826` / `1_073_741_827` | Trả `2_147_483_646` / ném `ArithmeticException`. |
| Children ở `Integer.MAX_VALUE` | Trả `0`. |
| `notifyMembers(null)` | `NullPointerException`, không gọi sender. |
| Gửi cùng nội dung hai lần | Recording chứa hai phần tử theo đúng thứ tự. |
| Đổi Standard sang Grace, cùng 5 ngày | Phí đổi từ `10` sang `4` mà không sửa service. |
| Đổi Recording sang Console | Nội dung thông báo giữ nguyên; Console thêm dấu xuống dòng khi in. |

Các tiêu chí trên được kiểm tra trong `LibraryServiceTest` liên kết ở phần kết
quả. Hợp đồng API dưới đây quy định đầu vào, đầu ra và lỗi cho từng thao tác.

## Hợp đồng sử dụng

| API | Đầu vào và đầu ra | Lỗi / tác dụng phụ |
| --- | --- | --- |
| `LibraryService(Sender, FeePolicy)` | Hai dependency khác `null`, cố định trong một service. | `NullPointerException` nếu thiếu dependency. Constructor không tính phí/gửi. |
| `calculateLateFee(int)` | Ngày không âm → phí nguyên không âm theo policy. | Ngày âm: `IllegalArgumentException`; tràn phí: `ArithmeticException`. Không gửi. |
| `notifyMembers(String)` | Chuỗi khác `null`, cho phép rỗng; chuyển nguyên văn. | `null`: `NullPointerException` trước khi gửi. Một lời gọi sender, không retry. |
| `notifyLateFee(int)` | Tính phí một lần → gửi `Phí trả muộn: N đơn vị` → trả phí. | Lỗi tính phí: không gửi. Phí 0 vẫn gửi. Lỗi sender truyền nguyên về, không retry. |

Nếu sender ném lỗi, kênh gửi có thể đã tạo tác dụng phụ trước đó; API không cung
cấp transaction hoặc bảo đảm người nhận đã nhận thông báo. Các policy được tiêm
vào phải tuân thủ `FeePolicy`; service không kiểm tra lại công thức của policy.

```java
RecordingSender recording = new RecordingSender();
LibraryService service = new LibraryService(recording, new StandardFeePolicy());
int fee = service.notifyLateFee(5); // 10; recording nhận đúng một thông báo

LibraryService grace = new LibraryService(new ConsoleSender(), new GraceFeePolicy());
LibraryService children = new LibraryService(recording, new ChildrenFeePolicy());
// Cùng notifyLateFee(5): Grace trả 4, Children trả 0.
```

## Workflows — Luồng xử lý

### WF-01: Khởi tạo module bằng dependency injection

1. Bên gọi chọn `StandardFeePolicy`, `GraceFeePolicy` hoặc `ChildrenFeePolicy`
   theo quy tắc của ứng dụng.
2. Bên gọi chọn `ConsoleSender` hoặc `RecordingSender`.
3. Tạo `new LibraryService(sender, feePolicy)`. Constructor kiểm tra lần lượt
   sender và policy khác `null`, rồi giữ hai tham chiếu để sử dụng về sau.
4. Bên gọi sử dụng một trong ba thao tác dưới đây. Muốn chọn cấu hình khác,
   tạo service mới với các dependency tương ứng.

### WF-02: Tính phí độc lập

1. Gọi `calculateLateFee(daysLate)`.
2. Nếu ngày âm, service ném `IllegalArgumentException` trước khi gọi policy.
3. Service gọi `feePolicy.calculateFee(daysLate)`; policy áp dụng công thức và
   kiểm tra tràn số khi cần.
4. Nếu thành công, trả phí cho bên gọi. Nếu policy ném ngoại lệ, truyền nguyên
   ngoại lệ về bên gọi. Cả hai trường hợp đều không gọi sender.

### WF-03: Gửi thông báo tự do

1. Gọi `notifyMembers(message)`.
2. Kiểm tra `message` khác `null`; nếu không hợp lệ, dừng bằng
   `NullPointerException` trước khi gửi.
3. Gọi `sender.send(message)` đúng một lần. Recording thêm một phần tử; Console
   in một dòng. Không tính phí và không sửa nội dung chuỗi.
4. Kết thúc bình thường bằng `void`, hoặc truyền nguyên ngoại lệ từ sender
   về bên gọi. Module không gửi lại tự động.

### WF-04: Tính phí và gửi thông báo phí

```mermaid
flowchart TD
    Start(["notifyLateFee(daysLate)"]) --> Calculate["calculateLateFee: WF-02"]
    Calculate --> FeeOK{"Tính phí thành công?"}
    FeeOK -->|Không| CalcError["Truyền ngoại lệ; không gọi sender"]
    FeeOK -->|Có| Message["Tạo thông báo: Phí trả muộn: N đơn vị"]
    Message --> Send["notifyMembers: WF-03, kể cả N = 0"]
    Send --> SendOK{"Sender hoàn tất bình thường?"}
    SendOK -->|Có| Result(["Trả fee"])
    SendOK -->|Không| SendError["Truyền nguyên ngoại lệ; không retry"]
```

Thứ tự gọi bên trong module:

```mermaid
sequenceDiagram
    actor Caller as Bên gọi
    participant Service as LibraryService
    participant Policy as FeePolicy
    participant Sender as Sender
    Caller->>Service: notifyLateFee(daysLate)
    Note over Service: Kiểm tra ngày không âm trước khi gọi policy
    alt Ngày âm
        Service-->>Caller: IllegalArgumentException
    else Ngày không âm
        Service->>Policy: calculateFee(daysLate)
        alt Policy ném ngoại lệ
            Policy-->>Service: Ngoại lệ tính phí
            Service-->>Caller: Truyền nguyên ngoại lệ
        else Policy trả phí
            Policy-->>Service: fee
            Service->>Sender: send("Phí trả muộn: N đơn vị")
            alt Gửi thành công
                Sender-->>Service: Hoàn tất
                Service-->>Caller: fee
            else Sender ném ngoại lệ
                Sender-->>Service: Ngoại lệ gửi
                Service-->>Caller: Truyền nguyên ngoại lệ
            end
        end
    end
```

Một lần gọi sender không đồng nghĩa người nhận nhận đúng một lần. Nếu sender
đã ghi dữ liệu rồi mới ném lỗi, tác dụng phụ đó không được hoàn tác. Bên gọi cần
phân biệt lỗi tính phí với lỗi gửi trước khi quyết định thao tác tiếp theo.

## Code và kết quả hai bài mở rộng

Chạy từ thư mục gốc dự án với JDK 25 và Maven:

```powershell
# Chỉ kiểm thử A1
mvn -pl Stage1 '-Dtest=month2_oop_errors.week6.review.LibraryServiceTest' test
# Toàn bộ tuần 6, bao gồm các thư mục review/A1 và review/A2
mvn -pl Stage1 '-Dtest=**/week6/**/*Test' test
java '-Dstdout.encoding=UTF-8' -cp Stage1/target/classes month2_oop_errors.week6.review.A1.A1Demo
```

Nếu `mvn` chưa nằm trong PATH, có thể thay bằng đường dẫn đến `mvn.cmd` đi kèm
IntelliJ IDEA. Demo nằm trong [A1Demo.java](A1Demo.java).

Kết quả demo thực chạy ngày 22/12/2026:

```text
RecordingSender: [Thư viện có sách mới., Thư viện có sách mới.]
Standard (5 ngày): 10
Phí trả muộn: 4 đơn vị
Grace (5 ngày): 4
Phí trả muộn: 0 đơn vị
Children (5 ngày): 0
Bản ghi sau khi tính phí: [Thư viện có sách mới., Thư viện có sách mới., Phí trả muộn: 10 đơn vị]
```

1. **Mở rộng thông báo:** [RecordingSender.java](../../monday/RecordingSender.java)
   ghi hai thông báo trùng thành hai phần tử, rồi thêm đúng một bản ghi phí Standard.
   Test còn xác nhận thứ tự, chuỗi rỗng và snapshot không thể sửa, không đổi theo
   các lần gửi sau. Thay sang `ConsoleSender` dùng cùng logic service.
2. **Mở rộng phí trễ:** [ChildrenFeePolicy.java](../../tuesday/ChildrenFeePolicy.java)
   trả `0` sau 5 ngày, so với Standard `10` và Grace `4`. Test xác nhận Children
   miễn phí cả ở `Integer.MAX_VALUE`, vẫn từ chối ngày âm; không cần sửa service.

[LibraryServiceTest.java](../../../../../../test/java/month2_oop_errors/week6/review/LibraryServiceTest.java)
dùng JUnit Jupiter, `@BeforeEach`, `@DisplayName`, `@ParameterizedTest` và
`assertThrows`. Mỗi ca có recording riêng. Test bao phủ 0 ngày, biên 3/4 ngày
của Grace, ngày âm, giới hạn trước/sau tràn số, số lần tính/gửi và lỗi sender.

Kết quả lần chạy A1 ban đầu, trước khi bổ sung A2:

| Phạm vi chạy | Tests run | Failures | Errors | Skipped |
| --- | ---: | ---: | ---: | ---: |
| A1 (`review.LibraryServiceTest`) | 20 | 0 | 0 | 0 |
| Toàn bộ tuần 6, bao gồm A1 | 77 | 0 | 0 | 0 |

Maven báo `BUILD SUCCESS`. Các báo cáo được tạo trong
`Stage1/target/surefire-reports/` (tính từ thư mục gốc dự án).

Tài liệu đối chiếu: [Interfaces](../../Interfaces_java_se_specification.md),
[JUnit 5](../../JUnit5.md), [bài thông báo](../../monday/README.md),
[bài chính sách phí](../../tuesday/README.md).

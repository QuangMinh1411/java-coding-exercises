# Lab · Quản lý mượn thiết bị phòng lab

Ví dụ hoàn chỉnh cho [mục 10 của ghi chú Objects and Classes](../objects-and-classes-liang.md#10-mini-project--quản-lý-mượn-thiết-bị-phòng-lab). Ứng dụng console cho phép thêm thiết bị, mượn, trả, xem trạng thái kho và xem biên nhận gần nhất. Dữ liệu nằm trong bộ nhớ và kết thúc cùng chương trình.

## Bốn lớp và thứ tự đọc

| Tệp | Nội dung minh họa |
|---|---|
| [LoanReceipt.java](LoanReceipt.java) | Biên nhận bất biến, trường `private final`, sao chép `Date` ở hàm dựng và getter. |
| [Equipment.java](Equipment.java) | Mã và tên cố định, trạng thái mượn, biên nhận gần nhất, phương thức thể hiện và bộ đếm `static`. |
| [LabInventory.java](LabInventory.java) | Mảng `Equipment[]` cố định, biến `size`, tìm tuyến tính, kiểm tra mã trùng và sức chứa trước khi tạo đối tượng. |
| [LabApp.java](LabApp.java) | Đọc dữ liệu, gọi kho và in kết quả; xử lý yêu cầu bị từ chối để menu tiếp tục chạy. |

## Sơ đồ UML

```mermaid
classDiagram
    class LoanReceipt {
        -String equipmentId
        -String borrowerId
        -Date borrowedAt
        +LoanReceipt(String equipmentId, String borrowerId, Date borrowedAt)
        +getEquipmentId() String
        +getBorrowerId() String
        +getBorrowedAt() Date
    }
    class Equipment {
        -int createdCount$
        -String id
        -String name
        -boolean borrowed
        -LoanReceipt latestReceipt
        +Equipment(String id, String name)
        +getId() String
        +getName() String
        +isBorrowed() boolean
        +getLatestReceipt() LoanReceipt
        +getCreatedCount() int$
        +borrow(String borrowerId, Date borrowedAt) LoanReceipt
        +returnItem() void
    }
    class LabInventory {
        -Equipment[] items
        -int size
        +LabInventory()
        +LabInventory(int capacity)
        +getSize() int
        +getCapacity() int
        +getEquipmentAt(int index) Equipment
        +addEquipment(String id, String name) Equipment
        +findById(String id) Equipment
        +borrow(String equipmentId, String borrowerId, Date borrowedAt) LoanReceipt
        +returnItem(String equipmentId) void
        +getLatestReceipt(String equipmentId) LoanReceipt
    }
    class LabApp {
        -LabInventory inventory
        -Scanner input
        +main(String[] args) void$
        -run() void
    }
    LabApp --> LabInventory : gọi nghiệp vụ
    LabInventory "1" *-- "0..*" Equipment : các ô đã dùng
    Equipment "1" --> "0..1" LoanReceipt : biên nhận gần nhất
```

`$` trong mã Mermaid biểu diễn thành viên tĩnh. `LoanReceipt` là lớp `final`, cả ba trường đều `private final` và không có setter. `Equipment.id` và `Equipment.name` cũng là `final`; trạng thái chỉ đổi qua `borrow` và `returnItem`.

## Quy tắc và liên hệ với chương 9

- `LabInventory()` gọi `this(10)`. Hàm dựng có đối số chỉ nhận sức chứa nguyên dương.
- `new Equipment[capacity]` tạo mảng với các ô `null`. Mỗi lần thêm thành công mới tạo một `Equipment`; vòng lặp chỉ duyệt `0 <= i < size`.
- Mã và tên được `trim()`; dữ liệu `null` hoặc trống bị từ chối. Mã có phân biệt chữ hoa/thường: `CAM01` khác `cam01`.
- Thêm mã trùng hoặc thêm khi kho đầy giữ nguyên danh sách và bộ đếm. `createdCount` tăng ở cuối hàm dựng `Equipment`, sau khi dữ liệu đã hợp lệ.
- Bộ đếm `static` dùng chung cho mọi kho trong cùng JVM, tính tổng đối tượng đã tạo thành công. `size` thuộc từng kho. Trong một lần chạy mới, thêm hai thiết bị cho bộ đếm bằng `2`.
- Mượn chỉ hợp lệ khi thiết bị sẵn sàng. Chỉ sau khi tạo biên nhận thành công mới cập nhật trạng thái. Trả chỉ hợp lệ khi đang mượn và giữ lại biên nhận. Lần mượn hợp lệ tiếp theo thay biên nhận gần nhất.
- `findById` trả `null` nếu mã hợp lệ chưa có trong kho. Các yêu cầu mượn, trả hoặc xem biên nhận với mã chưa có báo “Không tìm thấy thiết bị”. Thiết bị chưa từng mượn có biên nhận bằng `null`.
- Dữ liệu sai gây `IllegalArgumentException`; kho đầy hoặc chuyển trạng thái sai gây `IllegalStateException`. `LabApp` in lý do và tiếp tục nhận thao tác.

Biến phía gọi và ô trong mảng có thể cùng tham chiếu một thiết bị. Ví dụ trong một phương thức:

```java
LabInventory inventory = new LabInventory(2);
Equipment camera = inventory.addEquipment("CAM01", "Máy ảnh");
inventory.borrow("CAM01", "SV01", new Date(1_000L));
System.out.println(camera.isBorrowed()); // true
```

`getEquipmentAt` trả tham chiếu tới thiết bị đã lưu, không tạo thiết bị mới. Kho không trả trực tiếp mảng nội bộ nên bên ngoài không thể thay ô mảng. `LoanReceipt` có thể được dùng chung an toàn vì cả hàm dựng và getter đều sao chép `Date`.

## Chạy chương trình

Trong IntelliJ IDEA, mở [LabApp.java](LabApp.java) và chạy `main`. Kho mặc định có sức chứa `10`; đặt **Program arguments** là `2` để thử ca kho đầy trong đề. Dự án dùng JDK 25.

Hoặc chạy từ thư mục gốc `java-coding-exercises`, chỉ cần JDK:

```powershell
javac -encoding UTF-8 -d Stage1/target/lab-classes Stage1/src/main/java/month2_oop_errors/week5/monday/Lab/*.java
java -cp Stage1/target/lab-classes month2_oop_errors.week5.monday.Lab.LabApp 2
```

Menu:

```text
1. Thêm thiết bị
2. Mượn thiết bị
3. Trả thiết bị
4. Xem trạng thái kho
5. Xem biên nhận gần nhất
0. Thoát
```

Ví dụ thao tác với sức chứa `2`:

| Bước | Chọn | Nhập theo thứ tự khi được hỏi |
|---|---|---|
| Thêm máy ảnh | `1` | `CAM01`, `Camera` |
| Thử mã trùng | `1` | `CAM01`, `Duplicate camera` |
| Thêm micro | `1` | `MIC01`, `Microphone` |
| Thử kho đầy | `1` | `TRI01`, `Tripod` |
| Mượn máy ảnh | `2` | `CAM01`, `SV01` |
| Thử mượn lần nữa | `2` | `CAM01`, `SV02` |
| Xem trạng thái | `4` | |
| Trả máy ảnh | `3` | `CAM01` |
| Thử trả lần nữa | `3` | `CAM01` |
| Xem biên nhận sau khi trả | `5` | `CAM01` |
| Xem trạng thái cuối | `4` | |
| Kết thúc | `0` | |

Các thông báo chính trong lần chạy đã kiểm tra, lược bỏ menu và lời nhắc nhập:

```text
Đã thêm CAM01 - Camera
Từ chối: Mã thiết bị đã tồn tại: CAM01
Đã thêm MIC01 - Microphone
Từ chối: Kho đã đầy.
Mượn thành công: CAM01 -> SV01
Từ chối: Thiết bị CAM01 đang được mượn.
Trả thiết bị thành công.
Từ chối: Thiết bị CAM01 chưa được mượn.
Thiết bị: CAM01
Người mượn: SV01
...
Số thiết bị trong kho: 2/2
Số đối tượng Equipment đã tạo: 2
CAM01 | Camera | Sẵn sàng
MIC01 | Microphone | Sẵn sàng
```

Dòng thời điểm mượn dùng thời gian thực khi chạy menu. Kiểm thử bên dưới truyền `new Date(1_000L)` để xác minh chính xác thời điểm.

## Kiểm thử và kết quả

Bộ kiểm thử JUnit ở `Stage1/src/test/java/month2_oop_errors/week5/monday/Lab/LabInventoryTest.java`. Có thể chạy lớp này trong IntelliJ hoặc dùng Maven từ thư mục gốc:

```powershell
mvn -pl Stage1 "-Dtest=month2_oop_errors.week5.monday.Lab.LabInventoryTest" test
```

Kết quả ngày 18/12/2026: **6/6 ca Lab đạt**. Bốn ca đầu tương ứng bốn ca trong mục 10:

| Ca trong đề | Kết quả đã xác minh |
|---|---|
| Kho sức chứa 2; thêm `CAM01`, thêm trùng, thêm `MIC01`, thêm `TRI01` | Chỉ có `CAM01`, `MIC01`; hai đối tượng ban đầu được giữ nguyên; bộ đếm chỉ tăng `2`. |
| Mượn, mượn lại, trả, trả lại `CAM01` | Chỉ lần mượn đầu và trả đầu thành công; trạng thái cuối sẵn sàng; biên nhận vẫn giữ `CAM01`, `SV01`, thời điểm `1000`. |
| Mượn mã chưa có | Báo không tìm thấy; số lượng, bộ đếm, tham chiếu và trạng thái thiết bị đang có giữ nguyên. |
| Sửa `Date` đầu vào thành `2000` và bản từ getter thành `3000` | Đọc lại biên nhận vẫn có `getTime() == 1000`. |

Hai ca bổ sung kiểm tra dữ liệu trống/null, sức chứa không hợp lệ, thao tác thất bại không đổi trạng thái, và việc thay biên nhận khi mượn lại thành công.

Đã chạy `mvn -pl Stage1 test`: **111 ca đạt, 0 lỗi, 0 bỏ qua**. Luồng console cũng đã được chạy qua các thao tác trong bảng, cùng kho rỗng, mã không tồn tại, thiết bị chưa có biên nhận và lựa chọn menu không hợp lệ.

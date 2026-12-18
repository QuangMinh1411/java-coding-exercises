# FeePolicy: chính sách tính phí trả sách muộn

## 1. Bối cảnh và mục tiêu

Khi độc giả trả sách muộn, thư viện cần xác định phí theo chính sách được áp dụng
cho lượt trả sách đó. Bài thực hành mô hình hóa phần tính phí bằng interface
`FeePolicy`, cho phép phía gọi thay chính sách mà vẫn dùng cùng một phương thức
`calculateFee(int daysLate)`.

Mục tiêu học tập: định nghĩa hợp đồng interface, sử dụng đa hình và bảo đảm các
implementation tuân thủ cùng quy tắc đầu vào, đầu ra và xử lý lỗi.

### Phạm vi

- Đầu vào: số ngày trễ đã được xác định và một implementation do phía gọi chọn.
- Đầu ra: phí theo đơn vị nguyên, hoặc exception nếu dữ liệu/kết quả không hợp lệ.
- Ba chính sách hiện có: Standard, Grace và Children.
- Việc tính số ngày trễ từ ngày hẹn/ngày trả, xác định độ tuổi, chọn chính sách,
  quản lý sách/độc giả, lưu dữ liệu và thu tiền nằm ngoài phạm vi bài này.

Tài liệu mô tả hành vi của mã nguồn hiện có. “Đơn vị phí” là đơn vị quy ước của
bài tập, chưa quy đổi sang VND hay một loại tiền cụ thể.

### Thuật ngữ

| Thuật ngữ | Ý nghĩa |
| --- | --- |
| `daysLate` | Số ngày trễ nguyên; `0` nghĩa là không trễ. |
| `fee` | Phí trả sách muộn, kiểu `int`, không âm khi tính thành công. |
| Standard | Tính phí cho toàn bộ ngày trễ. |
| Grace | Miễn 3 ngày đầu, tính phí cho số ngày còn lại. |
| Children | Miễn toàn bộ phí cho đối tượng được phía gọi áp dụng chính sách trẻ em. |

## 2. Business Rules — quy tắc nghiệp vụ

Đặt `d = daysLate`. Các công thức dưới đây được hiểu theo số học chính xác;
quy tắc BR-07 quy định cách xử lý khi kết quả không biểu diễn được bằng `int`.

| Mã | Quy tắc | Hành vi yêu cầu |
| --- | --- | --- |
| BR-01 | Số ngày trễ phải không âm. | Với `d < 0`, mọi chính sách đều ném `IllegalArgumentException`, kể cả Children. |
| BR-02 | Không trễ thì không có phí. | Với `d = 0`, mọi chính sách đều trả về `0`. |
| BR-03 | Standard thu 2 đơn vị cho mỗi ngày trễ. | `fee = d * 2`. |
| BR-04 | Grace luôn miễn 3 ngày đầu. | `fee = max(0, d - 3) * 2`; khi `d > 3` chỉ thu phần vượt quá 3 ngày. |
| BR-05 | Children miễn toàn bộ phí. | `fee = 0` với mọi `d >= 0`, kể cả `Integer.MAX_VALUE`. |
| BR-06 | Một lần tính chỉ áp dụng một chính sách. | Phía gọi chọn một implementation; không cộng dồn Standard, Grace và Children. |
| BR-07 | Phí phải nằm trong miền `int` không âm. | Kết quả tối đa là `2_147_483_647`; vượt giới hạn thì ném `ArithmeticException`, không trả về số bị tràn. |

Grace không phải là “trễ quá 3 ngày thì tính lại từ ngày đầu”. Ví dụ, trễ 5 ngày
chỉ tính phí cho 2 ngày, nên phí là `4`, không phải `10`.

Chưa có quy định về ngưỡng tuổi trẻ em, điều kiện được hưởng Grace hoặc thứ tự
ưu tiên khi độc giả có thể hưởng nhiều chính sách. Phía gọi phải quyết định trước
khi gọi API; các lớp tính phí không tự suy luận những điều kiện này.

## 3. Phân tích nghiệp vụ bằng Mermaid

### 3.1. Ngữ cảnh sử dụng

Độc giả và thủ thư là tác nhân trong bối cảnh nghiệp vụ minh họa. Thành phần đã
triển khai trong package này chỉ là khối tính phí; ứng dụng gọi là điểm tích hợp.

```mermaid
flowchart LR
    Reader["Độc giả trả sách"] --> Staff["Thủ thư / ứng dụng thư viện"]
    Staff --> Input["Xác định số ngày trễ và chọn một chính sách"]
    Input --> Fee["FeePolicy: tính phí trả muộn"]
    Fee --> Result["Phí phải trả hoặc lỗi tính phí"]
    Result --> Staff
```

### 3.2. Luồng quyết định tính phí

Các nhánh chính sách diễn tả hành vi của ba implementation, không yêu cầu thêm
`switch` hay `if` chọn chính sách bên trong `FeePolicy`.

```mermaid
flowchart TD
    Start(["Bắt đầu"]) --> Input["Nhận daysLate và chính sách đã chọn"]
    Input --> Valid{"daysLate >= 0?"}
    Valid -->|Không| Invalid["Ném IllegalArgumentException"]
    Valid -->|Có| Policy{"Chính sách đã chọn?"}
    Policy -->|Standard| Standard["fee = daysLate * 2"]
    Policy -->|Grace| Grace["fee = max(0, daysLate - 3) * 2"]
    Policy -->|Children| Children["fee = 0"]
    Standard --> Fits{"fee nằm trong miền int?"}
    Grace --> Fits
    Fits -->|Không| Overflow["Ném ArithmeticException"]
    Fits -->|Có| Return["Trả về fee"]
    Children --> Return
    Invalid --> End(["Kết thúc"])
    Overflow --> End
    Return --> End
```

Trong sơ đồ, `fee` trước bước kiểm tra giới hạn là kết quả toán học. Trong mã,
`Math.multiplyExact` vừa nhân vừa phát hiện tràn số, không tạo một giá trị `int`
bị tràn rồi mới kiểm tra.

### 3.3. Mô hình lớp thực hiện nghiệp vụ

```mermaid
classDiagram
    class FeePolicy {
        <<interface>>
        +calculateFee(int daysLate) int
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
    FeePolicy <|.. StandardFeePolicy
    FeePolicy <|.. GraceFeePolicy
    FeePolicy <|.. ChildrenFeePolicy
```

## 4. Spec — đặc tả chức năng và hợp đồng API

### UC-01: Tính phí trả sách muộn

| Thành phần | Đặc tả |
| --- | --- |
| Bên gọi | Mã ứng dụng sử dụng `FeePolicy`. |
| Kích hoạt | Bên gọi cần tính phí cho một lượt trả sách. |
| Điều kiện bắt đầu | Bên gọi đã tạo/chọn một đối tượng chính sách và có `daysLate` kiểu `int`. |
| Luồng chính | Gọi `calculateFee(daysLate)` → kiểm tra ngày không âm → tính theo chính sách → trả phí nếu biểu diễn được bằng `int`. |
| Luồng lỗi A | Ngày âm → ném `IllegalArgumentException` → không trả phí. |
| Luồng lỗi B | Phí vượt miền `int` → ném `ArithmeticException` → không trả phí. |
| Kết quả thành công | Nhận một số nguyên không âm theo BR-02 đến BR-05. |

### Hợp đồng phương thức

```java
int calculateFee(int daysLate);
```

- **Đầu vào hợp lệ:** `0 <= daysLate <= Integer.MAX_VALUE`. Đầu vào hợp lệ vẫn
  có thể gây lỗi nếu phí tính được vượt miền `int`.
- **Đầu ra:** phí theo chính sách, không làm tròn, không có phần thập phân.
- **Lỗi dữ liệu:** `IllegalArgumentException` khi `daysLate < 0`; phải kiểm tra
  trước khi tính phí hoặc áp dụng miễn phí.
- **Lỗi số học:** `ArithmeticException` nếu kết quả vượt miền `int`.
- **Tính ổn định:** cùng chính sách và cùng đầu vào cho cùng kết quả; các lớp
  hiện tại không lưu trạng thái, không in console và không đọc/ghi dữ liệu.

### Giới hạn tính phí thành công

| Chính sách | Miền `daysLate` trả về phí thành công | Miền ném `ArithmeticException` |
| --- | --- | --- |
| Standard | `0..1_073_741_823` | `1_073_741_824..2_147_483_647` |
| Grace | `0..1_073_741_826` | `1_073_741_827..2_147_483_647` |
| Children | `0..2_147_483_647` | Không có với đầu vào không âm. |

Standard và Grace chỉ sinh phí chẵn, nên phí thành công lớn nhất của hai chính
sách này là `2_147_483_646`.

### Trách nhiệm các thành phần

| Thành phần | Trách nhiệm |
| --- | --- |
| [FeePolicy.java](FeePolicy.java) | Khai báo hợp đồng chung và các exception. |
| [StandardFeePolicy.java](StandardFeePolicy.java) | Kiểm tra ngày âm, tính `daysLate * 2` bằng `Math.multiplyExact`. |
| [GraceFeePolicy.java](GraceFeePolicy.java) | Kiểm tra ngày âm, trừ 3 ngày miễn phí, nhân phần ngày tính phí bằng `Math.multiplyExact`. |
| [ChildrenFeePolicy.java](ChildrenFeePolicy.java) | Kiểm tra ngày âm, trả về `0` khi hợp lệ. |
| Phía gọi | Chuẩn bị số ngày trễ, chọn implementation và xử lý kết quả/exception. |

## 5. Ví dụ sử dụng

Ba lớp cùng triển khai interface để nơi sử dụng có thể thay chính sách:

```java
FeePolicy standard = new StandardFeePolicy();
System.out.println(standard.calculateFee(0)); // 0
System.out.println(standard.calculateFee(5)); // 10

FeePolicy grace = new GraceFeePolicy();
System.out.println(grace.calculateFee(3)); // 0
System.out.println(grace.calculateFee(5)); // 4

FeePolicy children = new ChildrenFeePolicy();
System.out.println(children.calculateFee(0)); // 0
System.out.println(children.calculateFee(1)); // 0
System.out.println(children.calculateFee(7)); // 0
```

## 6. Tiêu chí nghiệm thu và kiểm thử

Mỗi ô kết quả trong bảng là một hành vi cần đáp ứng khi gọi
`policy.calculateFee(daysLate)` với chính sách tương ứng.

| Mã | `daysLate` | Standard | Grace | Children | Quy tắc |
| --- | --- | --- | --- | --- | --- |
| AC-01 | `-1` | `IllegalArgumentException` | `IllegalArgumentException` | `IllegalArgumentException` | BR-01 |
| AC-02 | `0` | `0` | `0` | `0` | BR-02 |
| AC-03 | `1` | `2` | `0` | `0` | BR-03, BR-04, BR-05 |
| AC-04 | `3` | `6` | `0` | `0` | BR-03, BR-04, BR-05 |
| AC-05 | `4` | `8` | `2` | `0` | BR-03, BR-04, BR-05 |
| AC-06 | `5` | `10` | `4` | `0` | BR-03, BR-04, BR-05 |
| AC-07 | `7` | `14` | `8` | `0` | BR-03, BR-04, BR-05 |
| AC-08 | `1_073_741_823` | `2_147_483_646` | `2_147_483_640` | `0` | BR-07 |
| AC-09 | `1_073_741_824` | `ArithmeticException` | `2_147_483_642` | `0` | BR-07 |
| AC-10 | `1_073_741_826` | `ArithmeticException` | `2_147_483_646` | `0` | BR-07 |
| AC-11 | `1_073_741_827` | `ArithmeticException` | `ArithmeticException` | `0` | BR-07 |
| AC-12 | `Integer.MAX_VALUE` | `ArithmeticException` | `ArithmeticException` | `0` | BR-05, BR-07 |

BR-06 được thể hiện ở cách sử dụng: mỗi lời gọi thực hiện trên một đối tượng
`FeePolicy` đã chọn, không có bước kết hợp chính sách.

Chạy test từ thư mục gốc dự án:

```powershell
mvn -pl Stage1 "-Dtest=month2_oop_errors.week6.tuesday.FeePolicyTest" test
```

Yêu cầu môi trường: Maven và JDK 25 theo cấu hình `pom.xml` của dự án.

[FeePolicyTest hiện có](../../../../../test/java/month2_oop_errors/week6/tuesday/FeePolicyTest.java)
kiểm tra toàn bộ kết quả của ba chính sách trong AC-01 đến AC-12, bao gồm ngày
âm, ranh giới miễn phí, giá trị cuối cùng tính phí thành công và giá trị đầu tiên
gây tràn số của Standard/Grace. Children được kiểm tra miễn phí cả ở
`Integer.MAX_VALUE`. Test cũng giữ trường hợp Grace trễ 2 ngày trả về `0`.

## 7. Tài liệu liên quan

[Interfaces trong JLS](../Interfaces_java_se_specification.md),
[Mục 13.5: Interfaces](../monday/13_5_interfaces_trong_java.md).

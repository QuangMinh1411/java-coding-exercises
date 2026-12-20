# Tính phí trả sách muộn bằng composition

`LibraryFeeService` giữ một trường `FeePolicy` và gọi `feePolicy.calculateFee(daysLate)`.
Quan hệ này là composition vì service chứa một đối tượng chính sách và giao việc tính phí
cho đối tượng đó. Mỗi policy chịu trách nhiệm về công thức riêng. Bên gọi chọn policy
qua constructor, nên cùng một lời gọi service có thể áp dụng các cách tính phí khác nhau.

```java
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;
import month2_oop_errors.week6.wednesday.LibraryFeeService;

int daysLate = 5;
var standardService = new LibraryFeeService(new StandardFeePolicy());
var graceService = new LibraryFeeService(new GraceFeePolicy());

System.out.println(standardService.calculateLateFee(daysLate)); // 10
System.out.println(graceService.calculateLateFee(daysLate));    // 4
```

## Ví dụ override

`GraceFeePolicy` triển khai `FeePolicy` và ghi đè `calculateFee` để miễn phí ba ngày đầu.
`@Override` giúp trình biên dịch kiểm tra phương thức có khớp với khai báo trong interface.
Khi service giữ một `GraceFeePolicy`, lời gọi qua trường kiểu `FeePolicy` chạy phương thức sau.

```java
@Override
public int calculateFee(int daysLate) {
    if (daysLate < 0) {
        throw new IllegalArgumentException("Số ngày trễ không được âm.");
    }
    int chargeableDays = Math.max(0, daysLate - 3);
    return Math.multiplyExact(chargeableDays, 2);
}
```

## Kiểm tra

Cùng một test tham số hóa chạy qua service với hai implementation của `FeePolicy`.
Test kiểm tra phí sau 5 ngày, phí bằng 0 khi trả đúng hạn, và ngoại lệ khi số ngày âm
hoặc phí vượt phạm vi `int`.

```shell
mvn -pl Stage1 -Dtest=month2_oop_errors.week6.wednesday.LibraryFeeServiceTest test
```

## Định dạng biên nhận phí bằng composition

Trong phiên bản kế thừa, lớp định dạng biên nhận `extends FeeAmountFormatter`,
ghi đè `format` và gọi `super.format(fee)`. Với composition, `FeeReceiptFormatter`
nhận `FeeAmountFormatter` qua constructor và giao việc định dạng số tiền cho
`amountFormatter.format(fee)`. Bộ định dạng biên nhận thêm nhãn vào kết quả.

Dùng `standardService` và `graceService` từ ví dụ trên để định dạng phí sau 5 ngày trễ.

```java
var formatter = new FeeReceiptFormatter(new FeeAmountFormatter());
System.out.println(formatter.format(standardService.calculateLateFee(daysLate)));
System.out.println(formatter.format(graceService.calculateLateFee(daysLate)));
```

| Phí | Kế thừa | Composition |
| --- | --- | --- |
| 0 | `Phí trả muộn: 0 đơn vị` | `Phí trả muộn: 0 đơn vị` |
| 4 | `Phí trả muộn: 4 đơn vị` | `Phí trả muộn: 4 đơn vị` |
| 10 | `Phí trả muộn: 10 đơn vị` | `Phí trả muộn: 10 đơn vị` |

`FeeReceiptFormatterTest` dùng phiên bản kế thừa để đối chiếu từng chuỗi trả về
cho các mức phí `0`, `4`, `10` và `Integer.MAX_VALUE`.

```shell
mvn -pl Stage1 -Dtest=month2_oop_errors.week6.wednesday.FeeReceiptFormatterTest test
```

Đọc thêm [Tóm tắt mục 13.5](../monday/13_5_interfaces_trong_java.md) và
[Ghi chú Interface](../monday/Interface.md).

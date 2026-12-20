# Overload, override và che phương thức static

## Dự đoán và kết quả

Ở ví dụ overload, `Object x = text` và `String text = "java"` cùng tham chiếu đến một chuỗi.
Ở ví dụ static, `parent` và `child` cùng tham chiếu đến một đối tượng `Child`.

| Ví dụ | Lời gọi | Kiểu khai báo | Kiểu thực tế | Dự đoán trước khi chạy | Kết quả khi chạy |
| --- | --- | --- | --- | --- | --- |
| Overload | `describe(x)` | `Object` | `String` | `describe(Object)` | `describe(Object)` |
| Overload | `describe(text)` | `String` | `String` | `describe(String)` | `describe(String)` |
| Override qua interface | `standard.calculateFee(5)` | `FeePolicy` | `StandardFeePolicy` | `10` | `10` |
| Override qua interface | `grace.calculateFee(5)` | `FeePolicy` | `GraceFeePolicy` | `4` | `4` |
| Che phương thức static | `parent.label()` | `Parent` | `Child` | `Parent.label()` | `Parent.label()` |
| Che phương thức static | `child.label()` | `Child` | `Child` | `Child.label()` | `Child.label()` |

- Với **overload**, trình biên dịch chọn chữ ký dựa trên kiểu khai báo của đối số trong ví dụ. Vì `x` có kiểu `Object`, lời gọi chọn `describe(Object)`.
- Với **override**, cả hai biến có kiểu `FeePolicy`. Java chạy `calculateFee` của lớp triển khai thực tế.
- Với **static method hiding**, trình biên dịch chọn `label()` theo kiểu khai báo của biến dùng để gọi. Cú pháp gọi qua tên lớp là `Parent.label()` hoặc `Child.label()`.

```shell
mvn -pl Stage1 test
java -cp Stage1/target/classes month2_oop_errors.week6.friday.MethodDispatchDemo
```

## Regression test cho lỗi chọn overload

[Bản vá lỗi có chủ đích](wrong-overload.patch) thêm phép ép kiểu tại lời gọi đầu tiên.
Chạy các lệnh sau từ thư mục gốc dự án. Lệnh Maven ở bước đầu sẽ thất bại.

```shell
git apply Stage1/src/main/java/month2_oop_errors/week6/friday/wrong-overload.patch
mvn -pl Stage1 '-Dtest=MethodDispatchDemoTest#objectReferenceKeepsTheObjectOverload' test
```

Đảo bản vá và chạy lại cùng test.

```shell
git apply -R Stage1/src/main/java/month2_oop_errors/week6/friday/wrong-overload.patch
mvn -pl Stage1 '-Dtest=MethodDispatchDemoTest#objectReferenceKeepsTheObjectOverload' test
```

| Phiên bản | Dòng đầu thực tế | Kết quả test |
| --- | --- | --- |
| Có lỗi | `describe(String)` | Thất bại vì kỳ vọng `describe(Object)` |
| Đã sửa | `describe(Object)` | Đạt |

### Nguyên nhân trong 3 câu

Bản lỗi thêm phép ép kiểu `(String) x`, khiến biểu thức đối số có kiểu `String` tại thời điểm biên dịch.
Trình biên dịch vì vậy chọn `describe(String)` và test nhận sai chuỗi.
Bản sửa gọi `describe(x)` để trình biên dịch chọn `describe(Object)` theo kiểu khai báo của `x`.

Đọc thêm [Objects and Classes](../objects_and_classes.md), [Interface](../monday/Interface.md)
và [JUnit 5](../JUnit5.md).

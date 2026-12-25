# A3 tuần 6 — Hồ sơ debug “Overloading và overriding”

Trong demo thứ Sáu, `String text = "java"` và `Object x = text` cùng tham chiếu đến một đối tượng `String`. Hai lời gọi phải lần lượt in `describe(Object)` và `describe(String)` để minh họa cách Java chọn phương thức nạp chồng (overload). [MethodDispatchDemo.run()](../../friday/MethodDispatchDemo.java#L13)

| Thành phần | Nội dung |
| --- | --- |
| Phiên bản lỗi | Áp dụng bản vá để đổi `describe(x)` thành `describe((String) x)`. Demo biên dịch được và in `describe(String)` ở cả hai dòng đầu. [wrong-overload.patch](../../friday/wrong-overload.patch) |
| Regression test | `objectReferenceKeepsTheObjectOverload()` chạy `MethodDispatchDemo.run()` với một luồng in ghi vào bộ nhớ. Hai lệnh `assertEquals` kiểm tra lần lượt `describe(Object)` và `describe(String)`. [MethodDispatchDemoTest.java](../../../../../../test/java/month2_oop_errors/week6/friday/MethodDispatchDemoTest.java#L25) |
| Bản sửa | Bỏ phép ép kiểu ở lời gọi đầu tiên để biểu thức `x` có kiểu `Object` khi biên dịch. [MethodDispatchDemo.java](../../friday/MethodDispatchDemo.java#L16) |

```diff
-        out.println(describe((String) x));
+        out.println(describe(x));
```

## Nguyên nhân

Java chọn giữa hai overload `describe(Object)` và `describe(String)` khi biên dịch, dựa vào kiểu của biểu thức đối số. Trong bản lỗi, phép ép kiểu `(String) x` khiến `describe(String)` trở thành overload phù hợp nhất. Phép ép kiểu thành công vì đối tượng mà `x` tham chiếu vốn là `String`. Trong bản sửa, đối số `x` có kiểu `Object`, nên lời gọi chọn `describe(Object)`. [Hai overload trong demo](../../friday/MethodDispatchDemo.java#L31), [Objects and Classes §3.1](../../objects_and_classes.md#31-nguyên-lý-lưu-trữ-và-gán-biến-nguyên-thủy-primitive-vs-tham-chiếu-reference)

Với ghi đè (overriding), hai biến `standard` và `grace` đều có kiểu `FeePolicy`, nên trình biên dịch xác định cùng chữ ký `calculateFee(int)`. Khi chạy, Java thực thi phương thức của đối tượng thực tế. `StandardFeePolicy` tính `5 × 2 = 10`, còn `GraceFeePolicy` miễn ba ngày đầu và tính `(5 − 3) × 2 = 4`. [Lời gọi qua `FeePolicy`](../../friday/MethodDispatchDemo.java#L19), [Interfaces §3.1](../../Interfaces_java_se_specification.md#31-cơ-chế-kế-thừa-và-giải-quyết-phương-thức-trong-interface-941-tr-6-8-giáo-trình)

Kết quả `javap -c -p` xác nhận lời gọi đầu tiên dùng `invokestatic describe(String)` trên bản lỗi và `invokestatic describe(Object)` trên bản sửa. Hai lời gọi tính phí đều dùng `invokeinterface FeePolicy.calculateFee(int)`.

## Chạy đối chứng

Chạy từ thư mục gốc dự án với JDK 25 và Maven. Khối lệnh tạo bản sao tạm để áp dụng bản vá và chạy cùng một test hai lần.

```sh
(
  a3_dir=$(mktemp -d) &&
    mkdir "$a3_dir/Stage1" &&
    cp pom.xml "$a3_dir/" &&
    cp -R Stage1/pom.xml Stage1/src "$a3_dir/Stage1/" &&
    cd "$a3_dir" || exit 1

  patch_path=Stage1/src/main/java/month2_oop_errors/week6/friday/wrong-overload.patch
  test_case='MethodDispatchDemoTest#objectReferenceKeepsTheObjectOverload'

  # Bản lỗi, dự kiến thất bại ở assertEquals đầu tiên.
  git apply "$patch_path" || exit 1
  mvn -B -ntp -pl Stage1 "-Dtest=$test_case" test || test "$?" -eq 1 || exit 1

  # Bản sửa, chạy lại cùng test rồi kiểm tra cả mô-đun.
  git apply -R "$patch_path" || exit 1
  mvn -B -ntp -pl Stage1 "-Dtest=$test_case" test &&
    mvn -B -ntp -pl Stage1 test
)
```

## Kết quả thực chạy

| Lần chạy | Dòng đầu của demo | Maven |
| --- | --- | --- |
| Bản lỗi | `describe(String)` | 1 test, 1 thất bại, 0 lỗi thực thi. Mã thoát `1`. |
| Bản sửa | `describe(Object)` | 1 test đạt. Mã thoát `0`. |
| Toàn bộ `Stage1` trên bản sửa | | 219 test đạt, 0 bỏ qua. Mã thoát `0`. |

JUnit báo `expected: <describe(Object)> but was: <describe(String)>` trên bản lỗi. `assertEquals(expected, actual)` đặt kỳ vọng trước để thông báo xác định rõ giá trị sai. [JUnit 5 §5.1](../../JUnit5.md#51-ví-dụ-chính-thức-trong-giáo-trình-tài-liệu-nguồn---mục-2--pdf-tr-8)

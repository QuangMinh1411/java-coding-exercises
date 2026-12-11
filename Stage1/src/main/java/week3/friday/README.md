# Thực hành so sánh String (`==` vs `equals`) và sửa điều kiện menu

Liên quan đến ghi chú về `==` so sánh tham chiếu và `equals` so sánh nội dung trong [SIngleArray.md](../SIngleArray.md).

- [StringMenu.java](StringMenu.java) chứa phần minh họa `new String("java")`, các phương thức kiểm tra theo hợp đồng và điều kiện menu đã sửa.
- [StringMenuBeforeFix.java](StringMenuBeforeFix.java) giữ bản lỗi dùng `==` trong điều kiện menu để tái hiện thất bại.
- [StringMenuTest.java](../../../../test/java/week3/friday/StringMenuTest.java) là bộ kiểm thử chạy chung cho bản lỗi (`--before`) và bản sửa.

## Nguyên nhân trong 3 câu

Điều kiện menu dùng toán tử `==` (`choice == OPTION_JAVA`) chỉ kiểm tra hai biến có trỏ tới cùng địa chỉ tham chiếu trong bộ nhớ hay không, thay vì so sánh nội dung chuỗi.
Vì vậy, các chuỗi được tạo mới trên Heap như `new String("java")` hoặc chuỗi nhập từ `Scanner` đều cho kết quả `false` dù mang cùng nội dung `"java"` và bị rẽ sai sang nhánh không hợp lệ.
Đổi sang gọi phương thức `equals` với hằng số đặt trước (`OPTION_JAVA.equals(choice)`) giúp so sánh đúng nội dung từng ký tự và xử lý an toàn trường hợp `choice` là `null` mà không phát sinh `NullPointerException`.

## Dự đoán `==` và `equals` với hai `new String("java")`

Khi tạo:

```java
String first = new String("java");
String second = new String("java");
```

| Phép so sánh | Dự đoán | Thực tế | Giải thích |
| --- | --- | --- | --- |
| `first == second` | `false` | `false` | `new String(...)` cấp phát hai đối tượng riêng biệt trên Heap với hai địa chỉ tham chiếu khác nhau. |
| `first.equals(second)` | `true` | `true` | `String.equals` so sánh nội dung từng ký tự; cả hai đều chứa `"java"`. |
| `first.equals("Java")` | `false` | `false` | `equals` phân biệt chữ hoa/thường (`'j'` khác `'J'`). |

## Sửa điều kiện menu và hợp đồng xử lý `null`

Bản lỗi dùng `choice == OPTION_JAVA`, nên chuỗi tạo bằng `new String("java")` hoặc đọc từ `Scanner.nextLine()` đều bị rẽ nhầm sang nhánh không hợp lệ.
Nếu chỉ đổi sang `choice.equals(OPTION_JAVA)` thì khi `choice` là `null` sẽ phát sinh `NullPointerException`.

Bản sửa dùng **so sánh constant trước** (`OPTION_JAVA.equals(choice)`):

```diff
-        if (choice == OPTION_JAVA) {
+        if (OPTION_JAVA.equals(choice)) {
             return "Đã chọn [java]: So sánh nội dung String bằng equals.";
-        } else if (choice == OPTION_ARRAY) {
+        } else if (OPTION_ARRAY.equals(choice)) {
             return "Đã chọn [array]: Ôn tập mảng một chiều (SingleArray).";
-        } else if (choice == OPTION_EXIT) {
+        } else if (OPTION_EXIT.equals(choice)) {
             return "Thoát menu.";
```

Hợp đồng xử lý `null`:
- `handleMenuChoice(null)` và `matchesMenuOption(null, OPTION_JAVA)` không ném `NullPointerException`: trả về thông báo lựa chọn không hợp lệ / `false`.
- `hasSameContent(first, second)` trả về `true` nếu cả hai đều `null`, `false` nếu chỉ một chuỗi `null`, và so sánh ký tự phân biệt hoa/thường khi cả hai khác `null`.
- `matchesMenuOption(input, null)` và `runMenu(null, ...)` / `runMenu(..., null)` từ chối tham số cấu hình/luồng `null` bằng `IllegalArgumentException`.

## Kết quả thực chạy trước và sau sửa

Chạy test trên `StringMenuBeforeFix` (`--before`) trước khi sửa, mã thoát `1`:

```text
FAIL: menu(new String("java")), expected="Đã chọn [java]: So sánh nội dung String bằng equals.", actual="Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
FAIL: menu(new String("array")), expected="Đã chọn [array]: Ôn tập mảng một chiều (SingleArray).", actual="Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
FAIL: menu(new String("exit")), expected="Thoát menu.", actual="Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: menu("Java" (sai chữ hoa)) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: menu(null theo hợp đồng) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
Exception in thread "main" java.lang.AssertionError: 3/5 ca kiểm tra menu thất bại.
	at week3.friday.StringMenuTest.main(StringMenuTest.java:65)
```

Chạy lại cùng test trên `StringMenu` sau khi sửa, mã thoát `0`:

```text
PASS: menu(new String("java")) -> "Đã chọn [java]: So sánh nội dung String bằng equals."
PASS: menu(new String("array")) -> "Đã chọn [array]: Ôn tập mảng một chiều (SingleArray)."
PASS: menu(new String("exit")) -> "Thoát menu."
PASS: menu("Java" (sai chữ hoa)) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: menu(null theo hợp đồng) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: new String == false, equals true, "Java" -> false, null theo hợp đồng và 5/5 ca menu đạt.
```

## Tái hiện

Chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/week3-friday-classes
javac -encoding UTF-8 -d Stage1/target/week3-friday-classes \
  Stage1/src/main/java/week3/friday/StringMenuBeforeFix.java \
  Stage1/src/main/java/week3/friday/StringMenu.java \
  Stage1/src/test/java/week3/friday/StringMenuTest.java
java -cp Stage1/target/week3-friday-classes week3.friday.StringMenu
java -cp Stage1/target/week3-friday-classes week3.friday.StringMenuTest --before
java -cp Stage1/target/week3-friday-classes week3.friday.StringMenuTest
```

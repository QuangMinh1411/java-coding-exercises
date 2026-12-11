# Kết quả A3 tuần 3

Chạy ngày 2026-12-06 bằng `javac 25.0.2`, sau khi biên dịch ba tệp nguồn theo [README.md](README.md).

Cùng một bộ kiểm thử [StringMenuTest.java](../../../../test/java/week3/friday/StringMenuTest.java) và cùng tập đáp án mong đợi được dùng cho cả hai lần chạy.

## Phiên bản lỗi

```sh
java -cp Stage1/target/week3-a3-classes week3.friday.StringMenuTest --before
```

Mã thoát: `1`.

stdout:

```text
FAIL: menu(new String("java")), expected="Đã chọn [java]: So sánh nội dung String bằng equals.", actual="Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
FAIL: menu(new String("array")), expected="Đã chọn [array]: Ôn tập mảng một chiều (SingleArray).", actual="Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
FAIL: menu(new String("exit")), expected="Thoát menu.", actual="Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: menu("Java" (sai chữ hoa)) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: menu(null theo hợp đồng) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
```

stderr:

```text
Exception in thread "main" java.lang.AssertionError: 3/5 ca kiểm tra menu thất bại.
	at week3.friday.StringMenuTest.main(StringMenuTest.java:65)
```

## Phiên bản đã sửa

```sh
java -cp Stage1/target/week3-a3-classes week3.friday.StringMenuTest
```

Mã thoát: `0`.

stdout:

```text
PASS: menu(new String("java")) -> "Đã chọn [java]: So sánh nội dung String bằng equals."
PASS: menu(new String("array")) -> "Đã chọn [array]: Ôn tập mảng một chiều (SingleArray)."
PASS: menu(new String("exit")) -> "Thoát menu."
PASS: menu("Java" (sai chữ hoa)) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: menu(null theo hợp đồng) -> "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit."
PASS: new String == false, equals true, "Java" -> false, null theo hợp đồng và 5/5 ca menu đạt.
```

stderr: rỗng.

## Đối chiếu

| Phiên bản | Ca thất bại | Ca thành công | Mã thoát | stderr |
| --- | --- | --- | ---: | --- |
| Lỗi (`choice == OPTION_*`) | `new String("java")`, `new String("array")`, `new String("exit")` | `"Java"`, `null` | `1` | `AssertionError: 3/5 ca kiểm tra menu thất bại.` |
| Sửa (`OPTION_*.equals(choice)`) | Không có | `new String("java")`, `new String("array")`, `new String("exit")`, `"Java"`, `null` + `runMenu` | `0` | Rỗng |

Đã đối chiếu toàn bộ `stdout`, `stderr`, mã thoát và ngoại lệ `AssertionError` của bản lỗi.
A3 tuần 3 đạt theo yêu cầu nộp phiên bản lỗi, regression test bắt được lỗi, bản sửa và giải thích nguyên nhân.

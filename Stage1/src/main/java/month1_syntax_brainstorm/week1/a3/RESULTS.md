# Kết quả chạy A3

Ngày kiểm tra: 2026-11-22. Cùng một regression test được chạy trên hai bộ nguồn; không thay đổi kết quả mong đợi giữa hai lần chạy. Output dưới đây gộp stdout và stderr; chỉ rút gọn đường dẫn thư mục tạm thành `<temp>`.

## Môi trường

```text
javac 25.0.2
java version "25.0.2" 2026-01-20 LTS
Java(TM) SE Runtime Environment (build 25.0.2+10-LTS-69)
Java HotSpot(TM) 64-Bit Server VM (build 25.0.2+10-LTS-69, mixed mode, sharing)
```

## Trước sửa — regression test bắt đủ 5 lỗi

Lệnh từ thư mục gốc dự án:

```sh
java Stage1/src/test/java/week1/friday/FiveErrorsRegressionTest.java Stage1/src/main/java/week1/friday/broken
```

Mã thoát `1` là kết quả mong đợi của bước tái hiện bản lỗi. Kiểm tra cả tên từng ca thất bại, thông báo nguyên nhân và tổng `0 passed, 5 failed`; không chỉ dựa vào mã thoát khác 0.

```text
FAIL MissingSemicolon: javac exit=1
<temp>/MissingSemicolon.java:5: error: ';' expected
        System.out.println("Hello Java")
                                        ^
1 error

FAIL WrongMainCase: java exit=1
Error: Main method not found in class week1.friday.WrongMainCase, please define the main method as:
   public static void main(String[] args)
or a JavaFX application class must extend javafx.application.Application

FAIL UndeclaredVariable: javac exit=1
<temp>/UndeclaredVariable.java:5: error: cannot find symbol
        System.out.println(age);
                           ^
  symbol:   variable age
  location: class UndeclaredVariable
1 error

FAIL LossyConversion: expected <19.99> but was <19>
FAIL MissingBrace: javac exit=1
<temp>/MissingBrace.java:6: error: reached end of file while parsing
    }
     ^
1 error

Results: 0 passed, 5 failed
Exception in thread "main" java.lang.AssertionError: Regression test failed: 5 case(s)
	at week1.friday.FiveErrorsRegressionTest.main(FiveErrorsRegressionTest.java:40)
```

## Sau sửa — cùng regression test đạt đủ 5 ca

```sh
java Stage1/src/test/java/week1/friday/FiveErrorsRegressionTest.java
```

Mã thoát `0`:

```text
PASS MissingSemicolon
PASS WrongMainCase
PASS UndeclaredVariable
PASS LossyConversion
PASS MissingBrace
Results: 5 passed, 0 failed
```

## Đánh giá

A3 đạt: có 5 phiên bản lỗi, regression test bắt đủ từng lỗi, 5 phiên bản sửa và giải thích nguyên nhân trong [README](README.md). Ba lỗi bị chặn khi biên dịch; lỗi `Main` bị bắt khi khởi chạy; lỗi ép kiểu bị bắt khi so sánh output `19.99` với `19`.

Tại thời điểm chốt A3: **3/5 module đã xác minh đạt — A1, A2, A3**. Xem [bản ghi tiến độ hiện tại](../sunday/error-review.md).


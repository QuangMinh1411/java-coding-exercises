# Regression test cho bài sửa 5 lỗi

Hồ sơ nộp A3 và lần chạy lại ngày 2026-11-22: [README A3](../a3/README.md), [kết quả trước/sau sửa](../a3/RESULTS.md).

## Nguyên nhân (3 câu)

Thiếu dấu chấm phẩy, dùng biến chưa khai báo và thiếu ngoặc đóng lớp khiến trình biên dịch từ chối mã nguồn.
Tên `Main` vẫn là một phương thức hợp lệ nhưng không phải điểm vào `main`, nên biên dịch thành công rồi thất bại khi khởi chạy.
Ép `19.99` sang `int` làm mất phần thập phân, nên chương trình chạy được nhưng sai kết quả và regression test phải kiểm tra cả đầu ra thay vì chỉ kiểm tra biên dịch.

## Cách tái hiện

Bản lỗi có chủ đích gồm 5 file trong `broken/`; bản sửa là 5 file `.java` tương ứng ở thư mục cha.
Cùng một regression test được chạy trên hai phiên bản, với cùng kết quả mong đợi.
Test biên dịch từng chương trình trong thư mục tạm riêng, kiểm tra mã thoát khi chạy và so sánh chính xác đầu ra; các file tạm được xóa sau mỗi lần kiểm tra.
Không cần JUnit hay tải thư viện; cần JDK và chạy lệnh từ thư mục gốc dự án.

Trước sửa (thất bại là kết quả mong đợi của lần tái hiện):

```sh
java Stage1/src/test/java/week1/friday/FiveErrorsRegressionTest.java Stage1/src/main/java/week1/friday/broken
```

Sau sửa:

```sh
java Stage1/src/test/java/week1/friday/FiveErrorsRegressionTest.java
```

## Kết quả thực tế

JDK 25.0.2; đường dẫn thư mục tạm được rút gọn thành `<temp>` trong nhật ký dưới đây.

Trước sửa, mã thoát: 1.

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

Sau sửa, mã thoát: 0.

```text
PASS MissingSemicolon
PASS WrongMainCase
PASS UndeclaredVariable
PASS LossyConversion
PASS MissingBrace
Results: 5 passed, 0 failed
```

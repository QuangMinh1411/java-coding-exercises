# Java Exceptions — Tóm tắt 80/20

Nguồn: [Java Language Specification SE 21 — Chapter 11: Exceptions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-11.html).

> **Trọng tâm:** phân biệt checked/unchecked, áp dụng **catch hoặc throws**, hiểu cách exception lan truyền và tránh làm mất lỗi gốc trong `finally`.

## 1. Mục tiêu chính của chương

Giải thích cách Java biểu diễn, kiểm tra và xử lý **ngoại lệ — exception**:

- Loại ngoại lệ nào bắt buộc xử lý lúc biên dịch?
- Khi lỗi xảy ra, chương trình tìm `catch` như thế nào?
- `finally` ảnh hưởng ra sao đến luồng thực thi?

## 2. Các khái niệm quan trọng nhất

### 2.1. Phân loại exception

Mọi đối tượng được ném phải thuộc `Throwable` hoặc lớp con.

| Nhóm | Ví dụ | Bắt buộc catch/khai báo? | Ý nghĩa thực tế |
|---|---|---|---|
| **Checked exception** | `IOException` | Có | Caller phải xử lý hoặc tiếp tục khai báo |
| **RuntimeException** và lớp con | `NullPointerException`, `IllegalArgumentException` | Không | Thường liên quan dữ liệu hoặc cách dùng chương trình |
| **Error** và lớp con | `OutOfMemoryError`, `StackOverflowError` | Không | Lỗi nghiêm trọng; chương trình thông thường khó phục hồi |

**Chính xác:** unchecked gồm `RuntimeException`, `Error` và các lớp con. Các lớp ngoại lệ còn lại là checked; vì vậy **không phải mọi lớp con của `Exception` đều checked**.

### 2.2. Quy tắc catch hoặc declare

Nếu checked exception có thể thoát khỏi method/constructor, phải chọn một trong hai:

- **Handle:** bắt bằng `catch` phù hợp.
- **Declare:** khai báo bằng `throws` để caller chịu trách nhiệm.

`throws` là một phần **hợp đồng — contract** của phương thức, không tự xử lý lỗi.

### 2.3. Exception propagation

Khi exception xảy ra:

1. Phần đang thực thi dừng đột ngột.
2. Java tìm `catch` phù hợp gần nhất theo chuỗi gọi hàm.
3. Các `finally` liên quan được thực thi khi rời phạm vi.
4. Nếu không có handler phù hợp, thread phát sinh lỗi kết thúc sau cơ chế xử lý uncaught exception.

`catch` khớp với đúng lớp ngoại lệ **hoặc lớp cha**. Chương trình **không quay lại dòng vừa gây lỗi**; các thay đổi trước lỗi cũng không tự rollback.

### 2.4. `finally`

Dùng để thực hiện công việc khi rời `try`/`catch`, kể cả do exception hoặc `return`.

**Nếu `finally` tự `return` hoặc ném lỗi mới, kết quả/lỗi đang chờ có thể bị thay thế.**

## 3. Bảng tổng hợp cú pháp và chức năng

| Cú pháp | Chức năng | Ghi nhớ |
|---|---|---|
| `throw new E("message");` | Ném một đối tượng ngoại lệ | Dùng trong thân lệnh |
| `void f() throws E` | Khai báo ngoại lệ có thể thoát khỏi hàm | Không phải bắt lỗi |
| `try { ... } catch (E e) { ... }` | Bắt và xử lý ngoại lệ phù hợp | Bắt lớp con trước lớp cha |
| `catch (A \| B e)` | Xử lý nhiều loại lỗi cùng cách | `A`, `B` không được có quan hệ cha–con |
| `try { ... } finally { ... }` | Thực hiện công việc khi rời khối | Tránh `return` trong `finally` |
| `try (var r = ...) { ... }` | Tự đóng tài nguyên `AutoCloseable` | Lỗi khởi tạo và `close()` cũng được kiểm tra |
| `class E extends Exception` | Tạo checked exception | Caller phải catch hoặc declare |
| `class E extends RuntimeException` | Tạo unchecked exception | Không bắt buộc catch hoặc declare |

*Chi tiết cú pháp các câu lệnh được quy định ở Chương 14; Chương 11 tập trung vào quy tắc ngoại lệ.*

## 4. Ví dụ code minh họa ngắn gọn

### A. Checked exception: `throw`, `throws`, `catch`

```java
class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message) {
        super(message);
    }
}

public class Demo {
    static int withdraw(int balance, int amount)
            throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền phải dương");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Không đủ số dư");
        }
        return balance - amount;
    }

    public static void main(String[] args) {
        try {
            int remaining = withdraw(100, 150);
            System.out.println(remaining); // Bị bỏ qua khi lỗi xảy ra
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Kết thúc lượt giao dịch");
        }
    }
}
```

Kết quả:

```text
Không đủ số dư
Kết thúc lượt giao dịch
```

`InsufficientFundsException` bắt buộc catch/declare; `IllegalArgumentException` không bắt buộc.

### B. Tài nguyên: ưu tiên try-with-resources

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class FileDemo {
    static String firstLine(Path path) throws IOException {
        try (var reader = Files.newBufferedReader(path)) {
            return reader.readLine();
        }
    }
}
```

`reader` được tự đóng khi rời khối; caller vẫn phải xử lý `IOException`.

## 5. Các lỗi thường gặp và cách tránh

| Lỗi | Cách tránh |
|---|---|
| Nhầm `throw` với `throws` | `throw` thực hiện hành động; `throws` khai báo hợp đồng |
| Bỏ qua checked exception | Bắt tại nơi xử lý được hoặc khai báo tiếp |
| Đặt `catch (Exception e)` trước lớp con | Sắp xếp từ cụ thể đến tổng quát |
| Cho rằng `catch (Exception e)` bắt được `Error` | Nhớ `Error` là nhánh riêng của `Throwable` |
| Để `catch` rỗng | Xử lý có ý nghĩa hoặc ném tiếp, giữ nguyên nguyên nhân |
| `return`/ném lỗi mới trong `finally` | Tránh che mất kết quả hoặc lỗi gốc |
| Override và thêm checked exception rộng hơn | Chỉ giữ, thu hẹp hoặc bỏ checked exception được phép |
| Bắt checked exception cụ thể mà `try` không thể ném | Kiểm tra lại hợp đồng của code trong `try`; compiler có thể báo lỗi |

## 6. Những kiến thức bắt buộc phải ghi nhớ

1. **Unchecked = `RuntimeException` + `Error` + các lớp con.**
2. **Checked exception thoát khỏi hàm ⇒ catch hoặc declare.**
3. `throws` không đảm bảo exception sẽ xảy ra và không xử lý exception.
4. `catch` bắt cả các lớp con; handler phù hợp đầu tiên được chọn.
5. Exception lan truyền trong **thread hiện tại**; lỗi không được bắt không đồng nghĩa toàn bộ JVM lập tức kết thúc.
6. `finally` có thể thay thế lỗi gốc nếu bản thân nó kết thúc đột ngột.
7. Method override không được mở rộng hợp đồng checked exception.

**Ưu tiên học sau:** phân tích ngoại lệ chi tiết của initializer, lambda và asynchronous exceptions. Với lambda, checked exception phải phù hợp `throws` của functional interface đích.

## 7. 5 câu hỏi tự kiểm tra

1. Vì sao `IOException` phải catch/declare, còn `NullPointerException` thì không?
2. `throw` và `throws` khác nhau ở đâu?
3. Vì sao đặt `catch (Exception e)` trước `catch (IOException e)` gây lỗi biên dịch?
4. Nếu `try` ném lỗi A, còn `finally` ném lỗi B, lỗi nào được truyền ra ngoài?
5. Điều gì xảy ra với thread khi không tìm thấy `catch` phù hợp?

## 8. 3 bài tập thực hành củng cố kiến thức

1. **Rút tiền:** mở rộng ví dụ trên; kiểm tra số tiền âm, bằng 0, bằng số dư và vượt số dư. Khi thất bại, số dư phải giữ nguyên.
2. **Đọc file cấu hình:** dùng try-with-resources đọc một số nguyên; xử lý riêng `IOException` và `NumberFormatException`. Thử file hợp lệ, file không tồn tại, nội dung không phải số.
3. **Theo dõi propagation:** tạo chuỗi `main → service → repository`; repository ném checked exception, service khai báo `throws`, main bắt lỗi. Thêm `finally` ở service và dự đoán thứ tự in trước khi chạy.

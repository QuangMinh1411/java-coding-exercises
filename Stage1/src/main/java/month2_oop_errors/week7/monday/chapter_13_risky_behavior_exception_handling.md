# Tóm tắt Chapter 13 — Risky Behavior: Exception Handling (Pareto 80/20)

> **Nguồn:** *Head First Java: A Brain-Friendly Guide, 3rd Edition* (tr. 421–460)  
> **Định hướng:** Tập trung 20% kiến thức cốt lõi giải quyết 80% tình huống thực tế và phỏng vấn, kèm góc nhìn thực chiến **Java 17/21**.

---

## 1. Mục tiêu chính của chương

**Vấn đề cốt lõi ("Tại sao"):** Khi lập trình, bạn không thể kiểm soát các yếu tố bên ngoài như mất kết nối server, file bị xóa hoặc thiết bị âm thanh bận (trong sách là `MidiSystem.getSequencer()` ném `MidiUnavailableException`). Nếu không có cơ chế chuẩn, code nghiệp vụ sẽ bị trộn lẫn với hàng loạt lệnh `if/else` kiểm tra lỗi.

**Mục tiêu của chương:** Giúp bạn nắm vững cơ chế xử lý ngoại lệ (**Exception Handling**) của Java để tách bạch logic xử lý lỗi vào một nơi gọn gàng, rõ ràng, giúp chương trình lường trước và phục hồi khi gặp sự cố lúc *runtime* — đồng thời thỏa mãn các quy tắc bắt buộc của trình biên dịch (*compiler*).

---

## 2. Các khái niệm quan trọng nhất (80/20)

* **Exception là một Object:** Mọi ngoại lệ đều kế thừa từ `Throwable` (thường thông qua `Exception`), mang sẵn hai phương thức quan trọng là `getMessage()` và `printStackTrace()`.
* **Checked vs. Unchecked Exceptions:**
  * **Checked Exceptions** (lớp con của `Exception` nhưng *không* kế thừa `RuntimeException`, ví dụ `IOException`, `InterruptedException`, `MidiUnavailableException`): Bị **compiler kiểm tra**. Thường đại diện cho sự cố ngoại cảnh không thể đảm bảo 100%.
  * **Unchecked Exceptions** (kế thừa `RuntimeException`, ví dụ `NullPointerException`, `ClassCastException`, `NumberFormatException`): **Compiler bỏ qua**. Thường là lỗi logic code (ví dụ truy cập vượt chỉ số mảng, gọi method trên `null`), nên để lộ ra lúc dev/test để sửa tận gốc thay vì che bằng `try/catch`.
* **Quy luật "Handle or Declare" (Xử lý hoặc Khai báo):** Khi gọi một method có thể ném *checked exception*, bạn **bắt buộc** chọn 1 trong 2 cách: bọc trong `try/catch` (**Handle**) hoặc thêm `throws` lên chữ ký method để đẩy trách nhiệm lên nơi gọi (**Declare / Duck it**).
* **Lan truyền trên Call Stack (Stack Propagation):** Khi exception xảy ra mà không bị bắt, method hiện tại bị **pop ngay khỏi Stack** và ngoại lệ bay về method gọi nó. Nếu cả `main()` cũng *duck*, JVM sẽ dừng chương trình.
* **Luồng điều khiển (Flow Control) với `try / catch / finally`:**
  * `try` thành công → bỏ qua `catch` → chạy `finally` → chạy code sau khối.
  * `try` ném lỗi → dừng phần còn lại của `try` → nhảy vào `catch` khớp kiểu → chạy `finally` → chạy code sau khối.
  * Ngay cả khi `try` hoặc `catch` có lệnh `return`, **`finally` vẫn luôn chạy trước**, sau đó mới quay lại trả giá trị.
* **Tính đa hình (Polymorphism) & Thứ tự khối `catch`:** Bạn có thể khai báo `throws` hoặc bắt `catch` bằng lớp cha (*superclass*). Tuy nhiên, khi xếp nhiều khối `catch`, **lớp con cụ thể phải đứng trước, lớp cha rộng hơn phải đứng sau cùng**.

---

## 3. Bảng tổng hợp cú pháp và chức năng

| Cú pháp / Lớp | Vị trí dùng | Chức năng chính |
| :--- | :--- | :--- |
| `try { ... }` | Trong thân method | Bao bọc đoạn code rủi ro (*risky code*). Bắt buộc đi kèm `catch` hoặc `finally` (hoặc cả hai). |
| `catch (ExType e) { ... }` | Ngay sau `try` (hoặc `catch` trước) | Bắt và xử lý/phục hồi khi ngoại lệ kiểu `ExType` (hoặc lớp con của nó) xảy ra. |
| `finally { ... }` | Cuối cụm `try` / `catch` | Chứa code dọn dẹp tài nguyên **luôn chạy** dù có lỗi hay lệnh `return`. |
| `throw new Ex(...)` | Trong thân method | Chủ động tạo đối tượng exception và ném ngay về caller. |
| `throws Ex1, Ex2` | Trên chữ ký method | Khai báo (*declare / duck*) rằng method có thể ném các *checked exception* này. |
| `e.getMessage()` | Trong khối `catch` | Trả về chuỗi thông báo lỗi chi tiết kế thừa từ `Throwable`. |
| `e.printStackTrace()` | Trong khối `catch` | In toàn bộ dấu vết ngăn xếp (*call stack*) để truy vết nơi phát sinh lỗi. |
| `Exception` vs. `RuntimeException` | Kế thừa khi tạo Custom Exception | `extends Exception` → **Checked** (ép xử lý); `extends RuntimeException` → **Unchecked** (không ép). |

---

## 4. Ví dụ code minh họa ngắn gọn

Ví dụ chuẩn Clean Code chạy ngay trên Java 17/21 minh họa đủ **Checked vs. Unchecked**, **`throw` vs. `throws`**, **đa hình**, **thứ tự `catch`**, **`getMessage()`** và **`finally`**:

```java
// Custom Checked Exception (lớp cha)
class PaymentException extends Exception {
    public PaymentException(String message) {
        super(message);
    }
}

// Custom Checked Exception (lớp con cụ thể hơn)
class CardDeclinedException extends PaymentException {
    public CardDeclinedException(String message) {
        super(message);
    }
}

public class PaymentDemo {
    // Khai báo bằng lớp cha (Polymorphic throws)
    static void chargeCard(double amount) throws PaymentException {
        if (amount <= 0) {
            // Unchecked exception: lỗi logic đầu vào, không cần khai báo throws
            throw new IllegalArgumentException("Số tiền phải > 0, nhận được: " + amount);
        }
        if (amount > 10_000) {
            // Checked exception: ném lớp con cụ thể
            throw new CardDeclinedException("Vượt hạn mức thẻ: " + amount);
        }
        System.out.println("Thanh toán thành công: " + amount);
    }

    public static void main(String[] args) {
        try {
            chargeCard(15_000);
        } catch (CardDeclinedException e) {
            // Bắt lớp con trước để xử lý riêng biệt
            System.out.println("Thẻ bị từ chối: " + e.getMessage());
        } catch (PaymentException e) {
            // Bắt lớp cha sau để xử lý chung
            System.out.println("Lỗi thanh toán khác: " + e.getMessage());
        } finally {
            // Luôn thực thi dù thành công hay thất bại
            System.out.println("Giải phóng khóa giao dịch.");
        }
    }
}
```

**Kết quả chạy:**
```text
Thẻ bị từ chối: Vượt hạn mức thẻ: 15000.0
Giải phóng khóa giao dịch.
```

> **Góc nhìn bộ nhớ (Heap/Stack):** Mỗi lệnh `new ...Exception(...)` cấp phát đối tượng trên **Heap** và chụp lại *stack trace* của luồng hiện tại (chi phí CPU không nhỏ). Vì thế, chỉ dùng exception cho tình huống bất thường, tuyệt đối không dùng thay `if/else`.

---

## 5. Các lỗi thường gặp và cách tránh

### Lỗi cú pháp & quy tắc compiler (từ Chapter 13)
* **Đứng sai cấu trúc:** Viết `catch` hoặc `finally` không có `try`, để `try` đứng một mình, hoặc chèn code ở giữa `try` và `catch` → luôn giữ liền mạch `try { } catch { } finally { }`.
* **Quên `throws` khi chỉ có `try...finally`:** Dùng `try` + `finally` mà không có `catch` vẫn **chưa xử lý lỗi**, nên phải khai báo `throws` nếu bên trong gọi method có *checked exception*.
* **Sai thứ tự khối `catch`:** Đặt `catch (Exception e)` trước `catch (IOException e)` sẽ gây lỗi biên dịch (*unreachable code*) → xếp từ lớp con cụ thể xuống lớp cha tổng quát.
* **Bắt nhầm kiểu ngoại lệ:** Ném `MidiUnavailableException` nhưng lại `catch (FileNotFoundException e)` → không tương thích đa hình, compiler báo lỗi.

### Lỗi thực chiến Backend (Java 17/21 & Spring Boot 3.x)
* **Nuốt ngoại lệ (Swallowing Exception):** Viết `catch (Exception e) {}` rỗng khiến lỗi biến mất âm thầm, không thể debug trên production → tối thiểu phải ghi log hoặc ném lại kèm *root cause*.
* **Dùng `try/finally` thủ công để đóng tài nguyên (I/O, JDBC):** Dễ rò rỉ tài nguyên nếu lệnh `.close()` cũng ném lỗi → trong Java hiện đại, ưu tiên **`try-with-resources`** (`try (var reader = Files.newBufferedReader(path)) { ... }`).
* **Bắt `catch (Exception e)` một cục cho mọi thứ:** Mất khả năng phục hồi riêng cho từng lỗi cụ thể → chỉ bắt loại ngoại lệ mà tầng đó thực sự biết cách xử lý.

---

## 6. Những kiến thức bắt buộc phải ghi nhớ

* **Compiler chỉ ép xử lý *checked exceptions***; mọi lớp con của `RuntimeException` đều là *unchecked*.
* **Handle or Declare:** Gặp *checked exception*, phải bọc `try/catch` hoặc khai báo `throws` trên method.
* **`throw`** (số ít, trong thân hàm) dùng để ném **1 object**; **`throws`** (số nhiều, trên header hàm) dùng để **cảnh báo kiểu** exception.
* **`finally` luôn chạy** — kể cả khi `try` hoặc `catch` ném lỗi hoặc gọi `return`.
* **Đa hình & thứ tự `catch`:** Từ nhỏ (subclass) → lớn (superclass); không chèn code giữa `try` và `catch`.
* **Đừng `duck` vô tội vạ:** Đẩy lỗi tới tận `main()` vẫn sẽ làm sập ứng dụng khi sự cố thực sự xảy ra.

---

## 7. 5 câu hỏi tự kiểm tra

1. **Checked vs. Unchecked:** Tại sao compiler không bắt bạn bọc `try/catch` khi gọi `Integer.parseInt("abc")` (có thể ném `NumberFormatException`), nhưng lại báo lỗi biên dịch khi gọi `MidiSystem.getSequencer()`?
2. **`try` + `finally`:** Đoạn code `void go() { try { riskyCall(); } finally { cleanup(); } }` có biên dịch được không nếu `riskyCall()` ném `IOException` (checked)? Vì sao?
3. **`finally` và `return`:** Nếu khối `try` có `return "OK";` và khối `finally` có `System.out.println("Done");`, chương trình thực thi theo thứ tự nào?
4. **Đa hình & thứ tự `catch`:** Giả sử `CardDeclinedException extends PaymentException`. Chuyện gì xảy ra nếu ta viết `catch (PaymentException e)` *ở trên* `catch (CardDeclinedException e)`?
5. **Đọc luồng (dựa trên bài *Code Magnets* — `ExTestDrive`):** Nếu `doRisky("yes")` in `"h"` rồi ném `MyEx`, `try` in `"t"` trước và `"o"` sau `doRisky`, `catch` in `"a"`, `finally` in `"w"`, ngoài `try` in `"s"`. Kết quả in ra là gì với tham số `"yes"` và `"no"`? (Giả sử khi không ném lỗi, `doRisky` in thêm `"r"`.)

### Đáp án gợi ý
1. Vì `NumberFormatException` kế thừa `RuntimeException` (*unchecked*), còn `MidiUnavailableException` là *checked exception*.
2. **Không.** Dù có `finally`, lỗi chưa được bắt nên method `go()` bắt buộc phải khai báo `throws IOException`.
3. In `"Done"` trong `finally` **trước**, sau đó method mới thực sự quay lại và trả về `"OK"`.
4. **Lỗi biên dịch**, vì `PaymentException` đã bao trọn mọi `CardDeclinedException`, khiến khối `catch` phía dưới không bao giờ chạm tới được.
5. Với `"yes"`: **`thaws`** (bỏ qua `"r"` và `"o"`). Với `"no"`: **`throws`** (bỏ qua `"a"`).

---

## 8. 3 bài tập thực hành củng cố kiến thức

1. **Cơ bản — Handle vs. Declare:**  
   Viết lớp `FileCheck` có method `readFirstLine(String path)` dùng `Files.newBufferedReader(Path.of(path))`. Thực hiện 2 phiên bản: (a) *duck* `IOException` bằng `throws` lên `main()`, (b) *handle* bằng `try/catch` ngay trong method và in `e.getMessage()`. Dùng `try-with-resources` để đảm bảo đóng file an toàn.
2. **Trung bình — Dò luồng `return` & đa hình `catch`:**  
   Tạo 3 exception `AppException`, `AuthException extends AppException`, `TokenExpiredException extends AuthException`. Viết method `String authenticate(int code)` trả về trạng thái cho 3 trường hợp (`0` hợp lệ, `1` hết hạn token, `2` sai quyền, khác thì ném `IllegalArgumentException`) với đủ `try / catch` nhiều tầng + `finally` ghi log `"Audit logged"`. Chạy thử từng giá trị `code` và xác nhận thứ tự in ra.
3. **Thực chiến Backend (Java 17/21) — Validation & Exception Chaining:**  
   Tạo một `record OrderRequest(String sku, int quantity)` dùng *compact constructor* kiểm tra dữ liệu: nếu `sku` rỗng hoặc `quantity <= 0`, ném custom *unchecked exception* `InvalidOrderException` kèm thông điệp rõ ngữ cảnh dữ liệu sai. Ngoài ra, viết hàm `parseQuantity(String raw)` bọc `NumberFormatException` thành `InvalidOrderException(message, cause)` để không làm mất *root cause* trong stack trace.
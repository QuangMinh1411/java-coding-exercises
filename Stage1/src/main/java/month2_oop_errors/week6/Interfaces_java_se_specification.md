# Tóm tắt Chương 9: Interfaces (Giao diện trong Java)

> **Tài liệu nguồn:** *Java Language Specification (JLS) - Chapter 9. Interfaces* (Java SE 21).
> **Ghi chú quy ước:**
> * Các ý chính được trích dẫn theo số mục (`§`) và số trang (`tr.`) của tài liệu PDF nguồn.
> * **`[Giáo trình]`**: Nội dung trích xuất trực tiếp từ tài liệu nguồn.
> * **`[Kiến thức bổ sung]`**: Giải thích, so sánh, ví dụ hoặc bài tập do giảng viên biên soạn thêm nhằm hỗ trợ việc học và thực hành (không xuất hiện trực tiếp trong giáo trình).
> * **Tình trạng hình ảnh/văn bản:** Tất cả 26 trang văn bản và các hình minh họa code (ở trang 5, 10, 15, 20) đều đọc được rõ ràng; tuy nhiên một vài công thức/ký hiệu trích xuất bị lỗi font nhẹ như `Εφ`, `نمر` (tr. 1, 9) không ảnh hưởng đến nội dung kỹ thuật.

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### Mục tiêu học tập `[Kiến thức bổ sung dựa trên mục lục tr. 1]`
Sau khi hoàn thành chương này, sinh viên có khả năng:
1. Hiểu rõ bản chất, cú pháp khai báo và các bổ từ (`modifiers`) của giao diện (`interface`), bao gồm giao diện thông thường (`normal interface`), giao diện chú thích (`annotation interface`), và giao diện bị niêm phong (`sealed interface`).
2. Nắm vững quy tắc kế thừa, ghi đè (`overriding`), nạp chồng (`overloading`), và ẩn (`hiding`) đối với hằng số (`constants`), phương thức (`methods`), và lớp/giao diện thành viên (`member classes/interfaces`).
3. Thiết kế và sử dụng đúng các giao diện chú thích (`@interface`), meta-annotations (`@Target`, `@Retention`, `@Repeatable`, ...) và các loại chú thích (`normal`, `marker`, `single-element`).
4. Phân biệt và xây dựng được giao diện hàm (`functional interface`) cùng kiểu hàm (`function type`) để phục vụ cho biểu thức lambda (`lambda expressions`) và tham chiếu phương thức (`method references`).

### Kiến thức tiên quyết `[Giáo trình tham chiếu chéo]`
Để hiểu tốt chương này, bạn cần nắm vững các kiến thức sau (được tài liệu liên tục tham chiếu):
* **Lập trình hướng đối tượng cơ bản & Lớp (`Classes` - Chapter 8):** Khái niệm `superclass`, `subclass`, `instance variables`, `instance methods`, `static context` (§8.1.3), `override-equivalent signatures` (§8.4.2), và `return-type-substitutable` (§8.4.5).
* **Hệ thống kiểu (`Types` - Chapter 4):** Kiểu nguyên thủy (`primitive types`), kiểu tham chiếu (`reference types`), `Object` (§4.3.2), `Type Variables` (§4.4), `Parameterized Types` (§4.5), và `Erasure` (§4.6).
* **Phạm vi và Quyền truy cập (`Scope & Access` - Chapter 6):** `public`, `protected`, `private`, package-private (§6.6), tên chính tắc (`canonical name` - §6.7).

---

## 2. Các khái niệm quan trọng và định nghĩa chính xác

| Khái niệm (Thuật ngữ) | Định nghĩa chính xác từ giáo trình | Trích dẫn |
| :--- | :--- | :--- |
| **Giao diện (`Interface`)** | Định nghĩa một kiểu tham chiếu mới có thể được thực thi (`implemented`) bởi một hoặc nhiều lớp. Không có biến thực thể (`instance variables`), không thể khởi tạo trực tiếp (`directly instantiated`), và không thể khai báo `final`. | Mở đầu Ch.9 (tr. 1) |
| **Giao diện cấp cao nhất (`Top-level interface`)** | Giao diện được khai báo trực tiếp bên trong một đơn vị biên dịch (`compilation unit`). | Mở đầu Ch.9, §7.6 (tr. 1) |
| **Giao diện lồng nhau (`Nested interface`)** | Giao diện được khai báo bên trong thân của một lớp hoặc giao diện khác. Gồm giao diện thành viên (`member interface`) và giao diện cục bộ (`local interface`). Luôn ngầm định là `static`. | Mở đầu Ch.9, §9.1.1.3 (tr. 1-2) |
| **Giao diện niêm phong (`Sealed interface`)** | Giao diện giới hạn rõ danh sách các lớp con trực tiếp (`direct subclasses`) và giao diện con trực tiếp (`direct subinterfaces`) thông qua mệnh đề `permits` (hoặc suy luận trong cùng `compilation unit`). | §9.1.1.4, §9.1.4 (tr. 2-3) |
| **Giao diện tổng quát (`Generic interface`)** | Giao diện có khai báo một hoặc nhiều biến kiểu (`type variables` / `type parameters`) đặt trong cặp ngoặc nhọn `<...>`. | §9.1.2 (tr. 2) |
| **Hằng số trong Interface (`Field / Constant`)** | Mọi biến (trường) khai báo trong thân interface đều ngầm định là `public`, `static`, và `final`. Bắt buộc phải có biểu thức khởi tạo (`variable initializer`). | §9.3, §9.3.1 (tr. 4-5) |
| **Phương thức mặc định (`Default method`)** | Phương thức thực thể (`instance method`) trong interface có từ khóa `default` và có thân hàm (`block body`), cung cấp cài đặt mặc định cho các lớp thực thi mà không ghi đè nó. | §9.4 (tr. 6) |
| **Giao diện chú thích (`Annotation interface`)** | Một dạng interface đặc biệt khai báo bằng `@interface`, ngầm định kế thừa trực tiếp từ `java.lang.annotation.Annotation`. Không thể là generic, `sealed`/`non-sealed`, hoặc `local interface`. | §9.6 (tr. 8-9) |
| **Chú thích lặp lại được (`Repeatable annotation interface`)** | Annotation interface `A` được gắn meta-annotation `@Repeatable(AC.class)`, trong đó `AC` là giao diện chứa (`containing annotation interface`) của `A`. | §9.6.3 (tr. 12) |
| **Giao diện hàm (`Functional interface`)** | Interface **không** được khai báo `sealed` và chỉ có **đúng một phương thức trừu tượng (`abstract method`)** (không tính các phương thức trùng chữ ký với phương thức `public` của lớp `Object`). | §9.8 (tr. 22) |
| **Kiểu hàm (`Function type`)** | Kiểu phương thức (`method type`) của một functional interface `I`, bao gồm: `type parameters`, `formal parameter types`, `return type`, và `throws clause` dùng để ghi đè các phương thức trừu tượng của `I`. | §9.9 (tr. 24) |

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Cơ chế kế thừa và giải quyết phương thức trong Interface (§9.4.1, tr. 6-8) `[Giáo trình]`
Khi một interface `I` kế thừa (`extends`) từ một hoặc nhiều `superinterfaces`:
1. **Bước 1 (Kế thừa thành viên):** `I` kế thừa tất cả các lớp/giao diện thành viên, hằng số (`static fields`), phương thức `abstract` và `default` từ `superinterface`. **Ngoại lệ:** `I` *không* kế thừa các phương thức `private`, phương thức `static`, các thành viên bị ẩn (`hidden`), hoặc phương thức đã bị ghi đè (`overridden`).
2. **Bước 2 (Kiểm tra phương thức `Object`):** Nếu `I` không có `direct superinterface` nào, nó ngầm định khai báo các phương thức `public abstract` tương ứng với mọi phương thức `public` của lớp `Object` (trừ khi đã khai báo tường minh).
3. **Bước 3 (Kiểm tra ghi đè - Overriding):** Một phương thức `mI` ghi đè `mJ` khi `I` là subinterface của `J`, `mI` không kế thừa `mJ`, chữ ký của `mI` là `subsignature` của `mJ`, và `mJ` là `public`.
4. **Bước 4 (Xử lý xung đột đa kế thừa):**
   * Nếu `I` kế thừa 2 phương thức có chữ ký `override-equivalent` và **ít nhất một trong số đó là `default`**, trình biên dịch báo **lỗi biên dịch** (để tránh xung đột hành vi). Cách giải quyết: `I` phải tự khai báo lại (override) phương thức đó.
   * Nếu cả hai đều là `abstract`, không có lỗi miễn là một phương thức có kiểu trả về thay thế được (`return-type-substitutable`) cho phương thức còn lại.

### 3.2. Nguyên lý xử lý Annotation lặp lại (`@Repeatable`) (§9.6.3 & §9.7.5, tr. 12, 22) `[Giáo trình]`
1. Lập trình viên gắn `@Repeatable(Container.class)` lên định nghĩa `@interface Item`.
2. Trình biên dịch kiểm tra 6 điều kiện hợp lệ của `Container` (tr. 12): có phương thức `Item[] value()`, các phương thức khác có `default`, `@Retention` của `Container` >= `Item`, `@Target` tương thích, bảo toàn `@Documented` và `@Inherited`.
3. Khi sử dụng nhiều `@Item` tại cùng một vị trí (ví dụ: `@Item(1) @Item(2)`), trình biên dịch **ngầm định gói** chúng thành một container annotation duy nhất: `@Container({@Item(1), @Item(2)})` theo thứ tự từ trái sang phải.

### 3.3. Quy trình xác định Function Type cho Functional Interface (§9.9, tr. 24-25) `[Giáo trình]`
1. Thu thập tập hợp `M` gồm tất cả các phương thức `abstract` của interface `I` (bỏ qua các phương thức `public` của `Object`).
2. Tìm phương thức `m` trong `M` có chữ ký là `subsignature` của mọi phương thức trong `M` và có kiểu trả về `R` cụ thể nhất (hoặc `return-type-substitutable`).
3. Xác định mệnh đề `throws`: giữ lại mọi kiểu ngoại lệ `E` được nhắc đến trong ít nhất một mệnh đề `throws` và là kiểu con (`subtype`) của ít nhất một kiểu trong *mọi* mệnh đề `throws` của các phương thức trong `M`.
4. Nếu interface được tham số hóa bằng ký tự đại diện (`wildcard` như `? extends U` hoặc `? super L`), áp dụng quy tắc chuyển đổi sang tham số hóa không wildcard (`non-wildcard parameterization`).

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Sơ đồ phân loại các thành viên trong Interface `[Kiến thức bổ sung - tổng hợp từ §9.1.5, §9.3, §9.4, §9.5]`

```text
Interface Body (§9.1.5)
├── Fields / Constants (§9.3) ──> Ngầm định: public static final (bắt buộc khởi tạo)
├── Methods (§9.4)
│   ├── abstract ───────────────> Ngầm định: public abstract (chỉ có dấu ';')
│   ├── default ────────────────> Có thân hàm {}, kế thừa & ghi đè được
│   ├── static ─────────────────> Có thân hàm {}, không được kế thừa
│   └── private / private static> Có thân hàm {}, không được kế thừa / ghi đè
└── Nested Types (§9.5)
    ├── Member Class ───────────> Ngầm định: public static
    └── Member Interface ───────> Ngầm định: public static
```

### 4.2. Bảng tóm tắt các Bổ từ (`Modifiers`) hợp lệ trong Interface (§9.1.1, §9.4, tr. 1-2, 6) `[Giáo trình]`

| Thành phần | Bổ từ cho phép | Ngầm định (Implicit) | Lưu ý quan trọng |
| :--- | :--- | :--- | :--- |
| **Top-level Interface** | `public`, `abstract`, `sealed`, `non-sealed`, `strictfp` | `abstract` | `abstract` & `strictfp` đã lỗi thời (`obsolete`). Không dùng `private`, `protected`, `static`, `final`. |
| **Member Interface** | `public`, `protected`, `private`, `abstract`, `static`, `sealed`, `non-sealed`, `strictfp` | `abstract`, `static` | Trong thân interface, member interface ngầm định `public static` (§9.5). |
| **Field (Constant)** | `public`, `static`, `final` | `public static final` | Không được dùng `this`/`super` hay tham chiếu biến khai báo phía sau (§9.3.1). |
| **Method** | `public`, `private`, `abstract`, `default`, `static`, `strictfp` | `public`, `abstract` (nếu không có `private`/`default`/`static`) | Cấm dùng `protected`, `final`, `synchronized`, `native`. Cấm kết hợp `private` với `abstract`/`default`. |

### 4.3. Bảng các Meta-Annotations & Predefined Annotations (§9.6.4, tr. 14-17) `[Giáo trình]`

| Annotation | Mục đích chính | Chi tiết kỹ thuật nổi bật |
| :--- | :--- | :--- |
| `@Target` | Giới hạn ngữ cảnh được phép gắn annotation. | 10 ngữ cảnh khai báo (`MODULE`, `PACKAGE`, `TYPE`, `METHOD`, ...) và 17 ngữ cảnh kiểu (`TYPE_USE`). |
| `@Retention` | Quyết định vòng đời lưu trữ của annotation. | `SOURCE` (mất khi biên dịch), `CLASS` (mặc định - có trong `.class`), `RUNTIME` (đọc được bằng Reflection). |
| `@Inherited` | Cho phép lớp con kế thừa annotation từ lớp cha. | Chỉ áp dụng cho annotation gắn trên `class`, không áp dụng cho `interface` hay `method`. |
| `@Override` | Kiểm tra tại thời điểm biên dịch việc ghi đè. | Cho phép dùng trên method ghi đè từ supertype, phương thức `public` của `Object`, hoặc accessor của `record`. |
| `@SuppressWarnings` | Tắt các cảnh báo của trình biên dịch. | 4 chuỗi chuẩn: `"unchecked"`, `"deprecation"`, `"removal"`, `"preview"`. |
| `@Deprecated` | Đánh dấu phần tử API không nên dùng nữa. | Có thuộc tính `forRemoval` (mặc định `false` = thông thường, `true` = sắp bị xóa). |
| `@SafeVarargs` | Tắt cảnh báo `unchecked` cho tham số `varargs` non-reifiable. | Chỉ dùng cho `static`, `final`, `private` methods hoặc constructors. |
| `@Repeatable` | Cho phép lặp lại nhiều annotation cùng loại tại một vị trí. | Cần chỉ định một `containing annotation interface` hợp lệ. |
| `@FunctionalInterface` | Đảm bảo interface thỏa mãn điều kiện là Functional Interface. | Báo lỗi biên dịch nếu không đúng chuẩn §9.8. |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### Ví dụ 1: Xung đột và Kế thừa hằng số `[Giáo trình - Example 9.3-1 & 9.3-2, tr. 5]`
```java
interface BaseColors {
    int RED = 1, GREEN = 2, BLUE = 4;
}
interface RainbowColors extends BaseColors {
    int YELLOW = 3, ORANGE = 5, INDIGO = 6, VIOLET = 7;
}
interface PrintColors extends BaseColors {
    int YELLOW = 8, CYAN = 16, MAGENTA = 32;
}
interface LotsOfColors extends RainbowColors, PrintColors {
    int FUCHSIA = 17, VERMILION = 43, CHARTREUSE = RED + 90;
}
```
* **Giải thích từng phần:**
  * `BaseColors`, `RainbowColors`, `PrintColors` đều khai báo các hằng số (`public static final`).
  * `LotsOfColors` kế thừa `RED` qua cả 2 nhánh (`RainbowColors` và `PrintColors`), nhưng vì chỉ có **một khai báo gốc duy nhất** tại `BaseColors`, nên `RED + 90` hoàn toàn hợp lệ (Example 9.3-2).
  * `LotsOfColors` kế thừa hai biến `YELLOW` khác nhau (một từ `RainbowColors`, một từ `PrintColors`). Bản thân việc khai báo `LotsOfColors` **không lỗi**, nhưng nếu bên trong nó bạn viết tham chiếu ngắn gọn tới `YELLOW`, trình biên dịch sẽ báo lỗi mơ hồ (`ambiguous`) ngay cả khi giá trị của hai biến `YELLOW` bằng nhau.
* **Kết quả mong đợi:** Biên dịch thành công (`CHARTREUSE = 91`). Nếu thêm `int TEST = YELLOW;` vào `LotsOfColors`, sẽ gây lỗi biên dịch.

### Ví dụ 2: Sealed Interface, Default Method và Functional Interface `[Kiến thức bổ sung - minh họa §9.1.4, §9.4, §9.8]`
```java
// 1. Functional Interface
@FunctionalInterface
interface Transformer<T> {
    T transform(T input);
    
    // Hợp lệ: phương thức public của Object không làm mất tính functional
    boolean equals(Object obj);
    
    // Hợp lệ: default method có thân hàm
    default String info() {
        return "Transformer Interface";
    }
}

// 2. Sealed Interface
sealed interface Shape permits Circle, Rectangle {}

final class Circle implements Shape {
    double radius;
    Circle(double radius) { this.radius = radius; }
}

non-sealed class Rectangle implements Shape {
    double width, height;
    Rectangle(double w, double h) { this.width = w; this.height = h; }
}

public class Main {
    public static void main(String[] args) {
        Transformer<String> upper = s -> s.toUpperCase();
        System.out.println(upper.info() + ": " + upper.transform("java"));
    }
}
```
* **Giải thích từng phần:**
  * `Transformer<T>` vẫn là `@FunctionalInterface` dù có khai báo `equals(Object)` (phương thức `public` của `Object`) và `default String info()`.
  * `Shape` là `sealed interface` chỉ cho phép `Circle` (đóng lại bằng `final`) và `Rectangle` (mở rộng tự do bằng `non-sealed`) thực thi trực tiếp.
  * Trong `main`, lambda `s -> s.toUpperCase()` tạo ra thực thể của `Transformer<String>`.
* **Kết quả mong đợi:** In ra màn hình:
  ```text
  Transformer Interface: JAVA
  ```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Tham chiếu tiến tới hằng số (`Forward Reference`) hoặc tự tham chiếu (§9.3.1, tr. 5):**
   * *Lỗi:* `float f = j; int j = 1;` hoặc `int k = k + 1;` bên trong interface.
   * *Cách tránh:* Luôn khai báo hằng số phụ thuộc trước hằng số sử dụng nó.
2. **Dùng từ khóa `default` để ghi đè phương thức của `Object` (§9.4.1.2, tr. 7):**
   * *Lỗi:* `default String toString() { return "abc"; }`.
   * *Cách tránh:* Không thể dùng `default` cho phương thức `public` của `Object`. Hãy tạo một phương thức tên khác (vd: `default String asText()`) và để lớp thực thi gọi lại nó bên trong `toString()`.
3. **Khai báo phương thức `static`/`private` trong subinterface trùng chữ ký với phương thức `public` ở superinterface (§9.4.1, tr. 7):**
   * *Lỗi:* Giao diện con khai báo `static void run()` khi giao diện cha có `void run()`.
   * *Cách tránh:* Đặt tên phương thức tiện ích (`static`/`private`) khác với các phương thức thực thể trong hệ thống kế thừa.
4. **Dùng `@Override` cho phương thức `protected` của `Object` trong interface (§9.6.4.4, tr. 15):**
   * *Lỗi:* `interface Quux { @Override Object clone(); }`.
   * *Cách tránh:* Chỉ dùng `@Override` trong interface cho các phương thức kế thừa từ superinterface hoặc các phương thức `public` của `Object` (`equals`, `hashCode`, `toString`, ...).
5. **Khai báo kiểu mảng lồng nhau hoặc tự tham chiếu trong Annotation (§9.6.1, tr. 10):**
   * *Lỗi:* `@interface Verboten { String[][] value(); }` hoặc `@interface SelfRef { SelfRef value(); }`.
   * *Cách tránh:* Phần tử annotation chỉ được phép trả về kiểu nguyên thủy, `String`, `Class`, `enum`, `annotation` khác, hoặc **mảng 1 chiều** của các kiểu đó.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan `[Kiến thức bổ sung - dựa trên đặc điểm JLS Ch.9]`

| Tiêu chí | Normal Interface | Abstract Class | Annotation Interface (`@interface`) | Functional Interface |
| :--- | :--- | :--- | :--- | :--- |
| **Mục đích** | Định nghĩa hợp đồng hành vi chung cho các lớp không liên quan. | Chia sẻ trạng thái (`instance fields`) và mã nguồn cho các lớp cùng họ. | Gắn siêu dữ liệu (`metadata`) lên phần tử chương trình. | Biểu diễn một hợp đồng hàm duy nhất (dùng cho Lambda / Method Ref). |
| **Biến thực thể (`Instance fields`)** | Không (chỉ có `public static final`). | Có. | Không (chỉ có hằng số và elements). | Không. |
| **Constructor** | Không. | Có. | Không. | Không. |
| **Đa kế thừa** | Một lớp `implements` nhiều interface; interface `extends` nhiều interface. | Một lớp chỉ `extends` 1 abstract class. | Không được dùng `extends` (luôn kế thừa `Annotation`). | Giống Normal Interface nhưng không được là `sealed`. |
| **Phương thức `default`/`static`/`private`** | Có. | Không có `default`; có concrete, `static`, `private`. | Không có (chỉ có elements không tham số). | Có (nhưng vẫn chỉ được có đúng 1 phương thức `abstract`). |

---

## 8. 10 câu hỏi ôn tập kèm đáp án `[Kiến thức bổ sung - bám sát JLS Ch.9]`

1. **Một interface có thể được khai báo với bổ từ `final` không? Nếu muốn giới hạn lớp con thì dùng gì?**
   * *Đáp án:* Không. Để giới hạn lớp/giao diện con trực tiếp, sử dụng bổ từ `sealed` kết hợp với mệnh đề `permits` (Mở đầu Ch.9, §9.1.1.4, §9.1.4).
2. **Các bổ từ ngầm định của một hằng số (field) khai báo trong thân interface là gì?**
   * *Đáp án:* `public`, `static`, và `final` (§9.3).
3. **Tại sao một interface lồng nhau (`nested interface`) không thể truy cập `this` hay biến thực thể của lớp bao ngoài?**
   * *Đáp án:* Vì mọi `nested interface` (cả member và local) đều ngầm định là `static`, nên nó không có thực thể bao ngoài trực tiếp (`immediately enclosing instance`) (§9.1.1.3).
4. **Điều gì xảy ra nếu một subinterface kế thừa một `default method` và một `abstract method` có chữ ký `override-equivalent` từ hai superinterface khác nhau?**
   * *Đáp án:* Xảy ra lỗi biên dịch (`compile-time error`). Lập trình viên phải ghi đè (override) tường minh phương thức đó trong subinterface (§9.4.1.3).
5. **Trong interface có thể viết `default boolean equals(Object o)` không? Vì sao?**
   * *Đáp án:* Không. Đó là lỗi biên dịch vì `equals(Object)` là phương thức non-private của lớp `Object`, và mọi lớp đều tự động kế thừa cài đặt của nó từ cây phân cấp lớp (§9.4.1.2).
6. **Kể tên 6 nhóm kiểu trả về hợp lệ cho một phần tử (element) trong `@interface`?**
   * *Đáp án:* Kiểu nguyên thủy (`primitive`), `String`, `Class` (hoặc parameterized `Class`), `enum`, `annotation interface`, và mảng 1 chiều của một trong 5 kiểu trên (§9.6.1).
7. **Giá trị `@Retention` mặc định nếu lập trình viên không khai báo tường minh trên một `@interface` là gì?**
   * *Đáp án:* `RetentionPolicy.CLASS` (§9.6.4.2).
8. **Sự khác nhau giữa `@Deprecated` (mặc định) và `@Deprecated(forRemoval = true)` là gì?**
   * *Đáp án:* Mặc định là *ordinarily deprecated* (sinh *deprecation warning*, không bị cảnh báo nếu dùng bên trong một phần tử cũng bị deprecated). `forRemoval = true` là *terminally deprecated* (sinh *removal warning* ngay cả khi dùng bên trong phần tử deprecated khác) (§9.6.4.6).
9. **Tại sao `@SafeVarargs` không được phép gắn trên các phương thức `instance` không phải `final` hoặc `private`?**
   * *Đáp án:* Vì các phương thức đó có thể bị ghi đè (`override`), mà annotation trên phương thức không được kế thừa trong Java, dẫn đến việc mất đảm bảo an toàn kiểu ở lớp con (§9.6.4.7).
10. **Interface có hai phương thức `abstract` là `int m()` và `Object clone()` có phải là Functional Interface không?**
    * *Đáp án:* Không. Vì `Object.clone()` có phạm vi là `protected` (không phải `public`), nên nó vẫn được tính là một phương thức `abstract` độc lập bên cạnh `m()` (§9.8, Example 9.8-1).

---

## 9. 5 bài tập thực hành tăng dần độ khó `[Kiến thức bổ sung]`

1. **Bài 1 (Cơ bản - Hằng số & Kế thừa):** Khai báo interface `MathConstants` chứa `PI = 3.14159` và `E = 2.71828`. Tạo interface `Geometry` kế thừa `MathConstants` có phương thức `double area()`. Thực thi `Geometry` bằng lớp `Circle`.
2. **Bài 2 (Trung bình - Giải quyết xung đột `default method`):** Tạo hai interface `Walkable` và `Swimmable` đều có phương thức `default void move()`. Tạo lớp `Duck` thực thi cả hai interface, ghi đè `move()` và gọi cả hai phiên bản mặc định thông qua cú pháp `Walkable.super.move()` và `Swimmable.super.move()`.
3. **Bài 3 (Khá - Sealed Interface):** Thiết kế một cây kiểu `sealed interface Payment permits Cash, CreditCard, EWallet`. Trong đó `Cash` là `final`, `CreditCard` là `sealed` chỉ cho phép `Visa` và `MasterCard`, còn `EWallet` là `non-sealed`.
4. **Bài 4 (Nâng cao - Custom & Repeatable Annotation):** Tạo annotation `@Author(String name)` có thể lặp lại (`@Repeatable(Authors.class)`) và giữ lại ở mức `RUNTIME`. Gắn 3 `@Author` lên một lớp mẫu, sau đó viết hàm `main` dùng Java Reflection (`getAnnotationsByType`) để in ra danh sách tác giả.
5. **Bài 5 (Chuyên sâu - Generic Functional Interface & Function Type):** Xây dựng hai interface `A { List<String> process(List<String> in) throws IOException; }` và `B { List process(List<String> in) throws EOFException; }`. Tạo `interface C extends A, B {}`. Kiểm tra xem `C` có biên dịch được với `@FunctionalInterface` không và viết một tham chiếu phương thức (`method reference`) thỏa mãn `function type` của `C`.

---

## 10. Mini Project áp dụng kiến thức của chương `[Kiến thức bổ sung]`

### Tên dự án: Hệ thống Plugin Kiểm duyệt và Xử lý Văn bản (Text Processing Pipeline)

* **Mục tiêu:** Vận dụng tổng hợp `Normal Interface`, `Sealed Interface`, `Default/Static/Private Interface Methods`, `Custom Annotations`, và `Functional Interface` để xây dựng một pipeline xử lý chuỗi linh hoạt.
* **Cấu trúc kiến trúc đề xuất:**
  1. **Annotation đánh dấu metadata (`@PluginInfo`):**
     * Gắn `@Retention(RetentionPolicy.RUNTIME)` và `@Target(ElementType.TYPE)`.
     * Gồm các elements: `String name()`, `String version() default "1.0"`, và `boolean enabled() default true`.
  2. **Functional Interface (`TextFilter`):**
     * `@FunctionalInterface interface TextFilter { String apply(String text); }`
     * Bổ sung `default TextFilter andThen(TextFilter next)` để nối chuỗi các bộ lọc.
     * Bổ sung `static TextFilter trim()` và `private static boolean isEmpty(String s)` dùng nội bộ.
  3. **Sealed Interface cho Kết quả xử lý (`ProcessResult`):**
     * `sealed interface ProcessResult permits Success, Failure {}`
     * `record Success(String output) implements ProcessResult {}`
     * `record Failure(String reason) implements ProcessResult {}`
  4. **Lớp thực thi & Điều phối (`PipelineEngine`):**
     * Nhận vào danh sách các bộ lọc (có thể truyền vào bằng Lambda hoặc lớp gắn `@PluginInfo`).
     * Dùng Reflection đọc `@PluginInfo`: nếu `enabled() == false` thì bỏ qua plugin đó.
     * Trả về `ProcessResult` (`Success` hoặc `Failure` nếu chuỗi rỗng hoặc gặp ngoại lệ).
* **Gợi ý mở rộng:** Áp dụng thêm `@Repeatable` cho annotation `@Tag` để phân loại plugin theo nhiều nhóm (ví dụ: `@Tag("security")`, `@Tag("formatting")`).
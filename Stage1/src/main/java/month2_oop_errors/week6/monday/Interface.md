---
title: "Interface (Java SE 21 — JLS Chapter 9)"
source: "Oracle Java Language Specification, Java SE 21 Edition — Chapter 9: Interfaces"
url: "https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html"
scope: "§9.0 – §9.1.4 (kèm mục lục §9.1.5 – §9.9)"
tags:
  - java
  - java-21
  - jls
  - oop
  - interface
---

# Interface (Java SE 21 — JLS Chapter 9)

> **Nguồn tài liệu:** [Chapter 9. Interfaces — Java Language Specification (Java SE 21)](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html)
>
> **Ghi chú phạm vi tài liệu:** Nội dung trang web được truy xuất đầy đủ từ đầu Chương 9 đến giữa mục **9.1.4. Permitted Direct Subclasses and Subinterfaces**. Vì vậy, các phân tích chi tiết bám sát phạm vi **§9.0 – §9.1.4**, đồng thời lập bản đồ mục lục cho các mục còn lại (**§9.1.5 – §9.9**) để tiện nối tiếp khi học sâu hơn.

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### Mục tiêu học tập

Sau khi nắm vững ghi chú này, bạn sẽ có thể:

- Giải thích đúng bản chất của **interface** trong Java như một kiểu cha chung (*common supertype*) không phụ thuộc vào cây kế thừa đơn của class.
- Đọc hiểu và viết đúng cú pháp khai báo interface theo ngữ pháp JLS 21 (`interface`, type parameters, `extends`, `permits`).
- Phân biệt chính xác quy tắc áp dụng của từng modifier (`public`, `protected`, `private`, `abstract`, `static`, `sealed`, `non-sealed`, `strictfp`).
- Thiết kế phân cấp kiểu đóng/mở an toàn với `sealed` và `non-sealed`, đồng thời tránh được các lỗi biên dịch phổ biến (đặc biệt là các "bẫy" hay gặp trong phỏng vấn Java 21 và chứng chỉ OCP).

### Kiến thức tiên quyết

Để đọc mượt phần đặc tả này, bạn cần nắm trước:

- Khái niệm class, kế thừa đơn, `Object`, và từ khóa `implements` (§8.1.5).
- Quy tắc phạm vi (*scope*), che khuất tên (*shadowing*) và quyền truy cập (§6.3, §6.4.1, §6.6).
- Khái niệm **compilation unit** (§7.6) và cấu trúc class lồng nhau, *enclosing instance* (§8.1.3).
- Biến kiểu (*type variables*) và kiểu tham số hóa (*parameterized types*) trong Generics (§4.4, §4.5).

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

| Khái niệm | Định nghĩa chính xác theo JLS SE 21 |
| :--- | :--- |
| **Interface** | Một khai báo kiểu mới có thể được hiện thực (*implemented*) bởi một hoặc nhiều class. Interface **không có biến thực thể (*instance variables*)**, thường khai báo các phương thức trừu tượng, và **không thể khởi tạo trực tiếp** bằng `new`. Giúp các class không liên quan chia sẻ chung một kiểu cha mà không cần chung một `abstract class`. |
| **Top-level Interface** (§7.6) | Interface được khai báo trực tiếp trong một *compilation unit* (mức cao nhất của file `.java`). |
| **Nested Interface** | Interface khai báo bên trong thân một class hoặc interface khác. Gồm 2 loại: **member interface** (§8.5, §9.5) và **local interface** (§14.3). Mọi nested interface đều **ngầm định là `static`**. |
| **Annotation Interface** (§9.6) | Dạng interface có cú pháp khai báo riêng (`@interface`), dùng để biểu diễn bằng reflection cho các **annotations** (§9.7). |
| **Direct Extension** (`extends`) | Interface kế thừa các member class/interface, instance method và static field từ một hoặc nhiều interface khác (trừ các thành viên bị override hoặc hide). |
| **Direct Implementation** (`implements`, §8.1.5) | Class cam kết hiện thực mọi phương thức trừu tượng do interface (và các superinterface của nó) quy định. Một class **được gọi là *direct subclass* của các direct superinterface** của nó. |
| **Nominal Typing** *(Định kiểu theo khai báo)* | Một class **không** được coi là hiện thực interface chỉ vì tình cờ viết đủ các phương thức cùng chữ ký. Class đó (hoặc superclass của nó) **bắt buộc phải khai báo tường minh `implements`**. |
| **Freely Extensible Interface** (§9.1.1.4) | Interface cho phép mở rộng tự do khi: **(1)** chính nó không phải `sealed` và không có direct superinterface nào là `sealed`; **HOẶC (2)** nó có direct superinterface là `sealed`, nhưng bản thân được khai báo tường minh là `non-sealed`. |
| **Generic Interface** (§9.1.2) | Interface khai báo một hoặc nhiều biến kiểu (*type parameters*) trong cặp dấu `< >` sau tên interface. Tại runtime, mọi *parameterized types* của nó đều **dùng chung một interface duy nhất**. |
| **Superinterface & Subinterface** (§9.1.3) | Quan hệ bắc cầu (*transitive closure*) từ quan hệ `extends` trực tiếp. Khác với class (mọi class đều kế thừa `Object`), **không tồn tại một interface gốc duy nhất** mà mọi interface đều kế thừa. |
| **Mệnh đề `permits`** (§9.1.4) | Tùy chọn đi kèm với interface `sealed` để liệt kê tường minh toàn bộ class và interface được phép làm direct subclass / direct subinterface. |

> **Lưu ý quan trọng về `final`:** Khác với class, một interface **không bao giờ được khai báo `final`**. Để giới hạn danh sách kiểu con trực tiếp, Java cung cấp modifier **`sealed`** (§9.1.1.4).

---

## 3. Giải thích nguyên lý hoạt động từng bước

Khi trình biên dịch `javac` và JVM xử lý một khai báo interface, quy trình diễn ra theo chuỗi kiểm tra nghiêm ngặt sau:

1. **Phân loại cú pháp (§9.1):**
   Trình biên dịch xác định đây là *Normal Interface Declaration* hay *Annotation Interface Declaration*. Sau đó kiểm tra tên (`TypeIdentifier`) không được trùng với tên đơn (*simple name*) của bất kỳ class hay interface nào bao ngoài nó.

2. **Kiểm tra hợp lệ của Modifier (§9.1.1):**
   - Loại bỏ các tổ hợp trùng lặp hoặc xung đột (`public` / `protected` / `private` chỉ chọn tối đa 1; không ghép chung `sealed` với `non-sealed`).
   - Gắn ngữ nghĩa ngầm định:
     - Luôn là `abstract` (§9.1.1.1).
     - Nếu là nested interface thì tự động là `static` (§9.1.1.3), do đó **cắt đứt liên kết với enclosing instance** — không thể truy cập biến instance, tham số hàm, biến cục bộ, exception parameter, phương thức instance hay type parameter của scope bao ngoài.

3. **Kiểm tra Type Parameters & Bounds (§9.1.2):**
   Nếu là generic interface, trình biên dịch xây dựng đồ thị phụ thuộc giữa các type variable (`T` phụ thuộc trực tiếp vào `S` nếu `S` là bound của `T`, và phụ thuộc bắc cầu qua `U`). Nếu phát hiện một biến kiểu `T` phụ thuộc vào chính nó, báo lỗi biên dịch ngay.

4. **Kiểm tra cây kế thừa `extends` (§9.1.3):**
   - Mọi kiểu trong `extends` phải là interface truy cập được (*accessible*), đã định hình rõ ràng (*well-formed parameterized type*) và **không chứa wildcard (`?`)**.
   - Kiểm tra không có phụ thuộc vòng (*circular dependency*) giữa các interface/class.
   - Nếu kế thừa một `sealed` interface, interface con bắt buộc phải nằm trong danh sách `permits` của cha và phải tự khai báo là `sealed` hoặc `non-sealed` (§9.1.1.4).

5. **Kiểm tra ràng buộc `permits` (§9.1.4):**
   Nếu có mệnh đề `permits`:
   - Interface hiện tại bắt buộc có modifier `sealed`.
   - Mọi `TypeName` phải là class hoặc interface truy cập được (§6.6).
   - Không được khai báo trùng lặp cùng một class/interface (kể cả khi viết theo hai cách gọi tên khác nhau, ví dụ tên ngắn và tên đầy đủ có package).

6. **Gán kiểu và đa hình:**
   Biến có kiểu khai báo là interface có thể giữ tham chiếu tới bất kỳ instance nào của class đã khai báo `implements` interface đó (hoặc một subinterface của nó). Quan hệ kế thừa có tính bắc cầu: class kế thừa superclass hoặc implement subinterface sẽ tự động implement luôn toàn bộ các superinterface phía trên.

7. **Nạp tại Runtime (§9.1.2, §9.1.3):**
   - Các *parameterized type* khác nhau (ví dụ `Measurable<Integer>` và `Measurable<Double>`) dùng chung cùng một đối tượng interface tại runtime.
   - Nếu do biên dịch rời rạc mà xuất hiện vòng lặp kế thừa khi nạp interface, JVM sẽ ném lỗi **`ClassCircularityError`** (§12.2.1).

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Cú pháp chuẩn (Grammar — §9.1, §9.1.2 – §9.1.4)

```text
{InterfaceModifier} interface TypeIdentifier
    [TypeParameters]
    [extends InterfaceType {, InterfaceType}]
    [permits TypeName {, TypeName}]
    InterfaceBody
```

Trong đó cú pháp `TypeParameters` (trích từ §8.1.2 và §4.4):

```text
TypeParameters:
    < TypeParameter {, TypeParameter} >

TypeParameter:
    {Annotation} TypeIdentifier [TypeBound]

TypeBound:
    extends TypeVariable
    extends ClassOrInterfaceType {& InterfaceType}
```

### 4.2. Sơ đồ phân cấp `sealed` / `non-sealed` / `final`

```mermaid
flowchart TD
    S["sealed interface Shape<br/>(permits Circle, Polygon)"]
    C["final class Circle<br/>(đóng kín nhánh kế thừa)"]
    P["non-sealed interface Polygon<br/>(mở lại nhánh — freely extensible)"]
    R["class Rectangle<br/>(không cần liệt kê trong permits của Shape)"]

    S --> C
    S --> P
    P --> R
```

*(Bản ASCII để đọc trên trình soạn thảo thuần text):*

```text
sealed interface Shape
  (permits Circle, Polygon)
         |
  +------+------+
  |             |
  v             v
final class   non-sealed interface
  Circle           Polygon
  (đóng kín)       (mở tự do)
                      |
                      v
                class Rectangle
```

### 4.3. Bảng 1: Tóm tắt các `InterfaceModifier` (§9.1.1)

*(Thứ tự dưới đây cũng là thứ tự khuyến nghị theo chuẩn Java)*

| Modifier | Phạm vi áp dụng | Lưu ý theo JLS SE 21 |
| :--- | :--- | :--- |
| `Annotation` | Mọi interface | Tuân theo quy tắc tại §9.7.4 – §9.7.5 |
| `public` | Top-level, Member | Cấm dùng cho local interface |
| `protected` / `private` | Chỉ Member interface | Không dùng với top-level hoặc local interface |
| `abstract` | Ngầm định mọi nơi | **Lỗi thời (*obsolete*)**, không nên viết trong code mới |
| `static` | Member, Local | Nested luôn ngầm định `static`; **cấm ghi tường minh trên local interface** |
| `sealed` / `non-sealed` | Normal interface | Không dùng đồng thời cả hai; `sealed` thay vai trò kiểm soát cho `final` (bị cấm trên interface) |
| `strictfp` | *(Cũ)* | **Lỗi thời (*obsolete*)**, không còn tác dụng biên dịch hay runtime |

### 4.4. Bảng 2: Ma trận kiểm tra quy tắc `sealed` / `non-sealed` (§9.1.1.4 & §9.1.4)

| Superinterface | Khai báo Subinterface | Kết quả biên dịch |
| :--- | :--- | :--- |
| Không `sealed` | Không ghi `sealed`/`non-sealed` | Hợp lệ (*freely extensible*) |
| Không `sealed` | `non-sealed` | **Lỗi** (không có direct superinterface nào `sealed`) |
| `sealed` *(có tên trong `permits`)* | `sealed` | Hợp lệ (tiếp tục giới hạn nhánh con) |
| `sealed` *(có tên trong `permits`)* | `non-sealed` | Hợp lệ (mở tự do trở lại) |
| `sealed` *(có tên trong `permits`)* | Không ghi gì | **Lỗi** (bắt buộc chọn `sealed` hoặc `non-sealed`) |
| `sealed` *(KHÔNG trong `permits`)* | Bất kỳ | **Lỗi** (không phải permitted direct subinterface) |

### 4.5. Bảng 3: Bản đồ các mục còn lại trong Chương 9 (từ mục lục trang web)

| Mục | Nội dung theo mục lục |
| :--- | :--- |
| **9.1.5 – 9.3** | Thân interface, thành viên và khai báo hằng số (*constant fields*), khởi tạo field (§9.3.1) |
| **9.4** | Khai báo phương thức, inheritance & overriding (§9.4.1), overloading (§9.4.2), method body (§9.4.3) |
| **9.5** | Khai báo member class và member interface |
| **9.6 – 9.7** | Annotation interfaces, elements, defaults, repeatable, annotation có sẵn (`@Target`, `@Retention`, `@Inherited`, `@Override`, `@SuppressWarnings`, `@Deprecated`, `@SafeVarargs`, `@Repeatable`, `@FunctionalInterface`), và cú pháp Annotations |
| **9.8 – 9.9** | Functional interfaces và function types |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

Ví dụ dưới đây tổng hợp đầy đủ các quy tắc chính từ **§9.0 đến §9.1.4** trên **JDK 21** (lưu vào file `InterfaceDemo.java` và chạy bằng `java InterfaceDemo.java`):

```java
import java.util.Locale;

// 1. Sealed interface giới hạn trực tiếp các kiểu con (§9.1.1.4, §9.1.4)
sealed interface Shape permits Circle, Polygon {
    double area();
}

// Class trực tiếp implement Shape -> chọn final để đóng nhánh
final class Circle implements Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

// Subinterface của sealed interface -> khai báo non-sealed để mở rộng tự do
non-sealed interface Polygon extends Shape {
    int sides();
}

// Rectangle tự do implement Polygon mà không cần có tên trong permits của Shape
class Rectangle implements Polygon {
    private final double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public int sides() {
        return 4;
    }
}

// 2. Generic interface với type bound (§9.1.2)
interface Measurable<T extends Number> {
    T value();
}

class NumberBox<T extends Number> implements Measurable<T> {
    private final T val;

    NumberBox(T val) {
        this.val = val;
    }

    @Override
    public T value() {
        return val;
    }
}

// 3. Member interface (§9.1.1.3) — ghi static là dư thừa nhưng hợp lệ
class Container {
    public static interface Rule {
        boolean check(String text);
    }
}

class NotBlankRule implements Container.Rule {
    @Override
    public boolean check(String text) {
        return text != null && !text.isBlank();
    }
}

// Có method y hệt nhưng KHÔNG khai báo implements -> KHÔNG phải Container.Rule
class FakeRule {
    public boolean check(String text) {
        return text != null && !text.isBlank();
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Shape c = new Circle(2.0);
        Polygon r = new Rectangle(3.0, 4.0);
        System.out.printf(Locale.US, "Circle area: %.2f%n", c.area());
        System.out.printf(Locale.US, "Rectangle area: %.2f, sides: %d%n", r.area(), r.sides());

        // Hai parameterized types dùng chung một interface tại runtime
        Measurable<Integer> m1 = new NumberBox<>(10);
        Measurable<Double> m2 = new NumberBox<>(10.5);
        boolean sameRuntimeType =
            m1.getClass().getInterfaces()[0] == m2.getClass().getInterfaces()[0];
        System.out.println("Same runtime interface: " + sameRuntimeType);

        // Nominal typing: phải là NotBlankRule, gán new FakeRule() sẽ lỗi biên dịch
        Container.Rule rule = new NotBlankRule();
        System.out.println("Rule check: " + rule.check("JLS 21"));

        // 4. Local interface (§9.1.1.3, §14.3) — ngầm định static, CẤM ghi từ khóa static
        interface LocalTag {
            String tag();
        }
        class ChapterTag implements LocalTag {
            @Override
            public String tag() {
                return "Chapter 9";
            }
        }
        LocalTag tag = new ChapterTag();
        System.out.println("Local tag: " + tag.tag());
    }
}
```

### Giải thích từng phần chính

- **`Shape`, `Circle`, `Polygon`, `Rectangle`:** Minh họa kiểm soát phân cấp kiểu với `sealed` và `permits`. `Rectangle` không cần liệt kê trong `permits` của `Shape` vì `Polygon` đã mở lại cây kế thừa bằng `non-sealed`.
- **`Measurable<T extends Number>` và `NumberBox`:** Dù `m1` và `m2` khác tham số kiểu (`Integer` vs `Double`), tại runtime cả hai đều trỏ đến cùng một interface `Measurable.class` thông qua `getInterfaces()[0]`.
- **`Container.Rule`, `NotBlankRule` và `FakeRule`:** Minh họa **nominal typing**. Nếu thay `new NotBlankRule()` bằng `new FakeRule()`, trình biên dịch sẽ báo lỗi dù chữ ký phương thức `check(String)` giống hệt nhau.
- **`LocalTag`:** Minh họa **local interface** bên trong phương thức `static main`. Mọi local interface đều ngầm định `static`; nếu bạn thêm từ khóa `static` trước `interface LocalTag`, `javac` sẽ báo lỗi biên dịch ngay theo §9.1.1.3.

### Kết quả mong đợi (`stdout`)

```text
Circle area: 12.57
Rectangle area: 12.00, sides: 4
Same runtime interface: true
Rule check: true
Local tag: Chapter 9
```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Khai báo `final interface`:**
   Interface không bao giờ được phép là `final` vì bản chất của nó là để kế thừa/hiện thực. Nếu muốn giới hạn kiểu con, hãy dùng **`sealed`** kèm `permits`.

2. **Dùng `permits` nhưng quên `sealed` (hoặc xử lý sai kiểu con):**
   - Viết `interface A permits B` mà thiếu `sealed` → **compile-time error** (§9.1.4).
   - Viết `interface Sub extends SealedParent` mà không khai báo `sealed` hoặc `non-sealed` → **compile-time error** (§9.1.1.4).
   - Viết `non-sealed interface X` khi không có direct superinterface nào là `sealed` → **compile-time error** (§9.1.1.4).
   - Liệt kê trùng một class/interface hai lần trong `permits` (ví dụ `permits Foo, mypkg.Foo`) → **compile-time error** (§9.1.4).

3. **Ghi `static` lên local interface:**
   Member interface được phép ghi dư từ khóa `static`, nhưng local interface thì **bị cấm tuyệt đối** (§9.1.1.3).

4. **Truy cập biến instance / biến cục bộ từ bên trong nested interface:**
   Vì nested interface luôn ngầm định `static`, nó không có *enclosing instance*. Không tham chiếu biến thực thể, tham số hàm, biến cục bộ, exception parameter hay type parameter của scope bao ngoài.

5. **Trùng tên với kiểu bao ngoài:**
   Một nested interface không được có cùng *simple name* với bất kỳ class hoặc interface nào bao bọc nó (§9.1).

6. **Xung đột hoặc lặp modifier:**
   Các lỗi như `public private interface`, `sealed non-sealed interface`, hoặc viết lặp lại một modifier hai lần đều bị chặn khi biên dịch (§9.1.1).

7. **Dùng wildcard (`?`) trong `extends`:**
   Không được viết `interface MyList extends List<?>` hoặc bất kỳ đối số kiểu wildcard nào trong mệnh đề `extends` (§9.1.3).

8. **Nhầm lẫn với Duck Typing:**
   Đừng giả định class "viết giống interface" là có thể thay thế cho nhau. Hãy luôn kiểm tra khai báo `implements`.

9. **Phụ thuộc vòng (*Circularity*):**
   Tránh `interface A extends B` kèm `interface B extends A`, hoặc type bound generic tự tham chiếu vòng (`T` phụ thuộc `U`, `U` phụ thuộc ngược `T`). Tránh biên dịch lệch phiên bản để không gặp `ClassCircularityError` tại runtime.

10. **Giữ thói quen viết `abstract interface` hoặc `strictfp interface`:**
    Dù trình biên dịch vẫn cho qua vì lý do tương thích, JLS 21 khuyến cáo **không dùng trong code mới** (§9.1.1.1, §9.1.1.2).

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. Interface vs Abstract Class

| Tiêu chí | Interface | Abstract Class |
| :--- | :--- | :--- |
| **Biến instance** | Không có | Có thể có đầy đủ |
| **Đa kế thừa** | Một interface `extends` nhiều interface; class `implements` nhiều interface | Class chỉ `extends` tối đa 1 class |
| **Kiểu gốc chung** | Không có interface gốc duy nhất | Mọi class đều kế thừa `Object` |
| **Khi nào chọn?** | Định nghĩa hành vi/hợp đồng chung cho nhiều class không cùng họ (ví dụ `Comparable`, `Closeable`) | Các class con thực sự cùng họ và cần chia sẻ trạng thái (*instance variables*) |

### 7.2. `sealed` vs `non-sealed` vs `final`

| Modifier | Áp dụng cho Interface? | Áp dụng cho Class? | Ý nghĩa thiết kế |
| :--- | :--- | :--- | :--- |
| **`final`** | **Không hợp lệ** | Có | Đóng kín hoàn toàn, cấm kế thừa tiếp |
| **`sealed`** | Có | Có | Khóa chặt danh sách subclass/subinterface trực tiếp qua `permits` |
| **`non-sealed`** | Có *(nếu cha `sealed`)* | Có *(nếu cha `sealed`)* | "Mở khóa" nhánh con trở lại trạng thái *freely extensible* |

### 7.3. Nominal Typing (Java Interface) vs Structural Typing (Duck Typing)

| Tiêu chí | Nominal Typing (Java) | Structural Typing (vd: TypeScript / Go) |
| :--- | :--- | :--- |
| **Cơ chế khớp kiểu** | Dựa trên **tên và khai báo tường minh** (`implements`) | Dựa trên **cấu trúc / chữ ký phương thức** |
| **Ưu điểm** | An toàn khi refactor, tránh trùng khớp ngẫu nhiên giữa hai nghiệp vụ khác nhau | Linh hoạt, ít boilerplate |
| **Nhược điểm** | Phải khai báo `implements` dù class đã có đủ hàm | Dễ vô tình khớp kiểu ngoài ý muốn |

### 7.4. Top-level vs Member vs Local Interface

| Tiêu chí | Top-level Interface | Member Interface | Local Interface |
| :--- | :--- | :--- | :--- |
| **Vị trí khai báo** | Trực tiếp trong *compilation unit* | Trong thân class hoặc interface | Trong thân phương thức / block |
| **Access modifiers hợp lệ** | `public` hoặc mặc định *(package-private)* | `public`, `protected`, `private` hoặc mặc định | **Cấm** dùng access modifiers |
| **Ngữ nghĩa `static`** | Không áp dụng | Ngầm định `static`; **được phép** viết tường minh | Ngầm định `static`; **cấm** viết tường minh |
| **Enclosing instance** | Không có | Không có | Không có |

---

## Tham khảo & hướng học tiếp

- **Tài liệu gốc:** [Oracle JLS SE 21 — Chapter 9: Interfaces](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html)
- **Gợi ý bước tiếp theo:** Đọc tiếp **§9.1.5 – §9.4** (hằng số trong interface, phương thức `default`/`static`/`private`, quy tắc overriding & giải quyết xung đột đa kế thừa), **§9.6 – §9.7** (Annotation Interfaces), và **§9.8 – §9.9** (Functional Interfaces & Function Types).

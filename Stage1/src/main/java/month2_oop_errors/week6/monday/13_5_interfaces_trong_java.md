# Tóm tắt Mục 13.5: Interfaces (tr. 532–535)

> **Tài liệu nguồn:** *Introduction to Java Programming and Data Structures, Comprehensive Version*, 12th Edition (Y. Daniel Liang) – Chương 13: *Abstract Classes and Interfaces*, Mục 13.5 *Interfaces* (tr. 532–535).

---

## 1. Khái niệm & Quy tắc khai báo interface

Trong Java, một lớp chỉ được kế thừa duy nhất một lớp cha. Nếu `Chicken` là lớp con của `Animal` và `Apple` là lớp con của `Fruit`, ta không thể ép hai nhánh hoàn toàn khác biệt này vào chung một lớp cha chỉ vì chúng đều "ăn được". **Interface** ra đời để tách riêng phần **hợp đồng hành vi**, mô tả thao tác chung cho cả những lớp có liên quan lẫn không liên quan (ví dụ: `comparable`, `edible`, `cloneable`).

### Cú pháp cơ bản

```java
modifier interface InterfaceName {
    /** Constant declarations */
    /** Abstract method signatures */
}
```

Ví dụ trong giáo trình: `public interface Edible` khai báo chữ ký phương thức `public abstract String howToEat();`.

### Quy tắc về thành phần & từ khóa (modifiers)

| Thành phần | Quy tắc trong interface | Lưu ý / Phiên bản Java |
| :--- | :--- | :--- |
| **Biến / Hằng số** | Mọi trường dữ liệu mặc định là `public static final` (hằng số); có thể lược bỏ cả 3 từ khóa này khi khai báo. | Ví dụ `int K = 1;` tương đương `public static final int K = 1;`. |
| **Phương thức trừu tượng** | Mặc định là `public abstract`; có thể lược bỏ cả 2 từ khóa trong interface. | **Bắt buộc** khai báo `public` khi lớp con cài đặt (*implement*) lại phương thức đó. |
| **Default method** | Dùng từ khóa `default` để cung cấp phần thân cài đặt mặc định ngay trong interface; lớp triển khai có thể dùng luôn hoặc ghi đè (*override*). | Bổ sung từ **Java 8**, giúp thêm phương thức mới vào interface cũ mà không phải viết lại các lớp đã triển khai nó. |
| **Static method** | Dùng từ khóa `public static` (hoặc lược bỏ `public`) để tạo phương thức tĩnh có thân hàm, gọi trực tiếp qua tên interface như phương thức tĩnh của lớp. | Bổ sung từ **Java 8**. |
| **Private method** | Gồm `private` instance method và `private static` method, chỉ dùng nội bộ để tái sử dụng logic cho các `default` và `public static` method trong cùng interface. | Bổ sung từ **Java 9**. |

### Quy tắc biên dịch, triển khai và ký hiệu UML

* **Bản chất & biên dịch:** Java xem interface như một lớp đặc biệt; mỗi interface được biên dịch thành một file bytecode (`.class`) riêng biệt.
* **Khởi tạo & kiểu dữ liệu:** Không thể tạo thể hiện trực tiếp từ interface bằng toán tử `new` (giống abstract class), nhưng có thể dùng interface làm kiểu dữ liệu cho biến tham chiếu, ép kiểu (*casting*) hoặc kiểm tra với `instanceof`.
* **Triển khai bằng `implements`:** Lớp triển khai interface sử dụng từ khóa `implements` (quan hệ này gọi là *interface inheritance*, ví dụ `class Chicken extends Animal implements Edible`).
* **Cài đặt đầy đủ hoặc `abstract`:** Lớp cụ thể phải cài đặt toàn bộ phương thức trừu tượng của interface; nếu chưa cài đặt hết (như `Fruit implements Edible`), lớp đó **bắt buộc** phải khai báo là `abstract` để các lớp con cụ thể (`Apple`, `Orange`) cài đặt tiếp.
* **Ký hiệu UML (Hình 13.4):** Dùng nhãn `«interface»`, in nghiêng tên interface và phương thức trừu tượng; vẽ đường **nét đứt có đầu tam giác rỗng** trỏ từ lớp triển khai về interface.

*(Góc nhìn hệ thống: Khi khai báo `Edible item = new Chicken();`, biến tham chiếu `item` nằm trên **Stack**, còn đối tượng `Chicken` thực sự nằm trên **Heap**. Khi gọi `item.howToEat()`, JVM xác định đúng phương thức thực thi qua cơ chế điều phối động với chi phí gần như tức thời, đạt độ phức tạp $O(1)$ về tra cứu lời gọi).*

---

## 2. Ví dụ Code sạch (Phát triển từ `Edible` & `Java89Interface`)

Đoạn mã dưới đây minh họa trọn vẹn quy tắc mục 13.5 theo phong cách chuẩn Java 17/21 (lược bỏ modifier dư thừa, tuân thủ nguyên tắc *lập trình theo interface*, kiểm tra `null` rõ ràng):

```java
interface Edible {
    // Mặc định là public static final
    String DEFAULT_NOTE = "Rửa sạch trước khi chế biến";

    // Mặc định là public abstract
    String howToEat();

    // Java 8+: default method
    default String prepare() {
        return formatNote(DEFAULT_NOTE);
    }

    // Java 8+: static method
    static boolean isEdibleItem(Edible item) {
        return item != null;
    }

    // Java 9+: private method hỗ trợ nội bộ
    private String formatNote(String note) {
        return "[Lưu ý] " + note;
    }
}

abstract class Animal {
    private final String species;

    protected Animal(String species) {
        this.species = species;
    }

    public String getSpecies() {
        return species;
    }

    public abstract String sound();
}

class Chicken extends Animal implements Edible {
    public Chicken() {
        super("Gà");
    }

    @Override
    public String howToEat() { // Bắt buộc public khi triển khai
        return getSpecies() + ": Chiên giòn";
    }

    @Override
    public String sound() {
        return getSpecies() + ": Ò ó o";
    }
}

abstract class Fruit implements Edible {
    // Chưa cài đặt howToEat() nên bắt buộc phải là abstract
}

class Apple extends Fruit {
    @Override
    public String howToEat() {
        return "Táo: Ép nước táo";
    }
}

public class EdibleDemo {
    public static void main(String[] args) {
        // Lập trình theo kiểu trừu tượng Edible thay vì phụ thuộc lớp cụ thể
        Edible[] items = { new Chicken(), new Apple() };

        for (Edible item : items) {
            if (Edible.isEdibleItem(item)) {
                System.out.println(item.howToEat() + " | " + item.prepare());
            }
        }
    }
}
```

---

## 3. Thử thách nhỏ (Check Point 13.5, tr. 535)

1. **Tìm các khai báo interface hợp lệ:** Trong 6 khai báo sau, những cái nào biên dịch thành công (trên Java 8+) và cái nào lỗi? Vì sao?
   * **(a)** `interface A { void print() { } }`
   * **(b)** `abstract interface A { abstract void print() {} }`
   * **(c)** `abstract interface A { print(); }`
   * **(d)** `interface A { void print(); }`
   * **(e)** `interface A { default void print() { } }`
   * **(f)** `interface A { static int get() { return 0; } }`

2. **Tìm lỗi trong đoạn mã:**
   ```java
   interface A {
       void m1();
   }

   class B implements A {
       void m1() {
           System.out.println("m1");
       }
   }
   ```
   Đoạn mã trên sai ở dòng nào?

---

## 4. Góc nhìn chuyên gia (Pitfalls & Lời khuyên thực chiến)

* **Lỗi quên `public` khi `override`:** Đây là lỗi biên dịch phổ biến nhất với người mới học interface. Trong interface, `void m1();` ngầm định là `public abstract`, nhưng trong class thường, `void m1()` lại có mức truy cập *package-private*. Java cấm thu hẹp phạm vi truy cập khi ghi đè, nên lớp triển khai luôn phải ghi rõ `public void m1()`.
* **Nhầm tưởng hằng số trong interface là biến đối tượng:** Đừng đặt các biến trạng thái thay đổi theo từng object vào interface vì mọi field đều là `public static final` (dùng chung toàn cục và bất biến). Nếu cần lưu trạng thái riêng của đối tượng (như `weight` của `Animal`), hãy dùng abstract class.
* **Lạm dụng modifier dư thừa:** Theo quy ước Clean Code hiện đại, không cần viết rườm rà `public static final` cho hằng số hay `public abstract` cho phương thức trừu tượng trong interface — trình biên dịch đã tự hiểu ngầm.
* **Tư duy Backend thực chiến:** Trong các hệ thống lớn (như Spring Boot), `interface` là xương sống của nguyên lý *Dependency Inversion* (chữ D trong SOLID) — Service layer thường giao tiếp qua interface thay vì bám chặt vào class triển khai cụ thể, giúp dễ thay thế logic và viết Unit Test. Ngoài ra, hạn chế viết quá nhiều logic nghiệp vụ vào `default` method; chỉ nên dùng nó để cung cấp hành vi mặc định an toàn hoặc duy trì khả năng tương thích ngược khi nâng cấp thư viện.
# Tóm tắt Chapter 9 — Life and Death of an Object: Constructors & Garbage Collection (Pareto 80/20)

> **Nguồn:** *Head First Java: A Brain-Friendly Guide, 3rd Edition* (tr. 237–274)
>
> **Định hướng:** Tập trung 20% kiến thức cốt lõi chi phối 80% hành vi bộ nhớ và khởi tạo object trong Java thực tế, kèm góc nhìn chuẩn **Java 17/21**.

## 1. Mục tiêu chính của chương

**Vấn đề cốt lõi ("Tại sao"):** Nếu không hiểu *nơi object sống*, *cách object được khởi tạo hoàn chỉnh trước khi sử dụng*, và *khi nào object được giải phóng*, bạn sẽ dễ gặp lỗi object ở trạng thái dở dang (chưa nạp dữ liệu), lỗi biên dịch chuỗi constructor kế thừa, `NullPointerException`, hoặc tràn RAM (`OutOfMemoryError`).

**Mục tiêu của chương:** Giúp bạn nắm vững toàn bộ vòng đời (*lifecycle*) của object trong Java — từ lúc sinh ra trên **Heap** qua **Constructor / Constructor Chaining**, quản lý phạm vi (*scope*) giữa **Stack** và **Heap**, cho tới lúc từ bỏ tham chiếu để **Garbage Collector (GC)** thu hồi bộ nhớ.

## 2. Các khái niệm quan trọng nhất (80/20)

* **The Stack và The Heap (Nơi dữ liệu tồn tại):**
  * **Stack:** Lưu lời gọi hàm (*method invocations / stack frames*) và **biến cục bộ (*local variables*)**, bao gồm tham số hàm (*method parameters*). Method ở đỉnh Stack là method đang thực thi. Local variable **không có giá trị mặc định** — dùng trước khi gán sẽ báo lỗi biên dịch.
  * **Heap (*Garbage-Collectible Heap*):** Lưu **toàn bộ object** (bất kể tạo ở đâu) và các **biến thực thể (*instance variables*)** thuộc object đó. Instance variable luôn có giá trị mặc định (`0`/`0.0`, `false`, `null`).
  * Nếu một local variable là tham chiếu object (*reference variable*), chỉ chiếc "remote control" (tham chiếu) nằm trên Stack, còn object thật luôn nằm trên Heap.

* **Constructor & Overloading:**
  * Constructor là đoạn code chạy khi gọi `new`, **trước** khi object được gán vào biến tham chiếu — giúp ép object phải khởi tạo trạng thái hợp lệ ngay từ đầu thay vì trông chờ người dùng nhớ gọi setter sau.
  * Tên **bắt buộc trùng tên class** và **không có kiểu trả về (*return type*)**.
  * **Default constructor:** Compiler chỉ tự chèn constructor rỗng không tham số (`public ClassName() { super(); }`) khi class **không có bất kỳ constructor nào do bạn viết**. Hễ đã viết ít nhất 1 constructor, compiler ngừng tạo bản mặc định.
  * **Overloaded constructors:** Nhiều constructor trong cùng class nhưng khác danh sách tham số (kiểu hoặc thứ tự kiểu; tên biến không tính). Có thể đánh dấu `public`, `protected`, *default* hoặc `private` (như `Math` chặn `new Math()` từ bên ngoài).

* **Constructor Chaining (`super()` và `this()`):**
  * Mọi object lớp con đều chứa phần của lớp cha (*IS-A*). Vì thế khi gọi `new Hippo()`, JVM đẩy `Hippo()` → `Animal()` → `Object()` lên Stack: **constructor lớp con gọi trước nhưng kết thúc sau cùng** (*"Your parents come first, way before you"*).
  * **Kể cả `abstract class` cũng có constructor** — nó chạy khi khởi tạo thực thể của lớp con cụ thể.
  * Nếu bạn không viết, compiler tự chèn `super();` (luôn **không tham số**) vào dòng đầu constructor. Nếu lớp cha chỉ có constructor có tham số, lớp con bắt buộc tự gọi `super(arg)`.
  * Dùng **`this(...)`** để gọi một overloaded constructor khác trong cùng class (gom logic về *Real Constructor* tránh lặp code).
  * **Quy tắc vàng:** Cả `super()` lẫn `this()` đều phải là **câu lệnh đầu tiên** trong constructor → chỉ chọn **một trong hai**, không bao giờ dùng đồng thời.

* **Scope, `null` và Garbage Collection (GC):**
  * **Scope:** Local variable chỉ sống khi stack frame của method còn tồn tại; instance variable sống cùng object trên Heap.
  * **Biến tham chiếu là bản sao bit:** Lệnh `Book d = c;` tạo thêm 1 remote control trỏ cùng 1 object, không nhân đôi object.
  * **3 "sát thủ" khiến object đủ điều kiện cho GC (*eligible for GC*):**
    1. Tham chiếu cục bộ ra khỏi *scope* (method pop khỏi Stack).
    2. Gán biến tham chiếu sang object khác (`b = c;`).
    3. Gán tường minh `d = null;` (hủy lập trình remote control).
  * **Ý nghĩa của `null`:** Là một giá trị đặc biệt cho thấy remote không trỏ tới TV nào. Gọi toán tử `.` trên tham chiếu `null` gây **`NullPointerException`** tại runtime.

## 3. Bảng tổng hợp cú pháp và chức năng

| Cú pháp / Khái niệm | Vị trí / Phạm vi | Chức năng chính |
| :--- | :--- | :--- |
| `public ClassName(...) { }` | Trong thân class | Khai báo constructor khởi tạo object khi gọi `new` (không có *return type*). |
| `super()` / `super(args)` | Dòng đầu tiên của constructor | Gọi constructor lớp cha để khởi tạo phần superclass (đặc biệt khi lớp cha không có no-arg constructor). |
| `this()` / `this(args)` | Dòng đầu tiên của constructor | Gọi overloaded constructor khác trong cùng class (*constructor chaining* nội bộ). |
| `private ClassName() { }` | Trong thân class | Chặn tạo thực thể từ bên ngoài class (thường dùng cho utility class như `Math`). |
| `ref = null;` | Trong method / logic | Cắt liên kết tham chiếu; nếu là tham chiếu cuối cùng, object trở thành *eligible for GC*. |
| `if (ref != null && ...)` | Điều kiện kiểm tra | Bảo vệ ngắn mạch (*short-circuit*) trước khi gọi `.` nhằm tránh `NullPointerException`. |
| `new ArrayList<>()` / `new Dog()` | Heap memory | Cấp phát bộ nhớ cho object trên Heap và kích hoạt chuỗi constructor lên tới `Object()`. |

## 4. Ví dụ code minh họa ngắn gọn

Ví dụ chuẩn Clean Code (Java 17/21) minh họa **abstract class constructor**, **`this(...)` & `super(...)` chaining**, **Stack vs. Heap** và **eligible for GC**:

```java
import java.util.Objects;

abstract class Vehicle {
    private final String brand;

    // Abstract class vẫn có constructor để khởi tạo phần superclass
    protected Vehicle(String brand) {
        this.brand = Objects.requireNonNull(brand, "brand không được null");
        System.out.println("1. Khởi tạo Vehicle: " + this.brand);
    }

    public String getBrand() {
        return brand;
    }
}

class Car extends Vehicle {
    private final String color;

    // Overloaded constructor ủy quyền sang Real Constructor bằng this(...)
    public Car() {
        this("Mini", "Red");
    }

    // Real Constructor gọi super(...) ở dòng đầu tiên
    public Car(String brand, String color) {
        super(brand);
        this.color = Objects.requireNonNull(color, "color không được null");
        System.out.println("2. Khởi tạo Car màu " + this.color);
    }

    public String describe() {
        return getBrand() + " (" + color + ")";
    }
}

public class LifecycleDemo {
    static void useTemporaryCar() {
        Car temp = new Car(); // 'temp' nằm trên Stack, object nằm trên Heap
        System.out.println("Đang dùng: " + temp.describe());
    } // Kết thúc method -> 'temp' pop khỏi Stack -> object đủ điều kiện GC (#1)

    public static void main(String[] args) {
        useTemporaryCar();

        Car active = new Car("Mazda", "White");
        active = null; // Gán null (#3) -> object Mazda đủ điều kiện GC
        // active.describe(); // Ném NullPointerException tại runtime!
    }
}
```

**Kết quả chạy:**

```text
1. Khởi tạo Vehicle: Mini
2. Khởi tạo Car màu Red
Đang dùng: Mini (Red)
1. Khởi tạo Vehicle: Mazda
2. Khởi tạo Car màu White
```

> **Góc nhìn Backend & JVM:** Trong các ứng dụng Spring Boot / microservices lưu lượng cao, việc liên tục tạo object tạm trong local method không đáng lo (GC thế hệ mới thu dọn vùng Young/Eden rất nhanh). Nguy hiểm thực sự là giữ tham chiếu sống lâu không cần thiết trong `static List/Map` hoặc cache không giới hạn kích thước.

## 5. Các lỗi thường gặp và cách tránh

### Lỗi biên dịch & tư duy từ Chapter 9

* **Dùng cả `super()` và `this()` trong cùng constructor** hoặc đặt chúng dưới dòng code khác → lỗi `call to super must be first statement in constructor`. Hãy dồn logic về 1 *Real Constructor* gọi `super(...)`, các bản overload chỉ gọi `this(...)`.
* **Gọi trực tiếp constructor lớp cha như method thường** (ví dụ `Animal();`) → không hợp lệ, bắt buộc dùng `super();`.
* **Mất constructor mặc định do tự thêm constructor có tham số** (giống lỗi `cannot resolve symbol : constructor Color()`). Nếu cần cả hai cách tạo object, phải tự viết thêm bản không tham số.
* **Lớp cha không có no-arg constructor nhưng lớp con quên gọi `super(arg)`** → lỗi biên dịch vì compiler chỉ biết tự chèn `super();` rỗng.
* **Thêm *return type* cho constructor** (ví dụ `public void Duck()`) → Java coi đó là method bình thường, không chạy khi gọi `new`.
* **Quên khởi tạo biến local** trước khi đọc → lỗi compile (không giống instance variable có default value).
* **Gọi method trên tham chiếu `null`** → `NullPointerException` lúc runtime; kiểm tra `ref != null && ...` hoặc fail-fast bằng `Objects.requireNonNull(...)`.

### Bẫy thực chiến (gợi ý từ *Five-Minute Mystery* — `V2Radiator`/`V3Radiator` trong sách)

* **Side-effect ngoài ý muốn trong constructor lớp cha:** Khi `V3Radiator` gọi `super(list)`, constructor `V2Radiator` âm thầm chèn thêm 5 `SimUnit` làm đội tổng năng lượng từ 100 lên 120. Trong hệ thống thực tế, tránh nhét logic nặng, I/O, query DB hoặc gọi method có thể bị *override* bên trong constructor.
* **Memory leak do giữ tham chiếu (Dù Java có GC):** GC chỉ thu gom object *không còn đường nào chạm tới*. Quên xóa phần tử khỏi `static Collection`, listener hoặc ThreadLocal sẽ khiến JVM cạn Heap và sập vì `OutOfMemoryError`.

## 6. Những kiến thức bắt buộc phải ghi nhớ

* **Local variable** nằm trên **Stack** (không có giá trị mặc định); **mọi Object và Instance variable** nằm trên **Heap** (instance variable có giá trị mặc định).
* **Compiler tham gia 2 việc với constructor:** tự tạo default no-arg constructor nếu bạn không viết constructor nào, và tự chèn `super();` rỗng ở dòng đầu mỗi constructor nếu bạn không gọi `super()` hay `this()`.
* **Constructor Chaining:** Lớp cha phải dựng xong trước lớp con (*gọi từ dưới lên, hoàn tất từ trên xuống*), kể cả `abstract class`.
* **`super()` hoặc `this()`:** Chỉ được đứng dòng đầu tiên và loại trừ lẫn nhau.
* **Gán tham chiếu chỉ copy địa chỉ**; object chỉ *eligible for GC* khi **mất sạch mọi tham chiếu đang sống** (hết scope, trỏ object khác, hoặc gán `null`).
* **Không tự "xóa" object:** Bạn chỉ từ bỏ tham chiếu; JVM toàn quyền quyết định thời điểm GC chạy khi cần thu hồi bộ nhớ.

## 7. 5 câu hỏi tự kiểm tra

1. **Stack vs. Heap:** Khi method `barf()` chạy lệnh `Duck d = new Duck();`, biến `d` và đối tượng `Duck` nằm ở đâu? Điều gì xảy ra ngay khi `barf()` thực thi xong?
2. **Default constructor & `super()`:** Giả sử lớp `Boo` chỉ có duy nhất constructor `public Boo(int i) {}`. Lớp `SonOfBoo extends Boo` không viết constructor nào. Code có biên dịch được không? Vì sao?
3. **Thứ tự Constructor Chaining:** Với `Hippo extends Animal` (và `Animal` kế thừa `Object`), khi chạy `new Hippo()`, constructor nào **được đẩy vào Stack đầu tiên** và constructor nào **chạy xong đầu tiên**?
4. **Luật `this()` và `super()`:** Vì sao dòng code sau trong lớp `Mini extends Car` gây lỗi biên dịch?
   ```java
   public Mini(int size) {
       this(Color.RED);
       super(size);
   }
   ```
5. **Đếm tham chiếu & GC:** Sau đoạn code dưới đây, có bao nhiêu tham chiếu đang sống (*active*), và `Book #1` hay `Book #2` đã đủ điều kiện cho GC thu gom?
   ```java
   Book b = new Book(); // Book #1
   Book c = new Book(); // Book #2
   Book d = c;
   c = b;
   b = null;
   ```

### Đáp án gợi ý

1. Biến `d` nằm trên **Stack** (trong frame của `barf()`), object `Duck` nằm trên **Heap**. Khi `barf()` kết thúc, frame bị pop khỏi Stack → `d` biến mất → object `Duck` không còn tham chiếu nên **đủ điều kiện cho GC thu gom**.
2. **Không.** Compiler tự chèn default constructor gọi `super();` (không tham số) trong `SonOfBoo`, nhưng `Boo` không có constructor không tham số.
3. **`Hippo()`** được gọi đầu tiên (nằm đáy chuỗi constructor trên Stack), còn **`Object()`** hoàn tất đầu tiên (tiếp theo là `Animal()`, rồi mới đến `Hippo()`).
4. Vì cả `this(...)` lẫn `super(...)` đều bắt buộc là **câu lệnh đầu tiên** trong constructor — không thể đặt cả hai trong cùng một constructor.
5. Có **2 tham chiếu đang sống** (`c` trỏ `Book #1`, `d` trỏ `Book #2`) và 1 tham chiếu `null` (`b`). **Chưa object nào đủ điều kiện cho GC** vì cả hai vẫn còn ít nhất 1 remote control trỏ tới.

## 8. 3 bài tập thực hành củng cố kiến thức

1. **Cơ bản — Overloading & `this(...)` Chaining:**
   Tạo lớp `CoffeeOrder` với 3 trường `private final` (`drink`, `size`, `sugarPercent`). Viết 3 constructor nạp chồng: `()`, `(String drink)`, và `(String drink, String size, int sugarPercent)`. Hai constructor đầu phải ủy quyền qua `this(...)` về constructor thứ ba (*Real Constructor*), có kiểm tra `drink`/`size` không `null` và `sugarPercent` nằm trong khoảng `0..100`.
2. **Trung bình — Constructor Chaining với `abstract class` & `private` Constructor:**
   Xây dựng `abstract class BankAccount` chỉ có constructor `protected BankAccount(String owner, double initialBalance)` (không có no-arg constructor). Tạo lớp con `SavingsAccount extends BankAccount` bổ sung `interestRate`, gọi `super(...)` hợp lệ và in log thứ tự thực thi của cả 2 constructor. Đồng thời viết utility class `InterestCalculator` có `private` constructor để chặn gọi `new`.
3. **Thực chiến JVM — Scope & Nguy cơ rò rỉ bộ nhớ (GC Eligibility):**
   Viết chương trình có 2 method: `runSafeBatch()` tạo `100_000` object `OrderPayload` dưới dạng biến cục bộ rồi để rời scope; và `runLeakyBatch()` thêm toàn bộ `100_000` object đó vào một `private static final List<OrderPayload> LEAKED = new ArrayList<>();`. Giải thích bằng comment ngắn gọn trạng thái sống/chết trên **Stack** và **Heap** của từng cách, và cách sửa `runLeakyBatch()` để GC có thể thu hồi bộ nhớ sau khi xử lý xong lô đơn hàng.
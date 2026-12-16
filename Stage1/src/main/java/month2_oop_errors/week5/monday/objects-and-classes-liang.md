# Chương 9 · Đối tượng và lớp trong Java (Objects and Classes)

**Giáo trình** · Y. Daniel Liang, *Introduction to Java Programming and Data Structures*, Comprehensive Version, ấn bản 12, Global Edition, Pearson, 2022. Chương 9 ở **trang in 345–388**, tương ứng **trang PDF 346–389** trong bản đính kèm. Mọi số trang dưới đây là số trang in.

Các đoạn ghi **Giáo trình** diễn giải nội dung sách. Các đoạn ghi **Bổ sung** là giải thích hoặc tài liệu đối chiếu ngoài chương. Sơ đồ Mermaid, chương trình Java, câu hỏi, bài tập và dự án trong ghi chú đều được biên soạn cho người học. Chú thích dưới sơ đồ ghi hình hoặc mục dùng để đối chiếu.

**Giới hạn đọc hình** · Đã đọc phần văn bản của toàn chương, gồm chú thích và các nhãn hình trích xuất được. Ảnh trang gốc dùng để đối chiếu Hình 9.4, 9.9, 9.12, 9.13, 9.17, 9.18, 9.19 và 9.21 không hiển thị để kiểm tra trực quan. Sơ đồ Mermaid dựa trên phần mô tả và nhãn đọc được.

## 1. Mục tiêu học tập và kiến thức tiên quyết

| Sau khi học, bạn có thể | Nguồn trong giáo trình |
|---|---|
| Mô hình hóa một đối tượng bằng trạng thái và hành vi, vẽ sơ đồ lớp UML, khai báo lớp và tạo nhiều thể hiện độc lập. | §9.1–9.3, tr. 346–353 |
| Nạp chồng hàm dựng (constructor overloading), tạo thể hiện với `new`, lưu tham chiếu và truy cập thành viên qua dấu chấm. | §9.4–9.5, tr. 353–358 |
| Dùng các lớp thư viện `Date`, `Random` và `Point2D`. | §9.6, tr. 358–361 |
| Chọn thành viên thể hiện hoặc thành viên tĩnh, đặt quyền truy cập và đóng gói trường dữ liệu. | §9.7–9.9, tr. 361–371 |
| Dự đoán tác động khi truyền tham chiếu vào phương thức, khởi tạo và duyệt mảng đối tượng. | §9.10–9.11, tr. 371–377 |
| Nhận diện rò rỉ tham chiếu có thể sửa đổi, phân tích phạm vi biến và dùng đúng hai dạng của `this`. | §9.12–9.14, tr. 377–383 |

**Tiên quyết** · Biết kiểu nguyên thủy (primitive type), khai báo biến, điều kiện, vòng lặp, phương thức có tham số và mảng một chiều (one-dimensional array). Ôn Ch. 3, 5, 6, 7, đặc biệt §6.9 về phạm vi biến cục bộ (local variable scope) và §7.6 về truyền mảng. Một JDK đủ để chạy các ví dụ biên soạn ở phần 5. Ví dụ `Point2D` trong sách cần JavaFX (§9.6.3, tr. 361).

## 2. Khái niệm quan trọng

| Khái niệm | Định nghĩa và cách nhận diện | Nguồn |
|---|---|---|
| Lớp (class) và đối tượng (object) | Lớp định nghĩa kiểu, dữ liệu và hành vi. Mỗi đối tượng là một thể hiện (instance) có định danh riêng, ngay cả khi các trường của hai đối tượng có cùng giá trị. | §9.2, tr. 346–348 |
| Trạng thái (state) và hành vi (behavior) | Trạng thái là giá trị hiện tại của các trường dữ liệu (data fields). Hành vi được cung cấp qua các phương thức (methods). | §9.2, tr. 346–347 |
| Hàm dựng (constructor) | Khai báo trùng tên lớp, tham gia khởi tạo đối tượng và không có kiểu trả về. Có thể có nhiều hàm dựng với danh sách kiểu tham số khác nhau. | §9.4, tr. 353–354 |
| Biến tham chiếu (reference variable) | Biến chứa giá trị tham chiếu tới đối tượng hoặc `null`. Hai biến có thể cùng tham chiếu một đối tượng (aliasing). | §9.5, tr. 354–357 |
| Thành viên thể hiện (instance member) và thành viên tĩnh (static member) | Trường thể hiện thuộc từng đối tượng. Trường tĩnh thuộc lớp và được dùng chung. Phương thức tĩnh có thể gọi qua tên lớp, không cần đối tượng nhận lời gọi. | §9.7, tr. 361–365 |
| Đóng gói trường dữ liệu (data field encapsulation) | Giữ trường ở `private` và kiểm soát thao tác qua phương thức. Phương thức đọc (getter/accessor) thường là `getX()` hoặc `isX()` với `boolean`. Phương thức cập nhật (setter/mutator) theo mẫu `setX(value)`. | §9.8–9.9, tr. 366–371 |
| Truyền theo giá trị (pass-by-value) | Java sao chép giá trị của đối số vào tham số. Với đối số tham chiếu, bản sao có thể dùng để truy cập cùng đối tượng. | §9.10, tr. 371–375 |
| Đối tượng bất biến (immutable object) | Trạng thái đối tượng giữ nguyên sau khi khởi tạo. Ngoài việc bỏ các thao tác sửa, cần tránh để mã gọi giữ được tham chiếu tới dữ liệu nội bộ có thể thay đổi. | §9.12, tr. 377–379 |
| Phạm vi (scope) và che khuất tên (shadowing) | Phạm vi xác định nơi một tên có thể dùng. Tham số hoặc biến cục bộ cùng tên có thể che khuất trường. `this.field` xác định trường thể hiện của đối tượng hiện tại. | §9.13–9.14, tr. 379–381 |

**Bổ sung · Phân biệt hai loại hàm dựng.** Hàm dựng không đối số (no-arg constructor) có thể do lập trình viên khai báo. Hàm dựng mặc định (default constructor) là hàm dựng ngầm định khi lớp không khai báo hàm dựng nào. §9.4, tr. 353 mô tả trường hợp `public`. Với lớp cấp cao nhất (top-level class), đặc tả Java SE 11 quy định hàm dựng mặc định có cùng mức truy cập với lớp, kể cả truy cập nội bộ gói (package access). [JLS 11 §8.8.9](https://docs.oracle.com/javase/specs/jls/se11/html/jls-8.html#jls-8.8.9)

## 3. Nguyên lý hoạt động từng bước

### Từ khai báo đến lời gọi phương thức

1. **Khai báo** `Circle c;` để tạo một biến cục bộ kiểu tham chiếu. Biến cần được gán trước khi đọc (§9.5, tr. 354–356).
2. **Tạo và khởi tạo** bằng `new Circle(2.0)`. Java tạo một thể hiện và thực hiện hàm dựng phù hợp. Nếu hàm dựng gọi `this(...)`, nó chuyển việc khởi tạo sang hàm dựng khác của cùng lớp trên chính thể hiện đó (§9.4 và §9.14.2, tr. 353 và 382).
3. **Giữ tham chiếu** bằng `c = new Circle(2.0);`. Biểu thức `new` cung cấp giá trị tham chiếu để gán cho `c`. Có thể gộp với bước khai báo (§9.5, tr. 354–355).
4. **Gọi** `c.getArea()`. Bên trong phương thức thể hiện, `this` là đối tượng được `c` tham chiếu. Trong `this.radius = radius`, vế trái là trường của đối tượng, vế phải là tham số (§9.5.1, §9.14.1, tr. 355 và 380–381).
5. **Theo dõi việc chia sẻ**. Sau `Circle d = c;`, cả hai biến dẫn tới cùng đối tượng. Nếu đối tượng thay đổi qua `d`, đọc qua `c` sẽ thấy trạng thái mới. Khi một đối tượng trở nên không còn truy cập được (unreachable), bộ thu gom rác (garbage collector) có thể thu hồi bộ nhớ của nó (§9.5.3, tr. 356–357).

### Khi truyền đối số vào phương thức

1. Giả sử mã gọi thực hiện `adjust(c, n)`. Java chép tham chiếu từ `c` và số nguyên từ `n` vào hai tham số.
2. Nếu phương thức sửa trường qua tham số tham chiếu, nó sửa đối tượng dùng chung. Nếu phương thức gán tham số tham chiếu sang đối tượng khác, chỉ tham số cục bộ đổi đích.
3. Sửa tham số kiểu `int` cũng chỉ thay đổi bản sao cục bộ. Listing 9.10 cho thấy sau khi in diện tích với bán kính 1 đến 5, bán kính quan sát từ phía gọi là `6.0` và `n` vẫn bằng `5` (§9.10, tr. 371–375, đặc biệt tr. 372–373).

```mermaid
flowchart TD
    Call["Mã gọi truyền c và n"]
    Call --> Ref["Tham số nhận bản sao tham chiếu"]
    Call --> Num["Tham số nhận bản sao số nguyên"]
    Ref --> Mut["Sửa trạng thái đối tượng chung"]
    Ref --> Rebind["Gán lại tham số tham chiếu"]
    Mut --> Visible["Mã gọi đọc được trạng thái mới"]
    Rebind --> Same["Biến c giữ đích cũ"]
    Num --> Local["Sửa bản sao, n giữ giá trị cũ"]
```

*Sơ đồ biên soạn dựa trên §9.10, Hình 9.18 và câu kiểm tra 9.10.2, tr. 371–374.*

## 4. Thuật toán, thiết kế lớp, bảng và sơ đồ

### 4.1. Đọc sơ đồ lớp UML (UML class diagram)

Khi đọc UML trong sách, tìm tên lớp, trường dữ liệu, rồi hàm dựng và phương thức. Trường viết dưới dạng tên và kiểu. Phương thức có tên, kiểu tham số và kiểu trả về. Dấu `+` biểu thị `public`, dấu `-` biểu thị `private`. Sách gạch dưới thành viên tĩnh. Đối chiếu Hình 9.4, 9.13 và 9.17 ở tr. 348, 362 và 369.

**Bổ sung** · Mermaid khai báo thành viên tĩnh bằng ký hiệu `$` ở cuối dòng. [Tài liệu cú pháp sơ đồ lớp Mermaid](https://mermaid.js.org/syntax/classDiagram.html#visibility)

```mermaid
classDiagram
    class Circle {
        -double radius
        -int numberOfObjects$
        +Circle()
        +Circle(double radius)
        +getRadius() double
        +setRadius(double radius) void
        +getArea() double
        +getNumberOfObjects() int$
    }
```

*Sơ đồ biên soạn theo phiên bản đóng gói của `Circle` trong Hình 9.17 và Listing 9.8, tr. 369–370. Mỗi thể hiện giữ một `radius`. Lớp giữ bộ đếm `numberOfObjects` dùng chung.*

**Giáo trình** · `TestCircle` tạo ba hình tròn bán kính 1, 25 và 125 rồi đổi bán kính hình thứ hai thành 100. `TV` minh họa hành vi phụ thuộc trạng thái. Thao tác chỉnh kênh hoặc âm lượng có hiệu lực khi TV bật và giá trị nằm trong miền quy định, tương ứng 1–120 và 1–7. Mã khách (client code) có thể nằm trong lớp chạy riêng như `TestTV` (§9.3, Listing 9.1–9.4, tr. 348–353).

### 4.2. Thuật toán cộng diện tích mảng hình tròn

**Giáo trình** · `TotalArea.java` tạo mảng có năm ô tham chiếu, tạo một hình tròn với bán kính ngẫu nhiên ở mỗi ô và duyệt để cộng diện tích. Mảng và các hình tròn được cấp phát riêng. `circleArray[i].getArea()` truy cập mảng qua `circleArray`, lấy tham chiếu ở ô `i`, rồi mới gọi phương thức (§9.11, Hình 9.19, Listing 9.11, tr. 375–377).

```mermaid
flowchart TD
    A["Tạo mảng n ô tham chiếu"]
    A --> B["Khởi tạo một Circle cho mỗi ô"]
    B --> C["Đặt tổng bằng 0"]
    C --> D{"Còn ô chưa duyệt?"}
    D -->|Có| E["Cộng getArea và sang ô kế"]
    E --> D
    D -->|Hết| F["Trả về tổng"]
```

**Bổ sung · Phân tích độ phức tạp.** Với `n` hình và phép tính diện tích thời gian hằng số, khởi tạo mảng và cộng diện tích đều tốn thời gian tuyến tính (linear time) `O(n)`. Riêng phép cộng dùng bộ nhớ phụ (auxiliary space) `O(1)`. Mảng và các đối tượng đầu vào chiếm bộ nhớ `O(n)`.

### 4.3. Quyền truy cập (visibility) và giá trị mặc định

| Quyền của thành viên, với lớp chứa đã truy cập được | Trong lớp khai báo | Lớp khác cùng gói | Lớp khách ở gói khác |
|---|---|---|---|
| `public` | Có | Có | Có |
| Bỏ từ khóa (package-private) | Có | Có | Không |
| `private` | Có | Không | Không |

*Phạm vi bảng theo ví dụ trong §9.8, Hình 9.14–9.16, tr. 366–368. Lớp cấp cao nhất có thể khai báo `public` hoặc dùng quyền nội bộ gói. Sách trình bày `protected` ở §11.14.*

| Kiểu | Ví dụ | Mặc định của trường và phần tử mảng |
|---|---|---|
| Số nguyên hoặc số thực | `int`, `double` | 0 theo kiểu tương ứng, ví dụ `0`, `0.0` |
| Logic | `boolean` | `false` |
| Ký tự | `char` | `'\u0000'`, ký tự có mã 0 |
| Tham chiếu | `String`, `Circle` | `null` |

*Các giá trị trên áp dụng khi chưa có khởi tạo riêng. Biến cục bộ phải được gán trước khi dùng (§9.5.2, tr. 356 và §9.11, tr. 375).*

## 5. Ví dụ mã Java, giải thích và kết quả

**Bổ sung · Cả ba chương trình dưới đây được biên soạn cho ghi chú.** Lưu mỗi đoạn theo tên lớp `public` với đuôi `.java`. Có thể biên dịch và chạy riêng, ví dụ `javac CircleDemo.java` rồi `java CircleDemo`.

### Ví dụ A · Lớp hình tròn, hàm dựng, trường tĩnh và mảng

Liên hệ §9.7, §9.9, §9.11, §9.14, tr. 361–365, 368–371, 375–377, 380–382. Ví dụ chọn từ chối bán kính âm hoặc không hữu hạn bằng ngoại lệ (exception). Listing 9.8 trong sách gán 0 khi setter nhận bán kính âm, còn hàm dựng nhận tham số gán trực tiếp.

```java
import java.util.Locale;

public class CircleDemo {
    public static void main(String[] args) {
        MeasuredCircle[] circles = {
            new MeasuredCircle(),
            new MeasuredCircle(2.0)
        };
        circles[1].setRadius(3.0);

        double total = 0.0;
        for (MeasuredCircle circle : circles) {
            total += circle.area();
        }

        System.out.printf(Locale.ROOT, "Radii: %.1f, %.1f%n",
                circles[0].getRadius(), circles[1].getRadius());
        System.out.printf(Locale.ROOT, "Total area: %.2f%n", total);
        System.out.println("Created: " + MeasuredCircle.getCreatedCount());
    }
}

final class MeasuredCircle {
    private double radius;
    private static int createdCount;

    MeasuredCircle() {
        this(1.0);
    }

    MeasuredCircle(double radius) {
        setRadius(radius);
        createdCount++;
    }

    double getRadius() {
        return radius;
    }

    void setRadius(double radius) {
        if (!Double.isFinite(radius) || radius < 0.0) {
            throw new IllegalArgumentException("Radius must be finite and nonnegative");
        }
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    static int getCreatedCount() {
        return createdCount;
    }
}
```

- `this(1.0)` dùng lại hàm dựng có tham số. Hàm dựng và setter đi qua cùng một chỗ kiểm tra, còn `createdCount++` chạy một lần cho mỗi lần khởi tạo thành công. Bộ đếm ghi số lần tạo thành công trong chương trình.
- `this.radius` chỉ trường của thể hiện, còn `radius` ở vế phải chỉ tham số. Đổi bán kính hình thứ hai thành 3 giữ bán kính hình đầu ở 1.
- Vòng lặp gọi `area()` trên từng thể hiện. Tổng bằng `(1² + 3²) × π`. `Locale.ROOT` giữ dấu chấm thập phân trong kết quả.

```text
Radii: 1.0, 3.0
Total area: 31.42
Created: 2
```

### Ví dụ B · Sửa đối tượng và gán lại tham số

Liên hệ §9.10, tr. 371–375. `StringBuilder` được dùng làm đối tượng có thể sửa đổi (mutable object) để tập trung vào cơ chế truyền đối số.

```java
public class PassingDemo {
    public static void main(String[] args) {
        StringBuilder note = new StringBuilder("A");
        int n = 5;

        adjust(note, n);

        System.out.println(note);
        System.out.println(n);
    }

    static void adjust(StringBuilder text, int count) {
        text.append("B");
        text = new StringBuilder("C");
        text.append("D");
        count = 0;
        System.out.println(text);
    }
}
```

- `text.append("B")` sửa đối tượng mà `note` đang tham chiếu. Gán `text` sang đối tượng mới chỉ đổi tham số cục bộ, rồi `append("D")` sửa đối tượng mới đó.
- Gán `count = 0` tác động lên bản sao của `n`. Phương thức in `CD` trước khi trả về, sau đó `main` in trạng thái mà nó quan sát.

```text
CD
AB
5
```

### Ví dụ C · Bản sao phòng vệ (defensive copy)

Liên hệ ví dụ `Student` và `Date` trong §9.12, tr. 377–379. Lớp dưới đây minh họa cách giữ bất biến khi API nhận và trả về `Date`.

```java
import java.util.Date;

public class SnapshotDemo {
    public static void main(String[] args) {
        Date input = new Date(1_000L);
        TimeSnapshot snapshot = new TimeSnapshot(input);

        input.setTime(2_000L);
        Date output = snapshot.getCreatedAt();
        output.setTime(3_000L);

        System.out.println(input.getTime());
        System.out.println(output.getTime());
        System.out.println(snapshot.getCreatedAt().getTime());
    }
}

final class TimeSnapshot {
    private final Date createdAt;

    TimeSnapshot(Date createdAt) {
        this.createdAt = new Date(createdAt.getTime());
    }

    public Date getCreatedAt() {
        return new Date(createdAt.getTime());
    }
}
```

- Hàm dựng tạo bản sao từ số mili giây, nên bên gọi sửa `input` mà trạng thái bên trong vẫn giữ nguyên. Getter tạo một bản sao mới cho mỗi lần gọi.
- `final` ở trường ngăn gán trường sang tham chiếu khác. Hai lần sao chép và việc lớp không sửa `Date` nội bộ bảo vệ giá trị thời gian. `final` ở khai báo lớp ngăn tạo lớp con.

```text
2000
3000
1000
```

## 6. Lỗi phổ biến và cách tránh

| Dấu hiệu | Nguyên nhân và cách xử lý | Đối chiếu giáo trình |
|---|---|---|
| `new A()` báo lỗi khi lớp chỉ có `A(int)`. | Hàm dựng đã được khai báo, nên Java không sinh hàm dựng mặc định. Gọi `new A(giáTrị)` hoặc khai báo thêm `A()`. Viết tên hàm dựng mà không kèm `void`. | §9.4, tr. 353–354 |
| Dùng `Circle c;` rồi đọc `c` gây lỗi biên dịch, hoặc gọi qua `c = null` gây `NullPointerException`. | Biến cục bộ chưa được gán khác với biến đã nhận giá trị `null`. Khởi tạo đối tượng trước khi gọi thành viên qua tham chiếu. | §9.5.1–9.5.2, tr. 355–356 |
| `new Circle[10]` chạy được nhưng `circles[0].getArea()` gây lỗi. | Chỉ mảng đã được tạo. Từng ô ban đầu là `null`. Gán hình tròn vào ô cần dùng hoặc chỉ duyệt phần đã có dữ liệu. | §9.11, tr. 375–377 |
| `main` không đọc được `radius` bằng tên trần. | `main` là phương thức tĩnh. Cần đối tượng cụ thể, ví dụ `c.getRadius()`. Dùng tên lớp khi đọc thành viên tĩnh. | §9.7, tr. 364–365 |
| Giá trị trường không đổi sau `setRadius`. | `radius = radius;` tự gán tham số cho chính nó nếu tên trùng. Dùng `this.radius = radius;`. | §9.13–9.14.1, tr. 379–381 |
| Đổi hai tham số tham chiếu nhưng hai biến của mã gọi vẫn giữ nguyên. | Hoán đổi chỉ diễn ra trên các bản sao tham chiếu. Muốn đổi vị trí trong mảng, truyền mảng và đổi hai ô. Muốn sửa trạng thái, cập nhật đối tượng qua phương thức. | §9.10, tr. 373–375 |
| Trường `private Date` vẫn bị thay đổi qua getter. | Getter trả tham chiếu tới đối tượng nội bộ. Trả bản sao và sao chép cả đối số đầu vào nếu lớp muốn sở hữu dữ liệu đó. | §9.12, tr. 377–379. Sao chép đầu vào là phần bổ sung. |
| Khởi tạo trường theo một trường khai báo bên dưới bằng tên trần và gặp lỗi `illegal forward reference`. | Đặt trường được đọc trước trường phụ thuộc, ví dụ đặt `i` trước `j = i + 1`. | §9.13, Hình 9.20, tr. 379 |
| Đặt câu lệnh in trước `this(...)` và biên dịch theo Java 11 thì báo lỗi. | Đặt lời gọi `this(...)` ở đầu hàm dựng khi nhắm tới phiên bản Java của giáo trình. | §9.14.2, tr. 382. [JLS 11 §8.8.7](https://docs.oracle.com/javase/specs/jls/se11/html/jls-8.html#jls-8.8.7) |

**Bổ sung · Java 25.** Đặc tả Java 25 cho phép một số câu lệnh trước `this(...)` hoặc `super(...)`, với giới hạn khi truy cập đối tượng đang được khởi tạo. Các ví dụ trong ghi chú dùng cách viết tương thích Java 11. [JLS 25 §8.8.7](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.8.7)

## 7. So sánh các phương pháp và API liên quan

### 7.1. Chọn cách biểu diễn hoặc triển khai

| So sánh | Trường hợp thứ nhất | Trường hợp thứ hai | Nguồn |
|---|---|---|---|
| Biến nguyên thủy và biến tham chiếu | Gán `n2 = n1` sao chép giá trị số với kiểu `int`. | Gán `c2 = c1` sao chép tham chiếu. Hai biến có thể cùng truy cập một đối tượng. | §9.5.3, tr. 356–357 |
| Phương thức thể hiện và phương thức tĩnh | `c.getArea()` cần bán kính của một thể hiện. | `Math.sqrt(x)` nhận đủ dữ liệu qua đối số. Một phương thức tĩnh vẫn có thể gọi phương thức thể hiện qua tham chiếu mà nó có. | §9.7, tr. 361–365 |
| Trường công khai và trường đóng gói | Trường `public` cho phép lớp khách đọc hoặc ghi trực tiếp nếu trường cho phép ghi. | Trường `private` kèm phương thức phù hợp cho phép lớp tập trung kiểm tra dữ liệu và thay đổi cách cài đặt. | §9.8–9.9, tr. 366–371 |
| Đối tượng có thể sửa đổi và đối tượng bất biến | Đổi trạng thái ngay trên đối tượng, như gọi `Date.setTime(...)`. Các tham chiếu cùng đích có thể quan sát thay đổi. | Giữ nguyên trạng thái đối tượng đã tạo. Ví dụ trong sách là `String`. | §9.12, tr. 377–379 |

### 7.2. Ba lớp thư viện mà chương sử dụng

| Lớp | Đại diện cho gì | Cách dùng trong chương |
|---|---|---|
| `java.util.Date` | Một thời điểm có thể được gán lại bằng phương thức của đối tượng. | `new Date()` lấy thời điểm hiện tại. `new Date(millis)` tạo từ số mili giây tính từ mốc 1970-01-01 00:00:00 UTC. `getTime()` đọc giá trị, `setTime(...)` thay đổi giá trị (§9.6.1, tr. 358–359). |
| `java.util.Random` | Bộ sinh số giả ngẫu nhiên (pseudorandom number generator) có trạng thái. | `new Random(seed)` dùng hạt giống (seed) cố định. `nextInt(bound)` trả giá trị từ 0 đến `bound - 1` khi cận dương. Cùng seed và cùng chuỗi lời gọi cho cùng dãy kết quả. `Math.random()` cung cấp trực tiếp một `double` trong `[0, 1)` (§9.6.2, tr. 359–360). |
| `javafx.geometry.Point2D` | Điểm hai chiều có tọa độ `x`, `y`. | `p.distance(q)` tính khoảng cách Euclid. `p.midpoint(q)` trả trung điểm. Ví dụ tự tính với `(0, 0)` và `(3, 4)` cho `5.0` và `(1.5, 2.0)`. Listing 9.5 dùng một cặp tọa độ khác và cần JavaFX (§9.6.3, tr. 360–361). |

**Bổ sung** · `java.time.Instant` cũng biểu diễn một thời điểm trên trục thời gian và là lớp bất biến. Nếu API hiện có yêu cầu `Date`, cách sao chép ở ví dụ C cho phép bảo vệ trạng thái với cùng kiểu dữ liệu. Tài liệu API cũng nêu rõ điều kiện tái lập dãy của `Random`. [Java SE 11 API · Instant](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/time/Instant.html) · [Java SE 11 API · Random](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/Random.html)

## 8. Mười câu hỏi ôn tập kèm đáp án

*Câu hỏi và đáp án biên soạn theo các mục ghi ở cột cuối.*

| # | Câu hỏi | Đáp án | Nguồn |
|---|---|---|---|
| 1 | Hai lệnh `new Circle(2)` tạo ra gì? | Hai đối tượng có định danh riêng. Cả hai có bán kính bằng 2 tại thời điểm tạo. | §9.2–9.3, tr. 346–350 |
| 2 | Lớp chỉ có `A(int x)`. `new A()` có biên dịch được không? | Không. Java chỉ cấp hàm dựng mặc định khi lớp không khai báo hàm dựng nào. | §9.4, tr. 353–354 |
| 3 | Sau `Circle a = new Circle(2); Circle b = a;`, `b.setRadius(7)` khiến `a.getRadius()` trả gì? | `7.0`, vì hai biến cùng tham chiếu một hình tròn. | §9.5.3, tr. 356–357 |
| 4 | Phân biệt `String s;` trong lớp và `String t;` trong thân phương thức khi chưa gán. | Trường `s` nhận `null`. Biến cục bộ `t` gây lỗi biên dịch nếu bị đọc trước khi được gán. | §9.5.2, tr. 356 |
| 5 | Sau `Circle[] a = new Circle[3];`, có bao nhiêu hình tròn và `a[0]` là gì? | Có một đối tượng mảng, chưa có hình tròn nào. `a[0]` bằng `null`. | §9.11, tr. 375–376 |
| 6 | Vì sao `getArea()` là phương thức thể hiện, còn bộ đếm số đối tượng có thể là `static`? | Diện tích phụ thuộc bán kính của từng hình. Bộ đếm ghi số lần tạo cho cả lớp. | §9.7, tr. 361–365 |
| 7 | Nếu một phương thức đặt tham số `p = null`, biến tham chiếu của mã gọi thay đổi ra sao? | Biến phía gọi giữ giá trị cũ. Phương thức chỉ gán lại bản sao trong `p`. | §9.10, tr. 371–375 |
| 8 | Hai bộ `Random` cùng seed có cho cùng dãy nếu một bên gọi thêm `nextInt` trước vòng lặp? | Không có bảo đảm. Cần cùng seed và cùng thứ tự lời gọi với cùng đối số để tái lập dãy. | §9.6.2, tr. 359–360 và API ở phần 7 |
| 9 | Một lớp chỉ có trường `private final Date` và getter trả trường đó. Lớp có bất biến không? | Không. `final` giữ nguyên tham chiếu của trường. Mã gọi vẫn có thể sửa `Date` qua `setTime(...)`. | §9.12, tr. 377–379 |
| 10 | `this.radius` và `this(1.0)` có vai trò gì? | `this.radius` đọc hoặc ghi trường của đối tượng hiện tại. `this(1.0)` gọi hàm dựng khác của cùng lớp trên đối tượng đang khởi tạo. | §9.14, tr. 380–382 |

## 9. Năm bài tập thực hành tăng dần độ khó

*Các đề sau được biên soạn để luyện kỹ năng của chương. Chúng có thể làm độc lập.*

| Mức | Đề bài | Điều kiện tự kiểm | Liên hệ |
|---|---|---|---|
| 1 · Tạo thể hiện | Viết lớp `DeskLamp` có trạng thái nguồn, hai phương thức bật/tắt và `isOn()`. Tạo hai đèn rồi bật chiếc thứ nhất. | Trạng thái hai đèn lần lượt là `true`, `false`. | §9.2–9.3, tr. 346–353 |
| 2 · Bảo vệ trạng thái | Viết lớp `WaterTank` có dung tích nguyên dương, lượng nước ban đầu bằng 0 và `fill(int liters)` trả `boolean`. Từ chối lượng âm hoặc vượt dung tích, giữ trạng thái khi từ chối. Dùng hai hàm dựng và `this(...)`. | Bồn 10 lít nhận 7 lít. Lần nạp thêm 4 trả `false` và mức nước vẫn là 7. | §9.4, §9.9, §9.14, tr. 353–354, 368–371, 380–382 |
| 3 · Theo dõi tham chiếu | Tạo hai `WaterTank`. Viết `swapLocal(a, b)` đổi hai tham số cục bộ, sau đó viết `swapSlots(tanks, i, j)` đổi hai ô của một mảng. In dung tích theo thứ tự trước và sau mỗi lần gọi. | Với dung tích 10 và 20, lần đầu vẫn cho `10, 20`. Sau khi đổi hai ô, kết quả là `20, 10`. | §9.10–9.11, tr. 371–377 |
| 4 · Mảng và seed cố định | Tạo mảng 10 đối tượng `Reading`, lấy giá trị bằng `new Random(42)` và `nextInt(101)`. Viết các phương thức tìm lớn nhất và tính trung bình. | Hai lần chạy cho cùng dãy. Dùng thêm bộ dữ liệu `0, 50, 100` để kiểm tra giá trị lớn nhất và trung bình là `100` và `50.0`. | §9.6.2, §9.11, tr. 359–360, 375–377 |
| 5 · Chặn rò rỉ dữ liệu | Viết `ScoreSnapshot` bất biến chứa mảng `int[]`, tạo bản sao ở hàm dựng và getter. Viết chương trình thử sửa cả mảng đầu vào và mảng nhận từ getter. | Với dữ liệu gốc `[8, 9]`, mọi lần đọc lại đều cho `[8, 9]` sau các thao tác sửa bên ngoài. | §9.12, tr. 377–379 |

### Bài bổ sung · Mã sách bất biến

[`Book`](Book.java) giữ `id` trong trường `private final` và `title` trong trường `private`. Hàm dựng áp dụng `trim()` trước khi lưu cả hai giá trị, giữ nguyên khoảng trắng bên trong tiêu đề và ném `IllegalArgumentException` nếu một giá trị là `null` hoặc chỉ chứa khoảng trắng. Đọc hai giá trị qua `getId()` và `getTitle()`. Mã sách được gán một lần trong hàm dựng.

Hàm dựng `Book(id, title, isbn, copies)` áp dụng `trim()` cho ISBN và ném `IllegalArgumentException` nếu ISBN là `null`, trống sau khi cắt hoặc nếu `copies` âm. Số bản bằng `0` là hợp lệ. Hàm dựng hai đối số tạo bản ghi cơ bản có `0` bản và `getIsbn()` trả về `null`.

Setter gán trực tiếp `this.title = title` sẽ cho phép `setTitle(" ")` thay tiêu đề hợp lệ bằng khoảng trắng. Setter dùng cùng hàm kiểm tra với hàm dựng trước khi gán. Khi kiểm tra ném `IllegalArgumentException`, tiêu đề cũ được giữ. [Ví dụ thứ Sáu](../friday/BookInvariantDemo.java)

## 10. Mini project · Quản lý mượn thiết bị phòng lab

**Bổ sung · Đề dự án biên soạn**. Tạo ứng dụng dòng lệnh (console application) cho phép thêm thiết bị, mượn, trả, xem trạng thái và xem biên nhận gần nhất. Dùng mảng sức chứa cố định để luyện tạo đối tượng cho từng ô, theo dõi tham chiếu và duyệt phần đã dùng. Mỗi thiết bị có một mã duy nhất. Có thể dùng `Date` để thực hành bản sao phòng vệ.

| Thành phần | Trách nhiệm |
|---|---|
| `Equipment` | Giữ mã, tên, trạng thái đang mượn và biên nhận gần nhất. Trường để `private`. Phương thức `borrow` và `returnItem` kiểm tra chuyển trạng thái. Dùng bộ đếm `static` cho số đối tượng thiết bị đã tạo thành công. |
| `LoanReceipt` | Biên nhận bất biến chứa mã thiết bị, mã người mượn và thời điểm mượn. Giữ trường `private final` và sao chép `Date` khi nhận hoặc trả ra. |
| `LabInventory` | Sở hữu `Equipment[]` và số ô đã dùng. Thêm sau khi kiểm tra mã trùng và sức chứa. Tìm theo mã bằng duyệt tuyến tính (linear scan), rồi chuyển yêu cầu mượn hoặc trả đến đối tượng tìm được. |
| `LabApp` | Đọc thao tác, gọi `LabInventory` và in kết quả. Không sửa trường dữ liệu trực tiếp. |

### Trình tự thực hiện

1. Vẽ UML cho bốn lớp. Trong `LabInventory`, viết hàm dựng không đối số gọi `this(10)` và hàm dựng nhận sức chứa dương.
2. Cài đặt thêm và tìm thiết bị. Duyệt từ ô 0 đến ngay trước số ô đã dùng. Phương thức thêm tự tạo `Equipment` sau khi kiểm tra thành công để thao tác bị từ chối không làm tăng bộ đếm.
3. Cài đặt mượn và trả. Khi mượn, thiết bị phải đang sẵn sàng rồi mới tạo biên nhận và đổi trạng thái. Khi trả, thiết bị phải đang được mượn. Giữ biên nhận gần nhất để tra cứu sau khi trả.
4. Viết `main` và chạy các ca kiểm tra. Dùng một thời điểm cố định khi xác minh nội dung biên nhận, chẳng hạn `new Date(1_000L)`.

| Ca kiểm tra | Kết quả cần đạt |
|---|---|
| Kho sức chứa 2, thêm `CAM01`, thêm lại `CAM01`, rồi thêm `MIC01` và `TRI01`. | Thêm thành công `CAM01` và `MIC01`. Hai lần từ chối giữ nguyên danh sách. Bộ đếm bằng 2 trong một lần chạy mới. |
| Mượn `CAM01`, mượn lại, trả, rồi trả thêm lần nữa. | Lần mượn đầu và lần trả đầu thành công. Hai lần còn lại bị từ chối. Trạng thái cuối là sẵn sàng, biên nhận gần nhất vẫn tra được. |
| Mượn một mã chưa có trong kho. | Thông báo không tìm thấy. Kho và các thiết bị giữ nguyên trạng thái. |
| Sửa `Date` đầu vào và `Date` do getter của biên nhận trả về. | Khi đọc lại biên nhận, `getTime()` vẫn bằng `1000`. |

**Sản phẩm hoàn thành** · Sơ đồ UML, mã Java của bốn lớp và kết quả chạy bốn ca kiểm tra. Đối chiếu cách chia lớp với `TV` và `TestTV` (§9.3, Listing 9.3–9.4, tr. 351–353), mảng với `TotalArea` (§9.11, tr. 375–377) và cách giữ trạng thái biên nhận với §9.12, tr. 377–379.

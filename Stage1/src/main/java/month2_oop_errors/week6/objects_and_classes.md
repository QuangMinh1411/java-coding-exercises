# Tóm tắt Chương 9: Đối tượng và Lớp (`Objects and Classes`)

> **Thông tin tài liệu nguồn & Tính toàn vẹn dữ liệu (`Source Integrity Note`):**
> * **Tài liệu:** *Introduction to Java Programming and Data Structures, Comprehensive Version*, 12th Edition, Global Edition (Y. Daniel Liang) – Chương 9: *Objects and Classes* (Mục lục tr. 14, VideoNotes tr. 20, Nội dung từ tr. 345 đến tr. 388).
> * **Minh bạch về các phần bị khuyết/không hiển thị đầy đủ trong bản trích xuất nguồn:**
>   1. **Hình ảnh/Sơ đồ đồ họa:** Các hình vẽ minh họa gồm *Figure 9.1* (giao diện GUI, tr. 346), *Figure 9.4* (ký hiệu UML, tr. 348), *Figure 9.7, 9.8, 9.9* (biến nguyên thủy và biến tham chiếu trong bộ nhớ, tr. 356–357) chỉ giữ lại nhãn văn bản trong bản trích xuất. Các sơ đồ trong tài liệu này được tái dựng bằng ký tự ASCII dựa trên đúng nhãn văn bản và mô tả của giáo trình.
>   2. **Mã nguồn & văn bản bị cắt bớt:** Bản trích xuất nguồn giữ nguyên vẹn phần mục tiêu (tr. 345), phần giới thiệu (§9.1, tr. 346), ký hiệu UML (`Figure 9.4`, tr. 348), đoạn cuối `TV.java` (dòng 30–46, tr. 351), cảnh báo `NullPointerException` và so sánh biến nguyên thủy/tham chiếu (§9.5.3, tr. 356–357), constructor `private Math()` (tr. 363), lý do đóng gói dữ liệu (§9.9, tr. 368), và bài tập hệ phương trình tuyến tính (tr. 388). Phần mã nguồn đầy đủ của các chương trình mẫu khác (*TestCircle.java*, *CircleWithPrivateDataFields.java*, v.v.) và các mục *CheckPoint* không xuất hiện trọn vẹn trong bản trích xuất. Mọi đoạn mã hoàn chỉnh được biên soạn để phục vụ học tập đều được đánh dấu rõ là **\[Kiến thức bổ sung\]**.

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Mục tiêu học tập (`Learning Objectives`)
**\[Nội dung giáo trình – Chapter 9 Objectives, tr. 345\]**

Sau khi hoàn thành Chương 9, sinh viên cần đạt được các mục tiêu sau:
1. Sử dụng ký hiệu đồ họa UML (`UML graphical notation`) để mô tả lớp và đối tượng ($\S 9.2$).
2. Minh họa cách định nghĩa lớp (`classes`) và tạo đối tượng (`objects`) ($\S 9.3$).
3. Tạo đối tượng thông qua hàm khởi tạo (`constructors`) ($\S 9.4$).
4. Khai báo biến tham chiếu (`reference variable`) sử dụng kiểu tham chiếu (`reference type`) và truy cập đối tượng thông qua biến tham chiếu ($\S 9.5$).
5. Truy cập dữ liệu và phương thức của đối tượng bằng toán tử truy cập thành viên (`.`) (`object member access operator`) ($\S 9.5.1$).
6. Định nghĩa các trường dữ liệu (`data fields`) có kiểu tham chiếu và gán giá trị mặc định cho các trường dữ liệu của đối tượng ($\S 9.5.2$).
7. Phân biệt rõ ràng giữa biến tham chiếu đối tượng (`object reference variables`) và biến kiểu dữ liệu nguyên thủy (`primitive-data-type variables`) ($\S 9.5.3$).
8. Sử dụng các lớp có sẵn trong thư viện Java: `Date`, `Random`, và `Point2D` ($\S 9.6$).
9. Phân biệt biến, hằng và phương thức thực thể (`instance`) với tĩnh (`static`) ($\S 9.7$).
10. Định nghĩa trường dữ liệu `private` kèm các phương thức `getter` và `setter` phù hợp ($\S 9.8$).
11. Đóng gói trường dữ liệu (`encapsulate data fields`) để lớp dễ bảo trì và an toàn ($\S 9.9$).
12. Xây dựng phương thức có đối số là đối tượng và phân biệt truyền tham số kiểu nguyên thủy với kiểu đối tượng ($\S 9.10$).
13. Lưu trữ và xử lý mảng các đối tượng (`array of objects`) ($\S 9.11$).
14. Tạo đối tượng bất biến (`immutable objects`) từ lớp bất biến (`immutable classes`) để bảo vệ nội dung đối tượng ($\S 9.12$).
15. Xác định phạm vi của biến (`scope of variables`) trong ngữ cảnh của một lớp ($\S 9.13$).
16. Sử dụng từ khóa `this` để tham chiếu đến chính đối tượng đang gọi ($\S 9.14$).

### 1.2. Kiến thức tiên quyết (`Prerequisites`)
**\[Nội dung giáo trình – Part I: Fundamentals of Programming, tr. 13 & Mục 9.1, tr. 346\]**

* **Chương 1–6:** Nắm vững kiểu dữ liệu nguyên thủy (`primitive data types`), biến, hằng, câu lệnh rẽ nhánh (`selections`), vòng lặp (`loops`), và phương thức (`methods`).
* **Chương 7–8:** Hiểu cách khai báo, khởi tạo và duyệt mảng một chiều (`single-dimensional arrays`) và mảng nhiều chiều (`multidimensional arrays`).
* **Tư duy nền tảng (§9.1, tr. 346):** Lập trình hướng đối tượng (`OOP`) giúp giải quyết các bài toán phát triển phần mềm quy mô lớn và giao diện đồ họa người dùng (`GUI`), nơi các kỹ thuật lập trình thủ tục thuần túy trước đó không còn đủ khả năng quản lý độ phức tạp.

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

| Thuật ngữ (Tiếng Việt & Tiếng Anh) | Định nghĩa chính xác | Trích dẫn nguồn |
| :--- | :--- | :--- |
| **Lập trình hướng đối tượng (`Object-Oriented Programming – OOP`)** | Công nghệ lập trình tập trung vào việc phát triển phần mềm có thể tái sử dụng (`reusable software`) thông qua các đối tượng và lớp. | §9.1, tr. 346 |
| **Lớp (`class`) & Đối tượng (`object`)** | `Class` là bản thiết kế/định nghĩa cho các đối tượng; `object` là một thể hiện cụ thể được tạo ra từ lớp đó. | §9.3, tr. 348 |
| **Trường dữ liệu (`data fields`)** | Các biến được khai báo bên trong lớp dùng để biểu diễn trạng thái (`state`) của đối tượng. | §9.2, *Figure 9.4*, tr. 348; Index tr. 1220 |
| **Hàm khởi tạo (`constructor`)** | Phương thức đặc biệt cùng tên với lớp, không có kiểu trả về (`return value type`), được gọi tự động khi tạo đối tượng mới bằng toán tử `new`. | §9.4, tr. 353; Index tr. 1235 |
| **Biến tham chiếu (`reference variable`) & Kiểu tham chiếu (`reference type`)** | Lớp đóng vai trò là `reference type`. Biến khai báo theo kiểu lớp là `reference variable`, giá trị lưu bên trong nó là **địa chỉ tham chiếu** tới vị trí lưu trữ thực sự của đối tượng trong bộ nhớ. | §9.5.3, tr. 356–357 |
| **Biến/Phương thức tĩnh (`static variable` / `static method`)** | Thành viên thuộc về **chính lớp** (`class`), được chia sẻ chung giữa tất cả các đối tượng của lớp đó và có thể gọi trực tiếp qua tên lớp. | §9.7, tr. 361–363; Index tr. 1237 |
| **Đóng gói trường dữ liệu (`data field encapsulation`)** | Kỹ thuật khai báo các trường dữ liệu ở mức `private` và cung cấp các phương thức `public` (`getter`/`setter`) để kiểm soát truy cập, ngăn dữ liệu bị sửa đổi tùy tiện và giúp lớp dễ bảo trì. | §9.9, tr. 368–371 |
| **Phương thức `getter` / `setter` (`accessor` / `mutator`)** | `Getter` trả về giá trị của trường dữ liệu `private`; `setter` cập nhật giá trị của trường dữ liệu `private` (thường kèm kiểm tra tính hợp lệ). | §9.8–9.9, tr. 368–370; Index tr. 1236 |
| **Đối tượng bất biến (`immutable object`)** | Đối tượng mà nội dung trạng thái của nó **không thể thay đổi** sau khi được khởi tạo. | §9.12, tr. 377 |
| **Tham chiếu `this` (`this reference`)** | Từ khóa bên trong lớp dùng để tham chiếu đến **chính đối tượng đang gọi** (`calling object`). | §9.14, tr. 380–382 |

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Nguyên lý lưu trữ và gán biến: Nguyên thủy (`Primitive`) vs. Tham chiếu (`Reference`)
**\[Nội dung giáo trình – §9.5.3, tr. 356–357, *Figures 9.7–9.9*\]**

1. **Khi khai báo và khởi tạo:**
   * Với biến nguyên thủy (`int i = 1;`), ô nhớ của `i` chứa trực tiếp giá trị số `1`.
   * Với biến tham chiếu (`Circle c = new Circle();`), ô nhớ của `c` chứa **tham chiếu** trỏ tới vùng nhớ lưu đối tượng `Circle` (chứa `radius = 1`).
2. **Khi thực hiện phép gán (`i = j;` vs. `c1 = c2;`):**
   * **Kiểu nguyên thủy (`i = j;`):** Giá trị thực của `j` (ví dụ `2`) được **sao chép** sang `i`. Hai biến hoàn toàn độc lập nhau.
   * **Kiểu tham chiếu (`c1 = c2;`):** **Địa chỉ tham chiếu** của `c2` được sao chép sang `c1`. Sau phép gán, cả `c1` và `c2` đều **cùng trỏ tới một đối tượng duy nhất** trong bộ nhớ (đối tượng cũ mà `c1` từng trỏ tới trở thành rác — *garbage* — và sẽ được JVM thu hồi).

### 3.2. Nguyên lý bảo vệ trạng thái trong đóng gói dữ liệu (`Encapsulation`)
**\[Nội dung giáo trình – §9.3, tr. 351 & §9.9, tr. 368\]**

Như đoạn mã `TV.java` (dòng 30–46, tr. 351) thể hiện:
1. Mọi thao tác thay đổi trạng thái (như `channelDown()`, `volumeUp()`, `volumeDown()`) đều **kiểm tra điều kiện trước khi cập nhật**:
   * TV phải đang bật (`on == true`).
   * Giá trị phải nằm trong miền hợp lệ (ví dụ: `channel > 1` trước khi giảm; `volumeLevel < 7` trước khi tăng; `volumeLevel > 1` trước khi giảm).
2. Khi trường dữ liệu được đặt là `private` (§9.9, tr. 368), mã nguồn bên ngoài không thể gán trực tiếp các giá trị vô lý (như `c1.radius = -5` hoặc `Circle.numberOfObjects = 10`).

### 3.3. Nguyên lý từ khóa `private` trên Constructor
**\[Nội dung giáo trình – §9.7, tr. 363\]**

Một lớp tiện ích chỉ chứa các phương thức và hằng số `static` (như lớp `Math`) có thể khai báo constructor ở mức **`private`** (`private Math() {}`). Điều này ngăn chặn hoàn toàn người dùng tạo đối tượng không cần thiết từ lớp đó bằng toán tử `new`.

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Ký hiệu UML cho Lớp và Đối tượng (Tái dựng từ *Figure 9.4*, tr. 348)
**\[Nội dung giáo trình – §9.2, tr. 348\]**

Quy ước biểu diễn phương thức trong UML: `methodName(parameterName: parameterType): returnType`.

```text
+------------------------------------------+
|                 Circle                   |  <-- Class name
+------------------------------------------+
| radius: double                           |  <-- Data fields
+------------------------------------------+
| Circle()                                 |  <-- Constructors
| Circle(newRadius: double)                |      and methods
| getArea(): double                        |
| getPerimeter(): double                   |
| setRadius(newRadius: double): void       |
+------------------------------------------+

   [UML notation for objects]
+-----------------+   +------------------+   +-------------------+
| circle1: Circle |   | circle2: Circle  |   |  circle3: Circle  |
+-----------------+   +------------------+   +-------------------+
| radius = 1      |   | radius = 25      |   | radius = 125      |
+-----------------+   +------------------+   +-------------------+
```

### 4.2. Sơ đồ bộ nhớ khi gán biến tham chiếu `c1 = c2` (Tái dựng từ *Figures 9.7–9.9*, tr. 356–357)
**\[Nội dung giáo trình – §9.5.3, tr. 356–357\]**

```text
[Trước khi gán: c1 = c2;]               [Sau khi gán: c1 = c2;]
  c1 ---> [c1: Circle | radius = 5]       c1 --\    [c1 cũ: radius = 5] (không còn tham chiếu)
  c2 ---> [c2: Circle | radius = 9]             \
                                          c2 -----> [c2: Circle | radius = 9]
```

### 4.3. Bảng tổng hợp các Bổ từ truy cập (`Visibility Modifiers` – Mục 9.8, tr. 366–368)
**\[Nội dung giáo trình – §9.8, tr. 366–368 & §11.14, tr. 464–466\]**

| Modifier | Trong cùng lớp (`class`) | Trong cùng gói (`package`) | Lớp con (`subclass`) ở gói khác | Mọi nơi (`world`) |
| :--- | :---: | :---: | :---: | :---: |
| **`public`** | Có | Có | Có | Có |
| **`protected`** | Có | Có | Có | Không |
| *(Mặc định / package-private)* | Có | Có | Không | Không |
| **`private`** | Có | Không | Không | Không |

### 4.4. Các lớp thư viện chuẩn được giới thiệu trong Chương 9 (§9.6, tr. 358–361)
* **`java.util.Date` (tr. 358):** Biểu diễn một thời điểm cụ thể (tính bằng mili-giây kể từ 00:00:00 GMT ngày 01/01/1970).
* **`java.util.Random` (tr. 359):** Sinh các số giả ngẫu nhiên có thể tái lập bằng hạt giống (`seed`).
* **`javafx.geometry.Point2D` (tr. 345):** Biểu diễn một điểm tọa độ $(x, y)$ trong không gian hai chiều.

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### 5.1. Đoạn mã trích trực tiếp từ giáo trình: `TV.java` (dòng 30–46)
**\[Nội dung giáo trình – §9.3, tr. 351\]**

```java
    public void channelDown() {
        if (on && channel > 1)
            channel--;
    }

    public void volumeUp() {
        if (on && volumeLevel < 7)
            volumeLevel++;
    }

    public void volumeDown() {
        if (on && volumeLevel > 1)
            volumeLevel--;
    }
}
```
* **Giải thích từng phần:**
  * Các phương thức đều khai báo `public` để lớp khác (như `TestTV`) có thể gọi được.
  * Trước khi giảm kênh hoặc tăng/giảm âm lượng, chương trình kiểm tra đồng thời TV đang bật (`on`) và giá trị hiện tại nằm trong giới hạn hợp lệ (`channel > 1`, `volumeLevel < 7`, `volumeLevel > 1`).

### 5.2. Ví dụ code hoàn chỉnh minh họa Đóng gói dữ liệu & Thành viên `static`
**\[Kiến thức bổ sung – Biên soạn hoàn chỉnh theo cấu trúc `CircleWithPrivateDataFields` & `Circle` ở §9.7–9.9, tr. 362–370\]**

```java
public class Circle {
    // Trường dữ liệu private (đóng gói)
    private double radius = 1.0;

    // Trường tĩnh static dùng chung cho mọi đối tượng Circle
    private static int numberOfObjects = 0;

    /** Constructor mặc định */
    public Circle() {
        numberOfObjects++;
    }

    /** Constructor có tham số (dùng từ khóa this) */
    public Circle(double radius) {
        this.radius = (radius >= 0) ? radius : 0;
        numberOfObjects++;
    }

    /** Getter cho radius */
    public double getRadius() {
        return radius;
    }

    /** Setter cho radius kèm kiểm tra hợp lệ */
    public void setRadius(double radius) {
        this.radius = (radius >= 0) ? radius : 0;
    }

    /** Getter tĩnh cho numberOfObjects */
    public static int getNumberOfObjects() {
        return numberOfObjects;
    }

    /** Tính diện tích hình tròn */
    public double getArea() {
        return radius * radius * Math.PI;
    }

    public static void main(String[] args) {
        Circle c1 = new Circle(5.0);
        Circle c2 = new Circle();
        c2.setRadius(10.0);

        System.out.printf("c1 radius = %.1f, area = %.2f%n", c1.getRadius(), c1.getArea());
        System.out.printf("c2 radius = %.1f, area = %.2f%n", c2.getRadius(), c2.getArea());
        System.out.println("Total Circle objects created: " + Circle.getNumberOfObjects());
    }
}
```
* **Giải thích từng phần:**
  * `private double radius` ngăn truy cập trực tiếp từ bên ngoài; mọi sửa đổi đi qua `setRadius()` để đảm bảo bán kính không âm.
  * `private static int numberOfObjects` đếm tổng số đối tượng `Circle` đã được khởi tạo; mỗi lần gọi constructor đều tăng biến này lên $1$.
  * `this.radius = ...` phân biệt rõ trường dữ liệu `radius` của đối tượng hiện tại với tham số cục bộ `radius` trùng tên (§9.14).
* **Kết quả mong đợi:**
  ```text
  c1 radius = 5.0, area = 78.54
  c2 radius = 10.0, area = 314.16
  Total Circle objects created: 2
  ```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Lỗi `NullPointerException` khi gọi phương thức trên biến tham chiếu `null` (§9.5.2 *Caution*, tr. 356):**
   * *Nguyên nhân:* Khai báo biến tham chiếu (ví dụ `String y;` hoặc trường dữ liệu kiểu tham chiếu mặc định là `null`) nhưng chưa gán đối tượng thực sự trước khi gọi phương thức qua toán tử `.`.
   * *Cách tránh:* Luôn khởi tạo đối tượng bằng `new` hoặc kiểm tra `if (obj != null)` trước khi gọi phương thức của đối tượng.
2. **Truy cập trực tiếp trường dữ liệu `public` thay vì đóng gói `private` (§9.9, tr. 368):**
   * *Nguyên nhân:* Để `radius` hoặc `numberOfObjects` ở mức mặc định/`public` khiến bên ngoài có thể gán giá trị sai logic (như `Circle.numberOfObjects = 10`).
   * *Cách tránh:* Đặt tất cả trường dữ liệu ở mức `private` và chỉ mở quyền truy cập qua `getter`/`setter`.
3. **Nhầm lẫn giữa phép gán hai biến tham chiếu và sao chép đối tượng (§9.5.3, tr. 357):**
   * *Nguyên nhân:* Nghĩ rằng `c1 = c2;` tạo ra một bản sao độc lập của đối tượng `c2`.
   * *Cách tránh:* Hiểu rõ `c1 = c2;` chỉ sao chép địa chỉ tham chiếu; mọi thay đổi qua `c1` đều ảnh hưởng trực tiếp đến đối tượng mà `c2` đang trỏ tới.
4. **Đặt kiểu trả về (kể cả `void`) cho constructor (§9.4, tr. 353):**
   * *Nguyên nhân:* Viết `public void Circle()` thay vì `public Circle()`. Khi có `void`, Java xem đó là một phương thức bình thường chứ không phải constructor.
   * *Cách tránh:* Constructor tuyệt đối không khai báo kiểu trả về.
5. **Gọi biến/phương thức `instance` từ ngữ cảnh `static` (§9.7, tr. 362–363):**
   * *Nguyên nhân:* Trong `main` (là phương thức `static`), gọi trực tiếp một biến hoặc phương thức không phải `static` mà không thông qua đối tượng.
   * *Cách tránh:* Tạo một đối tượng của lớp trước rồi gọi qua tham chiếu đối tượng (`obj.method()`), hoặc chuyển thành viên đó sang `static` nếu nó không phụ thuộc trạng thái riêng của từng đối tượng.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. So sánh Biến kiểu nguyên thủy (`Primitive`) và Biến tham chiếu (`Reference`)
**\[Nội dung giáo trình – §9.5.3, tr. 356–357\]**

| Tiêu chí | Biến kiểu nguyên thủy (`Primitive Type`) | Biến tham chiếu (`Reference Type`) |
| :--- | :--- | :--- |
| **Giá trị lưu giữ** | Lưu trực tiếp giá trị dữ liệu (VD: `1`, `3.14`, `'a'`). | Lưu địa chỉ tham chiếu tới vùng nhớ chứa đối tượng. |
| **Ý nghĩa phép gán `a = b`** | Sao chép **giá trị** của `b` sang `a` (hai vùng nhớ độc lập). | Sao chép **tham chiếu** của `b` sang `a` (cùng trỏ tới 1 đối tượng). |
| **Giá trị mặc định (nếu là data field)** | `0` (số), `false` (boolean), `'\u0000'` (char). | `null`. |

### 7.2. So sánh Thành viên `instance` và Thành viên `static`
**\[Nội dung giáo trình – §9.7, tr. 361–366\]**

| Tiêu chí | Thành viên `instance` | Thành viên `static` (`class`) |
| :--- | :--- | :--- |
| **Phạm vi sở hữu** | Thuộc về **từng đối tượng** riêng biệt. | Thuộc về **chính lớp** (`class`), dùng chung cho mọi đối tượng. |
| **Cách truy cập** | Bắt buộc qua biến tham chiếu đối tượng (`c1.getArea()`). | Gọi trực tiếp qua tên lớp (`Circle.getNumberOfObjects()`). |
| **Khi nào sử dụng?** | Khi dữ liệu/hành vi phụ thuộc vào trạng thái riêng của đối tượng. | Khi dữ liệu/hành vi dùng chung toàn lớp hoặc là hàm tiện ích độc lập. |

---

## 8. 10 câu hỏi ôn tập kèm đáp án

1. **Câu 1 (§9.1, tr. 346):** Lợi ích cốt lõi của lập trình hướng đối tượng (`OOP`) là gì?
   * **Đáp án:** Giúp phát triển phần mềm có thể tái sử dụng (`reusable software`), phù hợp để xây dựng các hệ thống phần mềm quy mô lớn và giao diện đồ họa người dùng (`GUI`).
2. **Câu 2 (§9.2, tr. 348):** Trong ký hiệu UML cho lớp, phương thức được biểu diễn theo cú pháp nào?
   * **Đáp án:** `methodName(parameterName: parameterType): returnType`.
3. **Câu 3 (§9.3, tr. 348):** Phân biệt mối quan hệ giữa `class` và `object`.
   * **Đáp án:** `Class` là bản định nghĩa/khuôn mẫu mô tả cấu trúc và hành vi; `object` là một thực thể cụ thể được tạo ra từ `class`.
4. **Câu 4 (§9.4, tr. 353):** Constructor có đặc điểm gì khác với phương thức thông thường?
   * **Đáp án:** Tên trùng chính xác với tên lớp, không có kiểu trả về (kể cả `void`), và được gọi tự động qua toán tử `new` khi tạo đối tượng.
5. **Câu 5 (§9.5.2, tr. 356):** Khi nào lỗi `NullPointerException` xảy ra?
   * **Đáp án:** Xảy ra tại thời điểm chạy (*runtime*) khi chương trình gọi phương thức hoặc truy cập trường dữ liệu thông qua một biến tham chiếu đang mang giá trị `null`.
6. **Câu 6 (§9.5.3, tr. 357):** Sau hai câu lệnh `Circle c1 = new Circle(5); Circle c2 = new Circle(9); c1 = c2;`, bán kính của `c1` là bao nhiêu?
   * **Đáp án:** Bằng `9`, vì `c1 = c2;` sao chép tham chiếu của `c2` vào `c1` nên cả hai cùng trỏ tới đối tượng có `radius = 9`.
7. **Câu 7 (§9.7, tr. 363):** Tại sao lớp `Math` lại định nghĩa constructor `private Math() {}`?
   * **Đáp án:** Vì toàn bộ phương thức và hằng số trong `Math` đều là `static`; việc đặt constructor là `private` giúp ngăn người dùng tạo các thể hiện (`instance`) không cần thiết từ lớp `Math`.
8. **Câu 8 (§9.9, tr. 368):** Nêu hai lý do chính khiến ta nên khai báo trường dữ liệu ở mức `private` (đóng gói dữ liệu).
   * **Đáp án:** (1) Bảo vệ dữ liệu khỏi bị sửa đổi tùy tiện từ bên ngoài (ví dụ tránh gán `Circle.numberOfObjects = 10`); (2) Làm cho lớp dễ bảo trì hơn.
9. **Câu 9 (§9.12, tr. 377):** Thế nào là một đối tượng bất biến (`immutable object`)?
   * **Đáp án:** Là đối tượng mà nội dung các trường dữ liệu của nó không thể bị thay đổi sau khi đối tượng được khởi tạo.
10. **Câu 10 (§9.14, tr. 380):** Từ khóa `this` trong Java dùng để làm gì?
    * **Đáp án:** Tham chiếu đến chính đối tượng đang gọi phương thức hoặc constructor hiện tại (thường dùng khi tham số trùng tên với trường dữ liệu hoặc gọi constructor khác trong cùng lớp).

---

## 9. 5 bài tập thực hành tăng dần độ khó

1. **Bài 1 (Dễ – Lớp `Rectangle` cơ bản):** Thiết kế lớp `Rectangle` gồm hai trường `width`, `height` (mặc định `1.0`), constructor không tham số, constructor hai tham số, và hai phương thức `getArea()`, `getPerimeter()`.
2. **Bài 2 (Trung bình – Lớp `Fan` – VideoNote tr. 20, tr. 386):** Thiết kế lớp `Fan` với 3 hằng số tốc độ `SLOW = 1`, `MEDIUM = 2`, `FAST = 3`, các trường `private` (`speed`, `on`, `radius`, `color`), đầy đủ `getter`/`setter`, và phương thức `toString()` mô tả trạng thái quạt.
3. **Bài 3 (Khá – Lớp `Account`):** Thiết kế lớp tài khoản ngân hàng gồm `id`, `balance`, `annualInterestRate`, `dateCreated` (`java.util.Date`), các phương thức `getMonthlyInterestRate()`, `withdraw(double amount)`, và `deposit(double amount)` có kiểm tra số dư hợp lệ.
4. **Bài 4 (Nâng cao – Hệ phương trình tuyến tính `LinearEquation` – tr. 387–388):** Thiết kế lớp `LinearEquation` giải hệ:
   $$ax + by = e, \quad cx + dy = f$$
   với 6 trường `private` (`a, b, c, d, e, f`), constructor 6 tham số, 6 getter, phương thức `isSolvable()` trả về `true` nếu $ad - bc \neq 0$, cùng `getX()` và `getY()`.
5. **Bài 5 (Thử thách – Mảng đối tượng & Sắp xếp):** Tạo một mảng gồm 5 đối tượng `Circle` có bán kính ngẫu nhiên, hiển thị diện tích từng hình, tìm hình có diện tích lớn nhất và tính tổng diện tích toàn bộ mảng.

---

## 10. Một mini project áp dụng kiến thức của chương

**\[Kiến thức bổ sung – Dự án tổng hợp kiến thức Chương 9\]**

### Tên dự án: Hệ thống Quản lý Tài khoản Ngân hàng Mini (`Simple Bank Account Manager`)

#### Mô tả
Ứng dụng quản lý một mảng gồm 3 tài khoản ngân hàng (`Account[]`), áp dụng đầy đủ: đóng gói dữ liệu (`private` + `getter`/`setter`), biến `static` đếm tổng số tài khoản, từ khóa `this`, lớp `java.util.Date` lưu thời điểm tạo tài khoản, và truyền mảng đối tượng vào phương thức.

#### Mã nguồn mẫu hoàn chỉnh
```java
import java.util.Date;
import java.util.Scanner;

class BankAccount {
    private final int id;
    private double balance;
    private final Date dateCreated;
    private static int totalAccounts = 0;

    public BankAccount(int id, double initialBalance) {
        this.id = id;
        this.balance = Math.max(initialBalance, 0);
        this.dateCreated = new Date();
        totalAccounts++;
    }

    public int getId() { return id; }
    public double getBalance() { return balance; }
    public Date getDateCreated() { return dateCreated; }
    public static int getTotalAccounts() { return totalAccounts; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Nap %.2f thanh cong. So du moi: %.2f%n", amount, balance);
        } else {
            System.out.println("So tien nap phai lon hon 0!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("Rut %.2f thanh cong. So du moi: %.2f%n", amount, balance);
        } else {
            System.out.println("So du khong du hoac so tien khong hop le!");
        }
    }
}

public class BankManagerApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BankAccount[] accounts = {
            new BankAccount(101, 500.0),
            new BankAccount(102, 1200.0),
            new BankAccount(103, 300.0)
        };

        System.out.println("Tong so tai khoan da khoi tao: " + BankAccount.getTotalAccounts());
        displaySummary(accounts);

        System.out.print("\nNhap ID tai khoan can giao dich (101-103): ");
        int targetId = input.nextInt();
        BankAccount selected = findAccount(accounts, targetId);

        if (selected == null) {
            System.out.println("Khong tim thay tai khoan!");
        } else {
            System.out.print("Chon 1 (Nap tien) hoac 2 (Rut tien): ");
            int op = input.nextInt();
            System.out.print("Nhap so tien: ");
            double amount = input.nextDouble();
            if (op == 1) selected.deposit(amount);
            else if (op == 2) selected.withdraw(amount);
        }

        input.close();
    }

    public static BankAccount findAccount(BankAccount[] list, int id) {
        for (BankAccount acc : list) {
            if (acc != null && acc.getId() == id) return acc;
        }
        return null;
    }

    public static void displaySummary(BankAccount[] list) {
        System.out.println("\n--- DANH SACH TAI KHOAN ---");
        for (BankAccount acc : list) {
            System.out.printf("ID: %d | So du: %.2f | Ngay tao: %s%n",
                acc.getId(), acc.getBalance(), acc.getDateCreated());
        }
    }
}
```
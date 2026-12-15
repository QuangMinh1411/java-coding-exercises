# Ghi Chú Học Thuật: Interface `java.util.List<E>` (Java SE 21 & JDK 21)

**Nguồn tham khảo chính thức:** [List (Java SE 21 & JDK 21) - Oracle Documentation](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html)  
**Module:** `java.base` | **Package:** `java.util` | **Phiên bản ra mắt:** JDK 1.2 (Cập nhật lớn gần nhất: Java 21 với `SequencedCollection`)

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Mục tiêu học tập
Sau khi hoàn thành tài liệu này, sinh viên và kỹ sư phần mềm có thể:
1. **Hiểu rõ bản chất và vị trí** của `java.util.List<E>` trong hệ thống phân cấp Java Collections Framework (đặc biệt là sự kế thừa từ `SequencedCollection<E>` trong Java 21).
2. **Phân tích được hợp đồng hành vi (behavioral contract)** của các phương thức cốt lõi: truy xuất theo chỉ mục, tìm kiếm, duyệt phần tử, và các thao tác hai đầu (`addFirst`, `getLast`, `reversed`).
3. **Vận dụng thành thạo** các phương thức tạo danh sách bất biến (`List.of()`, `List.copyOf()`) và hiểu rõ tính chất *value-based* của chúng.
4. **Đánh giá hiệu năng thuật toán** giữa các lớp triển khai phổ biến (`ArrayList`, `LinkedList`, `CopyOnWriteArrayList`) để lựa chọn cấu trúc dữ liệu tối ưu cho từng bài toán thực tế.
5. **Nhận diện và phòng tránh** các lỗi kinh điển như `UnsupportedOperationException`, `ConcurrentModificationException`, `NullPointerException`, và các bẫy liên quan đến `subList()`.

### 1.2. Kiến thức tiên quyết
* **Lập trình hướng đối tượng (OOP) trong Java:** Khái niệm `interface`, `abstract class`, tính đa hình (polymorphism), phương thức `default` và `static` trong interface (Java 8+).
* **Java Generics:** Hiểu cách sử dụng tham số kiểu `<E>`, ký tự đại diện giới hạn trên (`<? extends E>`), và lý do tại sao kiểu nguyên thủy (`int`, `double`) không dùng trực tiếp được.
* **Cấu trúc dữ liệu cơ bản:** Mảng tĩnh (Array), danh sách liên kết (Linked List), độ phức tạp thuật toán Big-O ($O(1)$, $O(n)$, $O(n \log n)$).
* **Xử lý ngoại lệ (Exception Handling):** Phân biệt Checked Exception và Unchecked Exception (`RuntimeException`).

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

| Khái niệm | Định nghĩa chính xác theo đặc tả Java SE 21 |
| :--- | :--- |
| **`List<E>`** | Một **tập hợp có thứ tự (ordered collection)** (còn gọi là *sequence*), nơi người dùng có toàn quyền kiểm soát vị trí chèn của từng phần tử và có thể truy xuất phần tử thông qua chỉ mục số nguyên (bắt đầu từ `0`). |
| **Cho phép trùng lặp & `null`** | Khác với `Set`, `List` thường cho phép các cặp phần tử `e1` và `e2` sao cho `e1.equals(e2)` trả về `true`, và thường cho phép nhiều phần tử `null` (nếu bản thân lớp triển khai cho phép `null`). |
| **`SequencedCollection<E>`** | Superinterface mới được giới thiệu từ **Java 21**, định nghĩa các tập hợp có thứ tự duyệt xác định (encounter order), cung cấp bộ phương thức chuẩn hóa để thao tác ở hai đầu (`addFirst`, `addLast`, `getFirst`, `getLast`, `removeFirst`, `removeLast`) và tạo góc nhìn đảo ngược (`reversed()`). |
| **Optional Operation** | Các phương thức biến đổi dữ liệu (như `add`, `remove`, `set`, `clear`) được đánh dấu là *tùy chọn* trong đặc tả `List`. Nếu một triển khai không hỗ trợ (ví dụ: danh sách bất biến), nó sẽ ném ra `UnsupportedOperationException`. |
| **`ListIterator<E>`** | Một bộ lặp chuyên biệt mở rộng từ `Iterator<E>`, cho phép duyệt **hai chiều** (`next()`, `previous()`), chèn phần tử (`add()`), và thay thế phần tử hiện tại (`set()`) trong quá trình duyệt. |
| **Unmodifiable List** | Các đối tượng `List` được tạo ra từ `List.of(...)` hoặc `List.copyOf(...)`. Chúng không thể thêm, xóa hay thay thế phần tử, **cấm tuyệt đối phần tử `null`**, và có tính chất **value-based**. |
| **Value-based Class/Instance** | Các thực thể không có danh tính (identity) cố định; hai thực thể bằng nhau qua `equals()` được coi là có thể hoán đổi cho nhau. Tuyệt đối **không dùng** cho đồng bộ hóa (`synchronized`) hoặc so sánh tham chiếu (`==`). |
| **Structural Modification** | Bất kỳ thao tác nào làm thay đổi kích thước (`size()`) của `List` hoặc làm xáo trộn cấu trúc khiến các bộ lặp (`Iterator`) đang chạy có thể trả về kết quả sai lệch. |

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Cơ chế truy xuất và quản lý chỉ mục (Zero-based Indexing)
1. **Đánh chỉ mục:** Mọi phần tử trong `List` được ánh xạ với một chỉ mục số nguyên từ `0` đến `size() - 1`.
2. **Kiểm tra biên:** Khi gọi `get(index)`, `set(index, e)`, hoặc `remove(index)`, `List` kiểm tra điều kiện `index < 0 || index >= size()`. Riêng với thao tác chèn `add(index, e)` và `listIterator(index)`, biên trên hợp lệ mở rộng tới `index == size()` (chèn vào cuối danh sách). Nếu vi phạm, hệ thống ném `IndexOutOfBoundsException`.
3. **Dịch chuyển phần tử (Shifting):**
   * Khi gọi `add(index, element)`: Phần tử hiện tại ở vị trí `index` và toàn bộ các phần tử đứng sau nó sẽ bị dịch sang phải (`index + 1`).
   * Khi gọi `remove(index)`: Phần tử tại `index` bị loại bỏ, các phần tử đứng sau bị dịch sang trái (`index - 1`) để lấp đầy khoảng trống.

### 3.2. Nguyên lý hoạt động của `subList(int fromIndex, int toIndex)`
`subList` **không** tạo ra một bản sao độc lập trong bộ nhớ, mà tạo ra một **góc nhìn (view)** được chống lưng (backed) bởi `List` gốc trong khoảng nửa mở `[fromIndex, toIndex)`:
1. **Đồng bộ hai chiều:** Mọi thay đổi phi cấu trúc (như `set()`) hoặc thay đổi cấu trúc thực hiện **thông qua** `subList` đều phản ánh trực tiếp lên `List` gốc và ngược lại (nếu thay đổi phi cấu trúc trên `List` gốc).
2. **Cơ chế phát hiện xung đột (Fail-Fast):** Nếu `List` gốc bị **thay đổi cấu trúc trực tiếp** (không qua `subList`), hành vi của `subList` trở nên không xác định và thường ném ra `ConcurrentModificationException` ở lần truy cập kế tiếp.
3. **Thành ngữ thao tác dải (Range Idiom):** Nhờ cơ chế *view*, ta có thể xóa nhanh một đoạn phần tử bằng lệnh:
   ```java
   list.subList(from, to).clear(); // Xóa trực tiếp đoạn [from, to) trên list gốc!
   ```

### 3.3. Nguyên lý của `reversed()` trong Java 21
1. Khi gọi `List<E> rev = list.reversed();`, phương thức trả về một *view* có thứ tự duyệt đảo ngược.
2. Mọi lệnh gọi nhạy cảm với thứ tự trên `rev` sẽ được ủy quyền (delegate) sang phương thức đối nghịch trên `list` gốc:
   * `rev.getFirst()` $ightarrow$ gọi `list.getLast()`
   * `rev.addFirst(e)` $ightarrow$ gọi `list.addLast(e)`
   * `rev.reversed()` $ightarrow$ trả về chính tham chiếu tới `list` gốc.

### 3.4. Quy tắc khởi tạo và bảo vệ của `List.of()` và `List.copyOf()`
1. **Kiểm tra `null` ngay lập tức:** Nếu bất kỳ phần tử nào truyền vào là `null` (hoặc bản thân collection truyền vào `copyOf` là `null`), phương thức ném `NullPointerException` ngay lúc khởi tạo.
2. **Tối ưu hóa bản sao:** Trong `List.copyOf(coll)`, nếu `coll` vốn đã là một *unmodifiable List*, JVM sẽ trả về chính tham chiếu đó mà không tốn chi phí cấp phát bộ nhớ mới.
3. **Chặn đột biến (Immutability Enforcement):** Mọi phương thức làm thay đổi trạng thái (`add`, `set`, `remove`, `sort`, `replaceAll`) đều ném `UnsupportedOperationException`. Tuy nhiên, đây là *bất biến nông (shallow immutability)*: nếu phần tử bên trong là đối tượng có thể thay đổi trạng thái (mutable object), trạng thái bên trong của phần tử đó vẫn có thể bị sửa đổi.

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### 4.1. Kiến trúc phân cấp của `List<E>` trong Java 21

```mermaid
classDiagram
    direction TB
    class Iterable~E~ {
        <<interface>>
        +iterator() Iterator~E~
        +forEach(Consumer)
        +spliterator() Spliterator~E~
    }
    class Collection~E~ {
        <<interface>>
        +size() int
        +isEmpty() boolean
        +contains(Object) boolean
        +add(E) boolean
        +remove(Object) boolean
        +stream() Stream~E~
    }
    class SequencedCollection~E~ {
        <<interface>>
        +reversed() SequencedCollection~E~
        +addFirst(E) void
        +addLast(E) void
        +getFirst() E
        +getLast() E
        +removeFirst() E
        +removeLast() E
    }
    class List~E~ {
        <<interface>>
        +get(int) E
        +set(int, E) E
        +add(int, E) void
        +remove(int) E
        +indexOf(Object) int
        +lastIndexOf(Object) int
        +listIterator() ListIterator~E~
        +subList(int, int) List~E~
        +sort(Comparator) void
        +replaceAll(UnaryOperator) void
        +reversed() List~E~
        +of(E...) List~E~$
        +copyOf(Collection) List~E~$
    }
    class ArrayList~E~
    class LinkedList~E~
    class CopyOnWriteArrayList~E~
    class Vector~E~
    class Stack~E~

    Iterable~E~ <|-- Collection~E~
    Collection~E~ <|-- SequencedCollection~E~
    SequencedCollection~E~ <|-- List~E~
    List~E~ <|.. ArrayList~E~
    List~E~ <|.. LinkedList~E~
    List~E~ <|.. CopyOnWriteArrayList~E~
    List~E~ <|.. Vector~E~
    Vector~E~ <|-- Stack~E~
```

### 4.2. Thuật toán sắp xếp mặc định: TimSort (`List.sort`)
* **Bản chất:** Thuật toán sắp xếp trộn lặp thích nghi và ổn định (**stable, adaptive, iterative mergesort**), được chuyển thể từ thuật toán TimSort của Tim Peters trong Python.
* **Cơ chế thực thi của `default void sort(Comparator<? super E> c)`:**
  1. Trích xuất toàn bộ phần tử của `List` ra một mảng tạm (`toArray()`). *Lý do:* Tránh thảm họa hiệu năng $O(n^2 \log n)$ nếu sắp xếp trực tiếp tại chỗ trên `LinkedList` vốn có độ phức tạp truy cập `get(i)` là $O(n)$.
  2. Sắp xếp mảng tạm bằng TimSort (tận dụng các chuỗi tăng dần hoặc giảm dần có sẵn gọi là *runs*).
  3. Dùng `ListIterator` duyệt qua `List` và ghi đè lại từng phần tử từ mảng đã sắp xếp (`li.set(...)`).
* **Độ phức tạp:**
  * Trường hợp tốt nhất (mảng gần như đã sắp xếp): $pprox O(n)$ phép so sánh.
  * Trường hợp trung bình & xấu nhất: $O(n \log n)$ phép so sánh.
  * Bộ nhớ phụ trợ: Từ hằng số nhỏ $O(1)$ (mảng gần sắp xếp) đến $n/2$ tham chiếu đối tượng $O(n)$ (mảng ngẫu nhiên).

### 4.3. Thuật toán tính `hashCode()` và `equals()` của `List`
Hai `List` bất kỳ (dù khác lớp triển khai, ví dụ `ArrayList` và `LinkedList`) được coi là bằng nhau (`equals` trả về `true`) khi và chỉ khi đối tượng kia cũng là `List`, cùng `size()`, và mọi cặp phần tử tại cùng chỉ mục thỏa mãn `Objects.equals(e1, e2)`.

Công thức tính `hashCode()` chuẩn bắt buộc cho mọi triển khai của `List`:
```java
int hashCode = 1;
for (E e : list) {
    hashCode = 31 * hashCode + (e == null ? 0 : e.hashCode());
}
```
*(Hệ số nguyên tố `31` giúp phân tán bit tốt và có thể được JVM tối ưu hóa thành phép dịch bit `(i << 5) - i`).*

### 4.4. Luồng xử lý Fail-Fast của `Spliterator` trên `List`

```mermaid
flowchart TD
    A["Gọi list.spliterator()"] --> B{"list instanceof RandomAccess?"}
    B -- "Có (VD: ArrayList)" --> C["Duyệt bằng chỉ mục get(index)"]
    C --> D{"Phát hiện IndexOutOfBounds hoặc modCount thay đổi?"}
    D -- "Có" --> E["Ném ConcurrentModificationException (Fail-Fast)"]
    D -- "Không" --> F["Xử lý phần tử thành công"]
    B -- "Không (VD: LinkedList)" --> G["Khởi tạo Spliterator từ list.iterator()"]
    G --> H["Kế thừa cơ chế Fail-Fast của Iterator"]
```

### 4.5. Bảng phân loại toàn diện các nhóm phương thức trong `List<E>`

| Nhóm chức năng | Các phương thức tiêu biểu | Ghi chú quan trọng về đặc tả & hiệu năng |
| :--- | :--- | :--- |
| **Truy xuất & Biến đổi theo vị trí** | `get(int)`, `set(int, E)`, `add(int, E)`, `remove(int)` | Độ phức tạp $O(1)$ trên `ArrayList` (với `get`/`set`), nhưng $O(n)$ trên `LinkedList`. |
| **Thao tác hai đầu (Java 21)** | `addFirst(E)`, `addLast(E)`, `getFirst()`, `getLast()`, `removeFirst()`, `removeLast()`, `reversed()` | Kế thừa từ `SequencedCollection`. Ném `NoSuchElementException` nếu danh sách rỗng khi gọi `get*`/`remove*`. |
| **Tìm kiếm tuyến tính** | `contains(Object)`, `indexOf(Object)`, `lastIndexOf(Object)` | Thực hiện tìm kiếm tuyến tính $O(n)$ dựa trên `Objects.equals()`. Cần cân nhắc dùng `Set` nếu tra cứu thường xuyên. |
| **Thao tác hàng loạt (Bulk)** | `addAll(...)`, `removeAll(...)`, `retainAll(...)`, `containsAll(...)`, `clear()` | Hành vi không xác định nếu truyền chính `list` đó vào `addAll(list)` khi danh sách không rỗng. |
| **Biến đổi & Sắp xếp (Java 8+)** | `replaceAll(UnaryOperator)`, `sort(Comparator)` | `sort(null)` yêu cầu các phần tử phải triển khai `Comparable`. |
| **Góc nhìn & Bộ lặp** | `iterator()`, `listIterator()`, `listIterator(int)`, `subList(int, int)`, `spliterator()` | `subList` tạo *view* ánh xạ trực tiếp; `spliterator` báo cáo đặc tính `SIZED`, `ORDERED`, `SUBSIZED`. |
| **Chuyển đổi sang Mảng** | `toArray()`, `toArray(T[] a)` | Thành ngữ chuẩn từ Java 6+: `list.toArray(new String[0])` giúp định kiểu runtime chính xác và tối ưu cấp phát. |
| **Khởi tạo Bất biến (Java 9/10)** | `List.of(...)`, `List.copyOf(Collection)` | Cấm `null`, không thể sửa đổi, implement `RandomAccess`, mang tính chất *value-based*. |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

Chương trình minh họa đầy đủ các tính năng cốt lõi từ Java 8 đến Java 21 của `java.util.List`:

```java
import java.util.*;

public class Java21ListMasteryDemo {
    public static void main(String[] args) {
        // 1. Tạo Unmodifiable List bằng List.of() (Java 9+)
        List<String> immutableLanguages = List.of("Java", "Python", "C++", "Rust");
        System.out.println("1. Danh sách bất biến: " + immutableLanguages);

        // 2. Tạo danh sách khả biến (Modifiable) bằng ArrayList từ List bất biến
        List<String> mutableList = new ArrayList<>(immutableLanguages);

        // 3. Sử dụng các phương thức mới của Java 21 (SequencedCollection)
        mutableList.addFirst("Go");          // Chèn vào đầu danh sách
        mutableList.addLast("TypeScript");   // Chèn vào cuối danh sách
        System.out.println("2. Sau addFirst/addLast: " + mutableList);
        System.out.println("   Phần tử đầu: " + mutableList.getFirst() + " | Cuối: " + mutableList.getLast());

        // 4. Sử dụng góc nhìn đảo ngược reversed() (Java 21)
        List<String> reversedView = mutableList.reversed();
        System.out.println("3. Góc nhìn đảo ngược: " + reversedView);
        // Thay đổi trên reversedView sẽ phản ánh ngược lại mutableList gốc!
        reversedView.removeFirst(); // Tương đương mutableList.removeLast() -> xóa "TypeScript"
        System.out.println("   Danh sách gốc sau khi xóa trên reversedView: " + mutableList);

        // 5. Thao tác dải bằng subList() và thành ngữ xóa đoạn
        // Lấy đoạn từ chỉ mục 1 (bao gồm) đến 3 (loại trừ): ["Java", "Python"]
        List<String> sub = mutableList.subList(1, 3);
        System.out.println("4. SubList [1, 3): " + sub);
        sub.clear(); // Xóa trực tiếp "Java" và "Python" khỏi mutableList!
        System.out.println("   Danh sách gốc sau sub.clear(): " + mutableList);

        // 6. Biến đổi phần tử với replaceAll() và sắp xếp ổn định với sort()
        mutableList.replaceAll(String::toUpperCase);
        mutableList.sort(Comparator.naturalOrder());
        System.out.println("5. Sau replaceAll & sort: " + mutableList);

        // 7. Chuyển đổi sang mảng định kiểu chuẩn xác (Java Idiom)
        String[] arrayResult = mutableList.toArray(new String[0]);
        System.out.println("6. Mảng kết quả: " + Arrays.toString(arrayResult));
    }
}
```

### Kết quả mong đợi khi chạy chương trình:
```text
1. Danh sách bất biến: [Java, Python, C++, Rust]
2. Sau addFirst/addLast: [Go, Java, Python, C++, Rust, TypeScript]
   Phần tử đầu: Go | Cuối: TypeScript
3. Góc nhìn đảo ngược: [TypeScript, Rust, C++, Python, Java, Go]
   Danh sách gốc sau khi xóa trên reversedView: [Go, Java, Python, C++, Rust]
4. SubList [1, 3): [Java, Python]
   Danh sách gốc sau sub.clear(): [Go, C++, Rust]
5. Sau replaceAll & sort: [C++, GO, RUST]
6. Mảng kết quả: [C++, GO, RUST]
```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Lỗi `UnsupportedOperationException` khi cố sửa đổi danh sách tạo từ `List.of()`, `List.copyOf()` hoặc `Arrays.asList()`**
   * *Nguyên nhân:* `List.of()` trả về danh sách bất biến hoàn toàn. `Arrays.asList()` trả về danh sách có kích thước cố định (cho phép `set()`, nhưng cấm `add()` và `remove()`).
   * *Cách tránh:* Bọc danh sách vào một lớp khả biến nếu cần thêm/xóa: `new ArrayList<>(List.of("A", "B"))`.

2. **Lỗi `NullPointerException` với `List.of()` và `List.copyOf()`**
   * *Nguyên nhân:* Khác với `ArrayList` cho phép chứa phần tử `null`, các phương thức factory của `List` cấm tuyệt đối giá trị `null`.
   * *Cách tránh:* Lọc bỏ giá trị `null` trước khi gọi `List.copyOf()` (ví dụ dùng `stream().filter(Objects::nonNull).toList()`) hoặc sử dụng `Collections.unmodifiableList(new ArrayList<>(...))` nếu bắt buộc phải chứa `null`.

3. **Lỗi `ConcurrentModificationException` khi vừa duyệt vừa xóa phần tử hoặc sửa danh sách gốc khi đang dùng `subList()`**
   * *Nguyên nhân:* Vòng lặp `for-each` sử dụng `Iterator` ngầm định. Nếu gọi `list.remove(item)` trực tiếp trong vòng lặp, biến đếm `modCount` nội bộ thay đổi khiến `Iterator` kích hoạt cơ chế *fail-fast*. Tương tự, sửa kích thước `list` gốc sẽ làm vô hiệu hóa `subList`.
   * *Cách tránh:*
     * Dùng `list.removeIf(condition)` (từ Java 8, gọn gàng và hiệu năng cao nhất).
     * Dùng `Iterator.remove()` hoặc `ListIterator.remove()`.
     * Thực hiện mọi thay đổi cấu trúc thông qua chính biến `subList` thay vì `list` gốc.

4. **Bẫy vòng lặp `for (int i = 0; i < list.size(); i++)` trên `LinkedList`**
   * *Nguyên nhân:* Theo đặc tả của `List`, `get(i)` trên `LinkedList` mất thời gian $O(i)$. Duyệt toàn bộ danh sách bằng chỉ mục sẽ biến độ phức tạp từ $O(n)$ thành **$O(n^2)$**!
   * *Cách tránh:* Luôn ưu tiên dùng vòng lặp nâng cao `for (E item : list)` hoặc `Iterator` khi không biết rõ lớp triển khai cụ thể của `List`.

5. **Tự chứa chính nó (Self-containment) gây `StackOverflowError`**
   * *Nguyên nhân:* Đặc tả cho phép một `List` chứa chính nó làm phần tử (`list.add(list)`), nhưng khi gọi `equals()` hoặc `hashCode()`, hàm đệ quy vô tận sẽ xảy ra.
   * *Cách tránh:* Không bao giờ thêm một `List` vào chính nó hoặc tạo vòng tham chiếu chéo giữa các `List`.

6. **Sử dụng thực thể từ `List.of()` làm khóa đồng bộ hóa (`synchronized`)**
   * *Nguyên nhân:* Các thực thể này là *value-based*, JVM có thể tái sử dụng cùng một thực thể `List.of()` ở nhiều nơi khác nhau trong ứng dụng, dẫn đến deadlock không lường trước.
   * *Cách tránh:* Luôn tạo một đối tượng khóa chuyên biệt (`private final Object lock = new Object();`) cho khối lệnh `synchronized`.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. So sánh các lớp triển khai phổ biến của `List<E>`

| Tiêu chí đánh giá | `ArrayList<E>` | `LinkedList<E>` | `CopyOnWriteArrayList<E>` | `Vector<E>` (Legacy) |
| :--- | :--- | :--- | :--- | :--- |
| **Cấu trúc lõi** | Mảng động (`Object[]`) tự mở rộng kích thước | Danh sách liên kết đôi (Doubly-linked list) | Mảng tĩnh (`Object[]`), sao chép toàn bộ mảng mới mỗi khi ghi | Mảng động (`Object[]`), mọi phương thức đều có `synchronized` |
| **Truy xuất `get(index)`** | **$O(1)$** (Triển khai `RandomAccess`) | $O(n)$ (Duyệt từ đầu hoặc cuối) | **$O(1)$** (Triển khai `RandomAccess`) | $O(1)$ (Nhưng tốn chi phí khóa lock) |
| **Chèn/Xóa ở cuối (`addLast`)** | **$O(1)$** (Amortized - trung bình) | **$O(1)$** | $O(n)$ (Do phải copy toàn bộ mảng) | $O(1)$ (Amortized) |
| **Chèn/Xóa ở đầu/giữa** | $O(n)$ (Phải dùng `System.arraycopy` dịch phần tử) | **$O(1)$** tại đầu/cuối; $O(n)$ tại giữa (do bước tìm vị trí) | $O(n)$ (Copy toàn bộ mảng) | $O(n)$ |
| **Chi phí bộ nhớ** | Thấp (Chỉ lưu mảng tham chiếu + một chút dung lượng dự phòng) | Cao (Mỗi phần tử tốn thêm 2 con trỏ `prev`/`next` và object `Node`) | Trung bình (Tạm thời gấp đôi bộ nhớ khi đang ghi) | Thấp |
| **An toàn luồng (Thread-safe)** | Không | Không | **Có** (Lock-free khi đọc, an toàn tuyệt đối cho các iterator đang chạy) | Có (Nhưng hiệu năng kém do khóa toàn bộ đối tượng) |
| **Khi nào nên chọn?** | **Mặc định 95% trường hợp** trong ứng dụng đơn luồng/cục bộ. | Khi cần cấu trúc hàng đợi hai đầu (`Deque`) hoặc thường xuyên chèn/xóa ở hai đầu mà không cần truy xuất ngẫu nhiên. | Môi trường đa luồng có tỷ lệ **Đọc rất nhiều, Ghi rất ít** (VD: danh sách Event Listeners). | **Không nên dùng** trong code mới (thay bằng `ArrayList` hoặc `CopyOnWriteArrayList`). |

### 7.2. So sánh các cách tạo danh sách chỉ đọc / bất biến trong Java

| Phương pháp | Cho phép `null`? | Phản ánh thay đổi từ List gốc? | Chi phí bộ nhớ & Hiệu năng | Tính chất đối tượng |
| :--- | :--- | :--- | :--- | :--- |
| **`List.of(...)` (Java 9+)** | **Không** (`NullPointerException`) | Không (Độc lập) | Cực kỳ tối ưu (có các lớp chuyên biệt cho 0, 1, 2 phần tử) | Unmodifiable, `RandomAccess`, *Value-based*. |
| **`List.copyOf(coll)` (Java 10+)** | **Không** (`NullPointerException`) | Không (Tạo bản sao bất biến) | Không tạo bản sao mới nếu `coll` vốn đã là unmodifiable List | Unmodifiable, `RandomAccess`, *Value-based*. |
| **`Collections.unmodifiableList(list)`** | **Có** (Nếu `list` gốc cho phép) | **Có** (Chỉ là lớp vỏ bọc *wrapper* quanh `list` gốc) | Tốn thêm 1 object wrapper | Chỉ chặn sửa đổi qua wrapper; nếu ai đó giữ tham chiếu tới `list` gốc và sửa nó, wrapper cũng bị đổi theo. |
| **`Arrays.asList(...)`** | **Có** | **Có** (Ánh xạ trực tiếp tới mảng gốc) | Rất nhẹ | Kích thước cố định (Fixed-size): **Cho phép `set()`**, nhưng cấm `add()`/`remove()`. |

---

## 8. 10 câu hỏi ôn tập kèm đáp án

### Câu 1: Sự khác biệt cốt lõi giữa `List<E>` và `Set<E>` trong Java Collections Framework là gì?
* **Đáp án:** `List<E>` là một tập hợp có thứ tự (ordered collection) cho phép người dùng kiểm soát chính xác vị trí chèn thông qua chỉ mục số nguyên (`0`-based) và **cho phép chứa các phần tử trùng lặp** (cũng như nhiều phần tử `null`). Ngược lại, `Set<E>` đại diện cho tập hợp toán học, **không cho phép phần tử trùng lặp** (`e1.equals(e2)`) và không hỗ trợ truy xuất theo chỉ mục.

### Câu 2: Trong Java 21, `List<E>` kế thừa trực tiếp từ interface mới nào và nhận được những phương thức tiêu biểu nào từ interface đó?
* **Đáp án:** Từ Java 21, `List<E>` kế thừa trực tiếp từ `SequencedCollection<E>`. Nhờ đó, `List` có thêm các phương thức mặc định thao tác hai đầu và đảo ngược góc nhìn: `addFirst(E)`, `addLast(E)`, `getFirst()`, `getLast()`, `removeFirst()`, `removeLast()`, và `reversed()`.

### Câu 3: Khi danh sách đang rỗng (`isEmpty() == true`), gọi `list.getFirst()` và `list.removeLast()` sẽ gây ra ngoại lệ gì?
* **Đáp án:** Cả hai phương thức đều ném ra ngoại lệ **`NoSuchElementException`** theo đúng đặc tả của `SequencedCollection`.

### Câu 4: Tại sao đặc tả của `List` lại khuyến cáo không nên dùng vòng lặp `for (int i = 0; i < list.size(); i++)` để duyệt qua một `List` nếu không biết rõ lớp triển khai của nó?
* **Đáp án:** Vì các thao tác truy xuất theo chỉ mục như `get(i)` có thể mất thời gian tỷ lệ thuận với giá trị chỉ mục $O(i)$ ở một số triển khai như `LinkedList`. Khi đó, vòng lặp theo chỉ mục sẽ có độ phức tạp $O(n^2)$ thay vì $O(n)$ như khi duyệt bằng `Iterator` hoặc vòng lặp `for-each`.

### Câu 5: Sự khác biệt giữa `Collections.unmodifiableList(originalList)` và `List.copyOf(originalList)` là gì?
* **Đáp án:**
  1. `Collections.unmodifiableList(originalList)` tạo ra một **lớp vỏ bọc (view)**: nếu `originalList` bị sửa đổi trực tiếp ở nơi khác, sự thay đổi đó vẫn hiển thị qua wrapper. Ngoài ra, nó cho phép chứa phần tử `null`.
  2. `List.copyOf(originalList)` tạo ra một **bản sao bất biến thực sự**: mọi thay đổi sau đó trên `originalList` không ảnh hưởng tới danh sách mới, và nó cấm tuyệt đối phần tử `null` (ném `NullPointerException`).

### Câu 6: Thuật toán sắp xếp mặc định được sử dụng trong phương thức `List.sort(Comparator)` là gì và tại sao nó lại chuyển các phần tử ra mảng trước khi sắp xếp?
* **Đáp án:** Thuật toán mặc định là **TimSort** (một thuật toán sắp xếp trộn lặp thích nghi và ổn định, độ phức tạp $O(n \log n)$ và $pprox O(n)$ nếu dữ liệu gần như đã sắp xếp). Nó sao chép phần tử ra mảng tạm trước khi sắp xếp để tránh hiệu năng $O(n^2 \log n)$ nếu sắp xếp tại chỗ trên các danh sách không hỗ trợ `RandomAccess` như `LinkedList`.

### Câu 7: Đoạn mã sau sẽ in ra kết quả gì và tại sao?
```java
List<String> list = new ArrayList<>(List.of("A", "B", "C", "D"));
list.subList(1, 3).clear();
System.out.println(list);
```
* **Đáp án:** Đoạn mã in ra **`[A, D]`**. Phương thức `subList(1, 3)` trả về một góc nhìn (view) đại diện cho đoạn chỉ mục từ `1` (bao gồm `"B"`) đến `3` (loại trừ `"D"`), tức là `["B", "C"]`. Vì `subList` được chống lưng trực tiếp bởi `list` gốc, lệnh `.clear()` sẽ xóa các phần tử này khỏi chính `list` gốc.

### Câu 8: Tại sao cách viết `String[] arr = list.toArray(new String[0]);` lại được ưu tiên hơn `list.toArray(new String[list.size()])` trong các phiên bản Java hiện đại?
* **Đáp án:** Việc truyền vào một mảng rỗng `new String[0]` vừa đảm bảo kiểu trả về chính xác tại thời điểm chạy (`String[]`), vừa giúp JVM tối ưu hóa việc cấp phát bộ nhớ nội bộ nhanh hơn so với việc phải khởi tạo trước một mảng có kích thước `list.size()` rồi lại phải ghi đè từng phần tử (và tránh rủi ro đồng bộ hóa kích thước trong môi trường đa luồng).

### Câu 9: Thế nào là "Value-based" đối với các thực thể trả về từ `List.of()` và lập trình viên cần tránh điều gì?
* **Đáp án:** *Value-based* nghĩa là các thực thể không có danh tính (object identity) độc lập; hai thực thể bằng nhau qua `equals()` được coi là tương đương hoàn toàn, và JVM có thể tái sử dụng hoặc tạo mới thực thể tùy ý. Lập trình viên tuyệt đối **không được dùng** chúng làm khóa cho khối lệnh `synchronized` hoặc dùng toán tử `==` để so sánh.

### Câu 10: Nếu một `List` được tạo bằng `List.of(new StringBuilder("Hello"))`, liệu nội dung bên trong danh sách này có thể bị thay đổi không? Giải thích.
* **Đáp án:** **Có thể.** `List.of()` chỉ đảm bảo tính bất biến ở mức cấu trúc của danh sách (không thể thêm, xóa, hay thay thế tham chiếu phần tử tại các chỉ mục). Tuy nhiên, `StringBuilder` là một đối tượng khả biến (mutable), nên nếu gọi `list.get(0).append(" World")`, nội dung của phần tử bên trong danh sách vẫn bị thay đổi thành `"Hello World"`.

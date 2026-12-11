# CHƯƠNG 7: MẢNG MỘT CHIỀU (SINGLE-DIMENSIONAL ARRAYS)

> **Lưu ý học thuật về nguồn tài liệu:**
> Tài liệu nguồn cung cấp là bản trích xuất gồm các trang tiêu biểu của giáo trình *Introduction to Java Programming and Data Structures* (tác giả Y. Daniel Liang). Một số phần văn bản, mã nguồn đầy đủ của các bài mẫu (như Listing 7.1 – 7.6) và hình ảnh minh họa gốc (Fig. 7.5, 7.6, 7.8, 7.11, 7.12) bị khuyết hoặc chỉ còn dữ liệu chữ trích xuất (OCR). Trong tài liệu ghi chú này, mọi nội dung trích xuất trực tiếp từ giáo trình được gắn nhãn **`[Giáo trình]`** kèm số trang/mục cụ thể, và mọi phần giải thích mở rộng, mã nguồn hoàn chỉnh hoặc sơ đồ tái dựng do giảng viên biên soạn được gắn nhãn rõ ràng là **`[Kiến thức bổ sung]`**.

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### 1.1. Kiến thức tiên quyết (Prerequisites)
* **`[Giáo trình - Preface, trang 6–7]`**: Theo sơ đồ phụ thuộc giữa các chương (Chapter Dependencies), Chương 7 nằm ở cuối **Phần I: Cơ sở lập trình (Fundamentals of Programming)**. Trước khi học Chương 7, sinh viên cần nắm vững:
  * **Chương 1 – 2:** Kiểu dữ liệu nguyên thủy (`primitive data types`), biến (`variables`), hằng số (`constants`), biểu thức và toán tử (`expressions and operators`).
  * **Chương 3:** Cấu trúc rẽ nhánh (`selection statements`: `if`, `if-else`, `switch`).
  * **Chương 4:** Hàm toán học (`Math`), kiểu ký tự (`char`) và chuỗi (`String`).
  * **Chương 5:** Các cấu trúc vòng lặp (`loops`: `while`, `do-while`, `for`).
  * **Chương 6:** Phương thức (`methods`), cơ chế truyền tham trị (`pass-by-value`) và ngăn xếp lời gọi hàm (`call stack`).
* **`[Giáo trình - Preface, trang 7]`**: Sau khi hoàn thành Chương 7, sinh viên có đủ nền tảng để học tiếp **Chương 8** (Mảng đa chiều - *Multidimensional Arrays*), **Chương 9** (Đối tượng và Lớp - *Objects and Classes*), hoặc nhảy thẳng sang **Chương 18** (Đệ quy - *Recursion*).

### 1.2. Mục tiêu học tập (Learning Objectives)
* **`[Giáo trình - Chapter 7 Objectives, trang 271]`**: Sau khi hoàn thành chương này, sinh viên có khả năng:
  1. Truy xuất các phần tử của mảng thông qua chỉ số (`indexes`) *(§7.2.4)*.
  2. Khai báo, khởi tạo vùng nhớ và gán giá trị ban đầu cho mảng bằng cú pháp khởi tạo nhanh (`array initializer`) *(§7.2.5)*.
  3. Lập trình các thao tác phổ biến trên mảng: hiển thị mảng, tính tổng các phần tử, tìm phần tử lớn nhất/nhỏ nhất, xáo trộn ngẫu nhiên (`random shuffling`), và dịch chuyển phần tử (`shifting elements`) *(§7.2.6)*.
  4. Đơn giản hóa việc duyệt mảng bằng vòng lặp `foreach` (`foreach loops`) *(§7.2.7)*.
  5. Ứng dụng mảng vào phát triển ứng dụng thực tế qua các nghiên cứu tình huống (`Case Studies`: `AnalyzeNumbers` và `DeckOfCards`) *(§§7.3–7.4)*.
  6. Sao chép nội dung từ mảng này sang mảng khác (`copying arrays`) *(§7.5)*.
  7. Xây dựng và gọi các phương thức nhận đối số là mảng (`array arguments`) và trả về giá trị là mảng (`return values`) *(§§7.6–7.8)*.
  8. Định nghĩa phương thức với danh sách đối số có độ dài thay đổi (`variable-length argument list`) *(§7.9)*.
  9. Tìm kiếm phần tử trong mảng bằng thuật toán tìm kiếm tuyến tính (`linear search`) *(§7.10.1)* và tìm kiếm nhị phân (`binary search`) *(§7.10.2)*.
  10. Sắp xếp mảng bằng thuật toán sắp xếp chọn (`selection sort`) *(§7.11)*.
  11. Sử dụng các phương thức tiện ích trong lớp `java.util.Arrays` *(§7.12)*.
  12. Truyền tham số cho phương thức `main` từ dòng lệnh (`command-line arguments`) *(§7.13)*.
* *(Ghi chú: Phần đầu danh sách mục tiêu của các mục §§7.1 và §§7.2.1–7.2.3 bị cắt khuyết ở đầu trang 271 trong bản trích xuất nguồn).*

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

* **Mảng (Array) & Biến tham chiếu mảng (Array Reference Variable):**
  * **`[Giáo trình - §7.1, trang 272]`**: Một biến mảng duy nhất có thể tham chiếu tới một tập hợp lớn các dữ liệu có cùng kiểu (`A single array variable can reference a large collection of data`). Mảng giúp giải quyết bài toán lưu trữ hàng trăm giá trị mà không cần khai báo hàng trăm biến rời rạc.
  * **`[Giáo trình - §7.6, Note, trang 285]`**: Trong Java, mảng được coi là **đối tượng (objects)**. Máy ảo Java (`JVM`) lưu trữ mảng trong một vùng bộ nhớ gọi là **Heap (`heap`)**, nơi chuyên dùng để cấp phát bộ nhớ động (`dynamic memory allocation`).
* **Khai báo và Cấp phát mảng (Declaring & Creating Arrays):**
  * *(Lưu ý: Văn bản chi tiết của §§7.2.1–7.2.3 bị khuyết trong tài liệu trích xuất; cú pháp chuẩn dưới đây được bổ sung để đảm bảo tính trọn vẹn).*
  * **`[Kiến thức bổ sung]`**:
    * Cú pháp khai báo biến tham chiếu mảng: `elementType[] arrayRefVar;` (ví dụ: `double[] myList;`). Tại bước này, bộ nhớ cho các phần tử mảng **chưa** được cấp phát (giá trị mặc định là `null`).
    * Cú pháp tạo mảng (cấp phát bộ nhớ trên Heap): `arrayRefVar = new elementType[arraySize];` (ví dụ: `myList = new double[10];`). Kích thước của mảng (`arraySize`) là cố định sau khi mảng được tạo.
* **Kiểu phần tử (Element Type) & Biến chỉ số (Indexed Variable):**
  * **`[Giáo trình - §7.2, trang 272 & CheckPoint 7.2.3a, trang 278]`**: Mọi phần tử trong cùng một mảng đều có cùng một kiểu dữ liệu (`element type`). Mỗi phần tử được truy xuất thông qua cú pháp `arrayRefVar[index]` và được gọi là một **biến chỉ số (`indexed variable`)**, có thể sử dụng y hệt như một biến thông thường (ví dụ: `myList[2] = myList[0] + myList[1];`).
  * **`[Giáo trình - Chapter Summary mục 6, trang 301]`**: Chỉ số (`index`) của mảng trong Java luôn bắt đầu từ $0$ và kết thúc ở `arrayRefVar.length - 1`.
* **Giá trị mặc định của phần tử mảng (Default Values):**
  * **`[Giáo trình - Chapter Summary mục 7, trang 302]`**: Khi một mảng được tạo bằng từ khóa `new`, các phần tử của nó tự động được gán giá trị mặc định:
    * $0$ đối với các kiểu số nguyên thủy (`numeric primitive data types`).
    * `'\u0000'` đối với kiểu ký tự (`char`).
    * `false` đối với kiểu luận lý (`boolean`).
* **Bộ khởi tạo mảng (Array Initializer):**
  * **`[Giáo trình - §7.2.5, trang 272 & Chapter Summary mục 8, trang 302]`**: Là cú pháp viết tắt kết hợp cả 3 bước: khai báo biến tham chiếu, cấp phát mảng và khởi tạo giá trị trong một câu lệnh duy nhất (không dùng từ khóa `new`):
    ```java
    elementType[] arrayRefVar = {value0, value1, ..., valuek};
    ```
* **Vòng lặp `foreach` (Enhanced `for` Loop):**
  * **`[Giáo trình - §7.2.7, trang 272 & 277]`**: Là cấu trúc vòng lặp cho phép duyệt tuần tự qua toàn bộ các phần tử của mảng mà không cần sử dụng biến chỉ số (`index`), giúp loại bỏ nguy cơ lỗi lệch chỉ số (`off-by-one error`).
  * **`[Kiến thức bổ sung]`**: Cú pháp: `for (elementType element : arrayRefVar) { ... }`.
* **Danh sách đối số có độ dài thay đổi (Variable-Length Argument Lists / Varargs):**
  * **`[Giáo trình - §7.9, trang 290]`**: Cho phép truyền một số lượng không xác định các đối số có cùng kiểu dữ liệu vào một phương thức thông qua dấu ba chấm (`...`), cú pháp: `typeName... parameterName`. Bên trong phương thức, Java coi tham số này như một mảng một chiều (`typeName[]`).

---

## 3. Giải thích nguyên lý hoạt động từng bước

### 3.1. Nguyên lý cấp phát bộ nhớ và truyền mảng vào phương thức (`Pass-by-Value` với tham chiếu)
* **`[Giáo trình - §7.6, trang 284–286]`**:
  1. **Bước 1 (Tạo mảng):** Khi chạy lệnh `int[] y = new int[10];`, biến cục bộ `y` được lưu trong khung kích hoạt (`activation record`) của phương thức `main` trên vùng nhớ **Stack**. Đối tượng mảng gồm 10 phần tử được cấp phát trên vùng nhớ **Heap**, và địa chỉ tham chiếu (`reference value`) của mảng này được lưu vào `y`.
  2. **Bước 2 (Gọi phương thức `m(x, y)`):** Java áp dụng cơ chế **truyền tham trị (`pass-by-value`)** cho mọi tham số:
     * Với biến nguyên thủy `int x = 1`: Giá trị `1` được sao chép sang tham số `number` của phương thức `m`. Khi `number` thay đổi bên trong `m`, biến `x` trong `main` vẫn giữ nguyên là `1`.
     * Với biến mảng `int[] y`: Giá trị tham chiếu (địa chỉ trỏ tới mảng trên Heap) chứa trong `y` được sao chép sang tham số `numbers` của phương thức `m`.
  3. **Bước 3 (Thay đổi nội dung mảng):** Vì cả `y` và `numbers` đều trỏ tới **cùng một mảng trên Heap**, nên khi phương thức `m` thực hiện `numbers[0] = 5555;`, giá trị phần tử đầu tiên trên Heap bị thay đổi. Sau khi `m` kết thúc và khung kích hoạt của `m` bị xóa khỏi Stack, truy xuất `y[0]` trong `main` sẽ nhận được giá trị mới là `5555`.
* **`[Giáo trình - §7.7 & §7.8, Fig. 7.8, trang 286–290]`**: Tương tự, khi một phương thức trả về một mảng (`return result;`), thực chất nó trả về **giá trị tham chiếu** tới mảng vừa tạo trên Heap. Sau khi phương thức con thoát khỏi Stack, đối tượng mảng trên Heap vẫn tồn tại miễn là biến tham chiếu ở phương thức gọi (`main`) còn trỏ tới nó.

### 3.2. Nguyên lý ánh xạ ký tự sang chỉ số mảng (Đếm tần suất chữ cái)
* **`[Giáo trình - §7.8, trang 287]`**: Để đếm số lần xuất hiện của 26 chữ cái thường từ `'a'` đến `'z'` trong một mảng 100 ký tự ngẫu nhiên (`chars`), ta tạo mảng `int[] counts = new int[26]`.
  * Lợi dụng tính chất mã Unicode/ASCII của các chữ cái thường nằm liên tiếp nhau:
    * Nếu `chars[i]` là `'a'`, chỉ số tương ứng là `'a' - 'a' = 0` (`counts[0]`).
    * Nếu `chars[i]` là `'b'`, chỉ số tương ứng là `'b' - 'a' = 1` (`counts[1]`).
    * Nếu `chars[i]` là `'z'`, chỉ số tương ứng là `'z' - 'a' = 25` (`counts[25]`).
  * Công thức tổng quát: `counts[chars[i] - 'a']++` cho phép cập nhật tần suất trong thời gian hằng số $O(1)$.

### 3.3. Nguyên lý Tìm kiếm nhị phân (Binary Search)
* **`[Giáo trình - §7.10 & §7.10.2, trang 291–294]`**:
  * **Điều kiện tiên quyết:** Mảng đầu vào **bắt buộc phải được sắp xếp** (ví dụ: tăng dần).
  * **Các bước thực hiện:**
    1. Khởi tạo hai biên tìm kiếm: `low = 0` và `high = list.length - 1`.
    2. Lặp khi `high >= low`:
       * Tính chỉ số phần tử ở giữa: `mid = (low + high) / 2`.
       * **Trường hợp 1:** Nếu `key < list[mid]`, loại bỏ nửa sau và phần tử giữa bằng cách cập nhật `high = mid - 1`.
       * **Trường hợp 2:** Nếu `key == list[mid]`, tìm thấy phần tử, trả về chỉ số `mid`.
       * **Trường hợp 3:** Nếu `key > list[mid]`, loại bỏ nửa đầu và phần tử giữa bằng cách cập nhật `low = mid + 1`.
    3. Nếu vòng lặp kết thúc (`low > high`) mà chưa tìm thấy, trả về giá trị âm `-1` *(hoặc `-low - 1` theo quy ước chèn của thư viện Java - bổ sung)*.

### 3.4. Nguyên lý Sắp xếp chọn (Selection Sort)
* **`[Giáo trình - §7.11, trang 295–296]`**:
  * **Ý tưởng cốt lõi:** Lặp đi lặp lại việc tìm phần tử nhỏ nhất trong đoạn mảng chưa được sắp xếp và hoán đổi (`swap`) nó với phần tử đầu tiên của đoạn đó.
  * **Các bước thực hiện với mảng độ dài $n$:**
    1. Cho biến chạy `i` từ $0$ đến $n - 2$ (`i < list.length - 1`).
    2. Tại vòng lặp thứ `i`, coi `list[i]` là phần tử nhỏ nhất tạm thời (`currentMin`), lưu chỉ số `currentMinIndex = i`.
    3. Duyệt `j` từ `i + 1` đến $n - 1$: nếu `list[j] < currentMin`, cập nhật `currentMin` và `currentMinIndex`.
    4. Nếu `currentMinIndex != i`, hoán đổi `list[currentMinIndex]` với `list[i]`. Lúc này `list[i]` đã nằm đúng vị trí cuối cùng và không cần xét lại nữa.

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

> **Ghi chú về hình ảnh trong tài liệu nguồn:** Các hình ảnh gốc trong Chương 7 của bản trích xuất PDF (`Fig. 7.5` trang 284, `Fig. 7.6` trang 286, `Fig. 7.8` trang 290, `Fig. 7.11` trang 295, `Fig. 7.12` trang 299) không hiển thị dưới dạng ảnh đồ họa mà chỉ có chú thích văn bản. Các sơ đồ Mermaid dưới đây được **`[Kiến thức bổ sung]`** tái dựng chính xác theo mô tả và chú thích trong giáo trình.

### 4.1. Sơ đồ kiến trúc bộ nhớ Stack & Heap khi truyền mảng vào phương thức
*(Tái dựng dựa trên Hình 7.5 – trang 284 và Hình 7.8 – trang 290)*

```mermaid
flowchart LR
    subgraph Stack["Vùng nhớ Stack (Call Stack)"]
        direction TB
        subgraph FrameM["Activation Record: phương thức m(number, numbers)"]
            num["int number = 1001 (bản sao độc lập)"]
            nums["int[] numbers (tham chiếu)"]
        end
        subgraph FrameMain["Activation Record: phương thức main()"]
            varX["int x = 1"]
            varY["int[] y (tham chiếu)"]
        end
    end

    subgraph Heap["Vùng nhớ Heap (Dynamic Memory Allocation)"]
        arr["Đối tượng mảng int[10]<br/>[0]: 5555 | [1]: 0 | ... | [9]: 0"]
    end

    varY -- "Trỏ tới địa chỉ mảng" --> arr
    nums -- "Cùng trỏ tới địa chỉ mảng" --> arr
```

### 4.2. Sơ đồ thuật toán Tìm kiếm nhị phân (Binary Search)
*(Tái dựng dựa trên Listing 7.7 `BinarySearch.java` – trang 294)*

```mermaid
flowchart TD
    Start(["Bắt đầu: binarySearch(list, key)"]) --> Init["low = 0<br/>high = list.length - 1"]
    Init --> Cond{"high >= low ?"}
    Cond -- "Sai (Không tìm thấy)" --> RetNotFound(["Trả về -1"])
    Cond -- "Đúng" --> CalcMid["mid = (low + high) / 2"]
    CalcMid --> CmpLess{"key < list[mid] ?"}
    CmpLess -- "Đúng" --> UpdateHigh["high = mid - 1"]
    UpdateHigh --> Cond
    CmpLess -- "Sai" --> CmpEq{"key == list[mid] ?"}
    CmpEq -- "Đúng" --> RetFound(["Trả về mid"])
    CmpEq -- "Sai (key > list[mid])" --> UpdateLow["low = mid + 1"]
    UpdateLow --> Cond
```

### 4.3. Bảng giá trị mặc định của phần tử mảng khi cấp phát bằng `new`
* **`[Giáo trình - Chapter Summary mục 7, trang 302]`**:

| Nhóm kiểu dữ liệu phần tử (`Element Type`) | Ví dụ khai báo | Giá trị mặc định (`Default Value`) |
| :--- | :--- | :--- |
| Kiểu số nguyên thủy (`byte`, `short`, `int`, `long`, `float`, `double`) | `new int[5]`, `new double[5]` | `0` (hoặc `0.0` với số thực) |
| Kiểu ký tự (`char`) | `new char[5]` | `'\u0000'` (ký tự Null trong Unicode) |
| Kiểu luận lý (`boolean`) | `new boolean[5]` | `false` |
| Kiểu tham chiếu (`Reference Type`, vd: `String[]` - *bổ sung từ Ch.9*) | `new String[5]` | `null` |

### 4.4. Bảng các phương thức tĩnh phổ biến của lớp `java.util.Arrays`
* **`[Giáo trình - §7.12, trang 296–297 & Index trang 1236, 1238]`** *(Chi tiết tham số và hành vi được bổ sung đầy đủ theo chuẩn Java API của giáo trình)*:

| Phương thức (`Method`) | Chức năng chính | Lưu ý quan trọng |
| :--- | :--- | :--- |
| `Arrays.sort(list)` | Sắp xếp toàn bộ mảng `list` theo thứ tự tăng dần. | Hỗ trợ quá tải (`overloaded`) cho mọi kiểu nguyên thủy. |
| `Arrays.parallelSort(list)` | Sắp xếp mảng song song sử dụng đa luồng (`multithreading`). | Nhanh hơn trên máy đa nhân khi kích thước mảng lớn. |
| `Arrays.binarySearch(list, key)` | Tìm kiếm nhị phân phần tử `key` trong mảng `list`. | Mảng `list` **phải được sắp xếp trước**. Trả về chỉ số nếu thấy, hoặc `-(insertionIndex) - 1` nếu không thấy. |
| `Arrays.equals(list1, list2)` | So sánh nội dung hai mảng xem có bằng nhau hoàn toàn không. | Khác với `list1 == list2` (chỉ so sánh địa chỉ tham chiếu). |
| `Arrays.fill(list, val)` | Điền giá trị `val` vào toàn bộ các phần tử của mảng `list`. | Có phiên bản `fill(list, fromIndex, toIndex, val)`. |
| `Arrays.toString(list)` | Trả về chuỗi biểu diễn nội dung mảng dạng `[e0, e1, ...]`. | Giúp in mảng nhanh bằng `System.out.println(Arrays.toString(list))`. |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

### 5.1. Ví dụ trích xuất từ giáo trình: Tìm kiếm nhị phân (`BinarySearch.java`)
* **`[Giáo trình - Listing 7.7, trang 294]`** *(Mã nguồn chính xác của phương thức `binarySearch` trong tài liệu nguồn)*:

```java
public class BinarySearch {
  /** Use binary search to find the key in the list */
  public static int binarySearch(int[] list, int key) {
    int low = 0;
    int high = list.length - 1;

    while (high >= low) {
      int mid = (low + high) / 2;
      if (key < list[mid])
        high = mid - 1;
      else if (key == list[mid])
        return mid;
      else
        low = mid + 1;
    }

    return -low - 1; // Now high < low, key not found
  }
}
```
* **Giải thích từng phần:**
  * **Dòng 4–5:** Thiết lập phạm vi tìm kiếm ban đầu bao trùm toàn bộ mảng từ chỉ số `0` (`low`) đến `list.length - 1` (`high`).
  * **Dòng 7–8:** Vòng lặp tiếp tục khi miền tìm kiếm còn hợp lệ (`high >= low`). Chỉ số giữa `mid` được tính bằng phép chia nguyên `(low + high) / 2`.
  * **Dòng 9–14:** So sánh khóa `key` với phần tử tại `mid`: nếu nhỏ hơn thì thu hẹp biên phải (`high = mid - 1`), nếu bằng thì trả về ngay vị trí `mid`, nếu lớn hơn thì thu hẹp biên trái (`low = mid + 1`).
  * **Dòng 17 (`[Kiến thức bổ sung]`):** Khi không tìm thấy, trả về `-low - 1` (số âm cho biết không tồn tại, đồng thời cho biết vị trí `low` mà `key` nên được chèn vào để duy trì thứ tự sắp xếp).
* **Kết quả mong đợi (`[Kiến thức bổ sung]`):**
  * Với `int[] list = {2, 4, 7, 10, 11, 45, 50, 59, 60, 66, 69, 70, 79};`:
    * Gọi `binarySearch(list, 11)` $\rightarrow$ trả về `4`.
    * Gọi `binarySearch(list, 12)` $\rightarrow$ trả về `-6` (vì `low` dừng ở chỉ số `5`, nên `-5 - 1 = -6`).

---

### 5.2. Ví dụ bổ sung tổng hợp: Thao tác mảng, `foreach`, Đảo ngược mảng và `Varargs`
* **`[Kiến thức bổ sung - Mã nguồn minh họa do giảng viên biên soạn dựa trên §§7.2.5–7.9]`** *(Lưu ý: Các bài Listing 7.1–7.6 trong giáo trình bị khuyết mã nguồn đầy đủ nên giảng viên biên soạn ví dụ chuẩn dưới đây để sinh viên thực hành)*:

```java
import java.util.Arrays;

public class ArrayOperationsDemo {
  public static void main(String[] args) {
    // 1. Khởi tạo nhanh mảng bằng Array Initializer (§7.2.5)
    double[] scores = {8.5, 7.0, 9.2, 6.8, 9.5};

    // 2. Duyệt mảng bằng vòng lặp foreach để tính tổng (§7.2.7)
    double sum = 0;
    for (double score : scores) {
      sum += score;
    }
    double average = sum / scores.length;
    System.out.printf("Diem trung binh: %.2f%n", average);

    // 3. Gọi phương thức trả về mảng đảo ngược (§7.7)
    double[] reversedScores = reverse(scores);
    System.out.println("Mang goc:      " + Arrays.toString(scores));
    System.out.println("Mang dao nguoc:" + Arrays.toString(reversedScores));

    // 4. Gọi phương thức có danh sách đối số biến thiên - varargs (§7.9)
    printMax(34.5, 3.0, 3.0, 2.5, 56.5);
    printMax(scores); // Có thể truyền trực tiếp cả một mảng vào varargs
  }

  /** Phương thức tạo và trả về một mảng mới chứa các phần tử đảo ngược (§7.7, trang 286) */
  public static double[] reverse(double[] list) {
    double[] result = new double[list.length];
    for (int i = 0, j = result.length - 1; i < list.length; i++, j--) {
      result[j] = list[i];
    }
    return result;
  }

  /** Phương thức tìm số lớn nhất sử dụng Varargs (§7.9, trang 290–291) */
  public static void printMax(double... numbers) {
    if (numbers.length == 0) {
      System.out.println("Khong co tham so nao duoc truyen vao.");
      return;
    }
    double max = numbers[0];
    for (int i = 1; i < numbers.length; i++) {
      if (numbers[i] > max) {
        max = numbers[i];
      }
    }
    System.out.println("Gia tri lon nhat la: " + max);
  }
}
```
* **Giải thích từng phần:**
  * **Dòng 6:** Dùng `Array Initializer` tạo mảng `scores` gồm 5 phần tử kiểu `double`.
  * **Dòng 9–12:** Vòng lặp `for (double score : scores)` tự động gán từng phần tử của `scores` vào biến `score` qua mỗi lượt lặp, giúp code ngắn gọn và an toàn.
  * **Dòng 27–33:** Phương thức `reverse` cấp phát một mảng mới `result` có cùng kích thước `list.length`, dùng hai chỉ số `i` (chạy từ đầu tới cuối `list`) và `j` (chạy từ cuối về đầu `result`) để sao chép ngược phần tử, sau đó trả về tham chiếu của `result`.
  * **Dòng 36–47:** Phương thức `printMax(double... numbers)` chấp nhận truyền vào danh sách các số thực rời rạc hoặc một mảng `double[]`.
* **Kết quả mong đợi:**
  ```text
  Diem trung binh: 8.20
  Mang goc:      [8.5, 7.0, 9.2, 6.8, 9.5]
  Mang dao nguoc:[9.5, 6.8, 9.2, 7.0, 8.5]
  Gia tri lon nhat la: 56.5
  Gia tri lon nhat la: 9.5
  ```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Lỗi truy cập vượt biên mảng (`ArrayIndexOutOfBoundsException`) & Lỗi lệch 1 đơn vị (`Off-by-one error`):**
   * **`[Giáo trình - §7.2, trang 277 & Chapter Summary mục 6, trang 301]`**:
     * *Nguyên nhân:* Lập trình viên mới thường nhầm lẫn chỉ số phần tử đầu tiên là `1` thay vì `0`, hoặc viết điều kiện dừng vòng lặp là `i <= myList.length` thay vì `i < myList.length`.
     * *Cách tránh:* Luôn nhớ chỉ số hợp lệ nằm trong đoạn $[0, \text{length} - 1]$. Sử dụng điều kiện `i < list.length`, hoặc ưu tiên dùng vòng lặp `foreach` khi chỉ cần đọc giá trị các phần tử.
2. **Lỗi cú pháp khi khai báo và truy xuất mảng:**
   * **`[Giáo trình - CheckPoint 7.2.10, trang 278]`**:
     * *Nguyên nhân:*
       1. Ghi kích thước mảng ngay trong phần khai báo kiểu: `double[100] r;` (Sai!).
       2. Gọi `r.length()` như một phương thức có dấu ngoặc tròn (Sai! `length` của mảng là thuộc tính `final`, không phải phương thức như `String.length()`).
       3. Dùng ngoặc tròn `r(i)` thay vì ngoặc vuông `r[i]` để truy cập phần tử.
     * *Cách tránh:* Khai báo đúng chuẩn `double[] r = new double[100];`, dùng `r.length` (không ngoặc tròn) và `r[i]` (ngoặc vuông).
3. **Lỗi truyền tham số không tương thích kiểu với `Varargs`:**
   * **`[Giáo trình - CheckPoint 7.9.2c, trang 291]`**:
     * *Nguyên nhân:* Với phương thức `printMax(double... numbers)`, việc truyền các số nguyên rời rạc `printMax(1, 2, 3)` là hợp lệ (Java tự ép kiểu từng phần tử sang `double`), nhưng truyền một mảng `int[]` như `printMax(new int[]{1, 2, 3})` sẽ gây **lỗi biên dịch**, vì mảng `int[]` không thể tự động chuyển đổi thành mảng `double[]`.
     * *Cách tránh:* Đảm bảo kiểu mảng truyền vào khớp chính xác với kiểu khai báo của tham số `varargs`.
4. **Áp dụng Tìm kiếm nhị phân (`Binary Search`) trên mảng chưa sắp xếp:**
   * **`[Giáo trình - §7.10, trang 291]`**:
     * *Nguyên nhân:* Gọi `binarySearch` trên mảng lộn xộn sẽ làm thuật toán loại bỏ nhầm nửa chứa phần tử cần tìm và trả về kết quả sai lệch.
     * *Cách tránh:* Luôn sắp xếp mảng bằng `Arrays.sort(list)` trước khi gọi tìm kiếm nhị phân.
5. **Sao chép mảng bằng toán tử gán `=` (Sao chép tham chiếu thay vì sao chép dữ liệu):**
   * **`[Kiến thức bổ sung - liên quan §7.5]`**:
     * *Nguyên nhân:* Viết `list2 = list1;` chỉ sao chép địa chỉ tham chiếu trên Stack; cả hai biến cùng trỏ tới một mảng duy nhất trên Heap. Sửa `list2[0]` sẽ làm hỏng dữ liệu của `list1[0]`.
     * *Cách tránh:* Dùng vòng lặp sao chép từng phần tử, dùng `System.arraycopy(source, srcPos, target, destPos, length)`, hoặc `Arrays.copyOf(list1, list1.length)`.

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

### 7.1. So sánh Vòng lặp `for` có chỉ số vs. Vòng lặp `foreach` (`Enhanced for`)
* **`[Giáo trình - §7.2, trang 277]` & `[Kiến thức bổ sung]`**:

| Tiêu chí | Vòng lặp `for` truyền thống (`for (int i = 0; i < arr.length; i++)`) | Vòng lặp `foreach` (`for (Type x : arr)`) |
| :--- | :--- | :--- |
| **Truy cập chỉ số (`index`)** | **Có.** Biết chính xác vị trí `i` của phần tử hiện tại. | **Không.** Chỉ lấy được giá trị bản sao của phần tử. |
| **Thay đổi giá trị phần tử mảng** | **Được.** Có thể gán trực tiếp `arr[i] = newValue;`. | **Không.** Gán `x = newValue;` chỉ thay đổi biến cục bộ `x`, mảng gốc không đổi. |
| **Chiều duyệt & Bước nhảy** | Linh hoạt (duyệt ngược, nhảy cách 2 phần tử, duyệt một phần mảng). | Cố định: luôn duyệt tuần tự từ chỉ số `0` đến `length - 1`. |
| **Độ an toàn & Ngắn gọn** | Dễ mắc lỗi `off-by-one` (`<=`) hoặc nhầm biến chỉ số khi lồng vòng lặp. | Ngắn gọn, dễ đọc, **loại bỏ hoàn toàn** lỗi vượt biên mảng. |

### 7.2. So sánh Tìm kiếm tuyến tính (`Linear Search`) vs. Tìm kiếm nhị phân (`Binary Search`)
* **`[Giáo trình - §7.10, trang 291–294]` & `[Kiến thức bổ sung - Độ phức tạp Big O từ Chương 22]`**:

| Tiêu chí | Tìm kiếm tuyến tính (`Linear Search`) | Tìm kiếm nhị phân (`Binary Search`) |
| :--- | :--- | :--- |
| **Yêu cầu dữ liệu đầu vào** | Không yêu cầu (mảng có thể lộn xộn). | **Bắt buộc mảng đã được sắp xếp.** |
| **Nguyên lý hoạt động** | So sánh tuần tự từ đầu đến cuối mảng. | Chia đôi không gian tìm kiếm sau mỗi lần so sánh. |
| **Độ phức tạp thời gian (Trường hợp xấu nhất)** | $O(n)$ — phải duyệt qua toàn bộ $n$ phần tử. | $O(\log_2 n)$ — với $n = 1.000.000$, chỉ mất tối đa ~20 phép so sánh. |
| **Khi nào nên dùng?** | Mảng nhỏ, dữ liệu chưa sắp xếp, hoặc chỉ tìm kiếm 1 lần duy nhất. | Mảng kích thước lớn và cần thực hiện tìm kiếm nhiều lần. |

### 7.3. So sánh Mảng một chiều (`Array`) vs. `ArrayList`
* **`[Kiến thức bổ sung - đối chiếu với Chương 11, §11.11, trang 456 của giáo trình]`**:

| Tiêu chí | Mảng một chiều (`T[]`) | Danh sách mảng (`java.util.ArrayList<E>`) |
| :--- | :--- | :--- |
| **Kích thước (`Size`)** | **Cố định** ngay tại thời điểm khởi tạo bằng `new`. | **Linh hoạt (động)** — tự động mở rộng hoặc thu hẹp khi thêm/xóa phần tử. |
| **Kiểu phần tử lưu trữ** | Hỗ trợ cả **kiểu nguyên thủy** (`int`, `double`...) và kiểu đối tượng. | Chỉ lưu trữ **kiểu đối tượng** (phải dùng lớp bao `Integer`, `Double`... cho số). |
| **Hiệu năng & Bộ nhớ** | Rất cao, tốn ít bộ nhớ nhất. | Chậm hơn một chút do chi phí đóng gói (`autoboxing`) và cấp phát lại mảng nội bộ. |
| **Phương thức hỗ trợ** | Ít (chỉ có thuộc tính `.length`, phải nhờ lớp `Arrays`). | Phong phú (`add`, `remove`, `contains`, `size`, `clear`...). |

---

## 8. 10 câu hỏi ôn tập kèm đáp án

1. **Câu 1 `[Giáo trình - CheckPoint 7.2.2, trang 277]`:** Bộ nhớ cho một mảng được cấp phát vào thời điểm nào: lúc khai báo biến tham chiếu mảng hay lúc tạo mảng bằng từ khóa `new`?
   * **Đáp án:** Bộ nhớ cho các phần tử của mảng chỉ được cấp phát tại thời điểm mảng được **tạo ra** bằng toán tử `new` (hoặc dùng cú pháp khởi tạo nhanh `{...}`). Lúc khai báo (ví dụ `int[] list;`), hệ thống chỉ cấp phát một ô nhớ nhỏ trên Stack cho biến tham chiếu với giá trị `null`.

2. **Câu 2 `[Giáo trình - CheckPoint 7.2.3, trang 278]`:** Nhận định sau đây Đúng hay Sai: *"Kích thước của mảng là cố định sau khi biến tham chiếu mảng được khai báo"*?
   * **Đáp án:** **Sai.** Kích thước của mảng chỉ cố định sau khi mảng được **tạo ra** (cấp phát vùng nhớ trên Heap), không phải lúc mới khai báo biến tham chiếu. Một biến tham chiếu mảng có thể được gán lại để trỏ tới một mảng mới có kích thước khác.

3. **Câu 3 `[Giáo trình - CheckPoint 7.2.9, trang 278]`:** Điều gì xảy ra khi chương trình cố gắng truy cập một phần tử mảng với chỉ số không hợp lệ (ví dụ chỉ số âm hoặc $\ge \text{length}$)?
   * **Đáp án:** Chương trình sẽ ném ra ngoại lệ thời gian chạy (`runtime exception`) là `ArrayIndexOutOfBoundsException` và dừng thực thi đột ngột (nếu không được bắt xử lý ngoại lệ).

4. **Câu 4 `[Giáo trình - CheckPoint 7.2.11, trang 278]`:** Cho đoạn mã sau, hãy cho biết kết quả in ra màn hình là gì?
   ```java
   int list[] = {1, 2, 3, 4, 5, 6};
   for (int i = 1; i < list.length; i++)
     list[i] = list[i - 1];
   for (int i = 0; i < list.length; i++)
     System.out.print(list[i] + " ");
   ```
   * **Đáp án:** `1 1 1 1 1 1 `. Giải thích: Ở lượt lặp `i = 1`, `list[1]` bị gán bằng `list[0]` (tức là `1`); sau đó ở `i = 2`, `list[2]` lại lấy giá trị mới của `list[1]` (vẫn là `1`), cứ thế lan truyền giá trị `1` tới hết mảng.

5. **Câu 5 `[Giáo trình - §7.6, trang 284–285]`:** Mảng trong Java được lưu trữ ở vùng nhớ nào? Khi truyền một mảng vào phương thức và thay đổi giá trị phần tử bên trong phương thức đó, mảng gốc ở bên ngoài có bị thay đổi không? Tại sao?
   * **Đáp án:** Mảng được lưu trữ trong vùng nhớ **Heap**. Mảng gốc **có bị thay đổi**, vì biến tham chiếu truyền vào phương thức nhận được bản sao địa chỉ trỏ tới **cùng một đối tượng mảng** trên Heap.

6. **Câu 6 `[Giáo trình - CheckPoint 7.9.2, trang 291]`:** Với phương thức `public static void printMax(double... numbers)`, câu lệnh gọi hàm nào sau đây bị lỗi biên dịch:
   (a) `printMax(1, 2, 2, 1, 4);`
   (b) `printMax(new double[]{1, 2, 3});`
   (c) `printMax(new int[]{1, 2, 3});`
   * **Đáp án:** Câu lệnh **(c)** bị lỗi biên dịch vì `new int[]{1, 2, 3}` là một mảng kiểu nguyên thủy `int[]`, không thể ép kiểu ngầm định sang mảng `double[]` mà tham số `double...` yêu cầu.

7. **Câu 7 `[Giáo trình - §7.9, trang 290]`:** Có thể khai báo hai tham số có độ dài thay đổi (`varargs`) trong cùng một phương thức, hoặc đặt tham số `varargs` ở vị trí đầu tiên trong danh sách tham số không?
   * **Đáp án:** **Không.** Một phương thức chỉ được phép có **tối đa một** tham số `varargs` và tham số này **bắt buộc phải nằm ở vị trí cuối cùng** trong danh sách tham số của phương thức.

8. **Câu 8 `[Giáo trình - §7.10.2, trang 294]`:** Trong thuật toán tìm kiếm nhị phân (`Binary Search`), điều kiện dừng của vòng lặp `while` là gì và khi nào thuật toán kết luận không tìm thấy khóa `key`?
   * **Đáp án:** Vòng lặp tiếp tục khi `high >= low`. Thuật toán kết luận không tìm thấy `key` khi vòng lặp kết thúc, tức là lúc biên trái vượt qua biên phải (`low > high`).

9. **Câu 9 `[Giáo trình - CheckPoint 7.11.2, trang 296]`:** Để sửa phương thức `selectionSort` trong Listing 7.8 từ sắp xếp tăng dần thành sắp xếp **giảm dần**, ta cần thay đổi logic tìm kiếm ở vòng lặp bên trong như thế nào?
   * **Đáp án:** Thay vì tìm phần tử nhỏ nhất (`currentMin`) với điều kiện `if (currentMin > list[j])`, ta chuyển sang tìm phần tử **lớn nhất** (`currentMax`) bằng cách đổi điều kiện so sánh thành `if (currentMax < list[j])` và hoán đổi phần tử lớn nhất tìm được với `list[i]`.

10. **Câu 10 `[Giáo trình - §7.13.2, trang 299–300]`:** Khi chạy chương trình Java từ dòng lệnh bằng cú pháp `java Calculator 2 + 3`, tham số `args` của phương thức `main(String[] args)` có độ dài `args.length` bằng bao nhiêu và `args[0]` chứa giá trị kiểu gì?
    * **Đáp án:** `args.length` bằng `3`. Phần tử `args[0]` chứa chuỗi `"2"` (kiểu `String`, không phải kiểu `int`; muốn tính toán phải chuyển đổi qua `Integer.parseInt(args[0])`).

---

## 9. 5 bài tập thực hành tăng dần độ khó

> *Các bài tập dưới đây được tuyển chọn và điều chỉnh từ phần Programming Exercises của Chương 7 (trang 302–306), kèm hướng dẫn giải của giảng viên.*

### Bài 1 (Mức độ: Cơ bản — Dựa theo Exercise *7.1, trang 302)
**Đề bài:** Viết chương trình đọc vào số lượng sinh viên $n$, sau đó đọc điểm của $n$ sinh viên vào một mảng `double[] scores`. Tìm điểm cao nhất (`best`) và xếp loại học lực cho từng sinh viên theo quy tắc:
* Loại `A` nếu $\text{score} \ge \text{best} - 5$
* Loại `B` nếu $\text{score} \ge \text{best} - 10$
* Loại `C` nếu $\text{score} \ge \text{best} - 15$
* Loại `D` nếu $\text{score} \ge \text{best} - 20$
* Loại `F` cho các trường hợp còn lại.

**Gợi ý giải (`[Kiến thức bổ sung]`):**
* Dùng 1 vòng lặp để nhập dữ liệu và đồng thời cập nhật biến `best`.
* Dùng 1 vòng lặp thứ hai duyệt qua mảng `scores` và cấu trúc `if - else if` để in kết quả xếp loại cho từng sinh viên.

---

### Bài 2 (Mức độ: Cơ bản-Trung bình — Dựa theo Exercise *7.7, trang 303)
**Đề bài:** Viết chương trình sinh ngẫu nhiên $200$ số nguyên nằm trong đoạn $[0, 9]$ (sử dụng `(int)(Math.random() * 10)`) và đếm xem mỗi chữ số từ $0$ đến $9$ xuất hiện bao nhiêu lần.
* **Gợi ý giải (`[Kiến thức bổ sung]`):** Khai báo mảng đếm `int[] counts = new int[10];`. Mỗi lần sinh ra số `num`, tăng `counts[num]++`. Cuối cùng in ra mảng `counts`.

---

### Bài 3 (Mức độ: Trung bình — Dựa theo Exercise *7.12, trang 304)
**Đề bài:** Trong Mục §7.7, phương thức `reverse` đảo ngược mảng bằng cách tạo ra một mảng mới. Hãy viết lại phương thức `public static void reverseInPlace(int[] list)` để **đảo ngược trực tiếp ngay trên mảng truyền vào** (không cấp phát thêm mảng phụ). Viết chương trình kiểm thử với 10 số nguyên nhập từ bàn phím.
* **Gợi ý giải (`[Kiến thức bổ sung]`):** Sử dụng kỹ thuật hai con trỏ (`two pointers`): `left = 0` và `right = list.length - 1`. Chạy vòng lặp `while (left < right)`, hoán đổi `list[left]` và `list[right]`, sau đó tăng `left++` và giảm `right--`.

---

### Bài 4 (Mức độ: Trung bình-Khá — Dựa theo Exercise 7.15, trang 305)
**Đề bài:** Viết phương thức loại bỏ các phần tử trùng lặp trong một mảng số nguyên với tiêu đề chuẩn:
`public static int[] eliminateDuplicates(int[] list)`
Phương thức trả về một mảng mới có kích thước vừa khít với số lượng phần tử duy nhất tìm được.
* **Gợi ý giải (`[Kiến thức bổ sung]`):**
  1. Tạo mảng tạm `int[] temp = new int[list.length];` và biến đếm `int count = 0;`.
  2. Với mỗi phần tử `x` trong `list`, kiểm tra xem `x` đã tồn tại trong đoạn `temp[0..count-1]` chưa. Nếu chưa có, thêm `temp[count++] = x`.
  3. Tạo mảng kết quả `int[] result = new int[count];`, sao chép `count` phần tử từ `temp` sang `result` (hoặc dùng `Arrays.copyOf(temp, count)`) rồi trả về.

---

### Bài 5 (Mức độ: Nâng cao — Bài toán kinh điển Exercise **7.23: Locker Puzzle, trang 306)
**Đề bài:** Một trường học có $100$ tủ đồ (đánh số từ $L_1$ đến $L_{100}$) và $100$ học sinh ($S_1$ đến $S_{100}$). Ngày đầu tiên tất cả tủ đều đóng.
* Học sinh $S_1$ đi qua và mở tất cả các tủ.
* Học sinh $S_2$ bắt đầu từ tủ $L_2$ và đổi trạng thái (đang mở thì đóng, đang đóng thì mở) cách mỗi 2 tủ ($L_2, L_4, L_6, \dots$).
* Học sinh $S_3$ bắt đầu từ tủ $L_3$ và đổi trạng thái cách mỗi 3 tủ ($L_3, L_6, L_9, \dots$).
* Cứ tiếp tục như vậy cho đến học sinh $S_{100}$.
Hãy viết chương trình tìm và hiển thị số hiệu của tất cả các tủ còn **mở** sau khi học sinh $S_{100}$ hoàn thành lượt của mình.
* **Gợi ý giải (`[Kiến thức bổ sung]`):**
  * Dùng mảng `boolean[] lockers = new boolean[101];` (bỏ qua chỉ số `0`, dùng chỉ số `1` đến `100` cho trực quan; `false` = đóng, `true` = mở).
  * Dùng hai vòng lặp lồng nhau: vòng ngoài `student` chạy từ `1` đến `100`; vòng trong `locker` chạy từ `student` đến `100` với bước nhảy `locker += student`, cập nhật `lockers[locker] = !lockers[locker]`.
  * *(Mở rộng toán học: Các tủ còn mở chính là các số chính phương $1, 4, 9, 16, 25, 36, 49, 64, 81, 100$ vì chỉ các số này mới có lẻ ước số).*

---

## 10. Mini Project áp dụng kiến thức của chương

### Tên dự án: Hệ thống Phân tích & Xử lý Điểm Thi Bằng Mảng Một Chiều (`ExamScoreProcessor`)
* **`[Kiến thức bổ sung - Thiết kế tổng hợp toàn bộ kiến thức Chương 7]`**
* **Mô tả bài toán:** Xây dựng một ứng dụng dòng lệnh (`Console Application`) cho phép giảng viên nhập danh sách điểm thi của lớp học (hoặc nhận danh sách điểm trực tiếp từ tham số dòng lệnh `Command-Line Arguments`), thực hiện thống kê, sắp xếp bằng `Selection Sort`, tìm kiếm điểm bằng `Binary Search`, và hỗ trợ bổ sung thêm điểm mới bằng kỹ thuật `Varargs` và mở rộng mảng.
* **Các kỹ thuật Chương 7 được áp dụng:**
  1. Khai báo, khởi tạo và thao tác chỉ số mảng (`§7.2`).
  2. Duyệt mảng bằng vòng lặp `foreach` (`§7.2.7`) và tính thống kê (`§7.3`).
  3. Sao chép & mở rộng kích thước mảng (`§7.5`).
  4. Truyền mảng vào phương thức và trả về mảng mới (`§§7.6–7.7`).
  5. Danh sách đối số có độ dài biến thiên `varargs` (`§7.9`).
  6. Tìm kiếm nhị phân `Binary Search` (`§7.10.2`) và Sắp xếp chọn `Selection Sort` (`§7.11`).
  7. Sử dụng lớp tiện ích `java.util.Arrays` (`§7.12`).
  8. Xử lý tham số dòng lệnh `String[] args` (`§7.13`).

#### Mã nguồn hoàn chỉnh (`ExamScoreProcessor.java`):

```java
import java.util.Arrays;
import java.util.Scanner;

public class ExamScoreProcessor {
  public static void main(String[] args) {
    double[] scores;

    // 1. Áp dụng Command-Line Arguments (§7.13): Nếu người dùng truyền điểm qua dòng lệnh
    if (args.length > 0) {
      scores = new double[args.length];
      for (int i = 0; i < args.length; i++) {
        scores[i] = Double.parseDouble(args[i]);
      }
      System.out.println("Da nap " + scores.length + " diem tu tham so dong lenh.");
    } else {
      // Nếu không có tham số dòng lệnh, nhập từ bàn phím
      Scanner input = new Scanner(System.in);
      System.out.print("Nhap so luong sinh vien: ");
      int n = input.nextInt();
      scores = new double[n];
      System.out.print("Nhap " + n + " dau diem: ");
      for (int i = 0; i < n; i++) {
        scores[i] = input.nextDouble();
      }
    }

    // 2. Áp dụng Varargs (§7.9) và Sao chép mảng (§7.5) để bổ sung điểm thi vớt/phúc khảo
    scores = appendScores(scores, 8.5, 9.0);
    System.out.println("\nDanh sach diem sau khi bo sung (2 diem phuc khao): "
        + Arrays.toString(scores));

    // 3. Phân tích thống kê mảng bằng foreach (§7.2.7 & §7.3)
    analyzeScores(scores);

    // 4. Tạo bản sao mảng trước khi sắp xếp để giữ nguyên dữ liệu gốc (§7.5)
    double[] sortedScores = Arrays.copyOf(scores, scores.length);
    selectionSort(sortedScores); // Áp dụng Selection Sort (§7.11)
    System.out.println("Danh sach diem sau khi sap xep tang dan: "
        + Arrays.toString(sortedScores));

    // 5. Tìm kiếm nhị phân trên mảng đã sắp xếp (§7.10.2)
    double targetScore = 8.5;
    int foundIndex = binarySearch(sortedScores, targetScore);
    if (foundIndex >= 0) {
      System.out.println("Tim thay muc diem " + targetScore
          + " tai chi so " + foundIndex + " trong mang da sap xep.");
    } else {
      System.out.println("Khong tim thay muc diem " + targetScore);
    }
  }

  /** Bổ sung số lượng điểm tùy ý vào cuối mảng bằng Varargs (§7.9) và Array Copying (§7.5) */
  public static double[] appendScores(double[] original, double... extraScores) {
    double[] extended = new double[original.length + extraScores.length];
    // Sao chép mảng gốc sang mảng mới
    System.arraycopy(original, 0, extended, 0, original.length);
    // Sao chép các điểm bổ sung vào phần đuôi
    for (int i = 0; i < extraScores.length; i++) {
      extended[original.length + i] = extraScores[i];
    }
    return extended;
  }

  /** Phân tích điểm trung bình, cao nhất, thấp nhất và số lượng trên trung bình (§7.3) */
  public static void analyzeScores(double[] list) {
    if (list.length == 0) return;

    double sum = 0;
    double max = list[0];
    double min = list[0];

    for (double val : list) {
      sum += val;
      if (val > max) max = val;
      if (val < min) min = val;
    }

    double avg = sum / list.length;
    int aboveAvgCount = 0;
    for (double val : list) {
      if (val > avg) {
        aboveAvgCount++;
      }
    }

    System.out.printf("-> Diem cao nhat: %.2f | Thap nhat: %.2f | Trung binh: %.2f%n",
        max, min, avg);
    System.out.println("-> So sinh vien co diem tren trung binh: " + aboveAvgCount);
  }

  /** Thuật toán Selection Sort sắp xếp mảng tăng dần (§7.11, trang 296) */
  public static void selectionSort(double[] list) {
    for (int i = 0; i < list.length - 1; i++) {
      double currentMin = list[i];
      int currentMinIndex = i;

      for (int j = i + 1; j < list.length; j++) {
        if (currentMin > list[j]) {
          currentMin = list[j];
          currentMinIndex = j;
        }
      }

      if (currentMinIndex != i) {
        list[currentMinIndex] = list[i];
        list[i] = currentMin;
      }
    }
  }

  /** Thuật toán Binary Search tìm kiếm trên mảng double đã sắp xếp (§7.10.2, trang 294) */
  public static int binarySearch(double[] list, double key) {
    int low = 0;
    int high = list.length - 1;

    while (high >= low) {
      int mid = (low + high) / 2;
      if (key < list[mid]) {
        high = mid - 1;
      } else if (key == list[mid]) {
        return mid;
      } else {
        low = mid + 1;
      }
    }
    return -low - 1;
  }
}
```

#### Hướng dẫn biên dịch và chạy thử nghiệm:
```bash
javac ExamScoreProcessor.java
java ExamScoreProcessor 7.5 6.0 9.5 5.0 8.0
```
**Kết quả mong đợi:**
```text
Da nap 5 diem tu tham so dong lenh.

Danh sach diem sau khi bo sung (2 diem phuc khao): [7.5, 6.0, 9.5, 5.0, 8.0, 8.5, 9.0]
-> Diem cao nhat: 9.50 | Thap nhat: 5.00 | Trung binh: 7.64
-> So sinh vien co diem tren trung binh: 4
Danh sach diem sau khi sap xep tang dan: [5.0, 6.0, 7.5, 8.0, 8.5, 9.0, 9.5]
Tim thay muc diem 8.5 tai chi so 4 trong mang da sap xep.
```
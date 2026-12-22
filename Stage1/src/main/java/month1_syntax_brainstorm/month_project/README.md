# Dự án tháng 1: Bộ tiện ích Java trên dòng lệnh

Chương trình dòng lệnh gọn nhẹ, tách rõ method và lớp theo trách nhiệm, tích hợp **3 tiện ích cốt lõi** trên một **menu đơn giản**:

1. **Máy tính số học:** `+`, `-`, `*`, `/`, `%`, `^` (hỗ trợ số âm, số thực, kiểm tra chia `0`, lũy thừa biên và tràn số).
2. **Thống kê mảng số nguyên:** số phần tử, tổng, trung bình, `min`, `max`, biên độ (`range`), phân loại âm / `0` / dương và chẵn / lẻ (xử lý mảng rỗng, toàn số âm và biên `Integer.MIN_VALUE`..`Integer.MAX_VALUE`).
3. **Phân tích chuỗi:** độ dài, ký tự không khoảng trắng, số từ, nguyên âm/phụ âm/chữ số/ký tự khác, chuẩn hóa khoảng trắng, đảo ngược chuỗi và kiểm tra palindrome (xử lý chuỗi trống, toàn khoảng trắng và Unicode).

---

## 1. Cấu trúc mã nguồn

| Tệp | Vai trò |
| --- | --- |
| [CliUtilityApp.java](CliUtilityApp.java) | Điểm vào `main`, vòng lặp menu, đọc trọn dòng bằng `Scanner.nextLine()`, kiểm tra/parse đầu vào và phục hồi lỗi/EOF |
| [ArithmeticCalculator.java](ArithmeticCalculator.java) | Xử lý 6 phép toán số học `+`, `-`, `*`, `/`, `%`, `^`, lũy thừa nhị phân bằng vòng lặp `while` và kiểm tra biên toán học |
| [ArrayStatsCalculator.java](ArrayStatsCalculator.java) | Thống kê mảng số nguyên bằng `for` / `for-each`, dùng `long` tránh tràn, không biến đổi mảng gốc, xử lý an toàn mảng rỗng |
| [StringAnalyzer.java](StringAnalyzer.java) | Phân tích chuỗi bằng vòng lặp `for` và kỹ thuật hai con trỏ `while (left < right)`, xử lý an toàn chuỗi trống & khoảng trắng |
| [CliUtilityAppTest.java](../../../../../test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java) | Bộ kiểm thử đơn vị + **18 bộ input/output đầu-cuối** tự động (chạy mỗi ca trên tiến trình Java độc lập) |
| [expected-io.md](docs/expected-io.md) | Nhật ký đầy đủ input và stdout thực tế của toàn bộ **18 bộ input/output mong đợi** |

---

## 2. Biên dịch và chạy chương trình

Chạy các lệnh sau từ **thư mục gốc dự án** (`java-coding-exercises`), yêu cầu JDK 21+ (đã kiểm chứng trên OpenJDK `25.0.5.1`).

### Windows (PowerShell)

```powershell
# 1. Biên dịch mã nguồn chính và bộ kiểm thử
New-Item -ItemType Directory -Force Stage1\target\month-project-classes | Out-Null
javac -encoding UTF-8 -d Stage1\target\month-project-classes `
  Stage1\src\main\java\month1_syntax_brainstorm\month_project\*.java `
  Stage1\src\test\java\month1_syntax_brainstorm\month_project\CliUtilityAppTest.java

# 2. Bật UTF-8 cho terminal và chạy chương trình menu tương tác
chcp 65001 | Out-Null
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\month-project-classes month1_syntax_brainstorm.month_project.CliUtilityApp

# 3. Chạy lại toàn bộ kiểm thử đơn vị và 18 bộ input/output tự động
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\month-project-classes month1_syntax_brainstorm.month_project.CliUtilityAppTest
```

### Linux / macOS (Bash)

```bash
# 1. Biên dịch
mkdir -p Stage1/target/month-project-classes
javac -encoding UTF-8 -d Stage1/target/month-project-classes \
  Stage1/src/main/java/month1_syntax_brainstorm/month_project/*.java \
  Stage1/src/test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java

# 2. Chạy menu tương tác
java -cp Stage1/target/month-project-classes month1_syntax_brainstorm.month_project.CliUtilityApp

# 3. Chạy bộ kiểm thử tự động (18 bộ I/O + kiểm thử đơn vị)
java -cp Stage1/target/month-project-classes month1_syntax_brainstorm.month_project.CliUtilityAppTest
```

---

## 3. Quy ước nhập liệu & kiểm tra dữ liệu biên

| Chức năng | Quy ước nhập | Dữ liệu biên được bảo vệ |
| --- | --- | --- |
| **Menu** | Nhập `0`, `1`, `2`, `3` hoặc `exit` rồi nhấn `Enter` | Chặn chữ sai, dòng trống, số ngoài `0..3`, tràn `int`; thoát sạch khi gặp EOF (`Ctrl+Z`/`Ctrl+D`) |
| **1. Máy tính số học** | Nhập 1 dòng dạng `a phép_toán b` (cách nhau bằng dấu cách, ví dụ `-12.5 / 4`) | Chặn dòng trống, sai số lượng token, `NaN`/`Infinity`, toán tử lạ, `/ 0`, `% 0`, `0 ^ âm`, `âm ^ không nguyên`, tràn `double`; chuẩn hóa `-0.0` thành `0` |
| **2. Thống kê mảng** | Nhập 1 dòng các số nguyên `int` cách nhau bằng dấu cách; nhấn `Enter` trống cho mảng rỗng `[]` | Xử lý mảng rỗng không crash; khởi tạo `min`/`max` từ `numbers[0]` nên đúng với mảng toàn âm; tính `sum` và `range` bằng `long` tránh tràn ở `Integer.MIN_VALUE..MAX_VALUE`; chặn dấu phẩy, chữ, số thực, tràn `int` |
| **3. Phân tích chuỗi** | Nhập 1 dòng văn bản bất kỳ; nhấn `Enter` trống cho chuỗi trống `""` | Xử lý an toàn chuỗi trống `""`, chuỗi toàn khoảng trắng/tab và chuỗi tiếng Việt Unicode; bảo toàn bất biến `nguyên âm + phụ âm + chữ số + khác = ký tự không khoảng trắng` |

---

## 4. Bảng 18 bộ Input/Output mong đợi (tối thiểu 15 bộ)

Dấu `/` trong cột **Input** biểu thị xuống dòng (`Enter`), `(trống)` biểu thị nhấn `Enter` trực tiếp. Toàn bộ input và stdout nguyên văn nằm tại [expected-io.md](docs/expected-io.md).

| Bộ | Nhóm & Mục tiêu | Input | Output mong đợi (tóm tắt) | Kết quả |
| ---: | --- | --- | --- | --- |
| 1 | **Máy tính:** phép toán cơ bản (`+`, `-`, `*`, `/`) | `1 / 10 + 5 / 1 / 10 - 25 / 1 / 3.5 * 2 / 1 / 15 / 4 / 0` | `15`, `-15`, `7`, `3.75`; thoát sạch | PASS |
| 2 | **Máy tính:** số âm, `%` và `^` | `1 / -12.5 * -4 / 1 / -7 % 3 / 1 / -2 ^ 3 / 1 / 2 ^ -2 / 1 / 0 ^ 0 / 0` | `50`, `-1`, `-8`, `0.25`, `1` | PASS |
| 3 | **Máy tính:** biên toán học & tràn số | `1 / 10 / 0 / 1 / 10 % 0 / 1 / 0 ^ -2 / 1 / -4 ^ 0.5 / 1 / 1e308 * 10 / 0` | Báo đủ 5 lỗi toán học, không crash menu | PASS |
| 4 | **Máy tính:** nhập sai định dạng rồi phục hồi | `1 / (trống) / 1 / 10 + / 1 / 1 + 2 + 3 / 1 / abc + 2 / 1 / 10 & 2 / 1 / NaN + 1 / 1 / 8 * 9 / 0` | Báo 6 lỗi nhập liệu, sau đó tính đúng `8 * 9 = 72` | PASS |
| 5 | **Mảng:** mảng số dương thông thường | `2 / 2 4 6 8 10 / 0` | `count=5, sum=30, avg=6, min=2, max=10, range=8, 5 dương, 5 chẵn` | PASS |
| 6 | **Mảng:** mảng toàn số âm | `2 / -10 -3 -25 -3 / 0` | `sum=-41, avg=-10.25, min=-25, max=-3, range=22, 4 âm, 1 chẵn, 3 lẻ` | PASS |
| 7 | **Mảng:** mảng rỗng (trống & toàn dấu cách) | `2 / (trống) / 2 /     / 0` | `Mảng: []` và thông báo mảng rỗng (0 phần tử), không báo lỗi crash | PASS |
| 8 | **Mảng:** 1 phần tử âm, toàn `0`, toàn trùng | `2 / -7 / 2 / 0 0 0 / 2 / 5 5 5 / 0` | `[-7]` (`range=0`), `[0,0,0]` (`3 bằng 0, 3 chẵn`), `[5,5,5]` (`3 dương, 3 lẻ`) | PASS |
| 9 | **Mảng:** biên `Integer.MIN_VALUE..MAX_VALUE` | `2 / -2147483648 2147483647 / 2 / 2147483647 2147483647 / 0` | `sum=-1, avg=-0.5, range=4294967295`; `sum=4294967294, avg=2147483647` | PASS |
| 10 | **Mảng:** nhập sai định dạng rồi phục hồi | `2 / 1,2,3 / 2 / 10 abc 20 / 2 / 3.14 / 2 / 2147483648 / 2 / -5 0 5 / 0` | Báo 4 lỗi phần tử sai, sau đó thống kê đúng `[-5, 0, 5]` | PASS |
| 11 | **Chuỗi:** nhiều khoảng trắng, chữ số, dấu câu | `3 /   Java 25   is   fun!   / 0` | `len=23, nonWs=12, words=4, v=4, c=5, d=2, o=1`, `"Java 25 is fun!"`, `palindrome=false` | PASS |
| 12 | **Chuỗi:** chuỗi trống `""` | `3 / (trống) / 0` | `"" (chuỗi trống)`, tất cả số đếm `= 0`, `normalized=""`, `reversed=""`, `palindrome=true` | PASS |
| 13 | **Chuỗi:** chỉ gồm khoảng trắng & tab | `3 /    \t   / 0` | `len=6, nonWs=0, words=0, normalized=""`, `palindrome=true` | PASS |
| 14 | **Chuỗi:** kiểm tra Palindrome đa dạng | `3 / Never odd or even / 3 / Madam / 3 / a / 3 / Hello World / 0` | Lần lượt `true`, `true`, `true`, `false` | PASS |
| 15 | **Chuỗi:** tiếng Việt Unicode & ký hiệu | `3 / Xin chào 2026! / 3 / À á à / 0` | `len=14, nonWs=12, words=3`; `"À á à"` -> `palindrome=true` | PASS |
| 16 | **Menu:** nhập sai lựa chọn liên tiếp rồi phục hồi | `abc / (trống) / -1 / 9 / 999999999999 / 1 / 6 * 7 / 0` | Báo 5 lỗi lựa chọn, sau đó tính đúng `6 * 7 = 42` và thoát bằng `0` | PASS |
| 17 | **Menu:** luồng liên hoàn 3 tiện ích & thoát `EXIT` | `1 / 20 / 8 / 2 / -4 0 4 8 / 3 /   Java CLI   /   EXIT   ` | Tính đúng cả 3 chức năng liên tiếp không vướng `'\n'`, thoát sạch bằng `EXIT` | PASS |
| 18 | **Menu:** hết dữ liệu đột ngột (EOF) giữa thao tác | `1` *(EOF)* | Báo `Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.`, thoát mã `0`, `stderr` rỗng | PASS |

---

## 5. Giải thích vòng lặp và cách chia method

Phần này giúp giải thích rõ từng vòng lặp và cấu trúc method trong chương trình:

### 5.1. Các vòng lặp được sử dụng

1. **Vòng lặp `while (running)` điều khiển menu** (`CliUtilityApp.run`):
   - **Tại sao dùng `while`?** Vì không biết trước người dùng sẽ thao tác bao nhiêu lần trước khi chọn `0` hoặc `exit`.
   - **Điểm an toàn:** kiểm tra `!input.hasNextLine()` trước mỗi lần đọc và bọc `try-catch (IllegalArgumentException | ArithmeticException)` bên trong thân vòng lặp để lỗi nhập liệu chỉ in thông báo rồi quay lại menu, không làm dừng vòng lặp.
2. **Vòng lặp `while (remaining > 0)` tính lũy thừa nhị phân** (`ArithmeticCalculator.integerPower`):
   - **Cơ chế:** mỗi bước kiểm tra bit cuối `(remaining & 1L) == 1L` để nhân tích lũy `result *= currentBase`, bình phương `currentBase *= currentBase` và dịch phải `remaining >>= 1`.
   - **Ưu điểm:** chạy trong $O(\log |n|)$ bước (nhanh hơn nhiều so với nhân lặp $|n|$ lần) và kiểm tra `Double.isFinite` ở từng bước để phát hiện tràn số sớm.
3. **Vòng lặp `for-each` (`for (int value : numbers)`)** (`ArrayStatsCalculator.sum`, `ArrayStatsCalculator.analyze`):
   - **Tại sao dùng `for-each`?** Khi cần duyệt toàn bộ phần tử theo thứ tự mà không cần chỉ số `i` (tính tổng, đếm âm/0/dương, chẵn/lẻ), mã ngắn gọn và tránh lỗi sai chỉ số biên (`ArrayIndexOutOfBoundsException`).
4. **Vòng lặp `for` có chỉ số bắt đầu từ `1` (`for (int i = 1; i < numbers.length; i++)`)** (`ArrayStatsCalculator.min`, `ArrayStatsCalculator.max`):
   - **Tại sao khởi tạo từ `numbers[0]` rồi duyệt từ `i = 1`?** Nếu khởi tạo `max = 0` như lỗi phổ biến, mảng toàn số âm như `[-10, -3, -25]` sẽ trả sai `0`. Khởi tạo bằng `numbers[0]` đảm bảo đúng trên mọi giá trị `int`, kể cả `Integer.MIN_VALUE`.
5. **Vòng lặp `for` duyệt ký tự xuôi và ngược** (`StringAnalyzer.analyze`, `countWords`, `normalizeWhitespace`, `reverse`):
   - `countWords` dùng cờ trạng thái `boolean inWord` để chỉ tăng biến đếm tại thời điểm chuyển từ khoảng trắng sang ký tự đầu tiên của một từ.
   - `normalizeWhitespace` dùng cờ `boolean pendingSpace` để bỏ khoảng trắng đầu/cuối và gom nhiều khoảng trắng liên tiếp thành đúng 1 dấu cách `' '`.
   - `reverse` duyệt ngược từ `text.length() - 1` về `0` và nối vào `StringBuilder` (tránh tạo chuỗi tạm nhiều lần như phép `+` trong vòng lặp).
6. **Vòng lặp `while (left < right)` hai con trỏ** (`StringAnalyzer.isPalindrome`):
   - **Cơ chế:** đặt `left = 0` ở đầu và `right = text.length() - 1` ở cuối chuỗi; hai vòng `while` bên trong bỏ qua khoảng trắng từ hai phía, sau đó so sánh cặp ký tự sau `Character.toLowerCase`. Nếu khác nhau trả về `false` ngay; nếu hai con trỏ gặp nhau mà không có sai khác thì trả về `true`.

### 5.2. Nguyên tắc chia method và tách lớp

- **Tách I/O khỏi logic tính toán:** `CliUtilityApp` chỉ lo hiển thị menu, đọc từng dòng bằng `Scanner.nextLine()`, kiểm tra định dạng (`parseInt`, `parseDouble`, `parseIntArray`) và in kết quả. Toàn bộ thuật toán nằm ở 3 lớp thuần tính toán (`ArithmeticCalculator`, `ArrayStatsCalculator`, `StringAnalyzer`), không phụ thuộc `Scanner` hay `System.out`, nên dễ đọc và dễ viết unit test độc lập.
- **Mỗi method làm đúng một việc ngắn gọn:** ví dụ `handleCalculator` chỉ đọc/parse dòng biểu thức rồi gọi `ArithmeticCalculator.calculate(...)`; `ArrayStatsCalculator` tách riêng `sum`, `min`, `max`, `average`, `range` và tổng hợp bằng `analyze`.
- **Tránh lỗi tồn đọng `'\n'` của `Scanner`:** tuyệt đối không trộn `nextInt()`/`nextDouble()` với `nextLine()`. Mọi đầu vào đều đọc trọn dòng qua `nextLine()` rồi parse bằng method riêng, giúp chuyển từ nhập số (chọn menu `3`) sang nhập chuỗi (phân tích chuỗi) không bao giờ bị nuốt mất dòng nhập.

# Bộ tiện ích dòng lệnh tổng hợp Stage 1 – Tuần 4 (Thứ Bảy)

Hồ sơ mốc A4 và chốt Mini Project cuối Chặng 1 nằm tại [README A4](../a4/README.md) và [kết quả chạy lại A4](../a4/RESULTS.md).

Mã nguồn menu tổng hợp đặt tại [Stage1UtilityMenu.java](Stage1UtilityMenu.java), đi kèm bộ kiểm thử tự động **18 ca** (16 ca chính + 2 ca đầu vào lỗi bổ sung) tại [Stage1UtilityMenuTest.java](../../../../test/java/week4/saturday/Stage1UtilityMenuTest.java) và nhật ký chạy thực tế tại [input-output.md](input-output.md).

Chương trình gom đầy đủ **3 nhóm chức năng cốt lõi** của Stage 1 — **Số học**, **Mảng số nguyên**, **Chuỗi** — cùng cơ chế điều khiển `help`, `0` / `exit`, phục hồi sau nhập sai và thoát sạch khi gặp EOF.

---

## 1. Chốt menu và miền dữ liệu

Mọi chức năng đều ủy quyền trực tiếp cho các lớp tính toán đã kiểm thử từ Tuần 2–4 (không chép lại công thức trong lớp menu).

| Nhóm | Chọn | Chức năng | Miền đầu vào & quy tắc xử lý | Lớp tính toán được gọi |
| --- | --- | --- | --- | --- |
| **Số học** | `1` | Kiểm tra số nguyên tố (`isPrime`) | Một số `int` (`-2147483648..2147483647`); mọi `n < 2` trả `false`; vòng lặp `i <= n / i` không tràn `int` | `month1_syntax_brainstorm.week2.wednesday.PrimeNumbers` |
| **Số học** | `2` | Tìm ƯCLN & BCNN (`GCD / LCM`) | Hai số `long >= 0` (nhập 1 dòng cách nhau bằng dấu cách hoặc 2 dòng); `gcd(0,0)=0, lcm(0,0)=0`; từ chối số âm; bắt `ArithmeticException` nếu `lcm` vượt `Long.MAX_VALUE` (vẫn in `gcd` và tiếp tục menu) | `month1_syntax_brainstorm.week2.thursday.EuclideanGcd`, `month1_syntax_brainstorm.week2.thursday.LeastCommonMultiple` |
| **Số học** | `3` | Tổng các số chẵn `1..n` | Một số `int n >= 0`; `n = 0` hoặc `n = 1` trả `0`; tích lũy bằng `long`; từ chối `n < 0` | `month1_syntax_brainstorm.week4.friday.TimedPractice` |
| **Mảng** | `4` | Thống kê `min / max / avg / range` | Một dòng các `int` cách nhau bằng dấu cách; **bắt buộc >= 1 phần tử** (từ chối mảng rỗng); tính tổng và `range` bằng `long` tránh tràn; giữ nguyên mảng gốc | `month1_syntax_brainstorm.week3.monday.ArrayStatistics` (`min`, `max`, `average`, `range`) |
| **Mảng** | `5` | Lớn thứ hai & hai nhỏ nhất phân biệt | Một dòng `int` (dòng trống = `[]`); quét 1 lần bằng cờ `boolean` (không sentinel); mảng `< 2` giá trị phân biệt (rỗng, 1 phần tử, toàn trùng) trả `"không có"` | `month1_syntax_brainstorm.week4.monday.SecondLargestDistinct`, `month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct` |
| **Mảng** | `6` | Xoay phải mảng `k` bước | Một dòng `int` (cho phép rỗng `[]`) và `int k >= 0`; rút gọn `k % length`; từ chối `k < 0`; giữ nguyên mảng gốc | `month1_syntax_brainstorm.week4.tuesday.ArrayRightRotator` |
| **Mảng** | `7` | Chỉ số đầu tiên của phần tử lớn nhất | Một dòng `int` (cho phép rỗng `[]` → trả `-1`); so sánh ngặt `>` để giữ **chỉ số đầu tiên** khi có nhiều cực đại trùng nhau | `month1_syntax_brainstorm.week4.friday.TimedPractice` |
| **Chuỗi** | `8` | Chuẩn hóa khoảng trắng & đếm từ | Một dòng văn bản bất kỳ (cho phép rỗng hoặc toàn khoảng trắng → `'' (0 từ)`); gom cụm khoảng trắng ASCII thành 1 dấu cách và bỏ đầu/cuối | `month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer` |
| **Chuỗi** | `9` | Giới hạn chuỗi ở `n` từ đầu | Một dòng văn bản (cho phép rỗng) và `int n >= 0`; `n = 0` → `''`; `n > số từ` giữ nguyên các từ đã chuẩn hóa; từ chối `n < 0` | `month1_syntax_brainstorm.week4.wednesday.WordLimiter` |
| **Chuỗi** | `10` | Phân tích chuỗi ASCII (nguyên âm & palindrome) | Một dòng chuỗi ASCII (`0..127`, cho phép rỗng → `0` nguyên âm, `palindrome = true`); không phân biệt hoa/thường; palindrome bỏ khoảng trắng và giữ dấu câu; từ chối ký tự ngoài ASCII | `month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer` (`countVowels`, `isPalindrome`) |
| **Điều khiển** | `help` | Xem hướng dẫn & miền dữ liệu | Không phân biệt hoa/thường, bỏ khoảng trắng hai đầu | `Stage1UtilityMenu.showHelp` |
| **Điều khiển** | `0` / `exit` | Thoát chương trình | Không phân biệt hoa/thường với `exit`, kết thúc sạch vòng lặp | Thoát `run(...)` |

---

## 2. Tổ chức method rõ ràng

[Stage1UtilityMenu.java](Stage1UtilityMenu.java) tách bạch 6 nhóm phương thức theo đúng trách nhiệm đơn lẻ:

1. **Vòng lặp điều khiển & phân phối (`main`, `run`, `isExitCommand`, `isHelpCommand`, `dispatchChoice`):**
   - `main` tạo `Scanner` và `PrintStream` với `StandardCharsets.UTF_8` rồi gọi `run`.
   - `run` đọc trọn từng dòng bằng `nextLine()`, kiểm tra `exit`/`help`/`0`, parse lựa chọn và bọc lời gọi `dispatchChoice` trong `try-catch (IllegalArgumentException | ArithmeticException)` cùng `catch (NoSuchElementException)` để phục hồi lỗi và xử lý EOF mà không bao giờ crash.
2. **Bộ phân tích & kiểm tra đầu vào (`parseIntLine`, `parseLongLine`, `parseIntArrayLine`, `readTwoLongs`, `readRequiredLine`):**
   - Ba hàm `parse*` là `public static` để kiểm thử đơn vị độc lập.
   - Quy ước mảng: nhập toàn bộ phần tử trên **một dòng**, cách nhau bằng khoảng trắng (`\s+`); dòng trống = `[]`; dấu phẩy (`1,2,3`), chữ (`abc`) hay tràn `int` (`2147483648`) đều bị chặn với thông báo cụ thể.
3. **Nhóm xử lý Số học:** `handlePrimeCheck`, `handleGcdLcm`, `handleSumEven`.
4. **Nhóm xử lý Mảng:** `handleArrayStats`, `handleDistinctExtremes`, `handleRotateRight`, `handleFirstIndexOfMax`.
5. **Nhóm xử lý Chuỗi:** `handleNormalizeText`, `handleLimitWords`, `handleAsciiAnalysis`.
6. **Hiển thị giao diện:** `showMenu`, `showHelp`.

---

## 3. Biên dịch và chạy

Chạy các lệnh sau từ **thư mục gốc dự án** (`java-coding-exercises`).

### Windows (PowerShell)

```powershell
# 1. Tạo thư mục build và biên dịch chương trình cùng bộ kiểm thử 16 ca
New-Item -ItemType Directory -Force Stage1\target\week4-saturday-classes | Out-Null
javac -encoding UTF-8 -d Stage1\target\week4-saturday-classes `
  Stage1\src\main\java\week2\wednesday\PrimeNumbers.java `
  Stage1\src\main\java\week2\thursday\EuclideanGcd.java `
  Stage1\src\main\java\week2\thursday\LeastCommonMultiple.java `
  Stage1\src\main\java\week3\monday\ArrayStatistics.java `
  Stage1\src\main\java\week3\wednesday\AsciiTextAnalyzer.java `
  Stage1\src\main\java\week4\monday\SecondLargestDistinct.java `
  Stage1\src\main\java\week4\monday\TwoSmallestDistinct.java `
  Stage1\src\main\java\week4\tuesday\ArrayRightRotator.java `
  Stage1\src\main\java\week4\wednesday\WhitespaceNormalizer.java `
  Stage1\src\main\java\week4\wednesday\WordLimiter.java `
  Stage1\src\main\java\week4\friday\TimedPractice.java `
  Stage1\src\main\java\week4\saturday\Stage1UtilityMenu.java `
  Stage1\src\test\java\week4\saturday\Stage1UtilityMenuTest.java

# 2. Chạy menu tương tác (nhớ bật UTF-8 cho console Windows nếu cần)
chcp 65001 | Out-Null
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-saturday-classes week4.saturday.Stage1UtilityMenu

# 3. Chạy lại tự động toàn bộ 16 ca kiểm thử + kiểm thử đơn vị
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-saturday-classes week4.saturday.Stage1UtilityMenuTest
```

### Linux / macOS (Bash)

```bash
mkdir -p Stage1/target/week4-saturday-classes
javac -encoding UTF-8 -d Stage1/target/week4-saturday-classes \
  Stage1/src/main/java/week2/wednesday/PrimeNumbers.java \
  Stage1/src/main/java/week2/thursday/EuclideanGcd.java \
  Stage1/src/main/java/week2/thursday/LeastCommonMultiple.java \
  Stage1/src/main/java/week3/monday/ArrayStatistics.java \
  Stage1/src/main/java/week3/wednesday/AsciiTextAnalyzer.java \
  Stage1/src/main/java/week4/monday/SecondLargestDistinct.java \
  Stage1/src/main/java/week4/monday/TwoSmallestDistinct.java \
  Stage1/src/main/java/week4/tuesday/ArrayRightRotator.java \
  Stage1/src/main/java/week4/wednesday/WhitespaceNormalizer.java \
  Stage1/src/main/java/week4/wednesday/WordLimiter.java \
  Stage1/src/main/java/week4/friday/TimedPractice.java \
  Stage1/src/main/java/week4/saturday/Stage1UtilityMenu.java \
  Stage1/src/test/java/week4/saturday/Stage1UtilityMenuTest.java

java -cp Stage1/target/week4-saturday-classes week4.saturday.Stage1UtilityMenu
java -cp Stage1/target/week4-saturday-classes week4.saturday.Stage1UtilityMenuTest
```

*(Tùy chọn nếu máy có Maven `mvn`: chạy `mvn -pl Stage1 test-compile` rồi chạy `java -cp Stage1/target/classes:Stage1/target/test-classes week4.saturday.Stage1UtilityMenuTest`, trên Windows đổi `:` thành `;`.)*

---

## 4. Bảng 18 ca kiểm thử (16 ca chính + 2 ca đầu vào lỗi bổ sung) và kết quả chạy lại

Trong cột **Input**, dấu `/` biểu thị xuống dòng (`Enter`) và `(trống)` biểu thị dòng rỗng. Toàn bộ input/stdout nguyên văn của 18 ca được lưu tại [input-output.md](input-output.md).

| Ca | Nhóm & mục tiêu kiểm tra | Input | Kết quả mong đợi & thực nhận | Lần hiện menu | Số lỗi | Trạng thái |
| ---: | --- | --- | --- | ---: | ---: | --- |
| 1 | **Số học – `isPrime` (chia miền):** âm, `0`, `1`, `2`, hợp số `49`, `Integer.MAX_VALUE`, thoát `0` | `1 / -7 / 1 / 0 / 1 / 1 / 1 / 2 / 1 / 49 / 1 / 2147483647 / 0` | `false`, `false`, `false`, `true`, `false`, `true`; thoát sạch | 7 | 0 | PASS (exit `0`) |
| 2 | **Số học – `GCD/LCM` (chia miền):** dương 1 dòng, có `0` (2 dòng), `(0, 0)` | `2 / 48 18 / 2 / 0 / 15 / 2 / 0 0 / 0` | `gcd=6, lcm=144`; `gcd=15, lcm=0`; `gcd=0, lcm=0` | 4 | 0 | PASS (exit `0`) |
| 3 | **Số học – `GCD/LCM` (âm & tràn `LCM`):** từ chối âm, tràn `long` ở `lcm` không làm dừng menu | `2 / -4 6 / 2 / 3000000000 4000000001 / 0` | Báo lỗi số âm; in `gcd = 1` và báo `Lỗi: BCNN ... vượt quá Long.MAX_VALUE.` | 3 | 2 | PASS (exit `0`) |
| 4 | **Số học – Tổng số chẵn `1..n` (chia miền & âm):** `-5`, `0`, `1`, `9`, `10`, `1000000` | `3 / -5 / 3 / 0 / 3 / 1 / 3 / 9 / 3 / 10 / 3 / 1000000 / 0` | Từ chối `-5`; các kết quả lần lượt `0`, `0`, `20`, `30`, `250000500000` | 7 | 1 | PASS (exit `0`) |
| 5 | **Mảng – Thống kê (chia miền & âm):** dương, toàn âm, 1 phần tử, `MIN_VALUE..MAX_VALUE` | `4 / 2 4 6 / 4 /   -3   -8  -1   / 4 / -5 / 4 / -2147483648 2147483647 / 0` | `min=2,max=6,avg=4.0,range=4`; `min=-8,max=-1,avg=-4.0,range=7`; `min=-5,max=-5,avg=-5.0,range=0`; `avg=-0.5,range=4294967295` | 5 | 0 | PASS (exit `0`) |
| 6 | **Mảng – Thống kê (rỗng, trùng & nhập sai):** mảng rỗng, `[4,4,4]`, dấu phẩy, chữ, tràn `int` | `4 / (trống) / 4 / 4 4 4 / 4 / 1,2,3 / 4 / 1 abc 3 / 4 / 2147483648 / 0` | Từ chối rỗng; `[4,4,4]` ra `min=4,max=4,avg=4.0,range=0`; báo lỗi `"1,2,3"`, `"abc"`, `"2147483648"` | 6 | 4 | PASS (exit `0`) |
| 7 | **Mảng – Phân biệt (trùng, âm, biên `int`):** lớn thứ hai & hai nhỏ nhất phân biệt | `5 / 5 5 3 / 5 / -1 -2 -2 / 5 / -2147483648 0 2147483647 / 0` | `3 \| 3, 5`; `-2 \| -2, -1`; `0 \| -2147483648, 0` | 4 | 0 | PASS (exit `0`) |
| 8 | **Mảng – Phân biệt (rỗng, 1 phần tử, toàn trùng):** không có đủ 2 giá trị phân biệt | `5 / (trống) / 5 / 7 / 5 / 7 7 7 / 0` | Cả 3 ca đều trả `lớn thứ hai phân biệt: không có \| hai nhỏ nhất phân biệt: không có` | 4 | 0 | PASS (exit `0`) |
| 9 | **Mảng – Xoay phải `k` bước (chia miền `k`, âm & rỗng):** `k = 0, 5, 7, -2` và mảng `[]` | `6 / 1 2 3 4 5 / 0 / 6 / 1 2 3 4 5 / 5 / 6 / 1 2 3 4 5 / 7 / 6 / 1 2 3 4 5 / -2 / 6 / (trống) / 4 / 0` | `[1,2,3,4,5]`, `[1,2,3,4,5]`, `[4,5,1,2,3]`, báo lỗi `k = -2`, `[]` | 6 | 1 | PASS (exit `0`) |
| 10 | **Mảng – `firstIndexOfMax` (rỗng, trùng cực đại, âm):** giữ chỉ số xuất hiện đầu tiên | `7 / (trống) / 7 / 3 9 9 / 7 / -10 -2 -2 -5 / 7 / 9 9 9 / 0` | `-1 (mảng rỗng)`, `1 (giá trị = 9)`, `1 (giá trị = -2)`, `0 (giá trị = 9)` | 5 | 0 | PASS (exit `0`) |
| 11 | **Chuỗi – Chuẩn hóa & đếm từ (tab, rỗng, toàn khoảng trắng):** gom khoảng trắng ASCII | `8 /   Java\t  is   fun   / 8 / (trống) / 8 /    \t    / 0` | `'Java is fun' (3 từ)`, `'' (0 từ)`, `'' (0 từ)` | 4 | 0 | PASS (exit `0`) |
| 12 | **Chuỗi – Giới hạn `n` từ (chia miền `n`, âm & rỗng):** `n = 0, 2, 10, -1` và chuỗi rỗng | `9 /   one   two  three  four  / 0 / ... / 2 / ... / 10 / ... / -1 / 9 / (trống) / 3 / 0` | `''`, `'one two'`, `'one two three four'`, báo lỗi `n = -1`, `''` | 6 | 1 | PASS (exit `0`) |
| 13 | **Chuỗi – Phân tích ASCII (rỗng, dấu câu, ngoài ASCII):** nguyên âm & palindrome | `10 / Never odd or even / 10 / (trống) / 10 / ! a / 10 / Tiếng Việt / 0` | `6, true`; `0, true`; `1, false`; báo lỗi ký tự ngoài ASCII | 5 | 1 | PASS (exit `0`) |
| 14 | **Điều khiển – Nhập sai lựa chọn liên tiếp rồi khôi phục:** chữ, vượt miền, âm, rỗng, tràn | `x / 99 / -1 / (trống) / 999999999999 /   1   / 29 /  0 ` | Báo đủ 5 lỗi lựa chọn, sau đó tính đúng `isPrime(29) = true` và thoát bằng ` 0 ` | 7 | 5 | PASS (exit `0`) |
| 15 | **Điều khiển – `sai` → `HELP` → chuỗi → `EXIT`:** không phân biệt hoa/thường, không vướng newline | `sai /   HELP   / 8 /   Hello   Stage1   /   EXIT  ` | Báo 1 lỗi cho `"sai"`, in hướng dẫn, chuẩn hóa `'Hello Stage1' (2 từ)`, thoát bằng `EXIT` | 4 | 1 | PASS (exit `0`) |
| 16 | **Điều khiển – Thiếu dữ liệu đột ngột (EOF giữa thao tác):** chọn `4` rồi kết thúc luồng | `4` *(EOF)* | Báo `Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.`, không in kết quả sai, thoát sạch | 1 | 1 | PASS (exit `0`) |

### Hai ca đầu vào lỗi bổ sung cho mốc kiểm tra tuần 4 (Ca 17 – Ca 18)

| Ca mới | Input | Kết quả mong đợi & thực nhận | Lần hiện menu | Số lỗi | Mã thoát / `stderr` |
| --- | --- | --- | ---: | ---: | --- |
| **Ca 17 (Lỗi bổ sung 1)** – Tham số sai định dạng trên cả 3 nhóm rồi phục hồi hợp lệ | `1 / 3.14 / 1 / 10 20 / 2 / (trống) / 2 / 1 2 3 / 2 / 48 / xyz / 6 / 1 2 3 / 2147483648 / 9 / Java Stage 1 / hai / 2 / 24 36 / 0` | Chặn đúng cả 7 lỗi (`"3.14"`, `"10 20"`, dòng trống, thừa token `"1 2 3"`, `"xyz"` ở dòng 2, tràn `int` `"2147483648"` ở `k`, `"hai"` ở `n`), sau đó tính đúng `gcd(24, 36) = 12`, `lcm(24, 36) = 72` và thoát gọn | 9 | 7 | `0` / Rỗng |
| **Ca 18 (Lỗi bổ sung 2)** – Thiếu dữ liệu đột ngột (EOF) ở bước 2 của thao tác xoay phải mảng | `6 / 1 2 3 4` *(EOF trước khi nhập `k`)* | Báo `Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.`, không in kết quả xoay sai, in đúng 1 dòng `Kết thúc chương trình.` | 1 | 1 | `0` / Rỗng |

### Độ phủ yêu cầu kiểm tra

- **Nhập sai:** Ca 3 (số âm, tràn `lcm`), Ca 6 (rỗng ở mục 4, dấu phẩy, chữ, tràn `int`), Ca 9 (`k < 0`), Ca 12 (`n < 0`), Ca 13 (ngoài ASCII), Ca 14 (5 loại lựa chọn sai liên tiếp), Ca 15 (lệnh `"sai"`), **Ca 17** (7 lỗi định dạng tham số trên cả 3 nhóm + phục hồi), **Ca 18** (EOF ở bước 2).
- **Thoát:** Thoát bằng `0` (Ca 1–14, Ca 17), thoát bằng `exit`/`EXIT` (Ca 15), thoát an toàn khi EOF (Ca 16, Ca 18 và phiên EOF ngay ở menu).
- **Chia miền dữ liệu:** Ca 1 (`isPrime`: `<2`, `=2`, hợp số, `Integer.MAX_VALUE`), Ca 2–3 (`GCD/LCM`: dương, một số `0`, `(0,0)`, âm, tràn `long`), Ca 4 (`sumEvenUpTo`: âm, `0`, `1`, lẻ, chẵn, `1000000`), Ca 5 (dương, âm, 1 phần tử, `MIN..MAX`), Ca 9 (`k = 0`, `k = len`, `k > len`, `k < 0`), Ca 12 (`n = 0`, `n < len`, `n > len`, `n < 0`).
- **Rỗng:** Ca 6 (từ chối rỗng ở thống kê), Ca 8 (`[]` → `"không có"`), Ca 9 (`[]` xoay vẫn `[]`), Ca 10 (`[]` → `-1`), Ca 11–13 (chuỗi rỗng và chuỗi toàn khoảng trắng), Ca 17 (dòng trống ở `GCD/LCM`).
- **Âm:** Ca 1 (`-7`), Ca 3 (`-4`), Ca 4 (`-5`), Ca 5 (`[-3, -8, -1]`, `[-5]`, `MIN_VALUE`), Ca 7 (`[-1, -2, -2]`), Ca 9 (`k = -2`), Ca 10 (`[-10, -2, -2, -5]`), Ca 12 (`n = -1`), Ca 14 (`-1`).
- **Trùng:** Ca 6 (`[4, 4, 4]`), Ca 7 (`[5, 5, 3]`, `[-1, -2, -2]`), Ca 8 (`[7, 7, 7]`), Ca 10 (`[3, 9, 9]`, `[-10, -2, -2, -5]`, `[9, 9, 9]`).

### Kết quả thực chạy bộ kiểm thử (2026-12-11, `javac 25.0.5.1`)

```text
PASS: Ca 1 - Số học isPrime: chia miền (âm, 0, 1, 2, hợp số 49, Integer.MAX_VALUE) rồi thoát 0
PASS: Ca 2 - Số học GCD/LCM: chia miền dương (1 dòng), có 0 (2 dòng) và (0, 0)
PASS: Ca 3 - Số học GCD/LCM: từ chối số âm và xử lý tràn LCM không làm dừng menu
PASS: Ca 4 - Số học tổng số chẵn 1..n: chia miền (âm bị từ chối, 0, 1, lẻ 9, chẵn 10, lớn 1000000)
PASS: Ca 5 - Mảng thống kê: mảng dương, toàn số âm, 1 phần tử và biên Integer.MIN/MAX
PASS: Ca 6 - Mảng thống kê: từ chối rỗng, chấp nhận toàn trùng, từ chối dấu phẩy/chữ/tràn int
PASS: Ca 7 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: trùng, toàn số âm và biên int
PASS: Ca 8 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: rỗng, 1 phần tử và toàn phần tử trùng
PASS: Ca 9 - Mảng xoay phải k bước: chia miền k (0, = length, > length, âm bị từ chối) và mảng rỗng
PASS: Ca 10 - Mảng chỉ số đầu tiên của phần tử lớn nhất: rỗng, trùng cực đại, toàn âm trùng
PASS: Ca 11 - Chuỗi chuẩn hóa khoảng trắng & đếm từ: nhiều khoảng trắng/tab, chuỗi rỗng và toàn khoảng trắng
PASS: Ca 12 - Chuỗi giới hạn n từ: chia miền n (0, nhỏ hơn, lớn hơn số từ, âm bị từ chối) và chuỗi rỗng
PASS: Ca 13 - Chuỗi phân tích ASCII: palindrome hợp lệ, chuỗi rỗng, có dấu câu và từ chối ngoài ASCII
PASS: Ca 14 - Nhập sai lựa chọn menu liên tiếp (chữ, vượt miền, âm, rỗng, tràn int) rồi khôi phục và thoát 0
PASS: Ca 15 - Điều khiển sai -> HELP -> chạy chuỗi không vướng newline -> EXIT (không phân biệt hoa/thường)
PASS: Ca 16 - Thiếu dữ liệu đột ngột (EOF giữa thao tác mảng) thoát an toàn với mã 0 và stderr rỗng
PASS: Ca 17 (Lỗi bổ sung 1) - Tham số sai định dạng trên cả 3 nhóm (số thực, dư token, dòng trống, tràn int k, chữ n) rồi phục hồi hợp lệ
PASS: Ca 18 (Lỗi bổ sung 2) - Thiếu dữ liệu đột ngột (EOF) ở bước 2 của thao tác xoay phải mảng (đã nhập mảng nhưng thiếu k)
Đạt 18/18 ca đầu-cuối (16 ca chính + 2 ca đầu vào lỗi bổ sung), kiểm thử đơn vị bộ parse và bất biến mảng.
```

---

## 5. Kịch bản demo 5 phút

| Mốc thời gian | Nội dung trình bày | Thao tác / Dữ liệu nhập trực tiếp | Điểm nhấn cần giải thích |
| --- | --- | --- | --- |
| **0:00 – 0:45** | Giới thiệu kiến trúc & biên dịch | Mở [Stage1UtilityMenu.java](Stage1UtilityMenu.java) lướt 6 nhóm method; chạy lệnh `javac` và khởi chạy menu | Tách biệt rõ I/O + điều phối menu với các lớp tính toán Tuần 2–4; luôn đọc dòng bằng `nextLine()` rồi parse. |
| **0:45 – 1:45** | Demo **Nhóm 1: Số học** (chia miền, âm, tràn số) | `1` → `-7` (`false`), `1` → `2147483647` (`true`); `2` → `48 18` (`gcd=6, lcm=144`), `2` → `-4 6` (lỗi âm), `2` → `3000000000 4000000001` (`gcd=1`, báo tràn `lcm`); `3` → `10` (`30`) | Minh họa chia miền dữ liệu (`<2`, `MAX_VALUE`, số âm), `i <= n / i` không tràn `int`, tích lũy `long` và bắt `ArithmeticException` ở `lcm` không làm crash menu. |
| **1:45 – 3:00** | Demo **Nhóm 2: Mảng** (rỗng, âm, trùng, xoay `k`) | `4` → *(Enter trống)* (lỗi rỗng), `4` → `-3 -8 -1` (`min=-8, max=-1, avg=-4.0, range=7`); `5` → `7 7 7` (`không có`), `5` → `-1 -2 -2` (`-2 \| -2, -1`); `6` → `1 2 3 4 5` rồi `k = 7` (`[4, 5, 1, 2, 3]`); `7` → `3 9 9` (chỉ số đầu `1`) | Nhấn mạnh quy ước nhập 1 dòng; dùng cờ boolean không sentinel cho `MIN_VALUE`/âm/trùng; `k % length`; so sánh ngặt `>` giữ chỉ số đầu tiên của cực đại; không biến đổi mảng gốc. |
| **3:00 – 4:00** | Demo **Nhóm 3: Chuỗi** (rỗng, dấu câu, ASCII) | `8` → `  Java   is   fun  ` (`'Java is fun' (3 từ)`); `9` → `one two three four` rồi `n = 2` (`'one two'`); `10` → `Never odd or even` (`6, true`), `10` → `Tiếng Việt` (báo lỗi ngoài ASCII) | Không dính ký tự `'\n'` sau khi nhập lựa chọn số; quy tắc rõ giữa `WhitespaceNormalizer` (chuỗi bất kỳ) và `AsciiTextAnalyzer` (chặn ngoài `0..127`). |
| **4:00 – 4:35** | Demo **Nhập sai, `help` và thoát** | Nhập `x`, nhập `99`, nhập `1` → `3.14` (lỗi định dạng), nhập `help`, rồi nhập `exit` | Vòng lặp tự phục hồi sau mọi đầu vào sai, không crash, in hướng dẫn rõ ràng và thoát sạch bằng `exit` (hoặc `0`). |
| **4:35 – 5:00** | Chạy lại tự động 18 ca kiểm thử | Chạy `java ... week4.saturday.Stage1UtilityMenuTest` | Khẳng định `18/18 ca đầu-cuối PASS` (16 ca chính + 2 ca đầu vào lỗi bổ sung), mã thoát `0`, `stderr` rỗng, kèm unit test bộ parse và bất biến mảng. |

---

## 6. Rà soát và sửa lỗi cốt lõi trước khi tự chấm

Tất cả các lỗi cốt lõi thường gặp của Stage 1 đã được kiểm tra và xử lý trước khi chốt bản nộp:

- **Tránh lỗi tồn đọng `'\n'` (newline pitfall):** tuyệt đối không dùng `Scanner.nextInt()`/`nextLong()`; mọi dòng đều đọc bằng `nextLine()` rồi parse bằng `parseIntLine`/`parseLongLine`/`parseIntArrayLine`, nhờ đó đọc chuỗi ngay sau lựa chọn số không bao giờ bị nuốt dòng rỗng (đã kiểm chứng ở Ca 11, Ca 12, Ca 13, Ca 15, Ca 17).
- **So sánh chuỗi an toàn:** kiểm tra lệnh `help` và `exit` bằng `COMMAND_HELP.equalsIgnoreCase(rawChoice)` và `COMMAND_EXIT.equalsIgnoreCase(rawChoice)` sau khi `trim()`, không dùng `==`.
- **Không tràn số ở phép toán số học và mảng:** `PrimeNumbers.isPrime` dùng `i <= n / i`; `TimedPractice.sumEvenUpTo` và `ArrayStatistics.average`/`range` tích lũy bằng `long`; `handleGcdLcm` bắt riêng `ArithmeticException` từ `LeastCommonMultiple.lcm` để vẫn in `gcd` và giữ menu chạy tiếp (Ca 1, Ca 3, Ca 4, Ca 5).
- **Không dùng giá trị sentinel sai trên mảng âm/biên:** `SecondLargestDistinct` và `TwoSmallestDistinct` dùng cờ `boolean` nên xử lý chính xác `[-1, -2, -2]`, `Integer.MIN_VALUE`, `Integer.MAX_VALUE` và mảng toàn trùng (Ca 7, Ca 8).
- **Giữ đủ cận trên và chỉ số đầu tiên của cực đại:** `sumEvenUpTo` duyệt `value <= n` (không bỏ sót `n` chẵn) và `firstIndexOfMax` so sánh ngặt `>` (không ghi đè sang chỉ số sau khi trùng cực đại) — đã kiểm chứng ở Ca 4 và Ca 10.
- **Kiểm soát rỗng/âm/sai định dạng & EOF:** phân biệt đúng hợp đồng chấp nhận hay từ chối mảng/chuỗi rỗng; chặn số âm ở `GCD/LCM`, `sumEvenUpTo`, `k`, `n`; chặn dấu phẩy/số thực/dư token/chữ/tràn `int`; bắt EOF ở cả lời nhắc menu, bước 1 lẫn bước 2 của thao tác nhiều đầu vào để thoát với mã `0` và `stderr` rỗng (Ca 3, Ca 6, Ca 9, Ca 12, Ca 13, Ca 14, Ca 16, Ca 17, Ca 18).
- **Sửa lỗi kỹ thuật trong bộ kiểm thử tiến trình con:** khi chạy 18 tiến trình con trên Windows, output vượt quá bộ đệm pipe 4 KB sẽ gây treo nếu gọi `waitFor` trước khi đọc `stdout`/`stderr`. Đã sửa `Stage1UtilityMenuTest.executeCase` để đọc đồng thời `stdout` và `stderr` bằng `CompletableFuture` trước khi `waitFor`, bảo đảm toàn bộ 18 ca chạy hoàn tất ổn định trong vài giây.

---

## 7. Chốt Mini Project cuối Chặng 1 & Rubric tự chấm

Tuần 4 là tuần kết thúc **Chặng 1 (Stage 1: Tuần 1–4)**. Chi tiết hồ sơ nộp mốc A4, kết quả chạy toàn bộ 8 bộ test Tuần 4 và bảng chấm Rubric cuối chặng được lưu đầy đủ tại [README A4](../a4/README.md) và [RESULTS A4](../a4/RESULTS.md). Tóm tắt tự chấm:

| Tiêu chí Rubric cuối Chặng 1 | Trọng số | Tự chấm | Bằng chứng xác minh |
| --- | ---: | ---: | --- |
| 1. Đầy đủ 3 nhóm chức năng Số học – Mảng – Chuỗi | 25 | 25 | 10 chức năng (`1–10`) + `help` + `0 / exit` trong `Stage1UtilityMenu` |
| 2. Tổ chức method rõ ràng & tái sử dụng lớp tính toán | 20 | 20 | 6 nhóm method tách trách nhiệm; ủy quyền trực tiếp cho 10 lớp Tuần 2–4; bất biến mảng được test |
| 3. Xử lý nhập sai, chia miền dữ liệu, rỗng/âm/trùng & EOF | 25 | 25 | Phục hồi sau mọi lỗi cú pháp/miền/tràn số; thoát sạch mã `0`, `stderr` rỗng (Ca 3, 6, 9, 12–18) |
| 4. Bộ kiểm thử tự động >= 15 ca + 2 ca lỗi bổ sung | 15 | 15 | `18/18` ca đầu-cuối PASS (`Stage1UtilityMenuTest`) + 7 bộ test khác của Tuần 4 đều PASS |
| 5. Tài liệu README biên dịch/chạy, bảng ca & demo 5 phút | 15 | 15 | `../a4/README.md`, `input-output.md`, `week4/a4/README.md` và `week4/a4/RESULTS.md` khớp thực chạy |
| **Tổng điểm tự chấm** | **100** | **100** | **Đạt (hoàn tất Mini Project & Rubric cuối Chặng 1)** |


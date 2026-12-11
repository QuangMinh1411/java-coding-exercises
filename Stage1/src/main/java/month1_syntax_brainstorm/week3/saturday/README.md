# Bộ tiện ích Java trên dòng lệnh - Tuần 3

Hồ sơ nộp A4 và phần Bài 2 buổi D6 (thứ Ba) được chốt trong [README A4](../a4/README.md) và [kết quả chạy lại A4](../a4/RESULTS.md).

Chạy `main` của [UtilityMenu.java](UtilityMenu.java).
Chương trình tiếp nối bộ tiện ích dòng lệnh Tuần 1–2 (`TemperatureAreaMenu` và `MathMenu`), bổ sung 4 chức năng mới về mảng một chiều và chuỗi ASCII: **min/max/avg**, **đảo mảng**, **đếm nguyên âm** và **kiểm tra palindrome**.

Kiến thức áp dụng từ [SIngleArray.md](../SIngleArray.md):
- Khởi tạo, duyệt mảng một chiều bằng vòng lặp `for` / `foreach` (§§7.2–7.3).
- Truyền mảng vào phương thức (`pass-by-value` với tham chiếu mảng) và đảo mảng tại chỗ bằng hai con trỏ (§7.6, Bài 3 / Exercise \*7.12).
- Định dạng mảng bằng `Arrays.toString` (§7.12).
- So sánh lựa chọn menu chuỗi bằng `CONSTANT.equals(choice)` để an toàn với `null` và không dùng `==` trên `String`.

## Chức năng, miền đầu vào và phân tách trách nhiệm

`UtilityMenu` chỉ đọc dữ liệu theo từng dòng, phân tích cú pháp đầu vào, điều phối menu và in kết quả.
Mọi phép tính đều gọi lại các lớp tính toán đã viết ở các buổi trước (không chép lại công thức).

| Chọn | Chức năng | Miền đầu vào và quy tắc | Lớp tính toán được gọi |
| --- | --- | --- | --- |
| `1` | Celsius sang Fahrenheit | Một số thực `double` (cho phép âm, dùng dấu chấm thập phân) | `month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle` |
| `2` | Diện tích hình chữ nhật | Hai số thực `double` > 0 (cùng dòng cách nhau bằng khoảng trắng hoặc hai dòng) | `month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle` |
| `3` | Kiểm tra số nguyên tố (`isPrime`) | Một số nguyên `int` (`-2147483648` đến `2147483647`), `n < 2` trả `false` | `month1_syntax_brainstorm.week2.wednesday.PrimeNumbers` |
| `4` | Ước chung lớn nhất (`GCD`) | Hai số nguyên `long` >= 0, `gcd(0, 0) = 0`, từ chối số âm | `month1_syntax_brainstorm.week2.thursday.EuclideanGcd` |
| `5` | Min / max / trung bình mảng `int[]` | Một dòng các số nguyên `int` cách nhau bằng khoảng trắng; bắt buộc >= 1 phần tử | `month1_syntax_brainstorm.week3.monday.ArrayStatistics` (`min`, `max`, `average`) |
| `6` | Đảo ngược mảng `int[]` tại chỗ | Một dòng các số nguyên `int` cách nhau bằng khoảng trắng; dòng trống cho mảng `[]` | `month1_syntax_brainstorm.week3.tuesday.ArrayReverseAndSearch` |
| `7` | Đếm nguyên âm (`a, e, i, o, u`) | Một dòng chuỗi ASCII (mã `0..127`), không phân biệt hoa/thường; cho phép chuỗi rỗng | `month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer` |
| `8` | Kiểm tra palindrome | Một dòng chuỗi ASCII (mã `0..127`), bỏ qua khoảng trắng, không phân biệt hoa/thường, giữ dấu câu | `month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer` |
| `0` | Thoát | Không nhập thêm | Kết thúc vòng lặp |

Menu xuất hiện lại sau mỗi lần tính toán hoặc sau mỗi lỗi đầu vào (chọn sai mục, mảng rỗng ở mục 5, sai cú pháp mảng, ký tự ngoài ASCII...). Nếu luồng nhập kết thúc đột ngột trước khi chọn `0`, chương trình thông báo thiếu dữ liệu và kết thúc với mã thoát `0`.

## Cú pháp nhập mảng đơn giản và ví dụ

Cú pháp được chọn cho cả mục `5` (min/max/avg) và mục `6` (đảo mảng):
- **Nhập tất cả phần tử trên một dòng duy nhất, cách nhau bằng khoảng trắng** (không cần nhập trước kích thước `n`, không dùng dấu phẩy `,` hay ngoặc vuông `[...]`).
- Khoảng trắng thừa ở đầu dòng, cuối dòng hoặc giữa các số đều được tự động bỏ qua.
- Nhấn Enter ngay (dòng trống) biểu thị mảng rỗng `[]`:
  - Ở mục `5`: báo lỗi `Lỗi: Mảng phải có ít nhất một phần tử.` và quay lại menu.
  - Ở mục `6`: trả về `Mảng sau khi đảo: []`.

Ví dụ nhập hợp lệ và không hợp lệ:

| Dữ liệu nhập (1 dòng) | Mảng phân tích (`parseIntArray`) | Ghi chú |
| --- | --- | --- |
| `2 4 6` | `[2, 4, 6]` | Mảng dương tiêu chuẩn: `min = 2, max = 6, avg = 4.0`; đảo thành `[6, 4, 2]` |
| `  -3   -8  -1  ` | `[-3, -8, -1]` | Hỗ trợ số âm và nhiều khoảng trắng liên tiếp: `min = -8, max = -1, avg = -4.0` |
| `-5` | `[-5]` | Mảng 1 phần tử: `min = -5, max = -5, avg = -5.0`; đảo giữ nguyên `[-5]` |
| *(dòng trống)* | `[]` | Mục `5` báo lỗi mảng rỗng; mục `6` trả về `[]` |
| `1,2,3` | *Lỗi định dạng* | Báo lỗi vì dùng dấu phẩy thay cho khoảng trắng, quay lại menu |
| `1 abc 3` | *Lỗi định dạng* | Báo lỗi vì `abc` không phải số nguyên `int`, quay lại menu |

### Ví dụ nhanh một phiên nhập liệu

```text
5
2 4 6
6
1 2 3 4
7
Hello Java
8
Never odd or even
0
```

Kết quả tương ứng ở từng bước:
- Chọn `5`, nhập `2 4 6` → `Mảng [2, 4, 6] -> min = 2, max = 6, avg = 4.0`
- Chọn `6`, nhập `1 2 3 4` → `Mảng sau khi đảo: [4, 3, 2, 1]`
- Chọn `7`, nhập `Hello Java` → `Số nguyên âm trong "Hello Java": 4`
- Chọn `8`, nhập `Never odd or even` → `isPalindrome("Never odd or even") = true`
- Chọn `0` → `Kết thúc chương trình.`

## Kiểm tra: 10 ca input/output đã lưu

Toàn bộ input và stdout thực tế của 10 ca được lưu nguyên văn trong [input-output.md](input-output.md) và tự động đối chiếu qua [UtilityMenuTest.java](../../../../test/java/week3/saturday/UtilityMenuTest.java) (mỗi ca chạy trên một tiến trình Java độc lập).
Trong cột Input, dấu `/` biểu thị xuống dòng và `(trống)` biểu thị dòng rỗng.

| Ca | Nội dung kiểm tra | Input | Kết quả chính thực nhận | Số lần hiện menu | Mã thoát |
| --- | --- | --- | --- | ---: | ---: |
| 1 | Min/max/avg mảng dương | `5 / 2 4 6 / 0` | `Mảng [2, 4, 6] -> min = 2, max = 6, avg = 4.0` | 2 | 0 |
| 2 | Min/max/avg mảng âm, nhiều khoảng trắng | `5 /   -3   -8  -1   / 0` | `Mảng [-3, -8, -1] -> min = -8, max = -1, avg = -4.0` | 2 | 0 |
| 3 | Min/max/avg mảng rỗng rồi nhập lại mảng 1 phần tử | `5 / (trống) / 5 / -5 / 0` | Báo lỗi mảng rỗng, sau đó `min = -5, max = -5, avg = -5.0` | 3 | 0 |
| 4 | Đảo ngược mảng độ dài chẵn và lẻ | `6 / 1 2 3 4 / 6 / 10 20 30 / 0` | `[4, 3, 2, 1]` và `[30, 20, 10]` | 3 | 0 |
| 5 | Đảo mảng rỗng và nhập sai cú pháp dấu phẩy | `6 / (trống) / 6 / 1,2,3 / 0` | `[]`, sau đó báo lỗi phần tử `"1,2,3"` không hợp lệ | 3 | 0 |
| 6 | Đếm nguyên âm chuỗi ASCII và chuỗi rỗng | `7 / Hello Java / 7 / (trống) / 0` | `"Hello Java"`: `4`; `""`: `0` | 3 | 0 |
| 7 | Palindrome đúng, sai và có dấu câu | `8 / Never odd or even / 8 / Java / 8 / ! a / 0` | `true`, `false`, `false` | 4 | 0 |
| 8 | Chuỗi ngoài ASCII ở mục 7 và mục 8 | `7 / Tiếng Việt / 8 / Tiếng Việt / 0` | Hai lần báo `Lỗi: Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127).` | 3 | 0 |
| 9 | Phiên tổng hợp Tuần 1–2–3 | `1 / 0 / 2 / 3 4 / 3 / 49 / 4 / 48 18 / 5 / 1 2 3 4 / 0` | `32.0 °F`, `12.0`, `false`, `6`, `min = 1, max = 4, avg = 2.5` | 6 | 0 |
| 10 | Lựa chọn ngoài menu (`abc`, `9`), palindrome `""` rồi thoát | `abc / 9 / 8 / (trống) / 0` | Hai lần báo lựa chọn không hợp lệ, `isPalindrome("") = true` | 4 | 0 |

### Hai ca lỗi bổ sung (Bài 2 buổi D6 — thứ Ba)

| Ca mới | Input | Kết quả mong đợi và thực nhận | Số lần hiện menu | Mã thoát | `stderr` |
| --- | --- | --- | ---: | ---: | --- |
| D6 Lỗi 1, chữ và tràn `int` trong mảng rồi nhập lại | `5 / 1 abc 3 / 5 / 2147483648 / 5 / -10 0 10 / 0` | Báo lỗi `"abc"` và `"2147483648"`, cho chọn lại và tính `Mảng [-10, 0, 10] -> min = -10, max = 10, avg = 0.0` | 4 | 0 | Rỗng |
| D6 Lỗi 2, thiếu dữ liệu giữa chừng (EOF sau mục `5`) | `5` | Báo `Lỗi: Thiếu dữ liệu đầu vào trước khi kết thúc.`, không in kết quả sai, thoát gọn | 1 | 0 | Rỗng |

Ngoài 12 tiến trình menu trên, `UtilityMenuTest` còn kiểm thử đơn vị `parseIntArray` và xác nhận **không làm thay đổi mảng đầu vào ngoài chức năng đảo** (`ArrayStatistics.min/max/average/range` và tìm kiếm tuyến tính giữ nguyên mảng gốc; chỉ `ArrayReverseAndSearch.reverseInPlace` đảo tại chỗ).

Kết quả thực chạy bộ kiểm thử (2026-12-06, `javac 25.0.2`):

```text
PASS: Ca 1 - Min/max/avg mảng số nguyên dương
PASS: Ca 2 - Min/max/avg mảng số âm và nhiều khoảng trắng
PASS: Ca 3 - Min/max/avg mảng rỗng rồi nhập lại mảng 1 phần tử
PASS: Ca 4 - Đảo ngược mảng độ dài chẵn và lẻ
PASS: Ca 5 - Đảo ngược mảng rỗng và nhập sai cú pháp mảng (dấu phẩy)
PASS: Ca 6 - Đếm nguyên âm trên chuỗi ASCII và chuỗi rỗng
PASS: Ca 7 - Kiểm tra palindrome (hợp lệ, sai và có dấu câu)
PASS: Ca 8 - Từ chối chuỗi ngoài ASCII ở đếm nguyên âm và palindrome
PASS: Ca 9 - Phiên tổng hợp Tuần 1-2-3 (nhiệt độ, diện tích, isPrime, GCD, min/max/avg)
PASS: Ca 10 - Lựa chọn ngoài menu (chữ và số), palindrome chuỗi rỗng rồi thoát
PASS: D6 Lỗi 1 - Nhập chữ và tràn int trong mảng rồi nhập lại hợp lệ
PASS: D6 Lỗi 2 - Thiếu dữ liệu giữa chừng (EOF sau khi chọn chức năng mảng)
Đạt 12/12 ca (10 ca input/output + 2 ca lỗi Bài 2 D6), kiểm thử parseIntArray và bất biến mảng ngoài chức năng đảo.
```

## Biên dịch và chạy

Chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/week3-saturday-classes
javac -encoding UTF-8 -d Stage1/target/week3-saturday-classes \
  Stage1/src/main/java/week1/tuesday/TemperatureAndRectangle.java \
  Stage1/src/main/java/week2/wednesday/PrimeNumbers.java \
  Stage1/src/main/java/week2/thursday/EuclideanGcd.java \
  Stage1/src/main/java/week3/monday/ArrayStatistics.java \
  Stage1/src/main/java/week3/tuesday/ArrayReverseAndSearch.java \
  Stage1/src/main/java/week3/wednesday/AsciiTextAnalyzer.java \
  Stage1/src/main/java/week3/saturday/UtilityMenu.java \
  Stage1/src/test/java/week3/saturday/UtilityMenuTest.java
java -cp Stage1/target/week3-saturday-classes week3.saturday.UtilityMenu
java -cp Stage1/target/week3-saturday-classes week3.saturday.UtilityMenuTest
```

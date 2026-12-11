# A4 tuần 3 - Mốc dự án Bộ tiện ích Java trên dòng lệnh

Điểm chạy là [UtilityMenu.java](../saturday/UtilityMenu.java).
Menu giữ nguyên 4 chức năng Tuần 1–2 (nhiệt độ, diện tích, `isPrime`, `GCD`) và bổ sung 4 chức năng Tuần 3: **min/max/avg**, **đảo mảng**, **đếm nguyên âm** và **palindrome**.
Hồ sơ A4 dùng lại menu, các lớp tính toán đã viết và bộ kiểm tra hiện có.

Phần bổ sung **Bài 2 buổi D6 (thứ Ba)** gồm hai ca đầu vào lỗi chuyên biệt (nhập chữ/tràn `int` trong mảng rồi nhập lại hợp lệ; thiếu dữ liệu đột ngột EOF sau khi chọn chức năng) cùng README hướng dẫn và đối chiếu kết quả.

## Tách giao tiếp khỏi tính toán và bảo toàn mảng

`UtilityMenu` phụ trách đọc dữ liệu theo dòng (`Scanner`), phân tích cú pháp mảng (`parseIntArray`), điều phối lựa chọn bằng `CONSTANT.equals(choice)` và in kết quả/thông báo lỗi.
Các hàm tính toán nhận tham số thuần túy, trả kết quả hoặc ném `IllegalArgumentException`, không đọc bàn phím hay in console.

| Chọn | Chức năng | Miền đầu vào và quy ước | Hàm tính toán được gọi | Làm thay đổi mảng? |
| --- | --- | --- | --- | --- |
| `1` | Celsius sang Fahrenheit | Một số `double`, cho phép âm, dấu chấm thập phân | `TemperatureAndRectangle.celsiusToFahrenheit` | Không áp dụng |
| `2` | Diện tích hình chữ nhật | Hai số `double` > 0 (cùng dòng hoặc hai dòng) | `TemperatureAndRectangle.rectangleArea` | Không áp dụng |
| `3` | `isPrime` | Mọi `int`, `n < 2` trả `false` | `PrimeNumbers.isPrime` | Không áp dụng |
| `4` | `GCD` | Hai `long` >= 0, `gcd(0, 0) = 0`, từ chối số âm | `EuclideanGcd.gcd` | Không áp dụng |
| `5` | Min / max / trung bình mảng `int[]` | Một dòng các `int` cách nhau bằng khoảng trắng; >= 1 phần tử | `ArrayStatistics` (`min`, `max`, `average`) | **Không** (chỉ đọc) |
| `6` | Đảo ngược mảng `int[]` | Một dòng các `int` cách nhau bằng khoảng trắng; dòng trống là `[]` | `ArrayReverseAndSearch.reverseInPlace` | **Có** (đảo tại chỗ) |
| `7` | Đếm nguyên âm ASCII | Một dòng chuỗi ASCII (`0..127`), đếm `a, e, i, o, u` không phân biệt hoa/thường | `AsciiTextAnalyzer.countVowels` | Không áp dụng |
| `8` | Kiểm tra palindrome ASCII | Một dòng chuỗi ASCII (`0..127`), bỏ khoảng trắng, không phân biệt hoa/thường, giữ dấu câu | `AsciiTextAnalyzer.isPalindrome` | Không áp dụng |
| `0` | Thoát | Không nhập thêm | Kết thúc vòng lặp | Không áp dụng |

**Quy tắc không làm thay đổi mảng ngoài chức năng đảo**:
- Trong `UtilityMenu.handleArrayStats`, sau khi gọi `min`, `max`, `average`, chương trình in lại nguyên mảng `Arrays.toString(numbers)` theo đúng thứ tự nhập ban đầu (ví dụ `[-3, -8, -1]`).
- `UtilityMenuTest.testNoMutationOutsideReverse()` sao chép snapshot trước khi gọi `ArrayStatistics.min/max/average/range` và `ArrayReverseAndSearch.indexOf/indicesOf`, xác nhận mảng gốc không đổi; chỉ `ArrayReverseAndSearch.reverseInPlace` mới đảo trực tiếp mảng.

## Cú pháp nhập mảng đơn giản và ví dụ

Cú pháp thống nhất cho cả mục `5` và mục `6`:
- Nhập tất cả các số nguyên `int` trên **một dòng duy nhất, cách nhau bằng khoảng trắng** (không cần nhập trước độ dài `n`, không dùng dấu phẩy `,` hay ngoặc vuông `[...]`).
- Khoảng trắng đầu dòng, cuối dòng hoặc nhiều khoảng trắng liên tiếp được bỏ qua tự động.
- Dòng trống (nhấn Enter ngay) biểu diễn mảng rỗng `[]`: mục `5` báo lỗi `Mảng phải có ít nhất một phần tử.`, mục `6` đảo ra `[]`.

| Ví dụ dòng nhập | Kết quả `parseIntArray` | Hành vi ở mục `5` (min/max/avg) | Hành vi ở mục `6` (đảo mảng) |
| --- | --- | --- | --- |
| `2 4 6` | `[2, 4, 6]` | `min = 2, max = 6, avg = 4.0` | `[6, 4, 2]` |
| `  -3   -8  -1  ` | `[-3, -8, -1]` | `min = -8, max = -1, avg = -4.0` | `[-1, -8, -3]` |
| `-5` | `[-5]` | `min = -5, max = -5, avg = -5.0` | `[-5]` |
| *(dòng trống)* | `[]` | `Lỗi: Mảng phải có ít nhất một phần tử.` | `[]` |
| `1,2,3` | *Ném `IllegalArgumentException`* | Báo lỗi định dạng và quay lại menu | Báo lỗi định dạng và quay lại menu |
| `1 abc 3` | *Ném `IllegalArgumentException`* | Báo lỗi `"abc"` không phải `int`, quay lại menu | Báo lỗi `"abc"` không phải `int`, quay lại menu |

## 10 ca input/output chính đã lưu

Dấu `/` biểu thị xuống dòng, `(trống)` biểu thị dòng rỗng.
Mười ca bao phủ đầy đủ **mảng rỗng**, **1 phần tử**, **số âm**, **chuỗi trống**, **palindrome**, cùng chức năng Tuần 1–2–3. Toàn bộ stdin/stdout nguyên văn nằm trong [input-output.md](../saturday/input-output.md).

| Ca | Nhóm kiểm tra | Input | Kết quả mong đợi và đã nhận | Số lần hiện menu | Mã thoát |
| --- | --- | --- | --- | ---: | ---: |
| 1 | Min/max/avg mảng dương | `5 / 2 4 6 / 0` | `Mảng [2, 4, 6] -> min = 2, max = 6, avg = 4.0` | 2 | 0 |
| 2 | Mảng số âm, nhiều khoảng trắng | `5 /   -3   -8  -1   / 0` | `Mảng [-3, -8, -1] -> min = -8, max = -1, avg = -4.0` | 2 | 0 |
| 3 | Mảng rỗng rồi mảng 1 phần tử âm | `5 / (trống) / 5 / -5 / 0` | Báo lỗi mảng rỗng, sau đó `min = -5, max = -5, avg = -5.0` | 3 | 0 |
| 4 | Đảo mảng độ dài chẵn và lẻ | `6 / 1 2 3 4 / 6 / 10 20 30 / 0` | `[4, 3, 2, 1]` và `[30, 20, 10]` | 3 | 0 |
| 5 | Đảo mảng rỗng và sai dấu phẩy | `6 / (trống) / 6 / 1,2,3 / 0` | `[]`, sau đó báo lỗi `"1,2,3"` không phải `int` | 3 | 0 |
| 6 | Đếm nguyên âm và chuỗi trống | `7 / Hello Java / 7 / (trống) / 0` | `"Hello Java"`: `4`; `""`: `0` | 3 | 0 |
| 7 | Palindrome đúng, sai, dấu câu | `8 / Never odd or even / 8 / Java / 8 / ! a / 0` | `true`, `false`, `false` | 4 | 0 |
| 8 | Từ chối chuỗi ngoài ASCII | `7 / Tiếng Việt / 8 / Tiếng Việt / 0` | Hai lần báo `Lỗi: Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127).` | 3 | 0 |
| 9 | Phiên tổng hợp Tuần 1–2–3 | `1 / 0 / 2 / 3 4 / 3 / 49 / 4 / 48 18 / 5 / 1 2 3 4 / 0` | `32.0 °F`, `12.0`, `false`, `6`, `min = 1, max = 4, avg = 2.5` | 6 | 0 |
| 10 | Ngoài menu (`abc`, `9`), palindrome `""` | `abc / 9 / 8 / (trống) / 0` | Báo lựa chọn không hợp lệ, `isPalindrome("") = true` | 4 | 0 |

## Bài 2 D6 (thứ Ba) - Hai ca lỗi bổ sung và README

| Ca D6 | Input | Kết quả mong đợi và đã nhận | Số lần hiện menu | Mã thoát | `stderr` |
| --- | --- | --- | ---: | ---: | --- |
| D6 Lỗi 1 - Chữ và tràn `int` trong mảng rồi nhập lại | `5 / 1 abc 3 / 5 / 2147483648 / 5 / -10 0 10 / 0` | Từ chối `"abc"` và `"2147483648"`, cho chọn lại và tính `Mảng [-10, 0, 10] -> min = -10, max = 10, avg = 0.0` | 4 | 0 | Rỗng |
| D6 Lỗi 2 - Thiếu dữ liệu giữa chừng (EOF sau mục `5`) | `5` | In `Lỗi: Thiếu dữ liệu đầu vào trước khi kết thúc.`, không in kết quả tính toán, in đúng một dòng `Kết thúc chương trình.` | 1 | 0 | Rỗng |

- Ở **D6 Lỗi 1**, hai thông báo lần lượt là:
  - `Lỗi: Phần tử không phải số nguyên int hợp lệ: "abc". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.`
  - `Lỗi: Phần tử không phải số nguyên int hợp lệ: "2147483648". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.`
  Menu tiếp tục hoạt động bình thường cho phép nhập lại mảng hợp lệ `-10 0 10`.
- Ở **D6 Lỗi 2**, khi luồng nhập kết thúc đột ngột ngay sau khi chọn `5`, `UtilityMenu` bắt `NoSuchElementException`, không làm rò ngoại lệ ra `stderr` và kết thúc gọn với mã thoát `0`.

README này là phần hướng dẫn và hồ sơ đối chiếu Bài 2 D6; [README của menu](../saturday/README.md) và [nhật ký 12 ca](../saturday/input-output.md) lưu đầy đủ hướng dẫn vận hành và transcript nguyên văn.

## Mã nguồn và cách chạy lại

- [UtilityMenu.java](../saturday/UtilityMenu.java): menu điều phối và phân tích cú pháp đầu vào.
- [TemperatureAndRectangle.java](../../week1/tuesday/TemperatureAndRectangle.java), [PrimeNumbers.java](../../week2/wednesday/PrimeNumbers.java), [EuclideanGcd.java](../../week2/thursday/EuclideanGcd.java): các lớp tính toán Tuần 1–2.
- [ArrayStatistics.java](../monday/ArrayStatistics.java): `min`, `max`, `average`, `range` (không làm thay đổi mảng).
- [ArrayReverseAndSearch.java](../tuesday/ArrayReverseAndSearch.java): `reverseInPlace` và tìm kiếm tuyến tính.
- [AsciiTextAnalyzer.java](../wednesday/AsciiTextAnalyzer.java): `countVowels`, `isPalindrome`, `areAnagrams`.
- [UtilityMenuTest.java](../../../../test/java/week3/saturday/UtilityMenuTest.java): kiểm thử `parseIntArray`, kiểm thử bất biến mảng ngoài chức năng đảo, và chạy độc lập 12 tiến trình menu.

Từ thư mục gốc dự án, dùng JDK 25:

```sh
mkdir -p Stage1/target/week3-a4-classes
javac -encoding UTF-8 -d Stage1/target/week3-a4-classes \
  Stage1/src/main/java/week1/tuesday/TemperatureAndRectangle.java \
  Stage1/src/main/java/week2/wednesday/PrimeNumbers.java \
  Stage1/src/main/java/week2/thursday/EuclideanGcd.java \
  Stage1/src/main/java/week3/monday/ArrayStatistics.java \
  Stage1/src/main/java/week3/tuesday/ArrayReverseAndSearch.java \
  Stage1/src/main/java/week3/wednesday/AsciiTextAnalyzer.java \
  Stage1/src/main/java/week3/saturday/UtilityMenu.java \
  Stage1/src/test/java/week3/saturday/UtilityMenuTest.java
java -cp Stage1/target/week3-a4-classes week3.saturday.UtilityMenu
java -cp Stage1/target/week3-a4-classes week3.saturday.UtilityMenuTest
```

## Kết quả và rubric A4

Đã biên dịch và chạy lại ngày 2026-12-06, đạt **12/12 ca** và toàn bộ kiểm thử đơn vị. Chi tiết nằm trong [RESULTS.md](RESULTS.md).

| Yêu cầu A4 | Bằng chứng | Kết quả |
| --- | --- | --- |
| Thêm min/max/avg, đảo mảng, đếm nguyên âm và palindrome vào tiện ích | Các mục `5`, `6`, `7`, `8` trong `UtilityMenu`, gọi lại `ArrayStatistics`, `ArrayReverseAndSearch`, `AsciiTextAnalyzer` | Đạt |
| Chọn cú pháp nhập mảng đơn giản, ghi ví dụ trong README | Một dòng số nguyên cách nhau bằng khoảng trắng, bảng ví dụ trong README này và README `saturday` | Đạt |
| Lưu 10 ca input/output gồm mảng rỗng, 1 phần tử, âm, chuỗi trống, palindrome | Ca 1–10 trong `input-output.md` và `UtilityMenuTest`, đạt 10/10 | Đạt |
| Không làm thay đổi mảng ngoài chức năng đảo | `UtilityMenuTest.testNoMutationOutsideReverse()` và in lại mảng gốc ở mục `5` | Đạt |
| Bổ sung hai ca lỗi và README Bài 2 buổi D6 (thứ Ba) | `D6 Lỗi 1` (chữ/tràn `int` rồi nhập lại), `D6 Lỗi 2` (EOF giữa chừng), README và `../../week4/a2/RESULTS.md` | Đạt |

A4 tuần 3 hoàn tất theo các tiêu chí trên.

# A4 tuần 4 – Mốc dự án “Bộ tiện ích Java trên dòng lệnh” & Chốt Mini Project cuối Chặng 1

Điểm chạy của Mini Project cuối Chặng 1 (Tuần 1–4) là [Stage1UtilityMenu.java](../saturday/Stage1UtilityMenu.java).
Hồ sơ A4 tuần 4 tổng kết toàn bộ Chặng 1 vào một bộ tiện ích dòng lệnh duy nhất gồm **3 nhóm chức năng** (**Số học**, **Mảng số nguyên**, **Chuỗi**) với tổ chức method rõ ràng, tài liệu biên dịch/chạy, **bảng 18 ca kiểm thử (tối thiểu 15 ca)** và **kịch bản demo 5 phút** tại [README saturday](../saturday/README.md), bổ sung **2 ca đầu vào lỗi và README từ Bài 2 buổi D6 (thứ Ba)** (Ca 17 & Ca 18), lưu đầy đủ kết quả chạy lại tại [RESULTS.md](RESULTS.md) và chốt **Rubric tự chấm cuối Chặng 1**.

---

## 1. Phạm vi Mini Project cuối Chặng 1 (Tuần 1–4)

`Stage1UtilityMenu` chỉ đảm nhiệm giao tiếp dòng lệnh (`Scanner` đọc trọn dòng bằng `nextLine()`, `PrintStream` UTF-8), phân tích/kiểm tra dữ liệu nhập, điều phối vòng lặp menu và xử lý lỗi/EOF. Mọi thuật toán tính toán đều gọi lại trực tiếp các lớp đã kiểm thử từ Tuần 2–4 (không lặp công thức, không thay đổi mảng đầu vào):

| Nhóm | Chọn | Chức năng | Nguồn kế thừa trong Chặng 1 | Làm thay đổi mảng? |
| --- | --- | --- | --- | --- |
| **Số học** | `1` | Kiểm tra số nguyên tố (`isPrime`) | `month1_syntax_brainstorm.week2.wednesday.PrimeNumbers` | Không áp dụng |
| **Số học** | `2` | Tìm ƯCLN và BCNN (`GCD / LCM`) | `month1_syntax_brainstorm.week2.thursday.EuclideanGcd`, `LeastCommonMultiple.lcm` | Không áp dụng |
| **Số học** | `3` | Tính tổng số chẵn `1..n` | `month1_syntax_brainstorm.week4.friday.TimedPractice` | Không áp dụng |
| **Mảng** | `4` | Thống kê `min / max / avg / range` | `month1_syntax_brainstorm.week3.monday.ArrayStatistics` | **Không** (chỉ đọc) |
| **Mảng** | `5` | Tìm lớn thứ hai & hai nhỏ nhất phân biệt | `month1_syntax_brainstorm.week4.monday.SecondLargestDistinct`, `TwoSmallestDistinct` | **Không** (chỉ đọc) |
| **Mảng** | `6` | Xoay phải mảng `k` bước | `month1_syntax_brainstorm.week4.tuesday.ArrayRightRotator` | **Không** (mảng phụ) |
| **Mảng** | `7` | Tìm chỉ số đầu tiên của phần tử lớn nhất | `month1_syntax_brainstorm.week4.friday.TimedPractice` | **Không** (chỉ đọc) |
| **Chuỗi** | `8` | Chuẩn hóa khoảng trắng & đếm từ | `month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer` | Không áp dụng |
| **Chuỗi** | `9` | Giới hạn chuỗi ở `n` từ đầu | `month1_syntax_brainstorm.week4.wednesday.WordLimiter` | Không áp dụng |
| **Chuỗi** | `10` | Phân tích chuỗi ASCII (nguyên âm & palindrome) | `month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer` | Không áp dụng |
| **Điều khiển** | `help` | Hiển thị hướng dẫn & miền dữ liệu | `Stage1UtilityMenu.showHelp` | Không áp dụng |
| **Điều khiển** | `0` / `exit` | Thoát sạch vòng lặp | `Stage1UtilityMenu.run` | Không áp dụng |

- **Bảng tối thiểu 15 ca & kịch bản demo 5 phút:** xem Mục 4 (16 ca chính + 2 ca D6 = **18 ca**) và Mục 5 trong [README saturday](../saturday/README.md).
- **Mọi lỗi cốt lõi đã sửa trước khi tự chấm:** tránh lỗi dính `'\n'` của `nextInt()`, so sánh chuỗi bằng `equalsIgnoreCase`, tránh tràn `int`/`long` (`i <= n / i`, `long`, bắt `ArithmeticException` ở `lcm`), dùng cờ boolean không sentinel, giữ chỉ số đầu tiên của max (`>`), kiểm soát rỗng/âm/trùng/EOF và xử lý pipe deadlock trên Windows (Mục 6 trong [README saturday](../saturday/README.md)).

---

## 2. Bài 2 buổi D6 (thứ Ba) – Hai ca đầu vào lỗi bổ sung và README

Bên cạnh 16 ca kiểm thử đầu-cuối ban đầu (vượt mức tối thiểu 15 ca), phần bổ sung **Bài 2 buổi D6 (thứ Ba)** cho mốc kiểm tra Tuần 4 gồm **2 ca đầu vào lỗi chuyên biệt** trong [Stage1UtilityMenuTest.java](../../../../test/java/week4/saturday/Stage1UtilityMenuTest.java) cùng tài liệu hướng dẫn và đối chiếu tại README này và [README saturday](../saturday/README.md):

| Ca D6 bổ sung | Kịch bản & Input | Kết quả mong đợi & đã xác minh | Lần hiện menu | Số lỗi | Mã thoát / `stderr` |
| --- | --- | --- | ---: | ---: | --- |
| **D6 Lỗi 1 (Ca 17)** – Tham số sai định dạng trên cả 3 nhóm rồi phục hồi hợp lệ | `1 / 3.14 / 1 / 10 20 / 2 / (trống) / 2 / 1 2 3 / 2 / 48 / xyz / 6 / 1 2 3 / 2147483648 / 9 / Java Stage 1 / hai / 2 / 24 36 / 0` | Chặn đúng cả 7 lỗi định dạng (`"3.14"`, `"10 20"`, dòng trống cho cặp số, thừa token `"1 2 3"`, `"xyz"` ở dòng thứ hai, tràn `int` `"2147483648"` ở `k`, `"hai"` ở `n`); vòng lặp không crash, không lệch dòng và tính tiếp `gcd(24, 36) = 12`, `lcm(24, 36) = 72`, rồi thoát sạch bằng `0` | 9 | 7 | `0` / Rỗng |
| **D6 Lỗi 2 (Ca 18)** – Thiếu dữ liệu đột ngột (EOF) ở bước 2 của thao tác xoay phải mảng | `6 / 1 2 3 4` *(luồng nhập kết thúc ngay trước khi nhập `k`)* | Bắt `NoSuchElementException`, in `Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.`, không in kết quả xoay sai, in đúng 1 dòng `Kết thúc chương trình.` | 1 | 1 | `0` / Rỗng |

- **Điểm kiểm chứng ở D6 Lỗi 1 (Ca 17):** kiểm tra tính bền vững của toàn bộ lớp phân tích đầu vào trên cả 3 nhóm (số thực thay `int`, nhiều token trên một dòng, dòng trống, thừa tham số, sai ở dòng nhập thứ 2, tràn biên `int` ở `k`, chữ thay số ở `n`) rồi chứng minh menu vẫn phục hồi bình thường.
- **Điểm kiểm chứng ở D6 Lỗi 2 (Ca 18):** bổ sung cho Ca 16 (EOF ngay ở bước 1 sau khi chọn `4`) bằng tình huống EOF rơi vào **bước 2** của chức năng 2 đầu vào (`mảng` đã đọc xong nhưng thiếu `k`), bảo đảm không rò stacktrace ra `stderr` và thoát với mã `0`.

Chi tiết `stdin`/`stdout` nguyên văn của Ca 17 và Ca 18 nằm trong [RESULTS.md](RESULTS.md) và toàn bộ 18 ca nằm trong [input-output.md](../saturday/input-output.md).

---

## 3. Biên dịch và chạy lại

Từ thư mục gốc dự án (`java-coding-exercises`), dùng JDK 25:

### Windows (PowerShell)

```powershell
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

java -cp Stage1/target/week4-saturday-classes week4.saturday.Stage1UtilityMenuTest
```

---

## 4. Rubric đánh giá Mini Project cuối Chặng 1 (tự chấm)

Đã chạy lại toàn bộ 8 bộ kiểm thử của Tuần 4 (bao gồm `18/18` ca đầu-cuối của `Stage1UtilityMenuTest`) ngày `2026-12-11` bằng `javac 25.0.5.1`. Kết quả chi tiết ghi nhận tại [RESULTS.md](RESULTS.md).

| Hạng mục Rubric | Yêu cầu cốt lõi | Trọng số | Tự chấm | Bằng chứng kiểm chứng | Kết quả |
| --- | --- | ---: | ---: | --- | --- |
| **1. Chức năng Mini Project (Số học – Mảng – Chuỗi)** | Chốt menu đầy đủ 3 nhóm Số học, Mảng, Chuỗi kèm `help` và thoát `0 / exit` | 25 | 25 | 10 chức năng (`1–10`) + `help` + `0 / exit` trong [Stage1UtilityMenu.java](../saturday/Stage1UtilityMenu.java) | Đạt |
| **2. Kiến trúc & tổ chức method** | Tách rõ I/O, parse, điều phối, xử lý từng nhóm và hiển thị; tái sử dụng lớp tính toán; không biến đổi mảng gốc | 20 | 20 | 6 nhóm method rõ ràng; gọi lại 10 lớp Tuần 2–4; `testArrayImmutability()` xác nhận mảng gốc bất biến | Đạt |
| **3. Miền dữ liệu, biên & phục hồi lỗi** | Xử lý đúng chia miền, rỗng/âm/trùng, biên `int`/`long`, tràn `lcm`, nhập sai cú pháp, tránh lỗi `'\n'` và thoát sạch khi EOF | 25 | 25 | Ca 1–18 trong [input-output.md](../saturday/input-output.md); mọi lỗi cốt lõi đã rà soát ở Mục 6 [README saturday](../saturday/README.md) | Đạt |
| **4. Kiểm thử tự động & 2 ca lỗi bổ sung** | Tối thiểu 15 ca đầu-cuối + 2 ca đầu vào lỗi bổ sung mốc Tuần 4, mã thoát `0`, `stderr` rỗng, kèm các bộ test Tuần 4 | 15 | 15 | `18/18` ca `Stage1UtilityMenuTest` + 7/7 bộ test còn lại của Tuần 4 (`monday`–`friday`) đều PASS trong [RESULTS.md](RESULTS.md) | Đạt |
| **5. Tài liệu README & kịch bản demo 5 phút** | README có lệnh biên dịch/chạy, bảng >= 15 ca, kết quả chạy lại 2 ca lỗi bổ sung, kịch bản demo 5 phút có mốc thời gian | 15 | 15 | [README saturday](../saturday/README.md), [README A4](README.md), [RESULTS A4](RESULTS.md), [input-output.md](../saturday/input-output.md) | Đạt |
| **Tổng cộng** | | **100** | **100** | **Toàn bộ tiêu chí mốc A4 Tuần 4 & Mini Project cuối Chặng 1 đều đạt** | **Đạt** |

Hồ sơ A4 tuần 4 và Mini Project cuối Chặng 1 đã hoàn tất.

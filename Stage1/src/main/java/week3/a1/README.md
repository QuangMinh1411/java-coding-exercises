# A1 tuần 3 - Module nền tảng

[FoundationModule.java](FoundationModule.java) ghép hai bài “Min, max và trung bình mảng”
([ArrayStatistics](../monday/ArrayStatistics.java)) và “Đảo mảng và tìm tuyến tính”
([ArrayReverseAndSearch](../tuesday/ArrayReverseAndSearch.java)) thành một chương trình
chạy từ dòng lệnh. Hai bài mở rộng tương ứng trong tuần 3 là
[StudentGrades](../monday/StudentGrades.java) (Bài 1 Mục 9 trong [SIngleArray.md](../SIngleArray.md))
và [RandomDigitCounter](../tuesday/RandomDigitCounter.java) (Bài 2 Mục 9 trong [SIngleArray.md](../SIngleArray.md)).

Module gọi các phương thức hợp đồng thuần túy với dữ liệu cố định và không đọc bàn phím.
Mỗi lớp vẫn có `main` để chạy riêng. Các hàm xử lý mảng chỉ nhận tham số và trả kết quả,
không đọc/ghi console; riêng `ArrayReverseAndSearch.reverseInPlace` đảo trực tiếp trên
mảng truyền vào theo đúng hợp đồng, còn `FoundationModule.formatReverseAndSearch` sao chép
mảng trước khi đảo để bảo toàn mảng gốc của người gọi.

## Hợp đồng phương thức

| Lớp và phương thức | Miền đầu vào | Kết quả, lỗi và tác dụng phụ |
| --- | --- | --- |
| `ArrayStatistics.min(int[] numbers)` | `numbers != null` và `length >= 1` | Trả `int` nhỏ nhất, không đổi mảng; `null`/rỗng ném `IllegalArgumentException` |
| `ArrayStatistics.max(int[] numbers)` | `numbers != null` và `length >= 1` | Trả `int` lớn nhất, không đổi mảng; `null`/rỗng ném `IllegalArgumentException` |
| `ArrayStatistics.average(int[] numbers)` | `numbers != null` và `length >= 1` | Trả `double` trung bình (cộng bằng `long` tránh tràn), không đổi mảng |
| `ArrayStatistics.range(int[] numbers)` | `numbers != null` và `length >= 1` | Trả `long` là `(long) max - min` (xử lý được `MAX_VALUE - MIN_VALUE`) |
| `ArrayReverseAndSearch.reverseInPlace(int[] list)` | `list != null` (cho phép rỗng) | Đảo trực tiếp các phần tử trên `list` (`void`); `null` ném `IllegalArgumentException` |
| `ArrayReverseAndSearch.indexOf(int[] list, int target)` | `list != null` (cho phép rỗng) | Trả chỉ số đầu tiên của `target`, hoặc `-1` nếu không thấy; `null` ném `IllegalArgumentException` |
| `ArrayReverseAndSearch.indicesOf(int[] list, int target)` | `list != null` (cho phép rỗng) | Trả `int[]` tất cả chỉ số chứa `target` từ trái sang phải; không thấy trả mảng rỗng |
| `StudentGrades.findBest(double[] scores)` | `scores != null`, `length >= 1`, mọi phần tử hữu hạn | Trả `double` điểm cao nhất, không đổi mảng; `null`/rỗng/`NaN`/vô cực ném `IllegalArgumentException` |
| `StudentGrades.gradeFor(double score, double best)` | `score`, `best` hữu hạn | Trả `'A'`, `'B'`, `'C'`, `'D'`, `'F'` theo ngưỡng `best - 5/10/15/20` |
| `StudentGrades.assignGrades(double[] scores)` | Như `findBest` | Trả `char[]` xếp loại tương ứng từng sinh viên |
| `RandomDigitCounter.generateAndCount(int sampleSize)` | `sampleSize >= 0` | Sinh `sampleSize` số trong `[0, 9]`, trả `int[10]` tần suất; âm ném `IllegalArgumentException` |
| `RandomDigitCounter.countDigits(int[] digits)` | `digits != null`, mọi phần tử thuộc `[0, 9]` | Trả `int[10]` tần suất; `null` hoặc ngoài `[0, 9]` ném `IllegalArgumentException` |
| `RandomDigitCounter.totalCount(int[] counts)` | `counts != null`, `length == 10`, phần tử `>= 0` | Trả `int` tổng tần suất qua vòng lặp `foreach` |
| `FoundationModule.formatArrayStatistics(int[] numbers)` | `numbers != null` và `length >= 1` | Trả chuỗi thống kê `min, max, avg, range`, không đổi mảng gốc |
| `FoundationModule.formatReverseAndSearch(int[] numbers, int target)` | `numbers != null` (cho phép rỗng) | Sao chép mảng rồi đảo bằng `reverseInPlace`, tìm `indexOf`/`indicesOf`, giữ nguyên mảng gốc |
| `FoundationModule.main(String[] args)` | Không dùng `args`, không đọc bàn phím | Chạy lần lượt 4 phần demo: A1.1, A1.2, Mở rộng 1, Mở rộng 2 |

## Code nộp

- [ArrayStatistics.java](../monday/ArrayStatistics.java): tính min, max, trung bình và khoảng biến thiên.
- [ArrayReverseAndSearch.java](../tuesday/ArrayReverseAndSearch.java): đảo mảng tại chỗ và tìm tuyến tính (`indexOf`, `indicesOf`).
- [StudentGrades.java](../monday/StudentGrades.java): mở rộng 1 — tìm `best` và xếp loại học lực `A/B/C/D/F`.
- [RandomDigitCounter.java](../tuesday/RandomDigitCounter.java): mở rộng 2 — sinh 200 số `[0, 9]` và đếm tần suất.
- [FoundationModule.java](FoundationModule.java): module nền tảng ghép hai bài gốc và hai bài mở rộng.
- [FoundationModuleTest.java](../../../../test/java/week3/a1/FoundationModuleTest.java): kiểm tra hợp đồng tích hợp của module.

## Biên dịch và chạy

Chạy từ thư mục gốc dự án bằng JDK 25 theo `pom.xml`:

```sh
mkdir -p Stage1/target/week3-a1-classes
javac -encoding UTF-8 -d Stage1/target/week3-a1-classes \
  Stage1/src/main/java/week3/monday/*.java \
  Stage1/src/main/java/week3/tuesday/*.java \
  Stage1/src/main/java/week3/a1/FoundationModule.java \
  Stage1/src/test/java/week3/monday/*.java \
  Stage1/src/test/java/week3/tuesday/*.java \
  Stage1/src/test/java/week3/a1/FoundationModuleTest.java
java -cp Stage1/target/week3-a1-classes week3.a1.FoundationModule
```

Chạy riêng hai bài mở rộng và cả 5 bộ kiểm tra:

```sh
printf "4\n40 55 70 58\n" | java -cp Stage1/target/week3-a1-classes week3.monday.StudentGrades
java -cp Stage1/target/week3-a1-classes week3.tuesday.RandomDigitCounter
java -cp Stage1/target/week3-a1-classes week3.a1.FoundationModuleTest
java -cp Stage1/target/week3-a1-classes week3.monday.ArrayStatisticsTest
java -cp Stage1/target/week3-a1-classes week3.monday.StudentGradesTest
java -cp Stage1/target/week3-a1-classes week3.tuesday.ArrayReverseAndSearchTest
java -cp Stage1/target/week3-a1-classes week3.tuesday.RandomDigitCounterTest
```

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu stdout thực tế của `FoundationModule`, hai bài mở rộng chạy riêng và toàn bộ các bộ kiểm tra hợp đồng.

| Bài mở rộng | Ca chạy chính | Kết quả mong đợi và thực nhận |
| --- | --- | --- |
| Mở rộng 1 (`StudentGrades`) | Điểm `[40, 55, 70, 58]` | `best = 70.0`, xếp loại `[F, C, A, C]` |
| Mở rộng 2 (`RandomDigitCounter`) | Mảng `[0, 9, 0, 3, 5, 3, 0, 9, 1]` và 200 số ngẫu nhiên `[0..9]` | Mảng cố định `[3, 1, 0, 2, 0, 1, 0, 0, 0, 2]` (tổng `9`); 200 số ngẫu nhiên có độ dài `10`, mọi phần tử `>= 0`, tổng `200` |

A1 tuần 3 hoàn tất theo phạm vi hai bài gốc và hai bài mở rộng nêu trên.

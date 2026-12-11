# A3 tuần 2 - Hồ sơ debug isPrime

Hồ sơ đóng gói bài “Làm lại isPrime và bắt lỗi vòng lặp” của thứ Sáu.
Mã nguồn đã có được dùng lại để nộp bản lỗi, regression test và bản sửa.
Đây là lỗi logic ở điều kiện dừng vòng lặp.

## Các thành phần nộp

| Thành phần | Mã nguồn | Vai trò |
| --- | --- | --- |
| Bản lỗi có chủ đích | [PrimeCheckBeforeFix.java](../friday/PrimeCheckBeforeFix.java) | Dùng divisor < n / divisor, bỏ qua ước ở căn bậc hai |
| Regression test | [PrimeCheckTest.java](../../../../test/java/week2/friday/PrimeCheckTest.java) | Giữ nguyên đáp án, chạy được với cả bản lỗi và bản sửa |
| Bản sửa | [PrimeCheck.java](../friday/PrimeCheck.java) | Dùng divisor <= n / divisor |
| Kết quả thực chạy | [RESULTS.md](RESULTS.md) | Lưu stdout, stderr và mã thoát của cả hai phiên |

Hợp đồng của isPrime nhận mọi int và trả boolean.
Với n < 2, kết quả là false.
Với n ≥ 2, kết quả là true khi n là số nguyên tố.
Hàm tính toán không đọc/ghi console, main phụ trách in ví dụ.

## Nguyên nhân trong 3 câu

Điều kiện `divisor < n / divisor` dừng vòng lặp trước khi kiểm tra ước bằng căn bậc hai của n.
Vì vậy, 9, 25, 49 bị bỏ qua các ước tương ứng 3, 5, 7 và bị nhận nhầm là số nguyên tố.
Đổi `<` thành `<=` giúp kiểm tra cả ước ở căn bậc hai, đồng thời cách viết bằng phép chia tránh tràn số khi tính `divisor * divisor`.

## Phản ví dụ và bản sửa

| n | Ước cần thử | Kiểm tra ở bản lỗi | Kết quả lỗi | Kết quả sau sửa |
| ---: | ---: | --- | --- | --- |
| 9 | 3 | 3 < 3 là false | true | false |
| 25 | 5 | 5 < 5 là false | true | false |
| 49 | 7 | 7 < 7 là false | true | false |
| 2 | Không có ước cần thử | 2 < 1 là false | true | true |

Với 49, cả hai phiên bản thử các ước từ 2 đến 6 mà chưa tìm thấy ước.
Tại divisor = 7, bản lỗi thoát và trả true.
Bản sửa tiếp tục, gặp 49 % 7 = 0 và trả false.

```diff
-        for (int divisor = 2; divisor < n / divisor; divisor++) {
+        for (int divisor = 2; divisor <= n / divisor; divisor++) {
```

## Regression test và cách chạy

Test giữ nguyên bốn cặp input/đáp án trong cả hai lần chạy.
Nó kiểm tra hết các ca rồi ném AssertionError nếu có kết quả sai.
Tham số --before chọn PrimeCheckBeforeFix, chạy mặc định chọn PrimeCheck.
Ca 2 kiểm tra rằng bản sửa vẫn nhận đúng số nguyên tố nhỏ nhất.

Từ thư mục gốc dự án, dùng JDK 25.

```sh
mkdir -p Stage1/target/week2-a3-classes
javac -encoding UTF-8 -d Stage1/target/week2-a3-classes \
  Stage1/src/main/java/week2/friday/PrimeCheckBeforeFix.java \
  Stage1/src/main/java/week2/friday/PrimeCheck.java \
  Stage1/src/test/java/week2/friday/PrimeCheckTest.java
java -cp Stage1/target/week2-a3-classes week2.friday.PrimeCheckTest --before
java -cp Stage1/target/week2-a3-classes week2.friday.PrimeCheckTest
```

Lệnh có --before phải thất bại với AssertionError và mã thoát 1.
Lệnh cuối phải đạt 4/4 ca và mã thoát 0.

## Kết quả nộp và rubric

Đã chạy lại ngày 2026-11-29, đối chiếu toàn bộ stdout và mã thoát.
Chi tiết nằm trong [RESULTS.md](RESULTS.md).

| Yêu cầu A3 | Bằng chứng | Kết quả |
| --- | --- | --- |
| Phiên bản lỗi | PrimeCheckBeforeFix.java với điều kiện < | Đạt |
| Regression test bắt được lỗi | 9, 25, 49 thất bại, ca 2 thành công, AssertionError và exit 1 | Đạt |
| Bản sửa | PrimeCheck.java với điều kiện <= | Đạt |
| Bản sửa vượt qua cùng test | Cùng bốn đáp án, đạt 4/4, exit 0 và stderr rỗng | Đạt |
| Giải thích nguyên nhân | Ba câu nguyên nhân, bảng phản ví dụ và diff | Đạt |

A3 tuần 2 hoàn tất theo các yêu cầu trên.

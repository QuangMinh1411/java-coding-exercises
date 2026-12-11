# Kết quả A2 tuần 4

Chạy ngày `2026-12-11` bằng JDK 25 (`javac 25.0.5.1`), sau khi biên dịch theo [README.md](README.md).

Đạt toàn bộ 3 bộ kiểm tra gốc (`WhitespaceNormalizerTest`, `WordLimiterTest`, `ConsoleMenuTest`) và **43/43 ca kiểm tra A2** (ca biên + biến thể Bài 2 + 3 nhóm phản ví dụ). Toàn bộ tiến trình có mã thoát `0` và `stderr` rỗng.

---

## Điểm chạy chung (`BoundaryVariantsModule`)

Mã thoát `0`, `stderr` rỗng.

```powershell
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
  -cp Stage1\target\week4-a2-classes week4.a2.BoundaryVariantsModule
```

```text
=== Thứ Tư – Bài 1: Chuẩn hóa khoảng trắng và đếm từ (WhitespaceNormalizer) ===
' Java\t is\n fun ' -> 'Java is fun' (3 từ)
'   \t\n\r  ' -> '' (0 từ)
'' -> '' (0 từ)
'Java' -> 'Java' (1 từ)
'one\r\ntwo\rtwo\nthree' -> 'one two two three' (4 từ)
=== Thứ Tư – Bài 2 (Biến thể): Giới hạn chuỗi ở n từ đầu (WordLimiter) ===
limitWords(sample, 0) -> ''
limitWords(sample, 1) -> 'Java'
limitWords(sample, 2) -> 'Java is'
limitWords(sample, 5) -> 'Java is fun every day'
limitWords(sample, 10) -> 'Java is fun every day'
limitWords("   \t\n\r  ", 3) -> ''
=== Thứ Năm – Bài 1: Menu lặp phục hồi nhập sai (x -> 99 -> 1 -> 0) ===
Chọn chức năng (0-5, help, exit): Lỗi: Giá trị không phải số nguyên hợp lệ cho lựa chọn menu: "x". Hãy nhập số 0-5, "help" hoặc "exit".
Chọn chức năng (0-5, help, exit): Lỗi: Lựa chọn 99 không tồn tại. Hãy chọn số 0-5, "help" hoặc "exit".
Chọn chức năng (0-5, help, exit): Nhập mảng số nguyên (cách nhau bằng dấu cách, để trống cho mảng rỗng): Kết quả lớn thứ hai phân biệt: 3
Chọn chức năng (0-5, help, exit): Kết thúc chương trình.
=== Thứ Năm – Bài 2 (Biến thể): Điều khiển sai -> HELP -> đọc chuỗi không vướng newline -> EXIT ===
Chọn chức năng (0-5, help, exit): Lỗi: Giá trị không phải số nguyên hợp lệ cho lựa chọn menu: "sai". Hãy nhập số 0-5, "help" hoặc "exit".
Chọn chức năng (0-5, help, exit): --- HƯỚNG DẪN SỬ DỤNG MENU ---
  0 / exit: Kết thúc chương trình.
Chọn chức năng (0-5, help, exit): Nhập chuỗi cần chuẩn hóa khoảng trắng: Chuỗi chuẩn hóa: 'Hello Stage1' (2 từ)
Chọn chức năng (0-5, help, exit): Nhập chuỗi cần giới hạn từ: Nhập số từ tối đa n (>= 0): Kết quả giới hạn 2 từ: 'one two'
Chọn chức năng (0-5, help, exit): Kết thúc chương trình.
```

---

## Ba bộ kiểm tra có sẵn

Mã thoát `0`, `stderr` rỗng.

```text
PASS: 14 ca chuẩn hóa/đếm từ hợp lệ và 3 ca từ chối null.
```

```text
PASS: 16 ca giới hạn từ hợp lệ (gồm n=0, nhiều khoảng trắng) và 5 ca từ chối null/n âm.
```

```text
PASS: 8 kịch bản kiểm thử vòng lặp menu (gồm x -> 99 -> hợp lệ -> 0 và sai -> help -> exit).
```

---

## Ca biên, biến thể Bài 2 và các phản ví dụ (`BoundaryVariantsTest`)

Mã thoát `0`, `stderr` rỗng.

```text
PASS: normalizeAndCount(" Java\t is\n fun ") = 'Java is fun' (3 từ)
PASS: normalizeAndCount("   \t\n  ") = '' (0 từ)
PASS: normalizeAndCount("   ") = '' (0 từ)
PASS: normalizeAndCount("\t\n\r") = '' (0 từ)
PASS: normalizeAndCount("") = '' (0 từ)
PASS: normalizeAndCount("Java") = 'Java' (1 từ)
PASS: normalizeAndCount("\r\n\tJava\r\n") = 'Java' (1 từ)
PASS: normalizeAndCount("one\r\ntwo\rtwo\nthree") = 'one two two three' (4 từ)
PASS: normalizeAndCount("  hello,   world!\t2026  ") = 'hello, world! 2026' (3 từ)
PASS: normalizeAndCount("a\fb") = 'ab' (1 từ)
PASS: WhitespaceNormalizer.normalize(null) bị từ chối (Chuỗi không được null.)
PASS: WhitespaceNormalizer.countWords(null) bị từ chối (Chuỗi không được null.)
PASS: WhitespaceNormalizer.normalizeAndCount(null) bị từ chối (Chuỗi không được null.)
PASS: limitWords("  Java\t\tis  \n fun   every\r\nday  ", 0) = ''
PASS: limitWords("  Java\t\tis  \n fun   every\r\nday  ", 1) = 'Java'
PASS: limitWords("  Java\t\tis  \n fun   every\r\nday  ", 2) = 'Java is'
PASS: limitWords("  Java\t\tis  \n fun   every\r\nday  ", 5) = 'Java is fun every day'
PASS: limitWords("  Java\t\tis  \n fun   every\r\nday  ", 100) = 'Java is fun every day'
PASS: limitWords("  Java\t\tis  \n fun   every\r\nday  ", 2147483647) = 'Java is fun every day'
PASS: limitWords("   \t\n\r  ", 3) = ''
PASS: limitWords("", 0) = ''
PASS: limitWords("", 5) = ''
PASS: WordLimiter.limitWords(null, 0) bị từ chối (Chuỗi không được null.)
PASS: WordLimiter.limitWords("Java", -1) bị từ chối (Số từ tối đa n phải >= 0, nhận được: -1)
PASS: WordLimiter.limitWords("", Integer.MIN_VALUE) bị từ chối (Số từ tối đa n phải >= 0, nhận được: -2147483648)
PASS: Menu lặp x -> 99 -> 1 -> 0 báo đúng 2 lỗi và tính kết quả lớn thứ hai = 3
PASS: Menu từ chối rỗng, toàn khoảng trắng, số âm, tràn int rồi chạy mục 2
PASS: Menu từ chối tham số âm k=-2 và n=-1 bên trong chức năng mà không crash
PASS: Menu gặp EOF đột ngột giữa thao tác thoát an toàn
PASS: ConsoleMenu.parseIntLine(null, "x") bị từ chối (Dòng nhập x không được null.)
PASS: ConsoleMenu.parseIntLine("  ", "x") bị từ chối (Chưa nhập x.)
PASS: ConsoleMenu.parseIntLine("2147483648", "x") bị từ chối (Giá trị không phải số nguyên hợp lệ cho x: "2147483648".)
PASS: ConsoleMenu.parseIntArrayLine(null) bị từ chối (Dòng nhập mảng không được null.)
PASS: ConsoleMenu.parseIntArrayLine("1,2,3") bị từ chối (Giá trị không phải số nguyên hợp lệ cho phần tử mảng: "1,2,3".)
PASS: BoundaryVariantsModule.runMenuSession(null) bị từ chối (Dữ liệu phiên menu không được null.)
PASS: Biến thể sai -> help -> exit báo đúng 1 lỗi, in hướng dẫn và thoát
PASS: Biến thể HELP/EXIT không phân biệt hoa/thường và đọc chuỗi ngay sau số không nuốt newline
PASS: Phản ví dụ 1a (trim().split(" ") trên ""): sai=1, đúng=0
PASS: Phản ví dụ 1b (trim().split(" ") trên "   \t\n  "): sai=1, đúng=0
PASS: Phản ví dụ 1c (trim().split(" ") trên "a  b"): sai=3, đúng=2
PASS: Phản ví dụ 2 (dừng sớm ở ký tự đầu của từ thứ n): sai="Java i", đúng="Java is"
PASS: Phản ví dụ 3a (nextInt() + nextLine() nuốt '\n'): sai="", đúng="Java is fun"
PASS: Phản ví dụ 3b (so sánh lệnh == trên String từ Scanner): sai=false, đúng=true
Đạt 43/43 ca kiểm tra A2 (biến thể, ca biên và 3 nhóm phản ví dụ).
```

A2 tuần 4 hoàn tất theo hợp đồng, ca biên, biến thể Bài 2 và 3 nhóm phản ví dụ trong [README.md](README.md).

# Kết quả nộp A1 tuần 3

Chạy ngày 2026-12-04 bằng JDK 25 (`javac 25.0.2`), sau khi biên dịch theo [README.md](README.md).

## Điểm chạy chung (`FoundationModule`)

Mã thoát `0`, stderr rỗng. *(Lưu ý: dòng đếm 200 số ngẫu nhiên dùng `Math.random()` nên phân bố từng chữ số thay đổi theo mỗi lần chạy, bất biến độ dài `10` và `tong = 200` luôn được bảo đảm).*

```sh
java -cp Stage1/target/week3-a1-classes week3.a1.FoundationModule
```

```text
=== A1.1: Min, max và trung bình mảng ===
[2, 4, 6] -> min=2, max=6, avg=4.00, range=4
[-3, -8, -1] -> min=-8, max=-1, avg=-4.00, range=7
[-2147483648, 2147483647] -> min=-2147483648, max=2147483647, avg=-0.50, range=4294967295
[] -> Lỗi: Mảng phải có ít nhất một phần tử.
=== A1.2: Đảo mảng và tìm tuyến tính ===
[1, 2, 3, 4] -> đảo=[4, 3, 2, 1], indexOf(3)=1, indicesOf(3)=[1]
[2, 1, 2, 5] -> đảo=[5, 2, 1, 2], indexOf(2)=1, indicesOf(2)=[1, 3]
[5, 5] -> đảo=[5, 5], indexOf(9)=-1, indicesOf(9)=[]
[] -> đảo=[], indexOf(1)=-1, indicesOf(1)=[]
=== Mở rộng 1: Xếp loại học lực (StudentGrades) ===
Diem dau vao: [40.0, 55.0, 70.0, 58.0]
Diem cao nhat (best): 70.0
Xep loai tuong ung: [F, C, A, C]
=== Mở rộng 2: Đếm tần suất chữ số 0..9 (RandomDigitCounter) ===
Dem mang co dinh [0, 9, 0, 3, 5, 3, 0, 9, 1]: [3, 1, 0, 2, 0, 1, 0, 0, 0, 2] (tong = 9)
Dem 200 so ngau nhien [0..9]: [25, 23, 15, 23, 26, 21, 13, 18, 15, 21] (tong = 200)
```

## Hai bài mở rộng chạy riêng

### Mở rộng 1 — `StudentGrades`

Mã thoát `0`, stderr rỗng.

```sh
printf "4\n40 55 70 58\n" | java -cp Stage1/target/week3-a1-classes week3.monday.StudentGrades
```

```text
Nhap so luong sinh vien: Nhap 4 diem so: Diem cao nhat (best): 70.0
Sinh vien 0 co diem 40.0 -> Xep loai F
Sinh vien 1 co diem 55.0 -> Xep loai C
Sinh vien 2 co diem 70.0 -> Xep loai A
Sinh vien 3 co diem 58.0 -> Xep loai C
```

### Mở rộng 2 — `RandomDigitCounter`

Mã thoát `0`, stderr rỗng.

```sh
java -cp Stage1/target/week3-a1-classes week3.tuesday.RandomDigitCounter
```

```text
Ket qua dem 200 so ngau nhien trong [0, 9]:
Chu so 0 xuat hien: 23 lan
Chu so 1 xuat hien: 13 lan
Chu so 2 xuat hien: 20 lan
Chu so 3 xuat hien: 18 lan
Chu so 4 xuat hien: 18 lan
Chu so 5 xuat hien: 17 lan
Chu so 6 xuat hien: 15 lan
Chu so 7 xuat hien: 25 lan
Chu so 8 xuat hien: 29 lan
Chu so 9 xuat hien: 22 lan
Mang counts: [23, 13, 20, 18, 18, 17, 15, 25, 29, 22]
Tong so lan dem: 200
```

## Chạy lại các kiểm tra hợp đồng

Tất cả 5 chương trình kiểm tra kết thúc với mã thoát `0` và stderr rỗng.

```sh
java -cp Stage1/target/week3-a1-classes week3.a1.FoundationModuleTest
```

```text
PASS: formatArrayStatistics([2, 4, 6])
PASS: ArrayStatistics không thay đổi mảng gốc
PASS: range tràn int dùng long
PASS: từ chối đầu vào sai (Mảng không được null.)
PASS: từ chối đầu vào sai (Mảng phải có ít nhất một phần tử.)
PASS: formatReverseAndSearch([1, 2, 3, 4], 3)
PASS: formatReverseAndSearch giữ nguyên mảng đầu vào
PASS: formatReverseAndSearch với phần tử lặp
PASS: formatReverseAndSearch với mảng rỗng
PASS: từ chối đầu vào sai (Mảng không được null.)
PASS: reverseInPlace([10, 20, 30])
PASS: StudentGrades.findBest
PASS: StudentGrades.assignGrades
PASS: từ chối đầu vào sai (Mảng điểm không được null.)
PASS: từ chối đầu vào sai (Mảng điểm không được chứa giá trị NaN hoặc vô cực.)
PASS: RandomDigitCounter.countDigits
PASS: RandomDigitCounter.generateAndCount(200) có tổng 200
PASS: từ chối đầu vào sai (Số lượng phần tử cần sinh không được âm.)
PASS: từ chối đầu vào sai (Mỗi phần tử phải nằm trong đoạn [0, 9], nhận được: 10)
Results: 19 passed, 0 failed
```

```sh
java -cp Stage1/target/week3-a1-classes week3.monday.ArrayStatisticsTest
```

```text
PASS: 8 mảng hợp lệ và 8 ca từ chối mảng rỗng/null.
```

```sh
java -cp Stage1/target/week3-a1-classes week3.monday.StudentGradesTest
```

```text
PASS: 5 bộ điểm hợp lệ và 12 ca kiểm tra đầu vào không hợp lệ.
```

```sh
java -cp Stage1/target/week3-a1-classes week3.tuesday.ArrayReverseAndSearchTest
```

```text
PASS: 12 ca hợp lệ và 3 ca mảng null.
```

```sh
java -cp Stage1/target/week3-a1-classes week3.tuesday.RandomDigitCounterTest
```

```text
PASS: Các ca kiểm tra đếm 0..9, sinh 200 số ngẫu nhiên và đầu vào lỗi.
```

A1 tuần 3 đạt trong phạm vi hai bài gốc (`ArrayStatistics`, `ArrayReverseAndSearch`) và hai bài mở rộng (`StudentGrades`, `RandomDigitCounter`) được ghép ở điểm chạy chung.

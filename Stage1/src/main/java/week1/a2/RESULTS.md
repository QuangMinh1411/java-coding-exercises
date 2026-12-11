# Kết quả A2

Ngày kiểm tra: 2026-11-22. Môi trường: `javac 25.0.2`. Đã biên dịch lại 5 file theo README. Cả module demo và bộ kiểm tra có mã thoát `0`, stderr rỗng.

## Demo hai bài và hai biến thể

```text
=== Tìm max, phân loại điểm và biến thể tam giác ===
max(2, 9, 9) → 9
max(-5, -2, -8) → -2
điểm 0 → chưa đạt
điểm 5 → đạt
điểm 8 → tốt
điểm 10 → tốt
điểm -1 → lỗi: Diem phai nam trong khoang 0-10: -1
điểm 11 → lỗi: Diem phai nam trong khoang 0-10: 11
tam giac 3, 4, 5 → thường
tam giac 3, 3, 3 → đều
tam giac 5, 5, 8 → cân
tam giac 0, 4, 5 → lỗi: Cac canh phai lon hon 0
tam giac 1, 2, 3 → lỗi: Ba canh khong lap thanh tam giac
Tat ca kiem tra deu dat.
=== Kiểm tra năm nhuận ===
1900 → false
2000 → true
2024 → true
2025 → false
0 → lỗi: Năm phải lớn hơn 0.
=== Biến thể: số ngày tháng 2 ===
Tháng 2 năm 1900 có 28 ngày.
Tháng 2 năm 2000 có 29 ngày.
Tháng 2 năm 2024 có 29 ngày.
Tháng 2 năm 2025 có 28 ngày.
```

## Kiểm tra ca biên và phản ví dụ

```text
PASS max o vi tri dau -> 9
PASS max o vi tri giua -> 9
PASS max o vi tri cuoi -> 9
PASS max dong hang -> 9
PASS ba so bang nhau -> 0
PASS ba so am -> -2
PASS bien int -> 2147483647
PASS ba gia tri MIN_VALUE -> -2147483648
PASS diem 0 -> chưa đạt
PASS diem 4 -> chưa đạt
PASS diem 5 -> đạt
PASS diem 7 -> đạt
PASS diem 8 -> tốt
PASS diem 10 -> tốt
PASS diem ngoai mien -1 -> IllegalArgumentException
PASS diem ngoai mien 11 -> IllegalArgumentException
PASS diem ngoai mien -2147483648 -> IllegalArgumentException
PASS diem ngoai mien 2147483647 -> IllegalArgumentException
PASS tam giac 3,3,3 -> đều
PASS tam giac 5,5,8 -> cân
PASS tam giac 5,8,5 -> cân
PASS tam giac 8,5,5 -> cân
PASS tam giac 3,4,5 -> thường
PASS tam giac 2147483647,2147483647,2147483647 -> đều
PASS tam giac sai 0,4,5 -> IllegalArgumentException
PASS tam giac sai 4,0,5 -> IllegalArgumentException
PASS tam giac sai 4,5,0 -> IllegalArgumentException
PASS tam giac sai -1,4,5 -> IllegalArgumentException
PASS tam giac sai 1,2,3 -> IllegalArgumentException
PASS tam giac sai 3,1,2 -> IllegalArgumentException
PASS tam giac sai 2,3,1 -> IllegalArgumentException
PASS tam giac sai 1,1,3 -> IllegalArgumentException
PASS nam nhuan 1 -> false
PASS ngay thang 2 nam 1 -> 28
PASS nam nhuan 4 -> true
PASS ngay thang 2 nam 4 -> 29
PASS nam nhuan 100 -> false
PASS ngay thang 2 nam 100 -> 28
PASS nam nhuan 400 -> true
PASS ngay thang 2 nam 400 -> 29
PASS nam nhuan 1900 -> false
PASS ngay thang 2 nam 1900 -> 28
PASS nam nhuan 2000 -> true
PASS ngay thang 2 nam 2000 -> 29
PASS nam nhuan 2024 -> true
PASS ngay thang 2 nam 2024 -> 29
PASS nam nhuan 2025 -> false
PASS ngay thang 2 nam 2025 -> 28
PASS nam nhuan 2100 -> false
PASS ngay thang 2 nam 2100 -> 28
PASS nam nhuan 2400 -> true
PASS ngay thang 2 nam 2400 -> 29
PASS nam nhuan 2147483647 -> false
PASS ngay thang 2 nam 2147483647 -> 28
PASS nam khong duong 0 -> IllegalArgumentException
PASS thang 2 nam khong duong 0 -> IllegalArgumentException
PASS nam khong duong -1 -> IllegalArgumentException
PASS thang 2 nam khong duong -1 -> IllegalArgumentException
PASS nam khong duong -2147483648 -> IllegalArgumentException
PASS thang 2 nam khong duong -2147483648 -> IllegalArgumentException
PASS phan vi du: khoi tao max bang 0 cho ket qua sai -> 0
PASS phan vi du: ham dung cho ket qua -2 -> -2
PASS phan vi du: chi xet chia het cho 4 nhan nham 1900 -> true
PASS phan vi du: quy tac dung loai nam 1900 -> false
Results: 64 passed, 0 failed
```

## Kết luận

64/64 kiểm tra đạt. Các dòng phản ví dụ xác nhận quy tắc sai cho kết quả khác hàm đúng; chúng không coi kết quả sai là đáp án bài toán. Hai quy tắc sai chỉ xuất hiện trong bộ kiểm tra để tái hiện lỗi.

A2 đạt trong phạm vi max 3 số nguyên, điểm nguyên 0–10, phân loại tam giác, năm nhuận và số ngày tháng 2. Tại thời điểm chốt A2 có **2/5 module đạt: A1, A2**. Xem [bản ghi tiến độ hiện tại](../sunday/error-review.md).

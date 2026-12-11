# Kết quả chạy A1

Ngày kiểm tra: 2026-11-22. Môi trường: `javac 25.0.2`. Đã biên dịch mã nguồn và chạy thật các lệnh trong README. Mỗi chương trình dưới đây có mã thoát `0`, stderr rỗng.

## Mở rộng 1 - Chia an toàn

Kiểm tra hai kiểu phép chia và mẫu số 0.

```text
7/2 = 3
7/2.0 = 3.5
1/0 = Không thể chia cho 0.
```

## Mở rộng 2 - Đổi nhiệt độ khứ hồi

Kiểm cả Fahrenheit mong đợi và Celsius khôi phục, ngưỡng sai số `1e-9`.

```text
1. Input: -40.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32; °C = (°F - 32) × (5.0 / 9)
3. Output: -40.0°C → -40.0°F → -40.0°C
PASS: sai số round-trip = 0.0 (≤ 1.0E-9)

1. Input: 0.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32; °C = (°F - 32) × (5.0 / 9)
3. Output: 0.0°C → 32.0°F → 0.0°C
PASS: sai số round-trip = 0.0 (≤ 1.0E-9)

1. Input: 100.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32; °C = (°F - 32) × (5.0 / 9)
3. Output: 100.0°C → 212.0°F → 100.0°C
PASS: sai số round-trip = 0.0 (≤ 1.0E-9)

```

## Kiểm tra hợp đồng

```text
PASS: Chia nguyên 7/2
PASS: Chia thực 7/2.0
PASS: Mẫu nguyên 0
PASS: Mẫu thực 0
PASS: Mẫu thực -0.0
PASS: Chia nguyên âm bỏ phần lẻ về 0
PASS: 0°C thành 32°F
PASS: -40°C thành -40°F
PASS: 100°C thành 212°F
PASS: Diện tích 3 x 4
PASS: Từ chối kích thước 0.0, 4.0
PASS: Từ chối kích thước -1.0, 4.0
PASS: Từ chối kích thước 3.0, 0.0
PASS: Từ chối kích thước 3.0, -1.0
PASS: Từ chối kích thước NaN, 4.0
PASS: -40°F thành -40°C
PASS: 32°F thành 0°C
PASS: 212°F thành 100°C
PASS: Khứ hồi -40.0°C
PASS: Khứ hồi 0.0°C
PASS: Khứ hồi 100.0°C
Results: 21 passed, 0 failed
```

## Module ghép chung

```text
=== A1.1: HelloJava ===
Xin chào, Java!
Mình đang học lập trình Java ở Stage1.
Đây là bài thực hành đầu tiên của tuần 1.
7/2 = 3
7/2.0 = 3.5
(2+3)*4 = 20
=== A1.2: Nhiệt độ và diện tích ===
1. Input: 0.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32
3. Output: 32.0°F

1. Input: -40.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32
3. Output: -40.0°F

1. Input: chiều dài = 3.0, chiều rộng = 4.0
2. Công thức: diện tích = chiều dài × chiều rộng (cả hai > 0)
3. Output: diện tích = 12.0

1. Input: chiều dài = 0.0, chiều rộng = 4.0
2. Công thức: diện tích = chiều dài × chiều rộng (cả hai > 0)
3. Output: Lỗi — Chiều dài và chiều rộng phải lớn hơn 0.

1. Input: chiều dài = -1.0, chiều rộng = 4.0
2. Công thức: diện tích = chiều dài × chiều rộng (cả hai > 0)
3. Output: Lỗi — Chiều dài và chiều rộng phải lớn hơn 0.

1. Input: chiều dài = 3.0, chiều rộng = 0.0
2. Công thức: diện tích = chiều dài × chiều rộng (cả hai > 0)
3. Output: Lỗi — Chiều dài và chiều rộng phải lớn hơn 0.

1. Input: chiều dài = 3.0, chiều rộng = -1.0
2. Công thức: diện tích = chiều dài × chiều rộng (cả hai > 0)
3. Output: Lỗi — Chiều dài và chiều rộng phải lớn hơn 0.

=== Mở rộng 1: Chia an toàn ===
7/2 = 3
7/2.0 = 3.5
1/0 = Không thể chia cho 0.
=== Mở rộng 2: Nhiệt độ khứ hồi ===
1. Input: -40.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32; °C = (°F - 32) × (5.0 / 9)
3. Output: -40.0°C → -40.0°F → -40.0°C
PASS: sai số round-trip = 0.0 (≤ 1.0E-9)

1. Input: 0.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32; °C = (°F - 32) × (5.0 / 9)
3. Output: 0.0°C → 32.0°F → 0.0°C
PASS: sai số round-trip = 0.0 (≤ 1.0E-9)

1. Input: 100.0°C
2. Công thức: °F = °C × (9.0 / 5) + 32; °C = (°F - 32) × (5.0 / 9)
3. Output: 100.0°C → 212.0°F → 100.0°C
PASS: sai số round-trip = 0.0 (≤ 1.0E-9)

```

## Kiểm tra tương thích

Chạy lại demo menu thứ Bảy với input `1 → 0 → 2 → 3 4 → 0`: toàn bộ stdout khớp ca 1 trong `saturday/input-output.md`; mã thoát `0`, stderr rỗng.

## Trạng thái

**A1 đạt**: có điểm chạy chung, hợp đồng phương thức, mã nguồn hai bài gốc, kết quả hai bài mở rộng và 21 kiểm tra đạt. Tại thời điểm chốt A1 đã xác minh **1/5 module (A1)**. Tiến độ hiện tại được cập nhật trong [bản ghi ôn tập](../sunday/error-review.md). Các module này không phải 5 bài thực hành ở mục 9 của PDF.

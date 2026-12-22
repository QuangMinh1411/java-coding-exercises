# 18 bộ Input/Output mong đợi (đã xác minh thực chạy)

Tài liệu này lưu toàn bộ **18 bộ input/output** (vượt mức tối thiểu 15 bộ) chạy trực tiếp trên lớp [CliUtilityApp.java](../CliUtilityApp.java) thông qua bộ kiểm thử [CliUtilityAppTest.java](../../../../../test/java/month1_syntax_brainstorm/month_project/CliUtilityAppTest.java) bằng OpenJDK 25 (`javac 25.0.5.1`).

- Mọi ca đều kết thúc với **mã thoát `0`** và **`stderr` rỗng**.
- Dòng trống trong khối `Input` tương ứng với nhấn `Enter` trực tiếp (mảng rỗng / chuỗi trống / bỏ trống lựa chọn).

## Ca 1 - Máy tính số học: các phép toán cơ bản (+, -, *, /)

### Input
```text
1
10 + 5
1
10 - 25
1
3.5 * 2
1
15 / 4
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 10 + 5 = 15
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 10 - 25 = -15
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 3.5 * 2 = 7
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 15 / 4 = 3.75
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 2 - Máy tính số học: số âm, chia lấy dư (%) và lũy thừa (^)

### Input
```text
1
-12.5 * -4
1
-7 % 3
1
-2 ^ 3
1
2 ^ -2
1
0 ^ 0
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: -12.5 * -4 = 50
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: -7 % 3 = -1
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: -2 ^ 3 = -8
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 2 ^ -2 = 0.25
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 0 ^ 0 = 1
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 3 - Máy tính số học: biên toán học (chia 0, lấy dư 0, 0 mũ âm, căn số âm, tràn số)

### Input
```text
1
10 / 0
1
10 % 0
1
0 ^ -2
1
-4 ^ 0.5
1
1e308 * 10
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Không thể chia cho 0.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Không thể chia lấy dư cho 0.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Không thể tính 0 lũy thừa số âm (chia cho 0).
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Không thể tính lũy thừa số mũ không nguyên cho cơ số âm trong tập số thực.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Kết quả vượt quá phạm vi biểu diễn số thực.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 4 - Máy tính số học: nhập sai định dạng biểu thức rồi phục hồi tính đúng

### Input
```text
1

1
10 +
1
1 + 2 + 3
1
abc + 2
1
10 & 2
1
NaN + 1
1
8 * 9
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Chưa nhập biểu thức cần tính.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Biểu thức phải gồm đúng 3 phần cách nhau bằng dấu cách: <số1> <phép_toán> <số2>.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Biểu thức phải gồm đúng 3 phần cách nhau bằng dấu cách: <số1> <phép_toán> <số2>.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Giá trị không phải số hợp lệ cho số thứ nhất: "abc".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Toán tử không hỗ trợ: "&". Chỉ hỗ trợ: +, -, *, /, %, ^.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Giá trị phải là số thực hữu hạn cho số thứ nhất: "NaN".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 8 * 9 = 72
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 5 - Thống kê mảng: mảng số dương thông thường

### Input
```text
2
2 4 6 8 10
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [2, 4, 6, 8, 10]
Số phần tử: 5 | Tổng: 30 | Trung bình: 6
Nhỏ nhất (min): 2 | Lớn nhất (max): 10 | Biên độ (range): 8
Phân loại dấu: 0 âm, 0 bằng 0, 5 dương | Chẵn/lẻ: 5 chẵn, 0 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 6 - Thống kê mảng: mảng toàn số âm (tránh lỗi khởi tạo max = 0)

### Input
```text
2
-10 -3 -25 -3
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [-10, -3, -25, -3]
Số phần tử: 4 | Tổng: -41 | Trung bình: -10.25
Nhỏ nhất (min): -25 | Lớn nhất (max): -3 | Biên độ (range): 22
Phân loại dấu: 4 âm, 0 bằng 0, 0 dương | Chẵn/lẻ: 1 chẵn, 3 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 7 - Thống kê mảng: xử lý mảng rỗng (dòng trống và dòng chỉ có dấu cách)

### Input
```text
2

2
    
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: []
Mảng rỗng (0 phần tử): không có giá trị min, max, trung bình và biên độ.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: []
Mảng rỗng (0 phần tử): không có giá trị min, max, trung bình và biên độ.
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 8 - Thống kê mảng: mảng 1 phần tử âm, toàn số 0 và toàn phần tử trùng nhau

### Input
```text
2
-7
2
0 0 0
2
5 5 5
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [-7]
Số phần tử: 1 | Tổng: -7 | Trung bình: -7
Nhỏ nhất (min): -7 | Lớn nhất (max): -7 | Biên độ (range): 0
Phân loại dấu: 1 âm, 0 bằng 0, 0 dương | Chẵn/lẻ: 0 chẵn, 1 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [0, 0, 0]
Số phần tử: 3 | Tổng: 0 | Trung bình: 0
Nhỏ nhất (min): 0 | Lớn nhất (max): 0 | Biên độ (range): 0
Phân loại dấu: 0 âm, 3 bằng 0, 0 dương | Chẵn/lẻ: 3 chẵn, 0 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [5, 5, 5]
Số phần tử: 3 | Tổng: 15 | Trung bình: 5
Nhỏ nhất (min): 5 | Lớn nhất (max): 5 | Biên độ (range): 0
Phân loại dấu: 0 âm, 0 bằng 0, 3 dương | Chẵn/lẻ: 0 chẵn, 3 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 9 - Thống kê mảng: biên Integer.MIN_VALUE và Integer.MAX_VALUE không tràn int

### Input
```text
2
-2147483648 2147483647
2
2147483647 2147483647
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [-2147483648, 2147483647]
Số phần tử: 2 | Tổng: -1 | Trung bình: -0.5
Nhỏ nhất (min): -2147483648 | Lớn nhất (max): 2147483647 | Biên độ (range): 4294967295
Phân loại dấu: 1 âm, 0 bằng 0, 1 dương | Chẵn/lẻ: 1 chẵn, 1 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [2147483647, 2147483647]
Số phần tử: 2 | Tổng: 4294967294 | Trung bình: 2147483647
Nhỏ nhất (min): 2147483647 | Lớn nhất (max): 2147483647 | Biên độ (range): 0
Phân loại dấu: 0 âm, 0 bằng 0, 2 dương | Chẵn/lẻ: 0 chẵn, 2 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 10 - Thống kê mảng: nhập sai định dạng (dấu phẩy, chữ, số thực, tràn int) rồi phục hồi

### Input
```text
2
1,2,3
2
10 abc 20
2
3.14
2
2147483648
2
-5 0 5
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: "1,2,3".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: "abc".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: "3.14".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: "2147483648".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [-5, 0, 5]
Số phần tử: 3 | Tổng: 0 | Trung bình: 0
Nhỏ nhất (min): -5 | Lớn nhất (max): 5 | Biên độ (range): 10
Phân loại dấu: 1 âm, 1 bằng 0, 1 dương | Chẵn/lẻ: 1 chẵn, 2 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 11 - Phân tích chuỗi: chuỗi có nhiều khoảng trắng, chữ số và dấu câu

### Input
```text
3
  Java 25   is   fun!  
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "  Java 25   is   fun!  "
Độ dài: 23 | Ký tự không khoảng trắng: 12 | Số từ: 4
Nguyên âm (a,e,i,o,u): 4 | Phụ âm (ASCII): 5 | Chữ số: 2 | Ký tự khác: 1
Chuẩn hóa khoảng trắng: "Java 25 is fun!"
Chuỗi đảo ngược: "  !nuf   si   52 avaJ  "
Đối xứng (palindrome, bỏ khoảng trắng): false
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 12 - Phân tích chuỗi: xử lý chuỗi trống (nhấn Enter ngay)

### Input
```text
3

0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "" (chuỗi trống)
Độ dài: 0 | Ký tự không khoảng trắng: 0 | Số từ: 0
Nguyên âm (a,e,i,o,u): 0 | Phụ âm (ASCII): 0 | Chữ số: 0 | Ký tự khác: 0
Chuẩn hóa khoảng trắng: ""
Chuỗi đảo ngược: ""
Đối xứng (palindrome, bỏ khoảng trắng): true
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 13 - Phân tích chuỗi: chuỗi chỉ gồm khoảng trắng và ký tự tab

### Input
```text
3
   	  
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "   	  " (chỉ gồm khoảng trắng)
Độ dài: 6 | Ký tự không khoảng trắng: 0 | Số từ: 0
Nguyên âm (a,e,i,o,u): 0 | Phụ âm (ASCII): 0 | Chữ số: 0 | Ký tự khác: 0
Chuẩn hóa khoảng trắng: ""
Chuỗi đảo ngược: "  	   "
Đối xứng (palindrome, bỏ khoảng trắng): true
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 14 - Phân tích chuỗi: kiểm tra Palindrome (có khoảng trắng, hoa/thường, 1 ký tự, không đối xứng)

### Input
```text
3
Never odd or even
3
Madam
3
a
3
Hello World
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "Never odd or even"
Độ dài: 17 | Ký tự không khoảng trắng: 14 | Số từ: 4
Nguyên âm (a,e,i,o,u): 6 | Phụ âm (ASCII): 8 | Chữ số: 0 | Ký tự khác: 0
Chuẩn hóa khoảng trắng: "Never odd or even"
Chuỗi đảo ngược: "neve ro ddo reveN"
Đối xứng (palindrome, bỏ khoảng trắng): true
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "Madam"
Độ dài: 5 | Ký tự không khoảng trắng: 5 | Số từ: 1
Nguyên âm (a,e,i,o,u): 2 | Phụ âm (ASCII): 3 | Chữ số: 0 | Ký tự khác: 0
Chuẩn hóa khoảng trắng: "Madam"
Chuỗi đảo ngược: "madaM"
Đối xứng (palindrome, bỏ khoảng trắng): true
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "a"
Độ dài: 1 | Ký tự không khoảng trắng: 1 | Số từ: 1
Nguyên âm (a,e,i,o,u): 1 | Phụ âm (ASCII): 0 | Chữ số: 0 | Ký tự khác: 0
Chuẩn hóa khoảng trắng: "a"
Chuỗi đảo ngược: "a"
Đối xứng (palindrome, bỏ khoảng trắng): true
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "Hello World"
Độ dài: 11 | Ký tự không khoảng trắng: 10 | Số từ: 2
Nguyên âm (a,e,i,o,u): 3 | Phụ âm (ASCII): 7 | Chữ số: 0 | Ký tự khác: 0
Chuẩn hóa khoảng trắng: "Hello World"
Chuỗi đảo ngược: "dlroW olleH"
Đối xứng (palindrome, bỏ khoảng trắng): false
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 15 - Phân tích chuỗi: chuỗi tiếng Việt Unicode và ký hiệu đặc biệt

### Input
```text
3
Xin chào 2026!
3
À á à
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "Xin chào 2026!"
Độ dài: 14 | Ký tự không khoảng trắng: 12 | Số từ: 3
Nguyên âm (a,e,i,o,u): 2 | Phụ âm (ASCII): 4 | Chữ số: 4 | Ký tự khác: 2
Chuẩn hóa khoảng trắng: "Xin chào 2026!"
Chuỗi đảo ngược: "!6202 oàhc niX"
Đối xứng (palindrome, bỏ khoảng trắng): false
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "À á à"
Độ dài: 5 | Ký tự không khoảng trắng: 3 | Số từ: 3
Nguyên âm (a,e,i,o,u): 0 | Phụ âm (ASCII): 0 | Chữ số: 0 | Ký tự khác: 3
Chuẩn hóa khoảng trắng: "À á à"
Chuỗi đảo ngược: "à á À"
Đối xứng (palindrome, bỏ khoảng trắng): true
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 16 - Điều khiển menu: nhập sai lựa chọn liên tiếp rồi khôi phục và thoát bằng 0

### Input
```text
abc

-1
9
999999999999
1
6 * 7
0
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: "abc". Hãy nhập 0, 1, 2, 3 hoặc "exit".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Lỗi: Chưa nhập lựa chọn menu. Hãy nhập 0, 1, 2, 3 hoặc "exit".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Lỗi: Lựa chọn -1 không hợp lệ. Hãy nhập 0, 1, 2, 3 hoặc "exit".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Lỗi: Lựa chọn 9 không hợp lệ. Hãy nhập 0, 1, 2, 3 hoặc "exit".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: "999999999999". Hãy nhập 0, 1, 2, 3 hoặc "exit".
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 6 * 7 = 42
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 17 - Điều khiển menu: chạy liên hoàn cả 3 tiện ích (không vướng '\n') và thoát bằng EXIT

### Input
```text
1
20 / 8
2
-4 0 4 8
3
  Java CLI  
  EXIT  
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Kết quả: 20 / 8 = 2.5
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):
Mảng: [-4, 0, 4, 8]
Số phần tử: 4 | Tổng: 8 | Trung bình: 2
Nhỏ nhất (min): -4 | Lớn nhất (max): 8 | Biên độ (range): 12
Phân loại dấu: 1 âm, 1 bằng 0, 2 dương | Chẵn/lẻ: 4 chẵn, 0 lẻ
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):
Chuỗi gốc: "  Java CLI  "
Độ dài: 12 | Ký tự không khoảng trắng: 7 | Số từ: 2
Nguyên âm (a,e,i,o,u): 3 | Phụ âm (ASCII): 4 | Chữ số: 0 | Ký tự khác: 0
Chuẩn hóa khoảng trắng: "Java CLI"
Chuỗi đảo ngược: "  ILC avaJ  "
Đối xứng (palindrome, bỏ khoảng trắng): false
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Kết thúc chương trình.
```

## Ca 18 - Điều khiển menu: hết dữ liệu đột ngột (EOF) giữa thao tác không làm crash

### Input
```text
1
```

### Output (stdout thực tế)
```text
=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===
  1. Máy tính số học (+, -, *, /, %, ^)
  2. Thống kê mảng số nguyên
  3. Phân tích chuỗi
  0. Thoát chương trình (hoặc nhập "exit")
Chọn chức năng (0-3):
Nhập biểu thức dạng "a phép_toán b" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):
Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.
Kết thúc chương trình.
```


# Ôn lỗi tuần 1 và lịch làm lại

Ngày ghi: 2026-11-22.

## Bài sai được chọn

[Bản lỗi LossyConversion](../friday/broken/LossyConversion.java.txt): yêu cầu giữ nguyên giá trị `19.99`, nhưng chương trình ép giá trị sang kiểu số nguyên trước khi in.

**Counterexample:** cho `value = 19.99`. Kết quả cần có là `19.99`; bản sai in `19`. Chương trình vẫn biên dịch và có mã thoát `0`, nên chỉ kiểm tra “chạy không lỗi” không phát hiện được lỗi logic này.

Bài học: kiểm tra đúng yêu cầu đầu ra, không chỉ dựa vào việc biên dịch và chạy thành công.

**Cách sửa bằng lời:** giữ biến chứa kết quả ở kiểu số thực để bảo toàn phần thập phân; bỏ bước ép sang số nguyên. Sau đó chạy lại và so sánh cả giá trị in ra với giá trị mong đợi. Ép kiểu không phải phép làm tròn, và thêm ép kiểu chỉ để hết lỗi biên dịch có thể làm sai yêu cầu bài.

Đã chạy thực tế trên JDK 25.0.2 ngày 2026-11-22: bản sai in `19`, [bản sửa](../friday/LossyConversion.java) in `19.99`; cả hai có mã thoát `0`.

## Lịch làm lại

Lịch đề xuất theo giờ Việt Nam; đây là kế hoạch tự luyện, chưa tạo nhắc lịch tự động và chưa đánh dấu đã làm.

| Thời điểm | Việc làm, không mở bản sửa trước | Điều kiện hoàn thành | Trạng thái |
| --- | --- | --- | --- |
| 2026-11-23, 20:00–20:15 | Giải thích lại lỗi ép kiểu, tự sửa từ bản lỗi và chạy với `19.99` | Nêu được vì sao mất phần lẻ; output đúng `19.99` | Chưa làm |
| 2026-11-25, 20:00–20:15 | Làm lại với giá trị `-2.75`, dự đoán trước khi chạy | Phân biệt ép kiểu cho `-2` với yêu cầu giữ `-2.75` | Chưa làm |
| 2026-11-29, 20:00–20:15 | Làm lại từ đầu, giải thích cách chọn kiểu dữ liệu và kiểm tra output | Tự sửa được, nêu phản ví dụ và đối chiếu kết quả | Chưa làm |

## Số bài A1–A5 đã xác minh đạt

Theo định nghĩa mới nhất: **A1 là module nền tảng ghép HelloJava với nhiệt độ/diện tích và hai bài mở rộng**, không phải một bài riêng trong nhóm 5 bài thực hành của PDF.

Số bài A1–A5 đã đạt: **5/5 hồ sơ — A1, A2, A3, A4, A5**, đối chiếu bằng chứng theo yêu cầu đã giao.

| Module | Hồ sơ và bằng chứng |
| --- | --- |
| [A1](../a1/README.md) | [Kết quả](../a1/RESULTS.md): hợp đồng, output hai bài mở rộng, 21/21 kiểm tra đạt |
| [A2](../a2/README.md) | [Kết quả](../a2/RESULTS.md): hai bài điều kiện, hai biến thể, phản ví dụ, 64/64 kiểm tra đạt |
| [A3](../a3/README.md) | [Kết quả](../a3/RESULTS.md): 5 bản lỗi đều bị test phát hiện, 5 bản sửa đạt cùng test và giải thích nguyên nhân |
| [A4](../a4/README.md) | [Kết quả](../a4/RESULTS.md): menu, demo đúng, 10 input/output, 8 ca chức năng đạt và 2 giới hạn nhập sai được tái hiện |
| [A5](../a5/README.md) | Tóm tắt hai bài D7, lựa chọn kỹ thuật, lỗi đã sửa, [2/2 ca chạy lại đạt](../a5/RESULTS.md), bài và lịch cần làm lại |

Các hồ sơ đã đủ; lịch tự luyện phía trên vẫn chưa đánh dấu đã thực hiện.

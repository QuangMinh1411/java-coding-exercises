# A5 tuần 2 - Tự kiểm tra và giải thích

Hai phần nộp D7 (thứ Tư) dưới đây dùng bài
[Số nguyên tố](../wednesday/PrimeNumbers.java) và
[GCD và tách method](../thursday/EuclideanGcd.java) đã làm trong tuần 2.

## Bài 1 - Viết vòng lặp và method

- Vòng lặp cần khởi tạo, điều kiện tiếp tục và bước cập nhật tiến tới điểm dừng.
  Method công bố tham số, miền đầu vào, giá trị trả về và lỗi.
  Hàm tính toán nhận dữ liệu và trả kết quả, main điều phối nhập/xuất.
- Với isPrime, n < 2 trả false. Hợp số có ít nhất một ước không vượt √n,
  nên thử i từ 2 trong khi i ≤ n / i. Gặp ước thì trả false, còn i tăng
  vượt giới hạn thì kết thúc và trả true.
- Euclid giữ nguyên GCD khi đổi (a,b) thành (b,a % b).
  Với b > 0, số dư thỏa 0 ≤ a % b < b nên b giảm tới 0 và thuật toán dừng.
  Khi đó trả a, quy ước gcd(0,0) = 0 và từ chối số âm.
  Ví dụ (48,18) → (18,12) → (12,6) → (6,0), kết quả 6.

## Bài 2 - Tự kiểm tra và ôn lỗi

- **Một lựa chọn** dùng i ≤ n / i để kiểm tra cả căn bậc hai và tránh tràn i × i.
- **Một lỗi đã sửa** dùng < làm bỏ qua ước 7 của 49, sửa thành ≤ để trả false.
- **Kết quả test** bản lỗi thất bại với 9, 25, 49, bản sửa đạt 4/4 ca
  gồm cả 2 → true. Bộ ca biên A2 đạt 58/58 lượt, có GCD với số 0 và số âm.
  Bằng chứng nằm trong [kết quả A3](../a3/RESULTS.md) và [kết quả A2](../a2/RESULTS.md).
- **Một bài cần làm lại** tự viết PrimeCheck.isPrime khi không nhìn mẫu,
  giải thích dấu ≤ rồi chạy 9, 25, 49 → false và 2 → true.
  Đây là bài luyện tiếp theo, chưa ghi nhận đã làm lại.

Lịch tự luyện đề xuất và bằng chứng 5/5 hồ sơ A1–A5 được ghi trong
[Bài 2 ôn lỗi](../sunday/error-review.md).

Hồ sơ A5 hoàn tất.

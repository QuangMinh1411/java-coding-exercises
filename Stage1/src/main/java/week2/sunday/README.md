# Bài 1 - Tự giải thích một ý khó của tuần 02

Chủ đề chọn là vì sao vòng lặp Euclid giữ nguyên GCD và luôn dừng.
Áp dụng vòng while trong [Loops](../Loops.md) và phương thức nhận tham số,
trả kết quả trong [Methods](../Methods.md).

## Tự luyện 15 phút

Đọc câu hỏi rồi che phần ghi chú đối chiếu bên dưới.

“Vì sao có thể thay (a,b) bằng (b,a % b), và điều gì bảo đảm vòng lặp dừng?”

- Phút 0–3, ghi miền đầu vào và điều kiện tiếp tục.
- Phút 3–9, giải thích bằng lời vì sao GCD không đổi và b tiến tới 0.
- Phút 9–12, tự dự đoán các cặp khi a = 48, b = 18.
- Phút 12–15, mở ghi chú, chạy ca kiểm tra rồi đối chiếu.

<details>
<summary>Ghi chú ý tưởng và ca kiểm tra để đối chiếu sau khi tự giải thích</summary>

## Ý tưởng

Method `gcd(long a, long b)` nhận hai số không âm và trả long,
quy ước gcd(0,0) = 0, số âm bị từ chối.
Phần tính toán không đọc bàn phím hay in console.

Đặt r = a % b khi b > 0, ta có a = q × b + r.
Ước chung của a và b cũng chia hết r = a − q × b.
Ngược lại, ước chung của b và r cũng chia hết a = q × b + r.
Vì vậy hai cặp (a,b) và (b,r) có cùng GCD.

Vòng lặp tiếp tục khi b != 0.
Sau mỗi bước, b mới là số dư thỏa 0 ≤ r < b cũ, nên b giảm
trong các số nguyên không âm và cuối cùng bằng 0.
Khi đó gcd(a,0) = a, nên trả a.

Phải lưu số dư trước khi gán a = b, để phép chia vẫn dùng cặp cũ.

```java
while (b != 0) {
    long remainder = a % b;
    a = b;
    b = remainder;
}
return a;
```

## Một ca kiểm tra

| Đầu vào | Các cặp dự đoán | Kết quả mong đợi |
| --- | --- | --- |
| a = 48, b = 18 | (48,18) → (18,12) → (12,6) → (6,0) | gcd(48,18) = 6 |

Dùng chương trình [EuclideanGcd.java](../thursday/EuclideanGcd.java) để chạy lại.
Từ thư mục gốc dự án, biên dịch rồi nhập `48 18` ở lệnh java.

```sh
mkdir -p Stage1/target/week2-sunday-classes
javac -encoding UTF-8 -d Stage1/target/week2-sunday-classes Stage1/src/main/java/week2/thursday/EuclideanGcd.java
java -cp Stage1/target/week2-sunday-classes week2.thursday.EuclideanGcd
```

Đã chạy ngày 2026-11-29, các cặp và kết quả khớp dự đoán.
Ca kiểm tra đạt, mã thoát 0 và stderr rỗng.
Đây là kết quả kiểm tra chương trình, phần tự giải thích 15 phút dành cho buổi luyện.

</details>

## Bài 2 - Ôn lỗi và theo dõi tiến độ

[Bản ghi ôn lỗi](error-review.md) chọn isPrime với counterexample 49,
giải thích cách sửa và ghi lịch tự luyện đề xuất 30/11/2026, 20:00–20:15 giờ Việt Nam.
Đã xác minh 5/5 hồ sơ A1–A5 tuần 2, buổi làm lại chưa thực hiện.

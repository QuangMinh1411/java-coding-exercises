# Bài thực hành vòng lặp và phương thức

Bài thực hành áp dụng [Methods](../Methods.md) và [Loops](../Loops.md).
Mã nguồn: [SumAndFactorial.java](SumAndFactorial.java).

- `public static long sumToN(int n)`: nhận `0 <= n <= 1_000_000`.
- `public static long factorial(int n)`: nhận `0 <= n <= 20`.
- Đầu vào ngoài miền bị từ chối bằng `IllegalArgumentException` trước khi lặp.

`n` và biến đếm `i` dùng `int`; biến tích lũy và giá trị trả về dùng `long`.
Tổng lớn nhất là `500_000_500_000`, vượt giới hạn `int`.
`20! = 2_432_902_008_176_640_000` nằm trong `long`, còn `21!` vượt
`Long.MAX_VALUE = 9_223_372_036_854_775_807` nên phải từ chối `n > 20`.

## Bảng biến vòng lặp với n = 4

Hai hàm chạy độc lập nhưng cùng dùng `for (int i = 1; i <= n; i++)`.
Bảng ghép dưới đây theo dõi biến tích lũy của mỗi hàm; `n` luôn bằng `4`.

| Thời điểm | `i` | `i <= n` | `sum` trước | `sum` sau `sum += i` | `product` trước | `product` sau `product *= i` |
| --- | ---: | :---: | ---: | ---: | ---: | ---: |
| Khởi tạo | 1 | — | 0 | — | 1 | — |
| Lần 1 | 1 | true | 0 | 1 | 1 | 1 |
| Lần 2 | 2 | true | 1 | 3 | 1 | 2 |
| Lần 3 | 3 | true | 3 | 6 | 2 | 6 |
| Lần 4 | 4 | true | 6 | 10 | 6 | 24 |
| Kiểm tra để thoát | 5 | false | 10 | — | 24 | — |

Sau mỗi lần thực hiện thân vòng lặp, `i++` chạy trước lần kiểm tra kế tiếp.
Kết quả: `sumToN(4) = 10`, `factorial(4) = 24`.
`i` chỉ có phạm vi trong vòng `for`.

Với `n = 0`, điều kiện `1 <= 0` sai ngay từ đầu nên thân vòng lặp không chạy.
Giá trị khởi tạo được trả về: tổng bằng `0`, giai thừa bằng `1` (quy ước `0! = 1`).
Mỗi hàm có thời gian O(n), bộ nhớ phụ O(1).

## Chạy và kiểm tra

Chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/week2-monday-classes
javac -encoding UTF-8 -d Stage1/target/week2-monday-classes Stage1/src/main/java/week2/monday/SumAndFactorial.java Stage1/src/test/java/week2/monday/SumAndFactorialTest.java
java -cp Stage1/target/week2-monday-classes week2.monday.SumAndFactorial
java -cp Stage1/target/week2-monday-classes week2.monday.SumAndFactorialTest
```

Bộ kiểm tra gồm 12 ca: `sumToN(0) = 0`, `sumToN(10) = 55`,
`factorial(0) = 1`, `factorial(5) = 120`, hai kết quả với `n = 4`,
hai cận trên hợp lệ, và bốn ca từ chối (`-1` cho mỗi hàm,
`sumToN(1_000_001)`, `factorial(21)`).

## Tổng chữ số của số nguyên không âm

Mã nguồn: [SumOfDigits.java](SumOfDigits.java), phương thức `sumDigits(int n)`.
Nhận `0 <= n <= Integer.MAX_VALUE`, từ chối số âm bằng `IllegalArgumentException`.
Trong vòng `while (n > 0)`, dùng `n % 10` lấy chữ số cuối để cộng vào `sum`,
rồi dùng `n /= 10` bỏ chữ số đó. Tham số được truyền theo giá trị nên việc đổi
`n` bên trong hàm không thay đổi biến của bên gọi.

- `0`: vòng lặp không chạy, trả về tổng khởi tạo `0`.
- `1002`: lần lượt lấy các chữ số `2, 0, 0, 1`, tổng bằng `3`.

Thời gian O(d) với d là số chữ số, bộ nhớ phụ O(1).

Chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/week2-monday-classes
javac -encoding UTF-8 -d Stage1/target/week2-monday-classes Stage1/src/main/java/week2/monday/SumOfDigits.java Stage1/src/test/java/week2/monday/SumOfDigitsTest.java
java -cp Stage1/target/week2-monday-classes week2.monday.SumOfDigits
java -cp Stage1/target/week2-monday-classes week2.monday.SumOfDigitsTest
```

Bộ kiểm tra gồm `0 → 0`, `1002 → 3`, `7 → 7`, `999 → 27`,
`Integer.MAX_VALUE → 46` và từ chối `-1`.

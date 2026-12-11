# Mathematical Problems — Chương 2 của Java Challenges

**Nguồn.** Michael Inden, *Java Challenges: 100+ Proven Tasks that Will Prepare You for Anything*, Apress, 2022. Chương 2, “Mathematical Problems”, trang in 15–74. Lý thuyết ở §2.1, đề bài ở §2.2, lời giải và kiểm thử ở §2.3. Số trang theo mục lục và các mốc trang in trong EPUB.

**Cách đọc.** **Giáo trình** đánh dấu nội dung diễn giải từ sách. **Bổ sung** đánh dấu phần hướng dẫn, nhận xét, mã, sơ đồ và bài tập được soạn cho ghi chú này.

**Tình trạng nguồn.** Đã đọc văn bản trích xuất của chương, gồm đề, lời giải và kiểm thử. Một số dấu toán và số mũ bị tách dòng. Các công thức được đối chiếu với lời giải và ví dụ số. EPUB không trả về ảnh trang để kiểm tra, nên hình ảnh nhúng và bố cục gốc, nếu có, chưa được xác minh trực quan.

## 1. Mục tiêu học tập và kiến thức tiên quyết

**Giáo trình (§2.1–2.3, tr. 15–74).** Sau chương này, bạn có thể:

- Dùng chia nguyên (integer division) và phần dư (remainder) để kiểm tra chia hết, tách hoặc đếm chữ số.
- Tìm ước thực sự, nhận diện số hoàn hảo và cặp số bạn bè, liệt kê số nguyên tố và phân tích thừa số.
- Tính tổng kiểm tra theo vị trí (position-weighted checksum) và chuyển đổi hai chiều giữa số thập phân và La Mã.
- Giảm vòng lặp lồng nhau bằng biến đổi phương trình. Dùng thuật toán tham lam (greedy algorithm) để tìm phạm vi trả tiền liên tục.

**Bổ sung — kiến thức tiên quyết.** Ôn kiểu số nguyên, biểu thức Boolean, điều kiện, vòng lặp, phương thức (method), mảng (array), danh sách (list), ánh xạ (map) và xử lý ký tự. Nắm tính chia hết, lũy thừa và căn bậc hai. Sách còn dùng biểu thức lambda (lambda expression), giao diện hàm (functional interface) và kiểm thử tham số hóa (parameterized test) với JUnit 5 ở phần lời giải (§2.3.5, tr. 44–50, §2.3.9, tr. 62–65).

## 2. Khái niệm quan trọng và định nghĩa

| Khái niệm | Định nghĩa hoặc ví dụ | Nguồn |
| --- | --- | --- |
| Chia nguyên và phần dư (integer division and remainder) | Trong Java, thương nguyên cắt về 0. Ví dụ `38 / 7 = 5` và `38 % 7 = 3`. Với `n ≥ 0`, `n % 10` lấy chữ số cuối, `n / 10` bỏ chữ số đó. | §2.1.1, tr. 15–16, §2.3.1, tr. 32–36 |
| Ước dương thực sự (proper divisor) | Số nguyên dương `d < n` sao cho `n % d == 0`. Các ước thực sự của 24 là 1, 2, 3, 4, 6, 8 và 12. | §2.1.2, tr. 17 |
| Số nguyên tố và hợp số (prime and composite numbers) | Số nguyên tố là số nguyên lớn hơn 1 có đúng hai ước dương, 1 và chính nó. Hợp số là số nguyên lớn hơn 1 có thêm ít nhất một ước dương. | §2.1.3, tr. 17–20 |
| Cặp số nguyên tố (prime pair) | Hai số nguyên tố có hiệu 2, 4 hoặc 6 lần lượt thuộc nhóm twin, cousin, sexy. | §2.2.5 và §2.3.5, tr. 27, 44–50 |
| Số hoàn hảo (perfect number) | Số nguyên dương bằng tổng các ước dương thực sự của nó. Ví dụ `6 = 1 + 2 + 3`. | §2.1.9, tr. 22 |
| Cặp số bạn bè (amicable numbers) | Hai số dương phân biệt `a`, `b` thỏa `s(a) = b` và `s(b) = a`, với `s(n)` là tổng các ước dương thực sự. | §2.2.11, §2.3.11, tr. 31, 68–70 |
| Số Armstrong (Armstrong number) | Số có `k` chữ số bằng tổng lũy thừa bậc `k` của từng chữ số. Ví dụ `153 = 1³ + 5³ + 3³`. Bài 9 chỉ xét ba chữ số thuộc 1–9. | §2.1.10, §2.2.9, §2.3.9, tr. 22–23, 29–30, 62–65 |
| Tổng kiểm tra (checksum) | Công thức trong chương là `(1×d₁ + 2×d₂ + … + n×dₙ) % 10`, với vị trí đếm từ trái sang phải và bắt đầu bằng 1. | §2.1.11 và §2.3.6, tr. 23–24, 50–51 |
| Số La Mã (Roman numeral) | Dùng bảy ký hiệu cơ bản, với quy tắc cộng, trừ và lặp. Ví dụ VII = 5 + 1 + 1, IX = 10 − 1. Dạng dùng trong chương không có ký hiệu cho 0. | §2.1.4–2.1.7, tr. 20–22 |
| Phân tích thừa số nguyên tố (prime factorization) | Viết `n > 1` thành tích các số nguyên tố, giữ số lần xuất hiện của từng thừa số. Ví dụ `8 = 2 × 2 × 2`. | §2.2.12 và §2.3.12, tr. 31–32, 70–74 |
| Phạm vi trả tiền liên tục (maximum consecutive change) | Tìm `R` lớn nhất sao cho tạo được mọi số tiền từ 1 đến `R`. Mỗi xu vật lý dùng tối đa một lần cho mỗi số tiền. Nhiều xu có thể cùng mệnh giá. | §2.2.10 và §2.3.10, tr. 30, 66–68 |

## 3. Nguyên lý hoạt động từng bước

### 3.1. Chia nguyên và tách chữ số

**Giáo trình (§2.1.1, §2.3.1–2.3.2, tr. 15–16, 32–38).** (1) Lấy chữ số cuối bằng phần dư khi chia cho 10. (2) Cập nhật phần còn lại bằng thương nguyên. (3) Lặp đến khi phần còn lại bằng 0. Với 123, các cặp «chữ số, phần còn lại» là `(3,12) → (2,1) → (1,0)`. Để đọc từ trái sang phải, đặt từ vừa tra được ở đầu kết quả, như 42 thành `FOUR TWO`. Để đếm chữ số, tăng bộ đếm mỗi lần chia. Ví dụ bài 1a, `(5 * 5 / 2) % 7 = 12 % 7 = 5` do phép chia nguyên bỏ phần lẻ. Khi đếm số chia hết cho 2 **hoặc** 7, gộp hai điều kiện bằng `||` để 14 chỉ được tính một lần.

### 3.2. Ước số, số hoàn hảo và số bạn bè

**Giáo trình (§2.1.2, §2.3.3, §2.3.11, tr. 17, 38–41, 68–70).** (1) Duyệt ứng viên từ 1 đến `n/2`. Một ước thực sự có thương ít nhất bằng 2. (2) Cộng các ứng viên chia hết. Ví dụ `s(28) = 1+2+4+7+14 = 28`. (3) Để tìm bạn của `n`, tính `b = s(n)` rồi kiểm tra `b != n` và `s(b) == n`. Với cận 250, lời giải trả `{220=284}` vì chỉ khóa phải nhỏ hơn cận.

**Bổ sung.** Có thể cộng các ước theo cặp `d` và `n/d`, chỉ thử đến căn bậc hai. Cộng đúng một lần khi hai ước trùng nhau, loại chính `n` và đặt `s(1) = 0`.

### 3.3. Nguyên tố, sàng, cặp và thừa số

**Giáo trình (§2.1.3, §2.3.4–2.3.5, §2.3.12, tr. 17–20, 41–50, 70–74).**

1. Khi kiểm tra riêng một số `n > 1`, thử chia từ 2. Gặp ước là đủ để kết luận hợp số. Có thể dừng ở căn bậc hai vì cặp ước của một hợp số luôn có ít nhất một ước không lớn hơn căn.
2. Khi liệt kê số nguyên tố đến `N`, dùng sàng Eratosthenes (Sieve of Eratosthenes). Giữ số nhỏ nhất chưa bị đánh dấu rồi đánh dấu các bội của nó. Phần lý thuyết gợi ý bắt đầu ở `p²` và dừng ở `√N`. Bản cài đặt §2.3.4 bắt đầu ở `2p` và duyệt đến `N/2`.
3. Với cặp cách nhau `d`, kiểm tra cả `p` và `p+d`. Lời giải chặn `p < max`. Cặp `(47,53)` vì thế xuất hiện với `max=50` và `d=6`.
4. Khi phân tích thừa số, chia lặp cho cùng một số nguyên tố trước khi đổi ứng viên. Với 42, phần còn lại đi qua `42 → 21 → 7 → 1`, sinh `[2,3,7]`. Sách đưa một bản xử lý 2 riêng và một bản dùng chung danh sách nguyên tố.

### 3.4. Chuyển đổi số La Mã

**Giáo trình (§2.1.4–2.1.7, §2.3.7, tr. 20–22, 51–57).**

- **La Mã → thập phân.** Duyệt từ phải sang trái. Trừ ký hiệu nhỏ hơn mốc bên phải. Với ký hiệu lớn hơn hoặc bằng mốc, cộng và cập nhật mốc. Ví dụ `XIV` xử lý theo thứ tự `V, I, X`, cho `5 − 1 + 10 = 14`. Lời giải giả định chuỗi hợp lệ.
- **Thập phân → La Mã.** Tra bảng theo thứ tự giảm dần, gồm cả các cặp trừ. Chia để biết số lần dùng ký hiệu, nối ký hiệu rồi cập nhật phần dư. Với 444, lấy `400 → CD`, `40 → XL`, `4 → IV`, thành `CDXLIV`.

### 3.5. Armstrong và tổng kiểm tra

**Giáo trình (§2.1.10–2.1.11, §2.3.6, §2.3.9, tr. 22–24, 50–51, 62–65).**

- **Armstrong.** Duyệt `x, y, z` từ 1 đến 9, so sánh `100x + 10y + z` với `x³ + y³ + z³`. Kết quả trong miền bài 9 là `[153,371]`. Phần nâng cao truyền công thức qua lambda để tái dùng vòng lặp. Với bậc lần lượt 1, 2, 3, sách cho `[135,175,518,598]`.
- **Checksum.** Đọc chuỗi từ trái sang phải, nhân từng chữ số với vị trí bắt đầu ở 1, cộng rồi lấy phần dư theo 10. Giữ kiểu chuỗi để bảo toàn số 0 ở đầu. Với `"7271"`, tổng bằng `7×1 + 2×2 + 7×3 + 1×4 = 36`, kết quả bằng 6.

### 3.6. Giảm vòng lặp trong bài tổ hợp

**Giáo trình (§2.2.8 và §2.3.8, tr. 29, 57–62).**

1. Với `a²+b²=c²`, bỏ vòng lặp trên `c` bằng cách tính ứng viên từ `√(a²+b²)`. Sau khi ép kiểu (cast), kiểm tra lại bình phương và `1 ≤ c < 100`. Cặp `(3,4)` cho 5, còn `(2,3)` cho ứng viên 3 với `3² ≠ 13`.
2. Với `a²+b²=c²+d²`, đặt `t=a²+b²−c²`. Bỏ `t ≤ 0`, lấy ứng viên nguyên từ `√t`, sau đó kiểm tra `d²=t` và cận của `d`.
3. Nếu các biến chạy từ 1 đến dưới `N`, số lần xét ứng viên giảm từ `O(N³)` xuống `O(N²)` ở bài đầu, và từ `O(N⁴)` xuống `O(N³)` ở bài sau.

### 3.7. Tìm phạm vi tiền liên tục

**Giáo trình (§2.3.10, tr. 66–68).** (1) Sắp xếp xu tăng dần. (2) Đặt `R = 0`. (3) Với mỗi xu `v`, dừng nếu `v > R+1`. Nếu `v ≤ R+1`, cộng `v` vào `R`.

**Bổ sung — bất biến (invariant).** Các xu đã xét tạo được mọi số trong `[0,R]`. Nếu dùng thêm xu `v`, ta tạo được `[v,v+R]`. Hai khoảng nối liền khi `v ≤ R+1`. Nếu `v > R+1`, đồng xu đó và mọi xu sau đều quá lớn để tạo `R+1`.

## 4. Thuật toán, bảng và sơ đồ

### Bản đồ 12 bài tập của chương

| Bài | Kỹ thuật chính | Lời giải |
| --- | --- | --- |
| 1. Số học cơ bản | Chia hết, gom tổng và bộ đếm, kiểm tra chẵn lẻ | §2.3.1, tr. 32–36 |
| 2. Số thành chữ | Tách chữ số, bảng tra cứu (lookup table) và khôi phục thứ tự | §2.3.2, tr. 36–38 |
| 3. Số hoàn hảo | Tìm ước thực sự rồi cộng | §2.3.3, tr. 38–41 |
| 4. Số nguyên tố | Mảng đánh dấu bội số | §2.3.4, tr. 41–44 |
| 5. Cặp số nguyên tố | Tính trước số nguyên tố và tham số hóa khoảng cách | §2.3.5, tr. 44–50 |
| 6. Checksum | Đọc chuỗi, tính trọng số theo vị trí rồi lấy phần dư | §2.3.6, tr. 50–51 |
| 7. Số La Mã | Tra ký hiệu, duyệt ngược khi giải mã, phân rã giảm dần khi mã hóa | §2.3.7, tr. 51–57 |
| 8. Tổ hợp | Biến đổi phương trình, tính căn và kiểm tra lại | §2.3.8, tr. 57–62 |
| 9. Armstrong | Duyệt chữ số và tách công thức thành giao diện hàm | §2.3.9, tr. 62–65 |
| 10. Phạm vi trả tiền | Sắp xếp và duy trì cận liên tục theo cách tham lam | §2.3.10, tr. 66–68 |
| 11. Số bạn bè | Dùng lại hàm tìm ước, kiểm tra tổng theo hai chiều | §2.3.11, tr. 68–70 |
| 12. Phân tích thừa số | Chia lặp, giữ đầy đủ số lần xuất hiện của mỗi thừa số | §2.3.12, tr. 70–74 |

### Bảng tra số La Mã

| Loại | Ký hiệu và giá trị |
| --- | --- |
| Cơ bản | I = 1, V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000 |
| Cặp trừ | IV = 4, IX = 9, XL = 40, XC = 90, CD = 400, CM = 900 |

**Giáo trình.** §2.1.4–2.1.6, tr. 20–21, và bảng mã hóa ở §2.3.7, tr. 54–55.

### Mô phỏng sàng đến 15

**Bổ sung — bảng dựng lại từ §2.1.3, tr. 18–20.**

| Bước | Xử lý | Ứng viên còn lại |
| --- | --- | --- |
| Khởi tạo | Xét các số nguyên từ 2 đến 15 | 2–15 |
| `p = 2` | Đánh dấu 4, 6, 8, 10, 12, 14 | 2, 3, 5, 7, 9, 11, 13, 15 |
| `p = 3` | Từ `3²`, đánh dấu 9, 12, 15. Số 12 đã bị đánh dấu. | 2, 3, 5, 7, 11, 13 |
| Dừng | Số chưa đánh dấu kế tiếp là 5, với `5² > 15` | 2, 3, 5, 7, 11, 13 |

### Sơ đồ thuật toán trả tiền liên tục

**Bổ sung — sơ đồ dựng lại từ §2.3.10, tr. 66–67.**

```mermaid
flowchart TD
    A["Sắp xếp xu và đặt R = 0"] --> B{"Còn xu chưa xét?"}
    B -->|Có| C{"Giá trị xu ≤ R + 1?"}
    B -->|Hết| E["Trả về R"]
    C -->|Có| D["Cộng giá trị xu vào R"]
    C -->|Không| E
    D --> B
```

**Bổ sung — tổ chức mã.** Tách hàm trả kết quả khỏi phần đọc và in dữ liệu. Sách áp dụng cách tương tự khi tách phương thức tính cặp nguyên tố để kiểm thử trực tiếp (§2.3.5, tr. 47–50). Kiến trúc ứng dụng dòng lệnh nằm ở mục 10.

## 5. Ví dụ Java có giải thích và kết quả mong đợi

**Bổ sung — toàn bộ mã dưới đây được soạn cho ghi chú.** Mã minh họa §2.1.1, §2.1.3, §2.3.6–2.3.7, §2.3.10 và §2.3.12. Lưu khối mã thành `MathProblemsDemo.java`. Dùng Java 17 trở lên, chạy `javac MathProblemsDemo.java` rồi `java MathProblemsDemo`.

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class MathProblemsDemo {
    private static final int[] ROMAN_VALUES =
        {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] ROMAN_TOKENS =
        {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    private static final Map<Character, Integer> ROMAN_DIGITS = Map.of(
        'I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000
    );

    static List<Integer> digits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Expected n >= 0");
        }
        var result = new ArrayList<Integer>();
        do {
            result.add(n % 10);
            n /= 10;
        } while (n > 0);
        Collections.reverse(result);
        return result;
    }

    static int checksum(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Expected at least one digit");
        }
        int remainder = 0;
        for (int i = 0; i < input.length(); i++) {
            char digit = input.charAt(i);
            if (digit < '0' || digit > '9') {
                throw new IllegalArgumentException("Expected ASCII digits");
            }
            int positionResidue = (i % 10 + 1) % 10;
            remainder = (remainder + (digit - '0') * positionResidue) % 10;
        }
        return remainder;
    }

    static List<Integer> primesUpTo(int limit) {
        var primes = new ArrayList<Integer>();
        if (limit < 2) {
            return primes;
        }
        boolean[] composite = new boolean[Math.addExact(limit, 1)];
        for (int p = 2; p <= limit / p; p++) {
            if (composite[p]) {
                continue;
            }
            for (long multiple = (long) p * p; multiple <= limit; multiple += p) {
                composite[(int) multiple] = true;
            }
        }
        for (int value = 2; value <= limit; value++) {
            if (!composite[value]) {
                primes.add(value);
            }
        }
        return primes;
    }

    static List<Integer> primeFactors(int n) {
        if (n < 2) {
            throw new IllegalArgumentException("Expected n >= 2");
        }
        var factors = new ArrayList<Integer>();
        int remaining = n;
        for (int divisor = 2; divisor <= remaining / divisor; divisor++) {
            while (remaining % divisor == 0) {
                factors.add(divisor);
                remaining /= divisor;
            }
        }
        if (remaining > 1) {
            factors.add(remaining);
        }
        return factors;
    }

    static String toRoman(int n) {
        if (n < 1 || n > 3999) {
            throw new IllegalArgumentException("Expected 1 <= n <= 3999");
        }
        var result = new StringBuilder();
        for (int i = 0; i < ROMAN_VALUES.length; i++) {
            int count = n / ROMAN_VALUES[i];
            result.append(ROMAN_TOKENS[i].repeat(count));
            n %= ROMAN_VALUES[i];
        }
        return result.toString();
    }

    static int fromRoman(String input) {
        if (input.isEmpty() || input.length() > 15) {
            throw new IllegalArgumentException("Expected a canonical Roman numeral");
        }
        int total = 0;
        int rightMax = 0;
        for (int i = input.length() - 1; i >= 0; i--) {
            Integer value = ROMAN_DIGITS.get(input.charAt(i));
            if (value == null) {
                throw new IllegalArgumentException("Unknown Roman symbol");
            }
            if (value < rightMax) {
                total -= value;
            } else {
                total += value;
                rightMax = value;
            }
        }
        if (total < 1 || total > 3999 || !toRoman(total).equals(input)) {
            throw new IllegalArgumentException("Expected a canonical Roman numeral");
        }
        return total;
    }

    static long maxConsecutiveChange(List<Integer> coins) {
        var sortedCoins = new ArrayList<>(coins);
        for (int coin : sortedCoins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Expected positive coins");
            }
        }
        sortedCoins.sort(Integer::compareTo);
        long reachable = 0;
        for (int coin : sortedCoins) {
            if (coin > reachable + 1) {
                break;
            }
            reachable += coin;
        }
        return reachable;
    }

    public static void main(String[] args) {
        System.out.println(digits(1203));
        System.out.println(digits(0));
        System.out.println(checksum("0815"));
        System.out.println(primesUpTo(15));
        System.out.println(primesUpTo(2));
        System.out.println(primeFactors(2222));
        System.out.println(toRoman(444));
        System.out.println(fromRoman("CDXLIV"));
        System.out.println(maxConsecutiveChange(List.of(7, 3, 1, 2)));
        System.out.println(maxConsecutiveChange(List.of(1, 2, 3, 8)));
    }
}
```

| Phần mã | Cách hoạt động |
| --- | --- |
| `digits` | `do ... while` chạy ít nhất một lượt nên 0 cho `[0]`. Đảo danh sách để khôi phục thứ tự trái sang phải. |
| `checksum` | Chỉ nhận chữ số ASCII. `digit - '0'` đổi ký tự thành số. Lấy phần dư theo 10 cho trọng số và tổng ở mỗi lượt giữ các giá trị trung gian nhỏ mà bảo toàn kết quả. |
| `primesUpTo` | Mảng đánh dấu hợp số, với cận tính cả `limit`. Bắt đầu đánh dấu từ `p²`. Điều kiện `p <= limit/p` tránh tràn ở phép so sánh. Mảng có kích thước tăng theo cận, nên cần giới hạn đầu vào khi dùng trên máy có bộ nhớ hữu hạn. |
| `primeFactors` | Thử ước tăng dần, ghi lại sau mỗi lần chia. Dừng khi ứng viên vượt căn bậc hai của phần còn lại. Nếu phần còn lại lớn hơn 1, nó là thừa số nguyên tố cuối cùng. |
| `toRoman` | Hai mảng song song ánh xạ giá trị sang ký hiệu. Mã hóa giảm dần bằng phép chia nguyên và phép lấy phần dư. |
| `fromRoman` | Tích lũy từ phải sang trái. Mã hóa lại để kiểm tra dạng chuẩn trên miền 1–3999, vì chuỗi như `IXD` vẫn có thể cho một giá trị khi chỉ cộng trừ. |
| `maxConsecutiveChange` | Sao chép rồi sắp xếp danh sách. Chỉ thêm xu nối được vào đoạn hiện có. Dùng `long` cho tổng. |

Mỗi dòng dưới đây tương ứng với một lệnh in trong `main`.

```text
[1, 2, 0, 3]
[0]
9
[2, 3, 5, 7, 11, 13]
[2]
[2, 11, 101]
CDXLIV
444
13
6
```

## 6. Lỗi phổ biến và cách tránh

| Lỗi | Cách tránh | Căn cứ |
| --- | --- | --- |
| Mong `25 / 2` cho 12,5 hoặc dùng `n % 2 == 1` để nhận diện mọi số lẻ | `25 / 2` cho 12 với toán hạng `int`. Kiểm tra lẻ bằng `n % 2 != 0` vì `-3 % 2 == -1`. | Giáo trình, §2.2.1 và §2.3.1, tr. 24–25, 32–36 |
| Đếm hai lần số chia hết cho cả 2 và 7 | Dùng một điều kiện kết hợp bằng phép OR. Với cận loại trừ 15, có 8 số và tổng bằng 63. | Giáo trình, §2.2.1 và §2.3.1 |
| Làm mất số 0 | Xử lý số 0 là đầu vào một chữ số. Giữ mã có số 0 đầu chuỗi ở kiểu `String` để giữ vị trí khi tính checksum. | Bổ sung từ §2.1.1 và §2.1.11 |
| Để hàm kiểm tra nguyên tố hoặc hoàn hảo nhận sai số 1 | Kiểm tra miền trước khi dùng riêng. Mẫu thử ước ở tr. 18 được gọi từ 2. Hàm cộng ước khởi tạo tổng bằng 1 ở §2.3.3 cũng được gọi từ 2 khi liệt kê số hoàn hảo. | Bổ sung từ §2.1.3 và §2.3.3 |
| Dùng cùng một quy ước cận cho mọi bài | Ghi quy ước trong hợp đồng hàm. Sàng §2.3.4 lấy cả cận. Bài số hoàn hảo duyệt dưới cận. Bài cặp nguyên tố và số bạn bè chặn số đầu. | Giáo trình, §2.3.3–2.3.5 và §2.3.11 |
| Chấp nhận mọi chuỗi La Mã tính được thành số | Xác thực dạng chuẩn. Khi mã hóa, đưa `IV`, `IX`, `XL`, `XC`, `CD`, `CM` vào bảng. Khi giải mã, có thể kiểm tra bằng cách mã hóa lại và so sánh với chuỗi gốc. | Giáo trình, §2.3.7. Xác thực vòng kín là bổ sung. |
| Dùng `Character.isDigit(c)` rồi luôn tính `c - '0'` | Nếu chuyển đổi theo mã ASCII, giới hạn đầu vào ở `'0'…'9'`. Nếu hỗ trợ Unicode, dùng phép đổi giá trị phù hợp với cùng tập ký tự đã chấp nhận. | Bổ sung từ mã ở §2.3.6, tr. 50 |
| Loại chữ số 0 ở mọi vị trí khi mở rộng bài Armstrong | Với mọi số có ba chữ số, hàng trăm là 1–9, hai hàng sau có thể là 0–9. Giữ quy ước 1–9 ở cả ba vị trí khi tái tạo bài 9. | Bổ sung từ §2.1.10, §2.2.9 và §2.3.9 |
| Dùng ngay kết quả ép kiểu từ `Math.sqrt` hoặc để `p*p` gây tràn | Kiểm tra lại bình phương và cận. Với miền lớn hơn, dùng `(long) p * p` hoặc `p <= limit / p`, và chọn kiểu đủ rộng trước khi nhân hoặc cộng. | §2.3.8, tr. 57–62. Xử lý tràn số là bổ sung. |
| Coi checksum là bằng chứng dữ liệu hoàn toàn đúng | Coi checksum là phép kiểm tra đơn giản. Hai chuỗi khác nhau có thể cùng kết quả, ví dụ `"1234"` và `"4321"` đều cho 0. | Ví dụ ở §2.1.11, tr. 24. Nhận xét về trùng kết quả là bổ sung. |

## 7. So sánh các phương pháp

**Bổ sung.** Các đánh đổi về độ phức tạp (complexity) và bộ nhớ dưới đây dựa trên cách triển khai được dẫn ở từng hàng.

| Bài toán | Phương pháp | Đánh đổi |
| --- | --- | --- |
| Kiểm tra một số nguyên tố (§2.1.3) | Thử chia đến `n/2` hoặc `√n` | Cả hai dùng `O(1)` bộ nhớ phụ. Cận căn bậc hai giảm số phép thử tối đa từ `O(n)` xuống `O(√n)`. |
| Liệt kê nhiều số nguyên tố (§2.1.3, §2.3.4) | Thử chia từng số hoặc sàng Eratosthenes | Sàng tối ưu với `O(N log log N)` thời gian và `O(N)` bộ nhớ cho mảng đánh dấu. Thử chia từng số dùng ít bộ nhớ phụ ngoài kết quả và phù hợp với các truy vấn rời rạc. |
| Tìm cặp nguyên tố (§2.3.5) | Sàng nhiều lần, dùng lại danh sách, hoặc tra trên mảng đánh dấu | Dùng lại dữ liệu tránh tính lặp. Tra trên danh sách tuyến tính theo số phần tử, còn mảng cho phép tra chỉ số trong `O(1)`. |
| Giải bài tổ hợp (§2.3.8) | Duyệt vét cạn (brute force) hoặc suy biến cuối | Vét cạn dễ dùng để kiểm chứng ở miền nhỏ. Suy biến cuối tiết kiệm một vòng lặp và cần kiểm tra nghiệm nguyên, cận, điều kiện lấy căn. |
| Chuyển số La Mã (§2.3.7) | Nhiều nhánh đặc biệt hoặc bảng tra có các cặp trừ | Bảng tra giữ quy tắc trong dữ liệu, cho phép dùng một vòng lặp. Phép toán thuận tiện hơn ở dạng thập phân theo vị trí (§2.1.7). |
| Tính phạm vi trả tiền (§2.3.10) | Liệt kê tập con (subset enumeration) hoặc sắp xếp rồi tham lam | Với `m` xu có `2^m` tập con. Cách tham lam chạy trong `O(m log m)` khi cần sắp xếp. |
| Phân tích thừa số (§2.3.12) | Sàng sẵn rồi chia theo danh sách hoặc thử ước trên phần còn lại | Danh sách có thể dùng lại cho nhiều đầu vào cùng miền. Thử ước đến căn của phần còn lại phù hợp cho một đầu vào và dùng bộ nhớ phụ hằng số ngoài kết quả. |

## 8. Mười câu hỏi ôn tập kèm đáp án

**Bổ sung — câu hỏi tự soạn.**

1. **Với `n = 908`, `n % 10` và `n / 10` bằng bao nhiêu?**  
   **Đáp án.** 8 và 90. Tiếp tục tách từ 90 thu được 0 rồi 9 (§2.1.1, tr. 15–16).
2. **Vì sao `n % 2 == 1` bỏ sót số lẻ âm?**  
   **Đáp án.** Java có thể trả phần dư âm, như `-5 % 2 == -1`. Dùng `n % 2 != 0` (§2.3.1, tr. 34–35).
3. **Tổng các ước thực sự của 28 là bao nhiêu?**  
   **Đáp án.** `1 + 2 + 4 + 7 + 14 = 28`, nên 28 là số hoàn hảo (§2.2.3, tr. 26).
4. **Vì sao sàng có thể bắt đầu đánh dấu từ `p²`?**  
   **Đáp án.** Bội `kp` với `2 ≤ k < p` có một thừa số nguyên tố nhỏ hơn `p`. Lượt sàng trước đã xử lý nó (§2.1.3, tr. 19–20).
5. **Vì sao `(47,53)` xuất hiện với giới hạn 50?**  
   **Đáp án.** Giới hạn loại trừ áp dụng cho số đầu. 47 nhỏ hơn 50, 53 nguyên tố và hiệu bằng 6 (§2.3.5, tr. 47–50).
6. **Checksum của `"0815"` là bao nhiêu?**  
   **Đáp án.** `(0×1 + 8×2 + 1×3 + 5×4) % 10 = 39 % 10 = 9` (§2.1.11, tr. 24).
7. **`CDXLIV` là số nào? Vì sao cần kiểm tra riêng chuỗi `IXD`?**  
   **Đáp án.** `400 + 40 + 4 = 444`. `IXD` vi phạm quy tắc cặp trừ chuẩn dù phép cộng trừ vẫn tạo ra một giá trị (§2.1.5, tr. 20–21, §2.3.7, tr. 51–55).
8. **Vì sao 407 là Armstrong theo định nghĩa tổng quát, nhưng vắng mặt trong kết quả bài 9?**  
   **Đáp án.** `4³ + 0³ + 7³ = 407`. Bài 9 chỉ duyệt 1–9 ở cả ba vị trí (§2.1.10, tr. 22–23, §2.3.9, tr. 62–63).
9. **Với các xu `[1,2,3,8]`, phạm vi liên tục dừng ở đâu?**  
   **Đáp án.** Dừng ở 6. Ba xu đầu phủ `[0,6]`, còn xu 8 quá lớn để lấp chỗ trống 7 (§2.3.10, tr. 66–67).
10. **Phân tích 1155 ra thừa số nguyên tố. Khi nào chuyển sang ước thử kế tiếp?**  
    **Đáp án.** `1155 = 3×5×7×11`. Chuyển ứng viên khi phần còn lại hết chia hết cho ước hiện tại (§2.3.12, tr. 70–74).

## 9. Năm bài tập thực hành tăng dần độ khó

**Bổ sung — đề tự soạn dựa trên các mục dẫn chiếu.**

1. **Đếm chữ số theo tính chẵn lẻ.** Viết `countEvenAndOddDigits(int n)` với `n ≥ 0`. Với 24105, mong đợi 3 chẵn và 2 lẻ. Với 0, mong đợi 1 chẵn và 0 lẻ. Dùng `%` và chia nguyên (§2.1.1 và §2.3.1).
2. **Tạo và xác thực mã có checksum.** Viết `appendChecksum(String payload)` và `isValidCode(String code)`. Dữ liệu phải có ít nhất một chữ số ASCII. `"0815"` tạo `"08159"`. Mã `"08159"` hợp lệ, còn `"08158"` sai. Thử chuỗi rỗng và chuỗi chứa chữ cái (§2.3.6).
3. **Tìm mọi số Armstrong ba chữ số.** Duyệt 100–999 và dùng lại hàm tách chữ số. Kỳ vọng `[153,370,371,407]`. Thêm điều kiện mọi chữ số khác 0 và đối chiếu với `[153,371]` (§2.1.10 và §2.3.9).
4. **Sàng một lần, tìm ba loại cặp.** Nhận `N`, trả các cặp có hiệu 2, 4 hoặc 6. Chọn hợp đồng mới là **cả hai số** không vượt `N`. Dùng chung mảng đánh dấu. Với `N = 13`, nhóm 2 là `(3,5), (5,7), (11,13)`, nhóm 4 là `(3,7), (7,11)`, nhóm 6 là `(5,11), (7,13)` (§2.3.4–2.3.5).
5. **Kiểm chứng lời giải tham lam bằng vét cạn.** Với tối đa 15 xu, viết một lời giải sinh tổng tập con và một lời giải tham lam. So sánh trên danh sách rỗng, xu trùng, danh sách xáo trộn và ít nhất 100 bộ dữ liệu sinh với hạt giống cố định (fixed seed). `[1,1,4]` cho 2, `[4,1,1,2]` cho 8 (§2.3.10).

## 10. Mini project — Bộ công cụ phân tích số trên dòng lệnh

**Bổ sung — dự án tự soạn.** Xây một ứng dụng Java dòng lệnh (CLI). Mỗi lệnh nhận đối số (command-line argument), kiểm tra miền rồi gọi hàm tính toán độc lập.

| Lệnh | Yêu cầu | Ca nghiệm thu | Kiến thức nguồn |
| --- | --- | --- | --- |
| `profile <n>` | Với `n ≥ 2`, xuất chữ số, ước thực sự, thừa số nguyên tố và cờ số hoàn hảo. | `profile 28` → chữ số `[2,8]`, ước `[1,2,4,7,14]`, thừa số `[2,2,7]`, hoàn hảo `true` | §2.1.1–2.1.2, §2.3.3, §2.3.12 |
| `pairs <N> <d>` | Nhận `d` thuộc 2, 4, 6. Dùng quy ước số đầu nhỏ hơn `N`. In theo thứ tự số đầu. | `pairs 10 6` → `[(5,11),(7,13)]` | §2.3.4–2.3.5 |
| `verify <code>` | Ký tự cuối là checksum của phần trước. Kiểm tra độ dài và chữ số ASCII trước. | `verify 08159` → `true`, `verify 08158` → `false` | §2.3.6 |
| `roman encode <n>`, `roman decode <s>` | Hỗ trợ dạng chuẩn 1–3999. Khi giải mã, kiểm tra vòng kín (round-trip validation). | `roman encode 444` → `CDXLIV`, `roman decode CDXLIV` → `444`, `roman decode IXD` → lỗi đầu vào | §2.3.7 |
| `change <coin>...` | Mỗi đối số là một xu dương. In cận trả tiền liên tục từ 1. | `change 8 3 1 2` → `6`, `change 7 1 2 3` → `13` | §2.3.10 |

```mermaid
flowchart TD
    CLI["Đọc lệnh và đối số"] --> Validate["Kiểm tra kiểu và miền"]
    Validate -->|Hợp lệ| Compute["Hàm tính toán"]
    Validate -->|Sai| Error["Thông báo lỗi đầu vào"]
    Compute --> Output["Định dạng và in kết quả"]
    Tests["Kiểm thử tham số hóa"] --> Compute
```

**Trình tự làm.** Viết và kiểm thử từng hàm tính toán trước. Nối bộ phân tích đối số với các hàm. Chạy tất cả ca nghiệm thu trong bảng và thử đầu vào âm, số 0 đầu chuỗi, số La Mã sai, xu trùng và giá trị tại cận. Dùng kiểm thử đơn vị (unit test) với `@CsvSource` cho ca đơn giản và `@MethodSource` cho ca có danh sách, như các minh họa ở §2.3.1–2.3.5.

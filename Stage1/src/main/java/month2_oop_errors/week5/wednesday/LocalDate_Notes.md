# Ghi Chú Chuyên Sâu: Lớp `java.time.LocalDate` (Java SE 21 & JDK 21)

**Nguồn tham chiếu:** [LocalDate (Java SE 21 & JDK 21) - Oracle Documentation](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html)  
**Module:** `java.base` | **Package:** `java.time` | **Phiên bản ra mắt:** Java 1.8 (JDK 8)

---

## 1. Mục tiêu học tập và các kiến thức tiên quyết

### Mục tiêu học tập
Sau khi hoàn thành bài học này, người học có khả năng:
1. **Hiểu rõ bản chất thiết kế** của lớp `java.time.LocalDate` (tính bất biến, an toàn đa luồng, không chứa múi giờ và giờ trong ngày).
2. **Khởi tạo và phân tích cú pháp (parse)** các đối tượng ngày tháng chuẩn ISO-8601 và định dạng tùy chỉnh thông qua các phương thức factory (`now`, `of`, `parse`, `ofYearDay`, `ofEpochDay`, `ofInstant`, `from`).
3. **Thao tác và tính toán thời gian** một cách an toàn bằng chuỗi phương thức `plus*`, `minus*`, `with*`, `until`, `datesUntil`, và `TemporalAdjusters`.
4. **Chuyển đổi và kết hợp** `LocalDate` với thời gian (`LocalTime`, `OffsetTime`) hoặc múi giờ (`ZoneId`, `ZoneOffset`) để tạo thành `LocalDateTime`, `ZonedDateTime`, `OffsetDateTime` hoặc giá trị `epochSecond`.
5. **Nhận diện và phòng tránh các lỗi kinh điển** như dùng `==` thay vì `equals()`, đồng bộ hóa (`synchronized`) trên lớp value-based, hoặc hiểu sai về xử lý ngày cuối tháng / năm nhuận.

### Kiến thức tiên quyết
* **Lập trình hướng đối tượng (OOP) trong Java:** Hiểu về `final class`, tính đóng gói, phương thức `static` (Static Factory Methods), nạp chồng phương thức (Method Overloading), và các Interface cơ bản (`Comparable`, `Serializable`).
* **Tính bất biến (Immutability):** Nắm vững nguyên lý hoạt động của đối tượng bất biến (tương tự `java.lang.String`), nơi mọi thao tác chỉnh sửa đều trả về một thực thể (instance) mới.
* **Java 8+ Streams & Enums:** Biết cách sử dụng `java.util.stream.Stream` (cho phương thức `datesUntil`) và kiểu liệt kê `enum` (`Month`, `DayOfWeek`, `ChronoUnit`, `ChronoField`).

---

## 2. Các khái niệm quan trọng, định nghĩa chính xác

* **`LocalDate`:** Là một lớp `public final` biểu diễn một ngày trong hệ lịch **ISO-8601** (dạng `uuuu-MM-dd`, ví dụ `2007-12-03`) mà **không có thông tin về thời gian (giờ/phút/giây) và không có múi giờ (time-zone)**. Nó mô tả một ngày mang tính chất lịch dân sự (như ngày sinh nhật, ngày lễ) chứ không xác định một thời điểm tuyệt đối (instant) trên dòng thời gian.
* **Hệ lịch ISO-8601 (Proleptic Gregorian Calendar):** Hệ thống lịch dân sự hiện đại tiêu chuẩn quốc tế. Thuật ngữ *proleptic* (ngoại suy) nghĩa là quy tắc tính năm nhuận hiện tại (chia hết cho 4, trừ chia hết cho 100, nhưng vẫn nhuận nếu chia hết cho 400) được áp dụng xuyên suốt cho toàn bộ dòng thời gian (cả quá khứ xa và tương lai xa). Do đó, nó không phản ánh chính xác lịch sử trước mốc chuyển đổi lịch Julius–Gregorius.
* **Tính bất biến & An toàn đa luồng (Immutable & Thread-safe):** Mọi trường dữ liệu bên trong `LocalDate` không thể bị thay đổi sau khi khởi tạo. Mọi phương thức biến đổi (`plusDays`, `withYear`, v.v.) đều tạo và trả về một đối tượng `LocalDate` mới, giữ nguyên đối tượng gốc. Điều này giúp `LocalDate` an toàn tuyệt đối khi chia sẻ giữa nhiều luồng (threads) mà không cần khóa đồng bộ.
* **Lớp dựa trên giá trị (Value-based Class):** `LocalDate` là một *value-based class*. Hai thực thể có cùng giá trị ngày tháng được xem là có thể hoán đổi cho nhau (`equals()` trả về `true`). Lập trình viên **tuyệt đối không** dùng thực thể `LocalDate` làm khóa đồng bộ (`synchronized`) hoặc so sánh danh tính tham chiếu (`==`), vì hành vi không xác định có thể xảy ra (đặc biệt trong các phiên bản Java tương lai hỗ trợ Project Valhalla / Value Types).
* **Hằng số mốc (Constants):**
  * `LocalDate.EPOCH`: Ngày kỷ nguyên Unix `'1970-01-01'` (bổ sung từ Java 9).
  * `LocalDate.MIN`: Ngày nhỏ nhất được hỗ trợ `'-999999999-01-01'`.
  * `LocalDate.MAX`: Ngày lớn nhất được hỗ trợ `'+999999999-12-31'`.

---

## 3. Giải thích nguyên lý hoạt động từng bước

### Nguyên lý 1: Khởi tạo đối tượng (Static Factory Pattern)
`LocalDate` không cung cấp `public constructor`. Mọi quá trình khởi tạo đều đi qua các phương thức tĩnh (`static factory methods`) để kiểm soát tính hợp lệ và tối ưu hóa bộ nhớ:
1. **Tiếp nhận đầu vào:** Nhận các tham số như `(year, month, dayOfMonth)`, chuỗi ký tự (`CharSequence`), đồng hồ hệ thống (`Clock`), hoặc số ngày tính từ Epoch (`epochDay`).
2. **Xác thực miền giá trị (Validation):** Kiểm tra xem năm có nằm trong `[MIN_YEAR, MAX_YEAR]`, tháng trong `[1, 12]`, và ngày có hợp lệ với tháng/năm đó không (ví dụ: ngày 29/02 chỉ hợp lệ vào năm nhuận). Nếu sai, ném ra ngoại lệ `DateTimeException` (hoặc `DateTimeParseException` nếu parse chuỗi).
3. **Đóng gói bất biến:** Trả về một thực thể `LocalDate` hoàn chỉnh, trạng thái nội tại được cố định vĩnh viễn.

### Nguyên lý 2: Cơ chế cộng/trừ ngày tháng và tự động điều chỉnh cuối tháng (Clamping)
Khi thực hiện `plusMonths()`, `minusMonths()`, `plusYears()`, `minusYears()`, `withMonth()`, hoặc `withYear()`:
1. **Bước 1:** Cộng hoặc trừ giá trị vào trường mục tiêu (trường `year` hoặc `month-of-year`).
2. **Bước 2:** Kiểm tra tính hợp lệ của trường `day-of-month` hiện tại đối với tháng và năm mới.
3. **Bước 3 (Tự động điều chỉnh):** Nếu ngày hiện tại vượt quá số ngày tối đa của tháng mới, `LocalDate` **không ném ngoại lệ** mà tự động lùi về ngày hợp lệ cuối cùng của tháng đó.
   * *Ví dụ:* `2007-03-31` cộng 1 tháng $ightarrow$ `2007-04-31` (không hợp lệ) $ightarrow$ tự động điều chỉnh thành `2007-04-30`.
   * *Ví dụ:* `2008-02-29` (năm nhuận) cộng 1 năm $ightarrow$ `2009-02-29` (không hợp lệ) $ightarrow$ tự động điều chỉnh thành `2009-02-28`.
   * *(Lưu ý: Ngược lại, các hàm `withDayOfMonth()` hoặc `withDayOfYear()` sẽ ném `DateTimeException` nếu ngày truyền vào vượt quá giới hạn của tháng/năm hiện tại).*

### Nguyên lý 3: Chuyển đổi sang dòng thời gian vật lý (Instant / ZonedDateTime)
Vì `LocalDate` chỉ là một khái niệm ngày trên lịch:
1. Để chuyển thành mốc thời gian cụ thể, nó phải được kết hợp với thông tin **giờ** (`LocalTime` hoặc `atStartOfDay()`) để tạo `LocalDateTime`.
2. Sau đó gắn thêm **múi giờ** (`ZoneId`) để tạo `ZonedDateTime`. Trong trường hợp chuyển đổi giờ tiết kiệm ánh sáng ban ngày (DST), `atStartOfDay(ZoneId)` sẽ tự động xử lý: nếu nửa đêm bị trùng lặp (overlap), nó chọn offset sớm hơn; nếu nửa đêm rơi vào khoảng trống nhảy giờ (gap), nó chọn thời điểm hợp lệ ngay sau khoảng trống.

---

## 4. Thuật toán, kiến trúc, bảng và sơ đồ quan trọng

### Kiến trúc phân cấp lớp và Interface (`java.time.LocalDate`)

```mermaid
classDiagram
    class Object
    class Serializable {
        <<interface>>
    }
    class Comparable~ChronoLocalDate~ {
        <<interface>>
        +compareTo(ChronoLocalDate) int
    }
    class TemporalAccessor {
        <<interface>>
        +isSupported(TemporalField) boolean
        +get(TemporalField) int
        +getLong(TemporalField) long
        +range(TemporalField) ValueRange
        +query(TemporalQuery) R
    }
    class Temporal {
        <<interface>>
        +isSupported(TemporalUnit) boolean
        +with(TemporalAdjuster) Temporal
        +with(TemporalField, long) Temporal
        +plus(long, TemporalUnit) Temporal
        +minus(long, TemporalUnit) Temporal
        +until(Temporal, TemporalUnit) long
    }
    class TemporalAdjuster {
        <<interface>>
        +adjustInto(Temporal) Temporal
    }
    class ChronoLocalDate {
        <<interface>>
        +getChronology() IsoChronology
        +isLeapYear() boolean
        +lengthOfMonth() int
        +lengthOfYear() int
        +toEpochDay() long
        +until(ChronoLocalDate) Period
    }
    class LocalDate {
        <<final>>
        +EPOCH$ LocalDate
        +MIN$ LocalDate
        +MAX$ LocalDate
        +now()$ LocalDate
        +of(int, int, int)$ LocalDate
        +parse(CharSequence)$ LocalDate
        +plusDays(long) LocalDate
        +minusMonths(long) LocalDate
        +with(TemporalAdjuster) LocalDate
        +atStartOfDay() LocalDateTime
        +atTime(LocalTime) LocalDateTime
        +datesUntil(LocalDate) Stream~LocalDate~
    }

    Object <|-- LocalDate
    Serializable <|.. LocalDate
    Comparable <|.. ChronoLocalDate
    TemporalAccessor <|-- Temporal
    Temporal <|-- ChronoLocalDate
    TemporalAdjuster <|.. ChronoLocalDate
    ChronoLocalDate <|.. LocalDate
```

### Luồng chuyển đổi giữa `LocalDate` và các lớp `java.time` khác

```mermaid
flowchart LR
    LD["LocalDate<br/>(2026-12-15)"]
    LDT["LocalDateTime<br/>(2026-12-15T14:30)"]
    ODT["OffsetDateTime<br/>(2026-12-15T14:30+07:00)"]
    ZDT["ZonedDateTime<br/>(2026-12-15T00:00+07:00[Asia/Ho_Chi_Minh])"]
    EP["Epoch Seconds / Day<br/>(long)"]

    LD -- "atTime(LocalTime)<br/>atStartOfDay()" --> LDT
    LD -- "atTime(OffsetTime)" --> ODT
    LD -- "atStartOfDay(ZoneId)" --> ZDT
    LD -- "toEpochDay()<br/>toEpochSecond(LocalTime, ZoneOffset)" --> EP
    LDT -- "toLocalDate()" --> LD
    ZDT -- "toLocalDate()" --> LD
```

### Bảng phân loại các nhóm phương thức cốt lõi của `LocalDate`

| Nhóm chức năng | Phương thức tiêu biểu | Mô tả & Hành vi đặc trưng |
| :--- | :--- | :--- |
| **Khởi tạo (Factory)** | `now()`, `now(ZoneId)`, `now(Clock)`, `of(y, m, d)`, `ofYearDay(y, doy)`, `ofEpochDay(d)`, `ofInstant(inst, zone)`, `parse(text)` | Tạo thực thể mới. `parse(text)` mặc định dùng chuẩn `DateTimeFormatter.ISO_LOCAL_DATE`. |
| **Truy xuất trường (Getters)** | `getYear()`, `getMonth()`, `getMonthValue()`, `getDayOfMonth()`, `getDayOfWeek()`, `getDayOfYear()`, `get(TemporalField)`, `getLong(TemporalField)` | Lấy giá trị từng phần. Lưu ý: `EPOCH_DAY` và `PROLEPTIC_MONTH` vượt quá `int` nên phải dùng `getLong()`, nếu dùng `get()` sẽ ném `UnsupportedTemporalTypeException`. |
| **Kiểm tra thông tin lịch** | `isLeapYear()`, `lengthOfMonth()`, `lengthOfYear()`, `getChronology()`, `getEra()` | Kiểm tra năm nhuận (366 ngày), số ngày của tháng (28–31), hệ lịch `IsoChronology` và kỷ nguyên `IsoEra` (`CE`/`BCE`). |
| **Tính toán cộng / trừ** | `plusDays()`, `plusWeeks()`, `plusMonths()`, `plusYears()`, `minusDays()`, `minusMonths()`, `plus(TemporalAmount)`, `minus(long, TemporalUnit)` | Trả về bản sao mới. Đơn vị `ChronoUnit` hỗ trợ từ `DAYS` đến `MILLENNIA` và `ERAS`. |
| **Điều chỉnh (Adjusters)** | `with(TemporalAdjuster)`, `with(TemporalField, long)`, `withYear()`, `withMonth()`, `withDayOfMonth()`, `withDayOfYear()` | Tạo bản sao với giá trị trường bị thay đổi. Hỗ trợ mạnh mẽ khi kết hợp với `TemporalAdjusters` (vd: `lastDayOfMonth()`, `next(DayOfWeek.MONDAY)`). |
| **Khoảng cách & Luồng ngày** | `until(ChronoLocalDate)` $ightarrow$ `Period`, `until(Temporal, TemporalUnit)` $ightarrow$ `long`, `datesUntil(LocalDate)` $ightarrow$ `Stream<LocalDate>` | Tính khoảng thời gian giữa 2 ngày (mốc `endExclusive` không bao gồm) hoặc tạo luồng các ngày liên tiếp theo bước nhảy. |
| **So sánh (Comparison)** | `isBefore()`, `isAfter()`, `isEqual()`, `compareTo()`, `equals()` | `isBefore`/`isAfter`/`isEqual` chỉ so sánh vị trí trên dòng thời gian; `compareTo` và `equals` kiểm tra cả hệ lịch (`Chronology`). |

---

## 5. Ví dụ code có giải thích từng phần và kết quả mong đợi

```java
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

public class LocalDateDemo {
    public static void main(String[] args) {
        // 1. Khởi tạo bằng các phương thức Factory
        LocalDate date1 = LocalDate.of(2024, Month.FEBRUARY, 29); // Năm nhuận 2024
        LocalDate date2 = LocalDate.parse("2026-12-15");          // Chuẩn ISO-8601

        // 2. Tính bất biến & Cơ chế tự động điều chỉnh cuối tháng (Clamping)
        LocalDate nextYear = date1.plusYears(1); // date1 không đổi!
        LocalDate endOfMarch = LocalDate.of(2026, 3, 31);
        LocalDate endOfApril = endOfMarch.plusMonths(1); // Tự lùi về 30/04

        // 3. Sử dụng TemporalAdjusters để tìm ngày đặc biệt
        LocalDate firstMondayOfNextMonth = date2
                .with(TemporalAdjusters.firstDayOfNextMonth())
                .with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));

        // 4. Tính khoảng cách giữa 2 ngày (Period & ChronoUnit)
        Period period = date1.until(date2);
        long totalDays = date1.until(date2, ChronoUnit.DAYS);

        // 5. Tạo Stream các ngày từ 2026-12-15 đến trước 2026-12-18 (Java 9+)
        List<LocalDate> upcomingDays = date2.datesUntil(LocalDate.of(2026, 12, 18)).toList();

        // 6. Chuyển đổi sang LocalDateTime và định dạng chuỗi
        LocalDateTime startOfDay = date2.atStartOfDay();
        String formatted = date2.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("1. date1 gốc: " + date1 + " | nextYear: " + nextYear);
        System.out.println("2. 31/03 + 1 tháng: " + endOfApril);
        System.out.println("3. Thứ Hai đầu tiên tháng sau: " + firstMondayOfNextMonth);
        System.out.println("4. Khoảng cách: " + period.getYears() + " năm, "
                + period.getMonths() + " tháng, " + period.getDays() + " ngày (Tổng: " + totalDays + " ngày)");
        System.out.println("5. Stream ngày: " + upcomingDays);
        System.out.println("6. Đầu ngày: " + startOfDay + " | Định dạng VN: " + formatted);
    }
}
```

### Kết quả mong đợi khi chạy chương trình:
```text
1. date1 gốc: 2024-02-29 | nextYear: 2025-02-28
2. 31/03 + 1 tháng: 2026-04-30
3. Thứ Hai đầu tiên tháng sau: 2027-01-04
4. Khoảng cách: 2 năm, 9 tháng, 16 ngày (Tổng: 1020 ngày)
5. Stream ngày: [2026-12-15, 2026-12-16, 2026-12-17]
6. Đầu ngày: 2026-12-15T00:00 | Định dạng VN: 15/12/2026
```

---

## 6. Các lỗi phổ biến và cách tránh

1. **Bỏ qua giá trị trả về do quên tính bất biến (Immutability Trap):**
   * *Lỗi:* Gọi `date.plusDays(5);` mà không gán lại biến. Vì `LocalDate` bất biến, `date` vẫn giữ nguyên giá trị cũ.
   * *Cách tránh:* Luôn gán kết quả trả về: `date = date.plusDays(5);`.
2. **Dùng toán tử `==` để so sánh hai đối tượng `LocalDate`:**
   * *Lỗi:* Viết `if (dateA == dateB)`. Toán tử `==` so sánh địa chỉ tham chiếu trong bộ nhớ, dễ trả về `false` dù hai đối tượng biểu diễn cùng một ngày.
   * *Cách tránh:* Luôn sử dụng `dateA.equals(dateB)` hoặc `dateA.isEqual(dateB)`.
3. **Dùng thực thể `LocalDate` làm khóa đồng bộ (`synchronized`):**
   * *Lỗi:* Viết `synchronized (myLocalDate) { ... }`. Vì `LocalDate` là *value-based class*, việc đồng bộ hóa trên nó có thể gây lỗi hoặc hành vi không xác định trong các bản JDK tương lai.
   * *Cách tránh:* Sử dụng một đối tượng khóa chuyên biệt (`private final Object lock = new Object();`).
4. **Gọi `get(ChronoField.EPOCH_DAY)` hoặc `get(ChronoField.PROLEPTIC_MONTH)`:**
   * *Lỗi:* Hai trường này có miền giá trị vượt quá kiểu `int` 32-bit, nên gọi `get()` sẽ ném ra `UnsupportedTemporalTypeException`.
   * *Cách tránh:* Sử dụng `getLong(ChronoField.EPOCH_DAY)` hoặc phương thức chuyên biệt `toEpochDay()`.
5. **Nhầm lẫn tham số `endExclusive` trong `until()` và `datesUntil()`:**
   * *Lỗi:* Nghĩ rằng ngày kết thúc được tính gộp vào kết quả. Ví dụ `LocalDate.of(2026, 1, 1).datesUntil(LocalDate.of(2026, 1, 5))` chỉ sinh ra 4 ngày (từ mùng 1 đến mùng 4).
   * *Cách tránh:* Nếu muốn bao gồm cả ngày cuối (`inclusive`), hãy truyền `endDate.plusDays(1)`.
6. **Gọi `LocalDate.now()` không truyền `ZoneId` trên hệ thống phân tán/Cloud:**
   * *Lỗi:* `LocalDate.now()` lấy múi giờ mặc định của JVM/máy chủ (thường là UTC trên server cloud), dẫn đến lệch ngày so với người dùng ở múi giờ địa phương (như `Asia/Ho_Chi_Minh`).
   * *Cách tránh:* Truyền rõ ràng múi giờ hoặc tiêm `Clock`: `LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh"))` hoặc `LocalDate.now(clock)` (giúp dễ viết Unit Test).

---

## 7. So sánh các công nghệ hoặc phương pháp liên quan

| Tiêu chí so sánh | `java.time.LocalDate` (Java 8+) | `java.util.Date` & `java.util.Calendar` (Legacy) | `java.time.LocalDateTime` | `java.time.ZonedDateTime` |
| :--- | :--- | :--- | :--- | :--- |
| **Thông tin lưu trữ** | Chỉ **Ngày** (Năm, Tháng, Ngày) | Mốc thời gian mili-giây từ Epoch (kèm múi giờ ẩn) | **Ngày + Giờ** (không múi giờ) | **Ngày + Giờ + Múi giờ** (`ZoneId` & `ZoneOffset`) |
| **Tính bất biến (Immutability)** | **Có** (An toàn đa luồng tuyệt đối) | **Không** (Mutable - dễ bị sửa đổi ngoài ý muốn) | **Có** | **Có** |
| **Quy ước đánh số tháng** | `1` (January) đến `12` (December) hoặc enum `Month` | `0` (January) đến `11` (December) — rất dễ gây lỗi off-by-one | `1` đến `12` | `1` đến `12` |
| **Xử lý múi giờ & DST** | Không chứa múi giờ | Xử lý phức tạp, hay gây nhầm lẫn khi hiển thị | Không chứa múi giờ | Xử lý đầy đủ quy tắc DST và Offset |
| **Trường hợp sử dụng chuẩn** | Ngày sinh, ngày hết hạn hợp đồng, ngày nghỉ lễ, lịch làm việc | Chỉ dùng để tương thích ngược với thư viện/API cũ | Thời gian hẹn cục bộ không phụ thuộc múi giờ | Thời điểm giao dịch toàn cầu, lịch bay, log hệ thống |

---

## 8. 10 câu hỏi ôn tập kèm đáp án

1. **Câu 1:** `LocalDate` có lưu trữ thông tin về múi giờ (time-zone) hay thời gian trong ngày (giờ, phút, giây) không?
   * **Đáp án:** Không. `LocalDate` chỉ mô tả một ngày trên lịch theo chuẩn ISO-8601 (`uuuu-MM-dd`). Để biểu diễn một thời điểm cụ thể trên dòng thời gian, cần kết hợp nó với giờ và múi giờ (ví dụ qua `atStartOfDay(ZoneId)`).
2. **Câu 2:** Điều gì xảy ra khi thực hiện `LocalDate.of(2023, 1, 31).plusMonths(1)`?
   * **Đáp án:** Kết quả trả về là `2023-02-28`. Vì tháng 2 năm 2023 không có ngày 31, `LocalDate` tự động điều chỉnh (clamp) về ngày hợp lệ cuối cùng của tháng đó.
3. **Câu 3:** Sự khác biệt giữa `localDate.withMonth(2)` và `localDate.withDayOfMonth(31)` khi `localDate` đang là `2023-01-31` là gì?
   * **Đáp án:** `withMonth(2)` tự động điều chỉnh ngày thành `2023-02-28` mà không báo lỗi. Ngược lại, nếu đang ở tháng 2 (`2023-02-28`) mà gọi `withDayOfMonth(31)`, hệ thống sẽ ném ra ngoại lệ `DateTimeException` vì ngày 31 không hợp lệ cho tháng 2.
4. **Câu 4:** Tại sao tài liệu chính thức của Oracle khuyến cáo không sử dụng `synchronized` trên một đối tượng `LocalDate`?
   * **Đáp án:** Vì `LocalDate` là một *value-based class* (lớp dựa trên giá trị). Các thực thể bằng nhau được coi là có thể hoán đổi cho nhau; việc đồng bộ hóa trên tham chiếu của nó có thể gây ra hành vi không xác định hoặc lỗi trong các phiên bản Java tương lai.
5. **Câu 5:** Tại sao nên ưu tiên dùng `LocalDate.now(Clock)` thay vì `LocalDate.now()` trong các ứng dụng doanh nghiệp?
   * **Đáp án:** `LocalDate.now()` gắn cứng (hard-code) với đồng hồ hệ thống và múi giờ mặc định, gây khó khăn khi viết kiểm thử đơn vị (Unit Test) cho các kịch bản ngày đặc biệt (như năm nhuận, giao thừa). `LocalDate.now(Clock)` cho phép tiêm (Dependency Injection) đồng hồ giả lập khi test.
6. **Câu 6:** Sự khác biệt tinh tế giữa `a.isEqual(b)` và `a.equals(b)` trong `LocalDate` là gì?
   * **Đáp án:** `isEqual(ChronoLocalDate)` chỉ so sánh vị trí của hai ngày trên dòng thời gian cục bộ (bỏ qua hệ lịch/chronology). Trong khi đó, `equals(Object)` kiểm tra xem đối tượng truyền vào có cùng kiểu `LocalDate` và cùng ngày hay không.
7. **Câu 7:** Phương thức `LocalDate.of(2026, 1, 1).datesUntil(LocalDate.of(2026, 1, 4))` trả về một `Stream<LocalDate>` gồm bao nhiêu phần tử và là những ngày nào?
   * **Đáp án:** Trả về **3 phần tử**: `2026-01-01`, `2026-01-02`, và `2026-01-03` (vì tham số `endExclusive` không bao gồm ngày kết thúc).
8. **Câu 8:** Khi gọi `localDate.get(ChronoField.EPOCH_DAY)`, chuyện gì sẽ xảy ra và cách khắc phục là gì?
   * **Đáp án:** Chương trình sẽ ném ngoại lệ `UnsupportedTemporalTypeException` vì giá trị của `EPOCH_DAY` có thể vượt quá phạm vi của kiểu `int`. Cách khắc phục là gọi `localDate.getLong(ChronoField.EPOCH_DAY)` hoặc `localDate.toEpochDay()`.
9. **Câu 9:** Hằng số `LocalDate.EPOCH` được bổ sung từ phiên bản Java nào và mang giá trị bao nhiêu?
   * **Đáp án:** Được bổ sung từ **Java 9** (`@since 9`) và mang giá trị `'1970-01-01'`.
10. **Câu 10:** Làm thế nào để tính chính xác tổng số ngày giữa hai đối tượng `start` và `end` kiểu `LocalDate`?
    * **Đáp án:** Sử dụng `start.until(end, ChronoUnit.DAYS)` hoặc `ChronoUnit.DAYS.between(start, end)`. *(Lưu ý: Không dùng `Period.between(start, end).getDays()` vì phương thức đó chỉ trả về phần lẻ của ngày sau khi đã trừ đi số năm và số tháng chẵn).*

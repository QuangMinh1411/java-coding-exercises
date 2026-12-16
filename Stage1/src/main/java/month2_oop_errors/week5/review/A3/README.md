# A3 tuần 5 – Hồ sơ debug “Bảo vệ bất biến Book”

Hồ sơ đóng gói bài **“Bảo vệ bất biến Book”** của thứ Sáu ([REGRESSION.md](../../friday/REGRESSION.md), [BookInvariantDemo.java](../../friday/BookInvariantDemo.java)) vào package `month2_oop_errors.week5.review.A3`, gồm đủ 4 thành phần: phiên bản lỗi có chủ đích, regression test bắt được lỗi, bản sửa hoàn chỉnh và giải thích nguyên nhân.

---

## Các thành phần nộp

| Thành phần | Mã nguồn | Vai trò |
| --- | --- | --- |
| Phiên bản lỗi có chủ đích | [BookBeforeFix.java](BookBeforeFix.java) (và bản đối chiếu nội bộ [BookWithUncheckedTitle.java](../../../../../../test/java/month2_oop_errors/week5/friday/BookWithUncheckedTitle.java)) | Hàm dựng kiểm tra `id`/`title`, nhưng `setTitle(String)` gán thẳng `this.title = title` không qua `requireText` và `trim()` |
| Regression test bắt được lỗi | [BookInvariantRegressionTest.java](../../../../../../test/java/month2_oop_errors/week5/review/A3/BookInvariantRegressionTest.java) (và [BookInvariantTest.java](../../../../../../test/java/month2_oop_errors/week5/friday/BookInvariantTest.java)) | Cùng một tập khẳng định cho cả bản lỗi (`-Dbook.regression.useBrokenSetter=true`, bắt đúng **5/6 ca lỗi**) và bản sửa (**6/6 ca đạt**) |
| Bản sửa | [Book.java](../../monday/Book.java) | `setTitle(String)` dùng chung `requireText(title, "title")` với hàm dựng, cắt khoảng trắng hợp lệ và ném `IllegalArgumentException` trước khi gán |
| Trình đối chiếu trực tiếp | [BookInvariantDossier.java](BookInvariantDossier.java) & [BookInvariantDemo.java](../../friday/BookInvariantDemo.java) | Chạy đối chiếu `BookBeforeFix` và `Book` trên `" Core Java "`, `null`, `""`, `" "`, `"\t\n"` |
| Kết quả thực chạy | [RESULTS.md](RESULTS.md) | Lưu nguyên văn kết quả chạy bản lỗi (`BUILD FAILURE`, mã thoát `1`), bản sửa (`BUILD SUCCESS`, mã thoát `0`) và `BookInvariantDossier` |

### Hợp đồng phương thức

- `Book(String id, String title)` / `Book(String id, String title, String isbn, int copies)`: chuẩn hóa `trim()` các chuỗi đầu vào và từ chối `null`/rỗng/toàn khoảng trắng bằng `IllegalArgumentException`.
- `Book.setTitle(String title)`:
  - Nếu `title` hợp lệ (khác `null` và không toàn khoảng trắng sau `trim()`): cập nhật `this.title` thành giá trị đã `trim()`, giữ nguyên `this.id`.
  - Nếu `title` là `null`, `""`, `" "` hoặc `"\t\n"`: ném `IllegalArgumentException("title không được để trống.")` **trước khi gán**, bảo toàn nguyên vẹn `id` và `title` hợp lệ trước đó.

---

## Nguyên nhân trong 3 câu

Hàm dựng của `Book` kiểm tra và `trim()` `id` lẫn `title` ngay khi tạo đối tượng, nhưng ở phiên bản lỗi `setTitle(String title)` lại gán thẳng `this.title = title` mà bỏ qua bước kiểm tra hợp lệ.
Hệ quả là sau khi khởi tạo hợp lệ, người gọi vẫn có thể truyền `null`, chuỗi rỗng hoặc toàn khoảng trắng để ghi đè làm hỏng bất biến của đối tượng, đồng thời chuỗi có khoảng trắng hai đầu như `" Core Java "` không được chuẩn hóa.
Bản sửa cho `setTitle(String)` gọi lại chính hàm `requireText(title, "title")` dùng chung với hàm dựng và chỉ gán `this.title` sau khi `requireText` trả về thành công, nên mọi đầu vào sai đều ném `IllegalArgumentException` và giữ nguyên trạng thái cũ.

---

## Phản ví dụ và bản sửa

| Ca kiểm tra | Đầu vào `setTitle(...)` | Phiên bản lỗi (`BookBeforeFix`) | Bản sửa (`Book`) | Kết quả regression test trên bản lỗi |
| --- | --- | --- | --- | --- |
| Chuẩn hóa hợp lệ | `" Core Java "` | Lưu `" Core Java "` (không `trim()`) | Lưu `"Core Java"` | `FAIL`: `expected: <Core Java> but was: < Core Java >` |
| Tiêu đề `null` | `null` | Không ném lỗi, ghi đè thành `null` | Ném `IllegalArgumentException`, giữ `"Core Java"` | `FAIL`: không ném ngoại lệ & mất `"Core Java"` |
| Tiêu đề rỗng | `""` | Không ném lỗi, ghi đè thành `""` | Ném `IllegalArgumentException`, giữ `"Core Java"` | `FAIL`: không ném ngoại lệ & mất `"Core Java"` |
| Tiêu đề dấu cách | `" "` | Không ném lỗi, ghi đè thành `" "` | Ném `IllegalArgumentException`, giữ `"Core Java"` | `FAIL`: không ném ngoại lệ & mất `"Core Java"` |
| Tiêu đề tab/newline | `"\t\n"` | Không ném lỗi, ghi đè thành `"\t\n"` | Ném `IllegalArgumentException`, giữ `"Core Java"` | `FAIL`: không ném ngoại lệ & mất `"Core Java"` |

```diff
--- a/Stage1/src/main/java/month2_oop_errors/week5/review/A3/BookBeforeFix.java
+++ b/Stage1/src/main/java/month2_oop_errors/week5/monday/Book.java
@@ setTitle
-    public void setTitle(String title) {
-        this.title = title;
-    }
+    public void setTitle(String title) {
+        this.title = requireText(title, "title");
+    }
```

---

## Regression test và cách chạy

Chạy từ thư mục gốc dự án (`java-coding-exercises`) bằng JDK 25 (`javac 25.0.2`) và Maven:

```sh
# 1. Tái hiện lỗi trên BookBeforeFix (bắt đúng 5/6 ca thất bại -> BUILD FAILURE, mã thoát 1)
mvn -B -ntp -pl Stage1 -Dtest=BookInvariantRegressionTest -Dbook.regression.useBrokenSetter=true test

# 2. Chạy cùng regression test trên bản sửa Book (đạt 6/6 ca -> BUILD SUCCESS, mã thoát 0)
mvn -B -ntp -pl Stage1 -Dtest=BookInvariantRegressionTest test

# 3. Chạy trình đối chiếu trực tiếp và demo gốc
java -cp Stage1/target/classes month2_oop_errors.week5.review.A3.BookInvariantDossier
java -cp Stage1/target/classes month2_oop_errors.week5.friday.BookInvariantDemo

# 4. Chạy toàn bộ bộ kiểm thử Maven trong Stage1 (92/92 ca đạt)
mvn test
```

---

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu đầy đủ kết quả tái hiện lỗi (`5/6` thất bại với `-Dbook.regression.useBrokenSetter=true`), kết quả vượt qua trên bản sửa (`6/6` đạt trong `BookInvariantRegressionTest`, `10/10` trong `BookInvariantTest`, `92/92` toàn `Stage1`) và đầu ra đối chiếu của `BookInvariantDossier`.

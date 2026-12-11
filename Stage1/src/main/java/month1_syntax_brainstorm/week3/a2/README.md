# A2 tuần 3 - Biến thể và ca biên

[BoundaryVariantsModule.java](BoundaryVariantsModule.java) ghép hai bài “Nguyên âm và palindrome ASCII”
([AsciiTextAnalyzer](../wednesday/AsciiTextAnalyzer.java)) và “Tần suất a–z”
([LetterFrequencyCounter](../thursday/LetterFrequencyCounter.java)), cùng các biến thể Bài 2
của hai ngày: kiểm tra anagram ASCII (`areAnagrams`) và tìm chữ cái xuất hiện nhiều nhất
(`mostFrequentLetter`). Module dùng dữ liệu cố định và gọi lại các hàm đã có.

## Code và hợp đồng

| Bài | Hàm | Miền đầu vào và kết quả |
| --- | --- | --- |
| Đếm nguyên âm ASCII | `AsciiTextAnalyzer.countVowels(String text)` | Chuỗi chỉ gồm ASCII (`0x00..0x7F`); đếm `a, e, i, o, u` không phân biệt hoa/thường; `null` hoặc ngoài ASCII ném `IllegalArgumentException` |
| Palindrome ASCII | `AsciiTextAnalyzer.isPalindrome(String text)` | Chuỗi ASCII (`0x00..0x7F`); bỏ qua khoảng trắng ASCII (` `, `\t`, `\n`, `\r`, `\f`, `\u000B`), giữ dấu câu, không phân biệt hoa/thường; chuỗi rỗng trả `true` |
| Bài 2 thứ Tư: Anagram ASCII | `AsciiTextAnalyzer.areAnagrams(String first, String second)` | Hai chuỗi ASCII (`0x00..0x7F`); kiểm tra số lần xuất hiện từng ký tự ASCII, phân biệt hoa/thường và giữ nguyên khoảng trắng, dấu câu |
| Tần suất `a–z` | `LetterFrequencyCounter.countLetters(String text)` | Chuỗi khác `null`; gộp `A–Z` vào `a–z`, bỏ qua chữ số, dấu câu, khoảng trắng và ký tự ngoài ASCII; trả `int[26]` |
| Định dạng & tổng tần suất | `formatPositiveCounts(int[] counts)`, `totalCount(int[] counts)` | Mảng `int[26]` không âm; `formatPositiveCounts` trả chuỗi `"a:2,b:1"` (rỗng trả `""`); `totalCount` trả `long` tránh tràn `int` |
| Bài 2 thứ Năm: Chữ cái nhiều nhất | `mostFrequentLetter(String text)` / `mostFrequentLetter(int[] counts)` | Chuỗi khác `null` hoặc `int[26]` không âm; trả chữ cái thường `'a'–'z'` nhiều nhất, hòa tần suất chọn chữ cái nhỏ nhất theo `'a'–'z'`, không có chữ cái trả `'\0'` |

Các hàm xử lý trả kết quả thuần túy, không đọc bàn phím hay thay đổi mảng/chuỗi đầu vào.

- [AsciiTextAnalyzer.java](../wednesday/AsciiTextAnalyzer.java): đếm nguyên âm, kiểm tra palindrome và biến thể anagram ASCII.
- [LetterFrequencyCounter.java](../thursday/LetterFrequencyCounter.java): đếm tần suất `a–z`, định dạng, tổng `long` và biến thể chữ cái xuất hiện nhiều nhất.
- [BoundaryVariantsModule.java](BoundaryVariantsModule.java): điểm chạy chung A2.
- [BoundaryVariantsTest.java](../../../../test/java/week3/a2/BoundaryVariantsTest.java): ca biên và phản ví dụ.

## Ca biên và kết quả mong đợi

| Nhóm | Ca tiêu biểu | Mong đợi |
| --- | --- | --- |
| Nguyên âm | `""`, `"AEIOUaeiou"`, `"rhythm"`, `"@Aa[`Zz{"`, `"\u0000a\u007F"` | `0`, `10`, `0`, `2`, `1` |
| Palindrome | `""`, `"a"`, `" \t\n\r\f\u000B"`, `"A, a"`, `"! a"` | `true`, `true`, `true`, `true`, `false` |
| Anagram (Bài 2 thứ Tư) | `("", "")`, `("listen", "silent")`, `("a!b", "b!a")`, `("\u0000\u007F", "\u007F\u0000")` | `true` |
| Anagram không khớp | `("Listen", "silent")`, `("a b", "ab")`, `("ad", "bc")`, `("aab", "abb")`, `("ab", "abc")` | `false` |
| Đầu vào sai ASCII | `null`, `"a\u0080"`, `"été"`, `("café", "face")` | `IllegalArgumentException` |
| Tần suất `a–z` | `""`, `"@Aa[`Zz{"`, `"Café & Tiếng Việt"` | `26 số 0 / ""`, `"a:2,z:2"`, `"a:1,c:1,f:1,g:1,i:2,n:1,t:2,v:1"` |
| Tổng lớn ở `totalCount` | `counts[0] = MAX_VALUE`, `counts[25] = MAX_VALUE` | `4_294_967_294L` (không tràn `int`) |
| Nhiều nhất (Bài 2 thứ Năm) | `"Aba! 2"`, `"z"`, `"za"`, pangram, `""`, `"1234 !@# éÉ"` | `'a'`, `'z'`, `'a'`, `'a'`, `'\0'`, `'\0'` |
| Mảng đếm không hợp lệ | `null`, `new int[25]`, `new int[27]`, có phần tử `-1` | `IllegalArgumentException` |

## Các phản ví dụ được giữ lại

| Quy tắc sai | Đầu vào | Kết quả sai | Kết quả đúng | Cách sửa |
| --- | --- | --- | --- | --- |
| Bỏ qua mọi ký tự không phải chữ cái khi kiểm tra palindrome | `"! a"` | `true` | `false` | Chỉ bỏ qua khoảng trắng ASCII theo hợp đồng, giữ nguyên dấu câu khi đối chiếu hai đầu |
| Kiểm tra anagram bằng tổng mã ASCII (cùng độ dài) | `"ad"` vs `"bc"` | `true` (`97+100 = 98+99`) | `false` | Đếm chênh lệch tần suất cho từng ký tự trên mảng `int[128]` |
| Kiểm tra anagram bằng tập ký tự (cùng độ dài) | `"aab"` vs `"abb"` | `true` (`{a, b}`) | `false` | Đếm đúng số lần xuất hiện của từng ký tự bằng `counts[c]++` và `counts[c]--` |
| Dùng `>=` khi cập nhật chữ cái nhiều nhất trên `0..25` | `"bbAA"` | `'b'` | `'a'` | Dùng điều kiện nghiêm ngặt `counts[index] > maxCount` khi duyệt `'a'..'z'` để hòa ưu tiên chữ cái nhỏ hơn |

Các quy tắc sai chỉ được tái hiện trong [BoundaryVariantsTest.java](../../../../test/java/week3/a2/BoundaryVariantsTest.java) để kiểm chứng đối chiếu cả kết quả sai và kết quả đúng.

## Biên dịch và chạy

Chạy từ thư mục gốc dự án bằng JDK 25:

```sh
mkdir -p Stage1/target/week3-a2-classes
javac -encoding UTF-8 -d Stage1/target/week3-a2-classes \
  Stage1/src/main/java/week3/wednesday/AsciiTextAnalyzer.java \
  Stage1/src/main/java/week3/thursday/LetterFrequencyCounter.java \
  Stage1/src/main/java/week3/a2/BoundaryVariantsModule.java \
  Stage1/src/test/java/week3/wednesday/AsciiTextAnalyzerTest.java \
  Stage1/src/test/java/week3/thursday/LetterFrequencyCounterTest.java \
  Stage1/src/test/java/week3/a2/BoundaryVariantsTest.java
java -cp Stage1/target/week3-a2-classes week3.a2.BoundaryVariantsModule
java -cp Stage1/target/week3-a2-classes week3.wednesday.AsciiTextAnalyzerTest
java -cp Stage1/target/week3-a2-classes week3.thursday.LetterFrequencyCounterTest
java -cp Stage1/target/week3-a2-classes week3.a2.BoundaryVariantsTest
```

## Kết quả nộp

[RESULTS.md](RESULTS.md) lưu output thực chạy của module chung, hai bộ kiểm tra gốc và 48/48 ca kiểm tra ca biên + phản ví dụ trong A2.
Các tiến trình đều kết thúc với mã thoát `0` và stderr rỗng.

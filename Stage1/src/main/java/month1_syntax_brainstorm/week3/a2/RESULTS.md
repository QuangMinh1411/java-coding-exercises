# Kết quả A2 tuần 3

Chạy ngày 2026-12-04 bằng JDK 25 (`javac 25.0.2`), sau khi biên dịch theo [README.md](README.md).

Đạt toàn bộ kiểm tra gốc (`AsciiTextAnalyzerTest`, `LetterFrequencyCounterTest`) và **48/48 ca kiểm tra A2** (ca biên + 3 nhóm phản ví dụ). Toàn bộ tiến trình có mã thoát `0` và stderr rỗng.

## Điểm chạy chung (`BoundaryVariantsModule`)

Mã thoát `0`, stderr rỗng.

```sh
java -cp Stage1/target/week3-a2-classes week3.a2.BoundaryVariantsModule
```

```text
=== Nguyên âm và palindrome ASCII ===
countVowels("Hello") = 2
countVowels("AEiOu") = 5
countVowels("") = 0
isPalindrome("Never odd or even") = true
isPalindrome("A, a") = true
isPalindrome("! a") = false
isPalindrome("") = true
=== Bài 2 thứ Tư: Kiểm tra Anagram ASCII ===
areAnagrams("listen", "silent") = true
areAnagrams("Listen", "silent") = false
areAnagrams("ad", "bc") = false
areAnagrams("aab", "abb") = false
=== Tần suất a–z ===
"Aba! 2" -> a:2,b:1 | tổng = 3
"bbAA" -> a:2,b:2 | tổng = 4
"" -> (mọi số đếm bằng 0) | tổng = 0
"Café & Tiếng Việt" -> a:1,c:1,f:1,g:1,i:2,n:1,t:2,v:1 | tổng = 10
=== Bài 2 thứ Năm: Chữ cái xuất hiện nhiều nhất ===
mostFrequentLetter("Aba! 2") = 'a'
mostFrequentLetter("bbAA") = 'a'
mostFrequentLetter("1234 !@#") = '\0'
Mảng 26 phần tử của "Aba! 2": [2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
```

## Hai bộ kiểm tra có sẵn

Mã thoát `0`, stderr rỗng.

```sh
java -cp Stage1/target/week3-a2-classes week3.wednesday.AsciiTextAnalyzerTest
```

```text
PASS: 17 ca hợp lệ và 7 ca từ chối null/ngoài ASCII.
```

```sh
java -cp Stage1/target/week3-a2-classes week3.thursday.LetterFrequencyCounterTest
```

```text
PASS: tất cả ca kiểm tra tần suất 26 chữ cái và bất biến tổng tần suất đều đạt.
```

## Ca biên và các phản ví dụ (`BoundaryVariantsTest`)

Mã thoát `0`, stderr rỗng.

```sh
java -cp Stage1/target/week3-a2-classes week3.a2.BoundaryVariantsTest
```

```text
PASS: countVowels("") = 0
PASS: countVowels("AEIOUaeiou") = 10
PASS: countVowels("rhythm") = 0
PASS: countVowels("@Aa[`Zz{") = 2
PASS: countVowels với biên ASCII 0x00 và 0x7F
PASS: isPalindrome("") = true
PASS: isPalindrome("a") = true
PASS: isPalindrome toàn khoảng trắng ASCII = true
PASS: isPalindrome("Never odd or even") = true
PASS: isPalindrome("A, a") = true
PASS: isPalindrome("! a") = false
PASS: isPalindrome biên ASCII 0x00 và 0x7F
PASS: countVowels(null) bị từ chối bằng IllegalArgumentException
PASS: countVowels("a\u0080") bị từ chối bằng IllegalArgumentException
PASS: isPalindrome(null) bị từ chối bằng IllegalArgumentException
PASS: isPalindrome("été") bị từ chối bằng IllegalArgumentException
PASS: areAnagrams("", "") = true
PASS: areAnagrams("listen", "silent") = true
PASS: areAnagrams("a!b", "b!a") = true
PASS: areAnagrams biên ASCII 0x00 và 0x7F
PASS: areAnagrams("Listen", "silent") = false (hoa/thường)
PASS: areAnagrams("a b", "ab") = false (giữ khoảng trắng)
PASS: areAnagrams("ab", "abc") = false (khác độ dài)
PASS: areAnagrams(null, "a") bị từ chối bằng IllegalArgumentException
PASS: areAnagrams("a", null) bị từ chối bằng IllegalArgumentException
PASS: areAnagrams("café", "face") bị từ chối bằng IllegalArgumentException
PASS: areAnagrams("a", "a\u0080") bị từ chối bằng IllegalArgumentException
PASS: countLetters("") = 26 phần tử 0
PASS: formatPositiveCounts(rỗng) = ""
PASS: biên @Aa[`Zz{ -> a:2,z:2
PASS: trộn ASCII và Unicode có dấu
PASS: totalCount không tràn int khi cộng qua long
PASS: countLetters(null) bị từ chối bằng IllegalArgumentException
PASS: formatPositiveCounts(null) bị từ chối bằng IllegalArgumentException
PASS: formatPositiveCounts(new int[25]) bị từ chối bằng IllegalArgumentException
PASS: totalCount có phần tử âm bị từ chối bằng IllegalArgumentException
PASS: mostFrequentLetter("Aba! 2") = 'a'
PASS: mostFrequentLetter("z") = 'z'
PASS: mostFrequentLetter("za") = 'a' (hòa -> ưu tiên a-z)
PASS: mostFrequentLetter pangram = 'a' (26 chữ cái cùng tần suất 1)
PASS: mostFrequentLetter("") = '\0'
PASS: mostFrequentLetter("1234 !@# éÉ") = '\0'
PASS: mostFrequentLetter((String) null) bị từ chối bằng IllegalArgumentException
PASS: mostFrequentLetter(new int[27]) bị từ chối bằng IllegalArgumentException
PASS: Phản ví dụ 1 (palindrome bỏ qua dấu câu): "! a" sai là true, đúng là false
PASS: Phản ví dụ 2a (anagram theo tổng ASCII): "ad" vs "bc" sai là true, đúng là false
PASS: Phản ví dụ 2b (anagram theo tập ký tự): "aab" vs "abb" sai là true, đúng là false
PASS: Phản ví dụ 3 (hòa tần suất dùng >=): "bbAA" sai là 'b', đúng là 'a'
Đạt 48/48 ca kiểm tra A2.
```

A2 tuần 3 hoàn tất theo hợp đồng, ca biên và phản ví dụ trong [README.md](README.md).

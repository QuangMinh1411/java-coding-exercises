# Kết quả tự kiểm tra A5

Ngày 2026-11-22, JDK 25.0.2. Biên dịch và chạy từ thư mục gốc dự án:

```sh
mkdir -p Stage1/target/a5-classes
javac -encoding UTF-8 -d Stage1/target/a5-classes \
  Stage1/src/main/java/week1/sunday/ShortCircuitDemo.java \
  Stage1/src/main/java/week1/friday/LossyConversion.java
java -cp Stage1/target/a5-classes week1.sunday.ShortCircuitDemo
java -cp Stage1/target/a5-classes week1.friday.LossyConversion
```

**week1.sunday.ShortCircuitDemo** — stdout thực tế:

```text
Tử số: 7
Mẫu số: 0
Không đạt: mẫu bằng 0 hoặc thương nguyên không lớn hơn 2.
```

**week1.friday.LossyConversion** — stdout thực tế:

```text
19.99
```

Cả hai lần chạy khớp toàn bộ output mong đợi, stderr rỗng, mã thoát `0`: **2/2 ca đạt**. Ca mẫu số 0 kiểm tra việc bỏ qua phép chia; ca `19.99` kiểm tra bản sửa giữ phần thập phân. Chưa dùng hai ca này để kết luận đã kiểm tra mọi đường đi.

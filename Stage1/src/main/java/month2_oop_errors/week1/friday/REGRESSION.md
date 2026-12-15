# Hồi quy bất biến của Book

## Nguyên nhân

Constructor kiểm tra `id` và `title` khi tạo sách. Setter lỗi gán trực tiếp giá trị mới vào `title`, nên chuỗi chỉ chứa khoảng trắng có thể thay thế tiêu đề hợp lệ. Setter đã sửa dùng chung hàm kiểm tra với constructor và chỉ gán sau khi hàm trả về, nên tiêu đề cũ được giữ khi đầu vào bị từ chối.

## Tái hiện từ thư mục gốc

Chạy với phiên bản lỗi trong mã kiểm thử. Cả bốn ca phải thất bại.

```sh
mvn -pl Stage1 '-Dtest=BookInvariantTest#rejectsInvalidTitleAndKeepsThePreviousState' -Dbook.regression.useBrokenSetter=true test
```

Chạy cùng kiểm thử với `Book` đã sửa. Cả bốn ca phải đạt.

```sh
mvn -pl Stage1 '-Dtest=BookInvariantTest#rejectsInvalidTitleAndKeepsThePreviousState' test
```

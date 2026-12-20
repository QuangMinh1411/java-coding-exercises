# Mượn và trả sách

Mỗi `bookId` đại diện cho một bản vật lý và có tối đa một lượt mượn đang mở.
Hai bản cùng ISBN cần hai mã sách riêng. Trạng thái mượn được lưu theo `bookId`.

- `borrow(bookId, memberId)` mở lượt mượn khi sách và thành viên đã đăng ký, sách đang có sẵn.
- `returnBook(bookId)` đóng lượt mượn, trả về `Loan` đã đánh dấu trả và cho phép mượn lại bản sách.
- Mã sách hoặc thành viên không tồn tại gây `IllegalArgumentException`. Mượn sách đang được mượn hoặc trả sách đang có sẵn gây `IllegalStateException`.

| Thao tác | Kết quả |
| --- | --- |
| M1 mượn B1 | Thành công |
| M2 mượn B1 khi M1 chưa trả | `IllegalStateException` |
| Trả B1 rồi M2 mượn B1 | Thành công |
| Trả B9 chưa đăng ký | `IllegalArgumentException` |

```shell
mvn -pl Stage1 -Dtest=month2_oop_errors.week6.thursday.LibraryServiceTest test
```

Đọc thêm [Objects and Classes](../objects_and_classes.md) và [JUnit 5](../JUnit5.md).

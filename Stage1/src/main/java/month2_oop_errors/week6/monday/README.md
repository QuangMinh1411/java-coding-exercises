# Thực hành interface: gửi thông báo thư viện

`Sender` khai báo `void send(String message)`. `ConsoleSender` in thông báo ra
console; `RecordingSender` lưu từng lời gọi vào bộ nhớ, kể cả nội dung trùng nhau.
Không implementation nào gửi mạng thật.

`LibraryService` nhận `Sender` qua constructor và chỉ gọi `sender.send(message)`.
Việc chọn implementation nằm ở nơi tạo service:

```java
RecordingSender recording = new RecordingSender();
LibraryService service = new LibraryService(recording);
service.notifyMembers("Thư viện có sách mới.");
System.out.println(recording.getMessages()); // [Thư viện có sách mới.]

// Thay sender mà không sửa logic LibraryService:
LibraryService consoleService = new LibraryService(new ConsoleSender());
consoleService.notifyMembers("Thư viện có sách mới.");
```

Chạy kiểm tra từ thư mục gốc dự án:

```powershell
mvn -pl Stage1 -Dtest=month2_oop_errors.week6.monday.LibraryServiceTest test
```

Test xác nhận một thông báo tạo đúng một bản ghi với nội dung nguyên vẹn,
các lời gọi giữ đúng thứ tự, và cùng service hoạt động với cả hai sender.
Test console thu lại stdout để kiểm tra kết quả.

Đọc thêm: [Tóm tắt mục 13.5](13_5_interfaces_trong_java.md) và
[Ghi chú Interface](Interface.md).

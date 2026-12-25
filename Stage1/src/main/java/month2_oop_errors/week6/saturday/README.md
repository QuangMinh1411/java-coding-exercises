# Ứng dụng quản lý thư viện trong bộ nhớ — Mốc tuần 6

`LibraryMilestoneService` dùng nghiệp vụ mượn/trả của thứ Năm và gọi `FeePolicy` qua `LibraryFeeService`. Khi trả sách, service tính phí trước khi đóng khoản mượn. Demo tiêm `GraceFeePolicy` cùng `RecordingSender` để ghi nhận từng lần mượn và trả thành công. [Mã tích hợp](LibraryMilestoneService.java), [demo](LibraryMilestoneDemo.java)

| Luồng B1/M1 | Khoản mượn B1 sau thao tác | Thông báo đã ghi |
| --- | --- | ---: |
| Thêm B1 và đăng ký M1 | B1 có sẵn | 0 |
| M1 mượn B1 | M1 đang mượn | 1 |
| M1 mượn B1 lần hai → `IllegalStateException` | M1 vẫn đang mượn | 1 |
| Trả B1 trễ 5 ngày | Phiếu B1/M1 đã đóng, phí 4 đơn vị | 2 |
| Trả B1 lần hai → `IllegalStateException` | B1 vẫn có sẵn, phiếu B1/M1 vẫn đã đóng | 2 |

Test so sánh toàn bộ lịch sử thông báo trước và sau từng lỗi, kiểm tra phiếu trả vẫn thuộc M1 và xác nhận B1 mượn lại được bằng một phiếu mới. [Kiểm thử](../../../../../test/java/month2_oop_errors/week6/saturday/LibraryMilestoneFlowTest.java), [hồ sơ A4 và hai ca lỗi phí](../review/A4/README.md)

Chạy từ thư mục gốc dự án với JDK 25 và Maven.

```sh
mvn -B -ntp -pl Stage1 '-Dtest=month2_oop_errors.week6.saturday.LibraryMilestoneFlowTest' test
java -cp Stage1/target/classes month2_oop_errors.week6.saturday.LibraryMilestoneDemo
mvn -B -ntp -pl Stage1 clean test
```

## Kiểm tra mốc tuần 6

| Đầu vào lỗi bổ sung | Kết quả thực chạy | Trạng thái và phục hồi |
| --- | --- | --- |
| `borrow("B1", "M9")` khi M9 chưa đăng ký | `IllegalArgumentException` với thông báo `Không tìm thấy thành viên: M9` | Lịch sử thông báo giữ nguyên. Sau khi đăng ký M9, mượn lại B1 và trả thành công với phiếu của M9. |
| `returnBook("B9", 0)` khi B9 chưa được thêm và M1 đang mượn B1 | `IllegalArgumentException` với thông báo `Không tìm thấy sách: B9` | Lịch sử thông báo giữ nguyên. Khoản mượn B1/M1 vẫn mở và được đóng khi trả đúng B1. |

`LibraryMilestoneFlowTest` đạt **7/7 ca**, gồm hai ca mới. Toàn bộ `Stage1` đạt **226/226 test**, 0 ca bị bỏ qua. Demo B1/M1 tính phí 4 đơn vị với `GraceFeePolicy`, từ chối mượn lặp và trả lặp, đồng thời ghi đúng 2 thông báo cho hai thao tác thành công.

Tuần 6 là mốc giữa chặng OOP. Việc tổng kết mini project và rubric thuộc mốc cuối chặng, sau phần bài tập của tuần 7 và tuần 8. [Mốc đầu chặng](../../week5/saturday/README.md#kiểm-tra-mốc-tuần-5), [tuần 7](../../week7/package-info.java), [tuần 8](../../week8/package-info.java)

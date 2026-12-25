# A4 tuần 6 — Mốc dự án mượn, trả và tính phí

`LibraryMilestoneService` dùng `LibraryService` thứ Năm để quản lý danh mục và khoản mượn, `LibraryFeeService` để gọi `FeePolicy`, và `Sender` để gửi xác nhận. Demo và test chọn `RecordingSender` để đối chiếu nội dung và thứ tự các thông báo. [Bài thứ Bảy](../../saturday/README.md), [mã tích hợp](../../saturday/LibraryMilestoneService.java), [mượn/trả](../../thursday/README.md), [tính phí](../../wednesday/README.md), [RecordingSender](../../monday/RecordingSender.java)

## Tính phí và cập nhật khoản mượn

`calculateLateFee(daysLate)` nhận số ngày trễ do bên gọi cung cấp, trả về phí nguyên và chỉ gọi phần tính phí. `borrow(bookId, memberId)` mở khoản mượn rồi gửi xác nhận. `returnBook(bookId, daysLate)` tính phí trước, đóng khoản mượn sau khi tính thành công, rồi gửi biên nhận và trả về `ReturnReceipt` gồm phiếu đã đóng và số phí. Một bản sách có tối đa một khoản mượn đang mở, theo `bookId`. [LibraryMilestoneService.java](../../saturday/LibraryMilestoneService.java), [LibraryService.java](../../thursday/LibraryService.java)

Nếu `FeePolicy` báo lỗi, khoản mượn vẫn mở và lịch sử gửi giữ nguyên. Nếu mã sách hoặc trạng thái khoản mượn bị từ chối, lời gọi dừng trước khi gửi. Một ngoại lệ từ `Sender` xảy ra sau khi khoản mượn đã được cập nhật. [LibraryMilestoneService.java](../../saturday/LibraryMilestoneService.java)

## Luồng kiểm tra B1/M1

Demo dùng `GraceFeePolicy`. Với 5 ngày trễ, chính sách miễn 3 ngày và tính 4 đơn vị cho 2 ngày còn lại. [LibraryMilestoneDemo.java](../../saturday/LibraryMilestoneDemo.java), [GraceFeePolicy.java](../../tuesday/GraceFeePolicy.java)

| Bước | Kết quả | Khoản mượn B1 | Số thông báo |
| --- | --- | --- | ---: |
| Thêm B1 và đăng ký M1 | Thành công | B1 có sẵn | 0 |
| M1 mượn B1 | Thành công | M1 đang mượn | 1 |
| M1 mượn tiếp B1 | `IllegalStateException` | M1 vẫn đang mượn | 1 |
| Trả B1, trễ 5 ngày | Phiếu B1/M1 đã trả, phí 4 | B1 có sẵn | 2 |
| Trả B1 lần hai | `IllegalStateException` | B1 vẫn có sẵn, phiếu cũ vẫn ở trạng thái đã trả | 2 |

Test so sánh toàn bộ snapshot thông báo trước và sau mỗi lỗi. Lần trả đầu vẫn trả đúng phiếu B1/M1, và sau lần trả lặp, B1 có thể được mượn lại bằng một phiếu mới. Test cũng kiểm tra ca M2 thử mượn B1 đang do M1 giữ và ca tra phí độc lập khi B1 đang được mượn. [LibraryMilestoneFlowTest.java](../../../../../../test/java/month2_oop_errors/week6/saturday/LibraryMilestoneFlowTest.java)

## Bài 2 buổi D6 (thứ Ba) — Hai ca lỗi phí

Hai ca dưới đây áp dụng nhánh lỗi ngày âm và tràn số của bài `FeePolicy` vào luồng trả sách. Cả hai bắt đầu khi M1 đang mượn B1 và dùng `StandardFeePolicy`. [Bài thứ Ba](../../tuesday/README.md)

| Ca | Thao tác | Kết quả mong đợi |
| --- | --- | --- |
| Ngày trễ âm | `returnBook("B1", -1)` | `IllegalArgumentException` |
| Phí vượt miền `int` | `returnBook("B1", 1_073_741_824)` | `ArithmeticException` vì phí là `2_147_483_648` |

Ở mỗi ca, test kiểm tra danh sách thông báo giữ nguyên, thao tác mượn B1 vẫn bị từ chối và lần trả lại với 5 ngày trễ đóng đúng phiếu của M1, tính phí 10 đơn vị và ghi đúng một biên nhận. [LibraryMilestoneFlowTest.java](../../../../../../test/java/month2_oop_errors/week6/saturday/LibraryMilestoneFlowTest.java#L78)

## Chạy và đối chiếu

Từ thư mục gốc dự án, dùng JDK 25 và Maven.

```sh
mvn -B -ntp -pl Stage1 '-Dtest=month2_oop_errors.week6.saturday.LibraryMilestoneFlowTest' test
java -cp Stage1/target/classes month2_oop_errors.week6.saturday.LibraryMilestoneDemo
mvn -B -ntp -pl Stage1 clean test
```

```text
Đã thêm B1 và đăng ký M1.
Đã ghi nhận M1 mượn B1.
Mượn lặp bị từ chối — Sách đang được mượn: B1
Đã nhận trả B1 từ M1. Phí trả muộn: 4 đơn vị.
Trả lặp bị từ chối — Sách không có lượt mượn đang mở: B1
Số thông báo đã ghi: 2
```

Kết quả thực chạy gồm 5 test A4 đạt và 224 test toàn mô-đun `Stage1` đạt.

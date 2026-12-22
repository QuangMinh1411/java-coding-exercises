package month2_oop_errors.week6.review.A1;

import month2_oop_errors.week6.monday.ConsoleSender;
import month2_oop_errors.week6.monday.RecordingSender;
import month2_oop_errors.week6.tuesday.ChildrenFeePolicy;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;

/** Chạy hai phần mở rộng; chỉ dùng console và bộ nhớ, không gửi mạng. */
public final class A1Demo {
    private A1Demo() {
    }

    public static void main(String[] args) {
        RecordingSender recording = new RecordingSender();
        LibraryService standard = new LibraryService(recording, new StandardFeePolicy());
        standard.notifyMembers("Thư viện có sách mới.");
        standard.notifyMembers("Thư viện có sách mới.");
        System.out.println("RecordingSender: " + recording.getMessages());

        ConsoleSender console = new ConsoleSender();
        System.out.println("Standard (5 ngày): " + standard.notifyLateFee(5));
        System.out.println("Grace (5 ngày): "
                + new LibraryService(console, new GraceFeePolicy()).notifyLateFee(5));
        System.out.println("Children (5 ngày): "
                + new LibraryService(console, new ChildrenFeePolicy()).notifyLateFee(5));
        System.out.println("Bản ghi sau khi tính phí: " + recording.getMessages());
    }
}

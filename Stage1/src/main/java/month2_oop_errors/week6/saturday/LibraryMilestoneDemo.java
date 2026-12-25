package month2_oop_errors.week6.saturday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Member;
import month2_oop_errors.week6.monday.RecordingSender;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;

public final class LibraryMilestoneDemo {
    private LibraryMilestoneDemo() {
    }

    public static void main(String[] args) {
        var sender = new RecordingSender();
        var library = new LibraryMilestoneService(new GraceFeePolicy(), sender);

        library.addBook(new Book("B1", "Core Java"));
        library.registerMember(new Member("M1", "An"));
        System.out.println("Đã thêm B1 và đăng ký M1.");

        library.borrow("B1", "M1");
        System.out.println(sender.getMessages().getLast());
        try {
            library.borrow("B1", "M1");
        } catch (IllegalStateException e) {
            System.out.println("Mượn lặp bị từ chối — " + e.getMessage());
        }

        library.returnBook("B1", 5);
        System.out.println(sender.getMessages().getLast());
        try {
            library.returnBook("B1", 5);
        } catch (IllegalStateException e) {
            System.out.println("Trả lặp bị từ chối — " + e.getMessage());
        }
        System.out.println("Số thông báo đã ghi: " + sender.getMessages().size());
    }
}

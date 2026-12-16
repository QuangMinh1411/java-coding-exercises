package month2_oop_errors.week5.review.A4;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.thursday.LibraryService;
import month2_oop_errors.week5.wednesday.Member;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Điểm chạy mốc dự án A4 tuần 5: minh họa 3 use case đã cài đặt
 * (Thêm sách, Đăng ký thành viên, Tìm sách) cùng 2 ca đầu vào lỗi và phục hồi của Bài 2 buổi D6.
 *
 * <p>Hai use case Mượn sách và Trả sách được giữ trong backlog của tài liệu {@code README.md},
 * không giả lập hoặc cài đặt placeholder.</p>
 */
public final class LibraryMilestoneDemo {
    private LibraryMilestoneDemo() {
    }

    /**
     * Khởi tạo dịch vụ thư viện mẫu đã thực hiện 3 use case cốt lõi.
     *
     * @return {@link LibraryService} chứa dữ liệu mẫu hợp lệ
     */
    public static LibraryService createSeededLibrary() {
        LibraryService library = new LibraryService();
        library.addBook(new Book("B1", "Core Java", "9780134685991", 2));
        library.addBook(new Book("B2", "Giải thuật", "9780262046305", 1));
        library.registerMember(new Member("M1", "An"));
        return library;
    }

    /** Chạy luồng demo gồm 3 use case đã cài và 2 ca lỗi bổ sung D6, không đọc bàn phím. */
    public static void runDemo(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Luồng in out không được là null.");
        }
        LibraryService library = new LibraryService();

        // Use case 1: Thêm sách
        Book book = new Book("B1", "Core Java", "9780134685991", 2);
        library.addBook(book);
        out.println("UC1 Thêm sách: " + book.getId() + " - " + book.getTitle() + " (copies=" + book.getCopies() + ")");

        // Use case 2: Đăng ký thành viên
        Member member = new Member("M1", "An");
        library.registerMember(member);
        out.println("UC2 Đăng ký thành viên: " + member.getId() + " - " + member.getName());

        // Use case 3: Tìm sách (khớp chính xác phân biệt hoa/thường)
        Book foundExact = library.findById("B1");
        Book notFoundLowercase = library.findById("b1");
        out.println("UC3 Tìm sách \"B1\": " + (foundExact != null ? foundExact.getTitle() : "null")
                + " | Tìm \"b1\": " + notFoundLowercase);

        // Ca lỗi D6-1: Thêm sách B3 có số bản bằng -1 -> từ chối, kho không đổi, rồi thêm lại hợp lệ
        try {
            library.addBook(new Book("B3", "Effective Java", "9780134685991", -1));
        } catch (IllegalArgumentException rejected) {
            out.println("D6 Lỗi 1 (copies=-1): " + rejected.getMessage()
                    + " | findById(\"B3\")=" + library.findById("B3"));
        }
        Book recoveredBook = new Book("B3", "Effective Java", "9780134685991", 1);
        library.addBook(recoveredBook);
        out.println("D6 Phục hồi 1: đã thêm " + library.findById("B3").getId()
                + " (copies=" + library.findById("B3").getCopies() + ")");

        // Ca lỗi D6-2: Đăng ký thành viên với mã chỉ chứa dấu cách và tab -> từ chối, rồi đăng ký M2 hợp lệ
        try {
            library.registerMember(new Member(" \t ", "Bình"));
        } catch (IllegalArgumentException rejected) {
            out.println("D6 Lỗi 2 (memberId=\" \\t \"): " + rejected.getMessage());
        }
        library.registerMember(new Member("M2", "Bình"));
        out.println("D6 Phục hồi 2: đã đăng ký M2 và từ chối đăng ký trùng M2="
                + rejectsDuplicateMember(library, new Member("M2", "Chi")));
    }

    private static boolean rejectsDuplicateMember(LibraryService library, Member duplicate) {
        try {
            library.registerMember(duplicate);
            return false;
        } catch (IllegalArgumentException expected) {
            return true;
        }
    }

    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.println("=== A4 tuần 5: Mốc dự án thư viện trong bộ nhớ ===");
        runDemo(out);
    }
}

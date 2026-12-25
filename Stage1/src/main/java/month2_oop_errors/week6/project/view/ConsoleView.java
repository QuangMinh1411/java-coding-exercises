package month2_oop_errors.week6.project.view;

import month2_oop_errors.week6.project.model.Book;
import month2_oop_errors.week6.project.model.Loan;
import month2_oop_errors.week6.project.model.Member;

import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public final class ConsoleView {
    private final Scanner input;
    private final PrintStream output;

    public ConsoleView(Scanner input, PrintStream output) {
        this.input = input;
        this.output = output;
    }

    public String readChoice(String policy) {
        output.printf("""

                ===== THƯ VIỆN | Chính sách phí: %s =====
                 1. Thêm sách                7. Các lượt đang mượn
                 2. Đăng ký thành viên       8. Tính thử phí trả muộn
                 3. Mượn sách                9. Đổi chính sách phí
                 4. Trả sách                10. Gửi thông báo
                 5. Xem kho sách            11. Lịch sử thông báo
                 6. Xem thành viên           0. Thoát
                """, policy);
        return read("Chọn chức năng");
    }

    public String readPolicyChoice() {
        output.println("""
                1. Tiêu chuẩn  — 2 đơn vị mỗi ngày trễ
                2. Ân hạn      — miễn 3 ngày đầu, sau đó 2 đơn vị mỗi ngày
                3. Trẻ em      — miễn toàn bộ phí""");
        return read("Chọn chính sách");
    }

    public String read(String label) {
        while (true) {
            output.print(label + ": ");
            output.flush();
            String value = input.nextLine().strip();
            if (!value.isEmpty()) {
                return value;
            }
            show(label + " không được để trống.");
        }
    }

    public int readDaysLate() {
        while (true) {
            try {
                int days = Integer.parseInt(read("Số ngày trễ (0 nếu đúng hạn)"));
                if (days >= 0) {
                    return days;
                }
                show("Số ngày trễ không được âm.");
            } catch (NumberFormatException e) {
                show("Vui lòng nhập số nguyên từ 0 đến " + Integer.MAX_VALUE + ".");
            }
        }
    }

    public void show(String message) {
        output.println(message);
    }

    public void showBooks(List<Book> books, Predicate<String> isBorrowed) {
        if (books.isEmpty()) {
            show("Kho sách đang trống.");
        }
        for (Book book : books) {
            String status = isBorrowed.test(book.id()) ? "Đang cho mượn" : "Có sẵn";
            output.printf("%s | %s | %s%n", book.id(), book.title(), status);
        }
    }

    public void showMembers(List<Member> members) {
        if (members.isEmpty()) {
            show("Chưa có thành viên.");
        }
        for (Member member : members) {
            output.printf("%s | %s%n", member.id(), member.name());
        }
    }

    public void showLoans(List<Loan> loans) {
        if (loans.isEmpty()) {
            show("Không có lượt mượn đang mở.");
        }
        for (Loan loan : loans) {
            output.printf("%s (%s) đang mượn %s (%s)%n",
                    loan.member().name(), loan.member().id(), loan.book().title(), loan.book().id());
        }
    }

    public void showMessages(List<String> messages) {
        if (messages.isEmpty()) {
            show("Chưa có thông báo.");
        }
        for (int i = 0; i < messages.size(); i++) {
            output.printf("%d. %s%n", i + 1, messages.get(i));
        }
    }
}

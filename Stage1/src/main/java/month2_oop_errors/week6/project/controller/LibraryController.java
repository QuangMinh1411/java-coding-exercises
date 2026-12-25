package month2_oop_errors.week6.project.controller;

import month2_oop_errors.week6.project.model.Book;
import month2_oop_errors.week6.project.model.LibraryService;
import month2_oop_errors.week6.project.model.Member;
import month2_oop_errors.week6.project.model.fee.ChildrenFeePolicy;
import month2_oop_errors.week6.project.model.fee.FeePolicy;
import month2_oop_errors.week6.project.model.fee.GraceFeePolicy;
import month2_oop_errors.week6.project.model.fee.StandardFeePolicy;
import month2_oop_errors.week6.project.view.ConsoleView;

import java.util.NoSuchElementException;

public final class LibraryController {
    private final LibraryService library;
    private final ConsoleView view;

    public LibraryController(LibraryService library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void run() {
        view.show("Dữ liệu chỉ được lưu trong phiên làm việc này.");
        while (true) {
            try {
                String choice = view.readChoice(library.feePolicyName());
                if (choice.equals("0")) {
                    break;
                }
                execute(choice);
            } catch (IllegalArgumentException | IllegalStateException e) {
                view.show("Lỗi: " + e.getMessage());
            } catch (ArithmeticException e) {
                view.show("Phí vượt giới hạn số nguyên. Vui lòng kiểm tra số ngày trễ.");
            } catch (NoSuchElementException e) {
                // Hết dữ liệu nhập (EOF), kể cả khi đang nhập dở một thao tác.
                break;
            }
        }
        view.show("Đã thoát thư viện.");
    }

    private void execute(String choice) {
        switch (choice) {
            case "1" -> {
                Book book = new Book(view.read("Mã sách"), view.read("Tên sách"));
                library.addBook(book);
                view.show("Đã thêm sách " + book.id() + ".");
            }
            case "2" -> {
                Member member = new Member(view.read("Mã thành viên"), view.read("Tên thành viên"));
                library.registerMember(member);
                view.show("Đã đăng ký thành viên " + member.id() + ".");
            }
            case "3" -> library.borrow(view.read("Mã sách"), view.read("Mã thành viên"));
            case "4" -> library.returnBook(view.read("Mã sách"), view.readDaysLate());
            case "5" -> view.showBooks(library.books(), library::isBorrowed);
            case "6" -> view.showMembers(library.members());
            case "7" -> view.showLoans(library.activeLoans());
            case "8" -> view.show(library.previewLateFee(view.readDaysLate()));
            case "9" -> changePolicy();
            case "10" -> library.notifyMembers(view.read("Nội dung thông báo"));
            case "11" -> view.showMessages(library.messages());
            default -> view.show("Lựa chọn không hợp lệ. Vui lòng chọn từ 0 đến 11.");
        }
    }

    private void changePolicy() {
        FeePolicy policy = switch (view.readPolicyChoice()) {
            case "1" -> new StandardFeePolicy();
            case "2" -> new GraceFeePolicy();
            case "3" -> new ChildrenFeePolicy();
            default -> throw new IllegalArgumentException("Chính sách không hợp lệ.");
        };
        library.setFeePolicy(policy);
        view.show("Đã chọn chính sách " + policy.name() + " cho các lần tính phí tiếp theo.");
    }
}

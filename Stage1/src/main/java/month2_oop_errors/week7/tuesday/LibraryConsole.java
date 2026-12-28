package month2_oop_errors.week7.tuesday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Member;
import month2_oop_errors.week7.monday.LibraryService;
import month2_oop_errors.week7.monday.LoanNotFoundException;

import java.io.PrintStream;
import java.util.Scanner;

/** Console chịu trách nhiệm nhập/xuất; service kiểm tra khoản mượn. */
public final class LibraryConsole {
    private final LibraryService service;
    private final Scanner input;
    private final PrintStream output;

    public LibraryConsole(LibraryService service, Scanner input, PrintStream output) {
        this.service = service;
        this.input = input;
        this.output = output;
    }

    /** Không đóng Scanner/PrintStream do bên gọi cung cấp. */
    public void run() {
        while (true) {
            output.println("1. Trả sách\n0. Thoát");
            output.println("Nhập lựa chọn:");
            if (!input.hasNextLine()) {
                break;
            }

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                output.println("Nhập sai: vui lòng nhập số nguyên cho lựa chọn.");
                continue;
            }

            if (choice == 0) {
                break;
            }
            if (choice != 1) {
                output.println("Lựa chọn không hợp lệ. Chọn 0 hoặc 1.");
                continue;
            }

            output.println("Nhập mã sách:");
            if (!input.hasNextLine()) {
                break;
            }
            String bookId = input.nextLine().trim();
            if (bookId.isBlank()) {
                output.println("Nhập sai: mã sách không được để trống.");
                continue;
            }
            try {
                service.returnBook(bookId);
                output.println("Trả sách thành công: " + bookId);
            } catch (LoanNotFoundException e) {
                output.println("Lỗi nghiệp vụ: " + e.getMessage());
            }
        }
        output.println("Đã thoát thư viện.");
    }

    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        service.addBook(new Book("B1", "Java"));
        service.addBook(new Book("B9", "Exceptions"));
        service.registerMember(new Member("M1", "An"));
        service.borrow("B1", "M1");
        System.out.println("Dữ liệu mẫu: M1 đang mượn B1; B9 chưa được mượn.");
        new LibraryConsole(service, new Scanner(System.in), System.out).run();
    }
}

package month2_oop_errors.week6.review.A2;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;
import month2_oop_errors.week6.review.A2.counterexamples.OverloadedFeeReceiptFormatter;
import month2_oop_errors.week6.thursday.LibraryService;
import month2_oop_errors.week6.tuesday.FeePolicy;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;
import month2_oop_errors.week6.wednesday.FeeAmountFormatter;
import month2_oop_errors.week6.wednesday.FeeReceiptFormatter;
import month2_oop_errors.week6.wednesday.LibraryFeeService;

/** Minh họa hai biến thể Bài 2; các exception dự kiến được in rõ. */
public final class A2Demo {
    private A2Demo() {
    }

    public static void main(String[] args) {
        var inherited = new InheritedFeeReceiptFormatter();
        var composed = new FeeReceiptFormatter(new FeeAmountFormatter());
        for (FeePolicy policy : new FeePolicy[]{new StandardFeePolicy(), new GraceFeePolicy()}) {
            int fee = new LibraryFeeService(policy).calculateLateFee(5);
            System.out.println(policy.getClass().getSimpleName() + ": " + inherited.format(fee)
                    + " | " + composed.format(fee));
        }

        FeeAmountFormatter wrong = new OverloadedFeeReceiptFormatter();
        System.out.println("Phản ví dụ overload, thực tế: " + wrong.format(4));
        System.out.println("Override đúng: " + inherited.format(4));

        LibraryService library = new LibraryService();
        library.addBook(new Book("B1", "Core Java", "9780137673629", 1));
        library.addBook(new Book("B2", "Core Java", "9780137673629", 1));
        library.registerMember(new Member("M1", "An"));
        library.registerMember(new Member("M2", "Bình"));

        library.borrow("B1", "M1");
        library.borrow("B2", "M2");
        System.out.println("M1 mượn B1, M2 mượn B2 cùng ISBN: thành công");
        try {
            library.borrow("B1", "M2");
        } catch (IllegalStateException expected) {
            System.out.println("Mượn trùng B1: " + expected.getClass().getSimpleName());
        }
        Loan first = library.returnBook("B1");
        System.out.println("Trả B1: " + first.getMemberId() + ", returned=" + first.isReturned());
        try {
            library.returnBook("B1");
        } catch (IllegalStateException expected) {
            System.out.println("Trả B1 lần hai: " + expected.getClass().getSimpleName());
        }
        library.borrow("B1", "M2");
        System.out.println("Mượn lại B1 sau trả: " + library.returnBook("B1").getMemberId());
        System.out.println("B2 vẫn thuộc lượt mượn ban đầu: " + library.returnBook("B2").getMemberId());
    }
}

package month2_oop_errors.week1.wednesday;

import java.time.LocalDate;

public class LoanDemo {
    public static void main(String[] args) {
        Member[] members = {
            new Member("M01", "An"),
            new Member("M02", "Bình")
        };
        Loan[] loans = {
            new Loan("B01", members[0].getId()),
            new Loan("B02", members[1].getId())
        };

        loans[0].markReturned();

        for (int i = 0; i < loans.length; i++) {
            String status = loans[i].isReturned() ? "đã trả" : "đang mượn";
            System.out.println(members[i].getName() + " - " + loans[i].getBookId() + " - " + status);
        }

        LocalDate borrowedOn = LocalDate.of(2026, 12, 29);
        LocalDate dueOn = LocalDate.of(2027, 1, 5);
        long loanDays = Loan.calculateLoanDays(borrowedOn, dueOn);
        System.out.println("Thời hạn mượn từ " + borrowedOn + " đến " + dueOn + " là " + loanDays + " ngày.");
    }
}

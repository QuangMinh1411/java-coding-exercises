package month2_oop_errors.week1.wednesday;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoanTest {
    @Test
    void countsTotalDaysAcrossMonths() {
        LocalDate borrowedOn = LocalDate.of(2024, 2, 28);
        LocalDate dueOn = LocalDate.of(2024, 4, 1);

        assertEquals(33, Loan.calculateLoanDays(borrowedOn, dueOn));
    }

    @Test
    void returnsZeroWhenDueOnBorrowingDay() {
        LocalDate borrowedOn = LocalDate.of(2026, 12, 15);

        assertEquals(0, Loan.calculateLoanDays(borrowedOn, borrowedOn));
    }

    @Test
    void rejectsDueDateBeforeBorrowingDay() {
        LocalDate borrowedOn = LocalDate.of(2026, 12, 15);
        LocalDate dueOn = borrowedOn.minusDays(1);

        assertThrows(IllegalArgumentException.class, () -> Loan.calculateLoanDays(borrowedOn, dueOn));
    }

    @Test
    void rejectsMissingDates() {
        LocalDate date = LocalDate.of(2026, 12, 15);

        assertThrows(IllegalArgumentException.class, () -> Loan.calculateLoanDays(null, date));
        assertThrows(IllegalArgumentException.class, () -> Loan.calculateLoanDays(date, null));
    }

    @Test
    void returningFirstLoanKeepsSecondLoanActive() {
        Member member1 = new Member("M01", "An");
        Member member2 = new Member("M02", "Bình");
        Loan loan1 = new Loan("B01", member1.getId());
        Loan loan2 = new Loan("B02", member2.getId());

        assertFalse(loan1.isReturned());
        assertFalse(loan2.isReturned());

        loan1.markReturned();

        assertTrue(loan1.isReturned());
        assertFalse(loan2.isReturned());
    }

    @Test
    void rejectsBlankIdentifiers() {
        assertThrows(IllegalArgumentException.class, () -> new Member("", "An"));
        assertThrows(IllegalArgumentException.class, () -> new Loan(" \t", "M01"));
        assertThrows(IllegalArgumentException.class, () -> new Loan("B01", " \n"));
    }

    @Test
    void rejectsNullIdentifiers() {
        assertThrows(IllegalArgumentException.class, () -> new Member(null, "An"));
        assertThrows(IllegalArgumentException.class, () -> new Loan(null, "M01"));
        assertThrows(IllegalArgumentException.class, () -> new Loan("B01", null));
    }
}

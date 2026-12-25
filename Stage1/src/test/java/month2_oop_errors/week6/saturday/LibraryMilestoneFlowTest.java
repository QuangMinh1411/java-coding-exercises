package month2_oop_errors.week6.saturday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Member;
import month2_oop_errors.week6.monday.RecordingSender;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LibraryMilestoneFlowTest {
    private final RecordingSender sender = new RecordingSender();

    @Test
    void borrowAndReturnB1RejectConsecutiveDuplicatesWithoutChangingState() {
        var library = new LibraryMilestoneService(new GraceFeePolicy(), sender);
        registerB1AndM1(library);
        assertTrue(sender.getMessages().isEmpty());

        library.borrow("B1", "M1");
        List<String> afterBorrow = sender.getMessages();
        assertEquals(List.of("Đã ghi nhận M1 mượn B1."), afterBorrow);

        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M1"));
        assertEquals(afterBorrow, sender.getMessages());

        var returned = library.returnBook("B1", 5);
        List<String> afterReturn = sender.getMessages();
        assertEquals(List.of(
                "Đã ghi nhận M1 mượn B1.",
                "Đã nhận trả B1 từ M1. Phí trả muộn: 4 đơn vị."
        ), afterReturn);

        assertThrows(IllegalStateException.class, () -> library.returnBook("B1", 5));
        assertAll(
                () -> assertEquals(afterReturn, sender.getMessages()),
                () -> assertEquals("B1", returned.loan().getBookId()),
                () -> assertEquals("M1", returned.loan().getMemberId()),
                () -> assertTrue(returned.loan().isReturned()),
                () -> assertEquals(4, returned.lateFee())
        );

        library.borrow("B1", "M1");
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M1"));
        assertNotSame(returned.loan(), library.returnBook("B1", 0).loan());
    }

    @Test
    void duplicateBorrowByAnotherMemberKeepsOriginalBorrower() {
        var library = new LibraryMilestoneService(new StandardFeePolicy(), sender);
        registerB1AndM1(library);
        library.registerMember(new Member("M2", "Bình"));
        library.borrow("B1", "M1");
        List<String> beforeFailure = sender.getMessages();

        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M2"));

        assertEquals(beforeFailure, sender.getMessages());
        assertEquals("M1", library.returnBook("B1", 0).loan().getMemberId());
    }

    @Test
    void feeQuoteLeavesLoanOpenAndSendsNoNotification() {
        var library = new LibraryMilestoneService(new StandardFeePolicy(), sender);
        registerB1AndM1(library);
        library.borrow("B1", "M1");
        List<String> beforeQuote = sender.getMessages();

        assertEquals(10, library.calculateLateFee(5));

        assertEquals(beforeQuote, sender.getMessages());
        assertEquals(10, library.returnBook("B1", 5).lateFee());
    }

    @Test
    void d6NegativeDaysLeaveTheLoanAndNotificationsUnchanged() {
        assertRejectedFeeKeepsLoan(-1, IllegalArgumentException.class);
    }

    @Test
    void d6FeeOverflowLeavesTheLoanAndNotificationsUnchanged() {
        assertRejectedFeeKeepsLoan(1_073_741_824, ArithmeticException.class);
    }

    @Test
    void unknownMemberCannotReserveAnAvailableBook() {
        var library = new LibraryMilestoneService(new StandardFeePolicy(), sender);
        registerB1AndM1(library);
        List<String> beforeFailure = sender.getMessages();

        var error = assertThrows(IllegalArgumentException.class, () -> library.borrow("B1", "M9"));
        assertEquals("Không tìm thấy thành viên: M9", error.getMessage());
        assertEquals(beforeFailure, sender.getMessages());

        library.registerMember(new Member("M9", "Bình"));
        library.borrow("B1", "M9");
        assertEquals("M9", library.returnBook("B1", 0).loan().getMemberId());
    }

    @Test
    void returningUnknownBookKeepsAnExistingLoanOpen() {
        var library = new LibraryMilestoneService(new StandardFeePolicy(), sender);
        registerB1AndM1(library);
        library.borrow("B1", "M1");
        List<String> beforeFailure = sender.getMessages();

        var error = assertThrows(IllegalArgumentException.class, () -> library.returnBook("B9", 0));
        assertEquals("Không tìm thấy sách: B9", error.getMessage());
        assertEquals(beforeFailure, sender.getMessages());

        var returned = library.returnBook("B1", 0);
        assertAll(
                () -> assertEquals("B1", returned.loan().getBookId()),
                () -> assertEquals("M1", returned.loan().getMemberId()),
                () -> assertTrue(returned.loan().isReturned())
        );
    }

    private void assertRejectedFeeKeepsLoan(int daysLate, Class<? extends RuntimeException> exceptionType) {
        var library = new LibraryMilestoneService(new StandardFeePolicy(), sender);
        registerB1AndM1(library);
        library.borrow("B1", "M1");
        List<String> beforeFailure = sender.getMessages();

        assertThrows(exceptionType, () -> library.returnBook("B1", daysLate));

        assertEquals(beforeFailure, sender.getMessages());
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M1"));
        var returned = library.returnBook("B1", 5);
        assertAll(
                () -> assertEquals("M1", returned.loan().getMemberId()),
                () -> assertTrue(returned.loan().isReturned()),
                () -> assertEquals(10, returned.lateFee()),
                () -> assertEquals(List.of(
                        "Đã ghi nhận M1 mượn B1.",
                        "Đã nhận trả B1 từ M1. Phí trả muộn: 10 đơn vị."
                ), sender.getMessages())
        );
    }

    private static void registerB1AndM1(LibraryMilestoneService library) {
        library.addBook(new Book("B1", "Core Java"));
        library.registerMember(new Member("M1", "An"));
    }
}

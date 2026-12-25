package month2_oop_errors.week6.project;

import month2_oop_errors.week6.project.model.Book;
import month2_oop_errors.week6.project.model.LibraryService;
import month2_oop_errors.week6.project.model.Member;
import month2_oop_errors.week6.project.model.fee.ChildrenFeePolicy;
import month2_oop_errors.week6.project.model.fee.FeePolicy;
import month2_oop_errors.week6.project.model.fee.GraceFeePolicy;
import month2_oop_errors.week6.project.model.fee.StandardFeePolicy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {
    private final List<String> sent = new ArrayList<>();
    private final LibraryService library = new LibraryService(new GraceFeePolicy(), sent::add);

    @BeforeEach
    void registerBookAndMembers() {
        library.addBook(new Book(" B1 ", "Core Java"));
        library.registerMember(new Member("M1", "An"));
        library.registerMember(new Member("M2", "Bình"));
    }

    @Test
    void invalidAndDuplicateEntriesDoNotReplaceExistingOnes() {
        assertThrows(IllegalArgumentException.class, () -> new Book("  ", "Java"));
        assertThrows(IllegalArgumentException.class, () -> new Book("B2", null));
        assertThrows(IllegalArgumentException.class, () -> new Member("M3", " "));
        assertThrows(IllegalArgumentException.class, () -> library.addBook(new Book("B1", "Java")));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M1", "Hà")));
        assertEquals(List.of(new Book("B1", "Core Java")), library.books());
        assertEquals("An", library.members().getFirst().name());
        assertTrue(sent.isEmpty());
    }

    @Test
    void onlyOneActiveLoanPerCopyAndOneMessagePerSuccessfulAction() {
        library.borrow("B1", "M1");
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M2"));
        var receipt = library.returnBook("B1", 5);
        assertTrue(receipt.loan().isReturned());
        assertEquals("M1", receipt.loan().member().id());
        assertEquals(4, receipt.lateFee());
        assertFalse(library.isBorrowed("B1"));
        assertThrows(IllegalStateException.class, () -> library.returnBook("B1", 0));
        assertEquals(List.of(
                "Đã ghi nhận M1 mượn B1.",
                "Đã nhận trả B1 từ M1. Phí trả muộn: 4 đơn vị."
        ), sent);
        assertEquals(sent, library.messages());

        library.borrow("B1", "M2");
        var nextLoan = library.activeLoans().getFirst();
        assertNotSame(receipt.loan(), nextLoan);
        assertFalse(nextLoan.isReturned());
        assertEquals("M2", nextLoan.member().id());
    }

    @Test
    void unknownIdsDoNotAffectOtherLoans() {
        assertThrows(IllegalArgumentException.class, () -> library.borrow("B1", "M9"));
        assertThrows(IllegalArgumentException.class, () -> library.borrow("B9", "M1"));
        assertFalse(library.isBorrowed("B1"));
        library.borrow("B1", "M1");
        assertThrows(IllegalArgumentException.class, () -> library.returnBook("B9", 0));
        assertTrue(library.isBorrowed("B1"));
        assertEquals(List.of("Đã ghi nhận M1 mượn B1."), sent);
    }

    @Test
    void feeErrorsAndQuotesLeaveTheLoanOpenUntilAValidReturn() {
        library.borrow("B1", "M1");
        library.setFeePolicy(new StandardFeePolicy());
        assertEquals(10, library.calculateLateFee(5));
        assertThrows(IllegalArgumentException.class, () -> library.returnBook("B1", -1));
        assertThrows(ArithmeticException.class, () -> library.returnBook("B1", 1_073_741_824));
        assertEquals(1, sent.size());
        assertEquals(sent, library.messages());
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M2"));
        assertEquals(10, library.returnBook("B1", 5).lateFee());
    }

    @Test
    void messageHistoryKeepsDuplicatesInOrderAndReturnsReadOnlySnapshots() {
        library.notifyMembers("Sách mới");
        var snapshot = library.messages();
        library.notifyMembers("Sách mới");
        library.notifyMembers("Mở cửa");
        assertEquals(List.of("Sách mới"), snapshot);
        assertThrows(UnsupportedOperationException.class, snapshot::clear);
        assertEquals(List.of("Sách mới", "Sách mới", "Mở cửa"), sent);
        assertEquals(sent, library.messages());
    }

    static Stream<Arguments> policies() {
        return Stream.of(
                Arguments.of(new StandardFeePolicy(), 6, 10),
                Arguments.of(new GraceFeePolicy(), 0, 4),
                Arguments.of(new ChildrenFeePolicy(), 0, 0)
        );
    }

    @ParameterizedTest
    @MethodSource("policies")
    void policiesRespectTheSameContract(FeePolicy policy, int afterThreeDays, int afterFiveDays) {
        assertThrows(IllegalArgumentException.class, () -> policy.calculateFee(-1));
        assertEquals(0, policy.calculateFee(0));
        assertEquals(afterThreeDays, policy.calculateFee(3));
        assertEquals(afterFiveDays, policy.calculateFee(5));
    }

    @Test
    void largeFeesNeverWrapAround() {
        assertThrows(ArithmeticException.class, () -> new GraceFeePolicy().calculateFee(Integer.MAX_VALUE));
        assertEquals(0, new ChildrenFeePolicy().calculateFee(Integer.MAX_VALUE));
    }
}

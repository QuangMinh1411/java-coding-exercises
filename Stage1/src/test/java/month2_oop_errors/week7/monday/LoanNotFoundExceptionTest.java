package month2_oop_errors.week7.monday;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoanNotFoundExceptionTest {
    @Test
    void carriesBothIdsInFieldsAndMessageAndIsUnchecked() {
        LoanNotFoundException error = new LoanNotFoundException("B9", "L9");

        assertEquals(LoanNotFoundException.class, error.getClass());
        assertInstanceOf(RuntimeException.class, error);
        assertEquals("B9", error.getBookId());
        assertEquals("L9", error.getLoanId());
        assertEquals("Không có khoản mượn đang mở cho sách: B9; mã khoản mượn: L9",
                error.getMessage());
    }

    @Test
    void unknownLoanIdPreservesTheBookOnlyMessage() {
        LoanNotFoundException error = new LoanNotFoundException("B9", null);

        assertEquals("B9", error.getBookId());
        assertNull(error.getLoanId());
        assertEquals("Không có khoản mượn đang mở cho sách: B9", error.getMessage());
    }
}

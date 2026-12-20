package month2_oop_errors.week6.wednesday;

import month2_oop_errors.week6.tuesday.FeePolicy;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LibraryFeeServiceTest {
    @ParameterizedTest(name = "{0}: phí 5 ngày trễ = {2}")
    @MethodSource("policies")
    void calculatesLateFeesWithEitherPolicy(String name, FeePolicy policy, int expectedFee) {
        LibraryFeeService service = new LibraryFeeService(policy);

        assertEquals(expectedFee, service.calculateLateFee(5));
        assertEquals(0, service.calculateLateFee(0));
        assertThrows(IllegalArgumentException.class, () -> service.calculateLateFee(-1));
        assertThrows(ArithmeticException.class, () -> service.calculateLateFee(Integer.MAX_VALUE));
    }

    static Stream<Arguments> policies() {
        return Stream.of(
                Arguments.of("StandardFeePolicy", new StandardFeePolicy(), 10),
                Arguments.of("GraceFeePolicy", new GraceFeePolicy(), 4)
        );
    }
}

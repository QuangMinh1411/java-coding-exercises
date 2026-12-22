package month2_oop_errors.week6.review;

import month2_oop_errors.week6.monday.ConsoleSender;
import month2_oop_errors.week6.monday.RecordingSender;
import month2_oop_errors.week6.review.A1.LibraryService;
import month2_oop_errors.week6.tuesday.ChildrenFeePolicy;
import month2_oop_errors.week6.tuesday.FeePolicy;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("A1: ghép notification sender và chính sách phí qua DI")
class LibraryServiceTest {
    private RecordingSender recording;

    @BeforeEach
    void setUp() {
        recording = new RecordingSender();
    }

    @ParameterizedTest(name = "{0}, daysLate={1}, fee={2}")
    @MethodSource("feeCases")
    void calculatesWithoutSendingThenNotifiesOnce(FeePolicy policy, int daysLate, int expected) {
        LibraryService service = new LibraryService(recording, policy);
        assertEquals(expected, service.calculateLateFee(daysLate));
        assertTrue(recording.getMessages().isEmpty());
        assertEquals(expected, service.notifyLateFee(daysLate));
        assertEquals(List.of("Phí trả muộn: " + expected + " đơn vị"), recording.getMessages());
    }

    static Stream<Arguments> feeCases() {
        return Stream.of(
                Arguments.of(new StandardFeePolicy(), 0, 0),
                Arguments.of(new StandardFeePolicy(), 5, 10),
                Arguments.of(new StandardFeePolicy(), 1_073_741_823, 2_147_483_646),
                Arguments.of(new GraceFeePolicy(), 0, 0),
                Arguments.of(new GraceFeePolicy(), 3, 0),
                Arguments.of(new GraceFeePolicy(), 4, 2),
                Arguments.of(new GraceFeePolicy(), 5, 4),
                Arguments.of(new GraceFeePolicy(), 1_073_741_826, 2_147_483_646),
                Arguments.of(new ChildrenFeePolicy(), 0, 0),
                Arguments.of(new ChildrenFeePolicy(), 5, 0),
                Arguments.of(new ChildrenFeePolicy(), Integer.MAX_VALUE, 0));
    }

    @ParameterizedTest
    @MethodSource("policies")
    void negativeDaysNeverSend(FeePolicy policy) {
        LibraryService service = new LibraryService(recording, policy);
        assertThrows(IllegalArgumentException.class, () -> service.notifyLateFee(-1));
        assertTrue(recording.getMessages().isEmpty());
    }

    static Stream<FeePolicy> policies() {
        return Stream.of(new StandardFeePolicy(), new GraceFeePolicy(), new ChildrenFeePolicy());
    }

    @Test
    void overflowNeverSends() {
        assertThrows(ArithmeticException.class, () ->
                new LibraryService(recording, new StandardFeePolicy()).notifyLateFee(1_073_741_824));
        assertThrows(ArithmeticException.class, () ->
                new LibraryService(recording, new GraceFeePolicy()).notifyLateFee(1_073_741_827));
        assertTrue(recording.getMessages().isEmpty());
    }

    @Test
    @DisplayName("Mở rộng sender: giữ thứ tự, nội dung trùng và snapshot bất biến")
    void recordsEveryCallAndKeepsSnapshotsIndependent() {
        LibraryService service = new LibraryService(recording, new StandardFeePolicy());
        service.notifyMembers("Sách mới");
        List<String> snapshot = recording.getMessages();
        service.notifyMembers("Nhắc trả sách");
        service.notifyMembers("Sách mới");
        service.notifyMembers("");
        assertEquals(List.of("Sách mới", "Nhắc trả sách", "Sách mới", ""), recording.getMessages());
        assertEquals(List.of("Sách mới"), snapshot);
        assertThrows(UnsupportedOperationException.class, () -> snapshot.add("Sửa"));
    }

    @Test
    void consoleCanReplaceRecordingWithoutChangingService() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream console = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(console);
            new LibraryService(new ConsoleSender(), new GraceFeePolicy()).notifyLateFee(5);
        } finally {
            System.setOut(original);
        }
        assertEquals("Phí trả muộn: 4 đơn vị" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }

    @Test
    void calculatesAndSendsExactlyOnceUsingInjectedDependencies() {
        int[] calls = {0, 0};
        LibraryService service = new LibraryService(message -> {
            calls[1]++;
            assertEquals("Phí trả muộn: 6 đơn vị", message);
        }, days -> {
            calls[0]++;
            assertEquals(3, days);
            return 6;
        });
        assertEquals(6, service.notifyLateFee(3));
        assertArrayEquals(new int[]{1, 1}, calls);
    }

    @Test
    void propagatesSenderFailureWithoutRetry() {
        IllegalStateException failure = new IllegalStateException("Kênh gửi lỗi");
        LibraryService service = new LibraryService(message -> {
            recording.send(message);
            throw failure;
        }, new StandardFeePolicy());
        assertSame(failure, assertThrows(IllegalStateException.class, () -> service.notifyLateFee(5)));
        assertEquals(List.of("Phí trả muộn: 10 đơn vị"), recording.getMessages());
    }

    @Test
    void rejectsNullDependenciesAndMessage() {
        assertThrows(NullPointerException.class, () -> new LibraryService(null, new StandardFeePolicy()));
        assertThrows(NullPointerException.class, () -> new LibraryService(recording, null));
        LibraryService service = new LibraryService(recording, new StandardFeePolicy());
        assertThrows(NullPointerException.class, () -> service.notifyMembers(null));
        assertTrue(recording.getMessages().isEmpty());
    }
}

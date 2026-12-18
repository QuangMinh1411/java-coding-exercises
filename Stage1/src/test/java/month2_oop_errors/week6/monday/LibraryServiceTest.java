package month2_oop_errors.week6.monday;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LibraryServiceTest {
    @Test
    void sendsExactlyOnceUsingFakeNotificationSender() {
        FakeNotificationSender sender = new FakeNotificationSender();
        LibraryService service = new LibraryService(sender);
        assertEquals(0, sender.getCallCount());

        service.notifyMembers("Thư viện có sách mới.");

        assertEquals(1, sender.getCallCount());
        assertEquals("Thư viện có sách mới.", sender.getLastMessage());
    }

    @Test
    void recordsExactlyOneMessageForOneNotification() {
        RecordingSender sender = new RecordingSender();
        LibraryService service = new LibraryService(sender);
        assertTrue(sender.getMessages().isEmpty());

        service.notifyMembers("Thư viện có sách mới.");

        assertEquals(List.of("Thư viện có sách mới."), sender.getMessages());
    }

    @Test
    void recordsEveryCallInOrderIncludingDuplicates() {
        RecordingSender sender = new RecordingSender();
        LibraryService service = new LibraryService(sender);

        service.notifyMembers("Sách mới");
        service.notifyMembers("Nhắc trả sách");
        service.notifyMembers("Sách mới");

        assertEquals(List.of("Sách mới", "Nhắc trả sách", "Sách mới"), sender.getMessages());
    }

    @Test
    void canUseConsoleSenderWithTheSameServiceLogic() {
        String message = "Thư viện có sách mới.";
        RecordingSender recording = new RecordingSender();
        new LibraryService(recording).notifyMembers(message);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try (PrintStream console = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(console);
            new LibraryService(new ConsoleSender()).notifyMembers(message);
        } finally {
            System.setOut(originalOut);
        }

        assertEquals(recording.getMessages().getFirst() + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }

    @Test
    void recordedMessagesCannotBeChangedThroughASnapshot() {
        RecordingSender sender = new RecordingSender();
        sender.send("Thông báo đầu");
        List<String> snapshot = sender.getMessages();

        assertThrows(UnsupportedOperationException.class, () -> snapshot.add("Giả mạo"));
        sender.send("Thông báo sau");

        assertEquals(List.of("Thông báo đầu"), snapshot);
        assertEquals(List.of("Thông báo đầu", "Thông báo sau"), sender.getMessages());
    }

    @Test
    void rejectsAMissingSenderAtConstruction() {
        assertThrows(NullPointerException.class, () -> new LibraryService(null));
    }
}

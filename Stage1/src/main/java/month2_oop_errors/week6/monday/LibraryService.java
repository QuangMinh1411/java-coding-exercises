package month2_oop_errors.week6.monday;

import java.util.Objects;

public class LibraryService {
    private final Sender sender;

    public LibraryService(Sender sender) {
        this.sender = Objects.requireNonNull(sender, "sender không được null");
    }

    public void notifyMembers(String message) {
        sender.send(message);
    }
}

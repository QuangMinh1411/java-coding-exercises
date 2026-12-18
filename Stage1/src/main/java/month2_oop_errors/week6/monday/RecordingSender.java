package month2_oop_errors.week6.monday;

import java.util.ArrayList;
import java.util.List;

/** Lưu mỗi lời gọi send trong bộ nhớ để kiểm tra số lần gọi và nội dung. */
public class RecordingSender implements Sender {
    private final List<String> messages = new ArrayList<>();

    @Override
    public void send(String message) {
        messages.add(message);
    }

    /** Bản sao chỉ đọc, theo đúng thứ tự gọi send (kể cả thông báo trùng). */
    public List<String> getMessages() {
        return java.util.Collections.unmodifiableList(new ArrayList<>(messages));
    }
}

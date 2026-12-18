package month2_oop_errors.week6.monday;

/** Fake chỉ đếm lời gọi trong test, không gửi mạng thật. */
final class FakeNotificationSender implements Sender {
    private int callCount;
    private String lastMessage;

    @Override
    public void send(String message) {
        callCount++;
        lastMessage = message;
    }

    int getCallCount() {
        return callCount;
    }

    String getLastMessage() {
        return lastMessage;
    }
}

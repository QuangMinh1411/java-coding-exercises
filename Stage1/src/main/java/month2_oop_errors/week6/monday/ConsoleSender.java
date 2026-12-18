package month2_oop_errors.week6.monday;

/** Chỉ in ra console, không gửi qua mạng. */
public class ConsoleSender implements Sender {
    @Override
    public void send(String message) {
        System.out.println(message);
    }
}

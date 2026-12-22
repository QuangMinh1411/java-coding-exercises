package month2_oop_errors.week6.review.A1;

import month2_oop_errors.week6.monday.Sender;
import month2_oop_errors.week6.tuesday.FeePolicy;

import java.util.Objects;

/** Ghép gửi thông báo và tính phí bằng constructor dependency injection. */
public final class LibraryService {
    private final Sender sender;
    private final FeePolicy feePolicy;

    /**
     * @param sender nơi nhận thông báo; service không tự chọn kênh gửi
     * @param feePolicy chính sách tính phí cho mọi lời gọi trên service này
     * @throws NullPointerException nếu một dependency là null
     */
    public LibraryService(Sender sender, FeePolicy feePolicy) {
        this.sender = Objects.requireNonNull(sender, "sender không được null");
        this.feePolicy = Objects.requireNonNull(feePolicy, "feePolicy không được null");
    }

    /**
     * Tính phí theo đơn vị nguyên, không gửi thông báo và không lưu trạng thái.
     *
     * @param daysLate số ngày trễ, phải không âm
     * @return phí không âm theo policy được tiêm vào
     * @throws IllegalArgumentException nếu daysLate âm
     * @throws ArithmeticException nếu phí vượt miền int
     */
    public int calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Số ngày trễ không được âm.");
        }
        return feePolicy.calculateFee(daysLate);
    }

    /**
     * Gọi sender đúng một lần với nguyên văn message (cho phép rỗng và trùng).
     * Không retry; ngoại lệ từ sender được truyền nguyên về bên gọi.
     *
     * @throws NullPointerException nếu message là null, trước khi gọi sender
     */
    public void notifyMembers(String message) {
        sender.send(Objects.requireNonNull(message, "message không được null"));
    }

    /**
     * Tính phí một lần rồi gửi đúng một thông báo "Phí trả muộn: N đơn vị",
     * kể cả khi phí bằng 0. Nếu tính phí thất bại thì không gọi sender.
     * Nếu gửi thất bại, truyền nguyên ngoại lệ và không retry; không bảo đảm
     * kênh gửi chưa tạo tác dụng phụ trước khi ném lỗi.
     *
     * @return phí đã tính, chỉ khi gửi hoàn tất bình thường
     * @throws IllegalArgumentException nếu daysLate âm
     * @throws ArithmeticException nếu phí vượt miền int
     */
    public int notifyLateFee(int daysLate) {
        int fee = calculateLateFee(daysLate);
        notifyMembers("Phí trả muộn: " + fee + " đơn vị");
        return fee;
    }
}

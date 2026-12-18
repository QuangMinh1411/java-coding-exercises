package month2_oop_errors.week5.monday.Lab;

import java.util.Date;

/** Trạng thái và hành vi của một thiết bị, độc lập với menu console. */
public final class Equipment {
    private static int createdCount;

    private final String id;
    private final String name;
    private boolean borrowed;
    private LoanReceipt latestReceipt;

    public Equipment(String id, String name) {
        this.id = requireText(id, "Mã thiết bị");
        this.name = requireText(name, "Tên thiết bị");
        // Chỉ tăng sau khi mọi dữ liệu đã hợp lệ và đối tượng được tạo thành công.
        createdCount++;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public LoanReceipt getLatestReceipt() {
        return latestReceipt;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public LoanReceipt borrow(String borrowerId, Date borrowedAt) {
        if (borrowed) {
            throw new IllegalStateException("Thiết bị " + id + " đang được mượn.");
        }
        // Tạo biên nhận trước: nếu dữ liệu sai, trạng thái cũ vẫn được giữ.
        LoanReceipt receipt = new LoanReceipt(id, borrowerId, borrowedAt);
        latestReceipt = receipt;
        borrowed = true;
        return receipt;
    }

    public void returnItem() {
        if (!borrowed) {
            throw new IllegalStateException("Thiết bị " + id + " chưa được mượn.");
        }
        borrowed = false;
        // Giữ latestReceipt để vẫn tra cứu được sau khi trả.
    }

    private static String requireText(String value, String field) {
        String text = value == null ? "" : value.trim();
        if (text.isBlank()) {
            throw new IllegalArgumentException(field + " không được để trống.");
        }
        return text;
    }
}

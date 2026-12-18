package month2_oop_errors.week5.monday.Lab;

import java.util.Date;

/** Biên nhận bất biến: không để mã gọi bên ngoài sửa Date được lưu bên trong. */
public final class LoanReceipt {
    private final String equipmentId;
    private final String borrowerId;
    private final Date borrowedAt;

    public LoanReceipt(String equipmentId, String borrowerId, Date borrowedAt) {
        this.equipmentId = requireText(equipmentId, "Mã thiết bị");
        this.borrowerId = requireText(borrowerId, "Mã người mượn");
        if (borrowedAt == null) {
            throw new IllegalArgumentException("Thời điểm mượn không được null.");
        }
        // Sao chép đầu vào, vì Date là đối tượng có thể sửa đổi.
        this.borrowedAt = new Date(borrowedAt.getTime());
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getBorrowerId() {
        return borrowerId;
    }

    public Date getBorrowedAt() {
        // Mỗi lần đọc trả một bản sao; không trả tham chiếu Date nội bộ.
        return new Date(borrowedAt.getTime());
    }

    private static String requireText(String value, String field) {
        String text = value == null ? "" : value.trim();
        if (text.isBlank()) {
            throw new IllegalArgumentException(field + " không được để trống.");
        }
        return text;
    }
}

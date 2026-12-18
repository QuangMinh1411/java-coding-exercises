package month2_oop_errors.week5.monday.Lab;

import java.util.Date;

/** Kho dùng mảng cố định; chỉ các ô từ 0 đến size - 1 chứa thiết bị. */
public final class LabInventory {
    private final Equipment[] items;
    private int size;

    public LabInventory() {
        this(10);
    }

    public LabInventory(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Sức chứa phải là số nguyên dương.");
        }
        // Lúc này chỉ có mảng; mọi ô đều null, chưa tạo Equipment nào.
        items = new Equipment[capacity];
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return items.length;
    }

    public Equipment getEquipmentAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Chỉ số phải nằm trong phần mảng đã dùng.");
        }
        return items[index];
    }

    public Equipment addEquipment(String id, String name) {
        if (findById(id) != null) {
            throw new IllegalArgumentException("Mã thiết bị đã tồn tại: " + id.trim());
        }
        if (size == items.length) {
            throw new IllegalStateException("Kho đã đầy.");
        }
        // Không tạo Equipment trước khi kiểm tra mã trùng và sức chứa.
        Equipment equipment = new Equipment(id, name);
        items[size] = equipment;
        size++;
        return equipment;
    }

    /** Trả null nếu mã hợp lệ nhưng chưa có trong kho; có phân biệt hoa/thường. */
    public Equipment findById(String id) {
        if (id == null || id.trim().isBlank()) {
            throw new IllegalArgumentException("Mã thiết bị không được để trống.");
        }
        String normalizedId = id.trim();
        for (int i = 0; i < size; i++) {
            if (items[i].getId().equals(normalizedId)) {
                return items[i];
            }
        }
        return null;
    }

    public LoanReceipt borrow(String equipmentId, String borrowerId, Date borrowedAt) {
        return requireEquipment(equipmentId).borrow(borrowerId, borrowedAt);
    }

    public void returnItem(String equipmentId) {
        requireEquipment(equipmentId).returnItem();
    }

    /** Trả null khi thiết bị tồn tại nhưng chưa từng được mượn. */
    public LoanReceipt getLatestReceipt(String equipmentId) {
        return requireEquipment(equipmentId).getLatestReceipt();
    }

    private Equipment requireEquipment(String id) {
        Equipment equipment = findById(id);
        if (equipment == null) {
            throw new IllegalArgumentException("Không tìm thấy thiết bị: " + id.trim());
        }
        return equipment;
    }
}

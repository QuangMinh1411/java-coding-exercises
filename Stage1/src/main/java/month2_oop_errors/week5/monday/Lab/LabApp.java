package month2_oop_errors.week5.monday.Lab;

import java.util.Date;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Chạy main để thao tác với kho trong bộ nhớ; dữ liệu kết thúc cùng chương trình. */
public final class LabApp {
    private final LabInventory inventory;
    private final Scanner input;

    private LabApp(LabInventory inventory, Scanner input) {
        this.inventory = inventory;
        this.input = input;
    }

    public static void main(String[] args) {
        if (args.length > 1) {
            System.out.println("Cách chạy: LabApp [sức chứa nguyên dương]");
            return;
        }
        LabInventory inventory;
        try {
            inventory = args.length == 0
                    ? new LabInventory()
                    : new LabInventory(Integer.parseInt(args[0]));
        } catch (IllegalArgumentException ex) {
            System.out.println("Sức chứa phải là số nguyên dương, ví dụ: LabApp 2");
            return;
        }
        new LabApp(inventory, new Scanner(System.in)).run();
    }

    private void run() {
        while (true) {
            printMenu();
            if (!input.hasNextLine()) {
                break;
            }
            String choice = input.nextLine().trim();
            if (choice.equals("0")) {
                break;
            }
            try {
                switch (choice) {
                    case "1":
                        addEquipment();
                        break;
                    case "2":
                        borrowEquipment();
                        break;
                    case "3":
                        inventory.returnItem(readLine("Mã thiết bị: "));
                        System.out.println("Trả thiết bị thành công.");
                        break;
                    case "4":
                        showInventory();
                        break;
                    case "5":
                        showLatestReceipt();
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Nhập từ 0 đến 5.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Từ chối: " + ex.getMessage());
            } catch (NoSuchElementException ex) {
                // EOF giữa thao tác: thoát, không thêm hay mượn với dữ liệu thiếu.
                break;
            }
        }
        System.out.println("Kết thúc chương trình.");
    }

    private void printMenu() {
        System.out.println("\n=== QUẢN LÝ MƯỢN THIẾT BỊ PHÒNG LAB ===");
        System.out.println("1. Thêm thiết bị");
        System.out.println("2. Mượn thiết bị");
        System.out.println("3. Trả thiết bị");
        System.out.println("4. Xem trạng thái kho");
        System.out.println("5. Xem biên nhận gần nhất");
        System.out.println("0. Thoát");
        System.out.print("Chọn: ");
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private void addEquipment() {
        String id = readLine("Mã thiết bị: ");
        String name = readLine("Tên thiết bị: ");
        Equipment equipment = inventory.addEquipment(id, name);
        System.out.println("Đã thêm " + equipment.getId() + " - " + equipment.getName());
    }

    private void borrowEquipment() {
        String id = readLine("Mã thiết bị: ");
        String borrowerId = readLine("Mã người mượn: ");
        LoanReceipt receipt = inventory.borrow(id, borrowerId, new Date());
        System.out.println("Mượn thành công: " + receipt.getEquipmentId()
                + " -> " + receipt.getBorrowerId());
    }

    private void showInventory() {
        System.out.println("Số thiết bị trong kho: " + inventory.getSize() + "/" + inventory.getCapacity());
        System.out.println("Số đối tượng Equipment đã tạo: " + Equipment.getCreatedCount());
        if (inventory.getSize() == 0) {
            System.out.println("Kho chưa có thiết bị.");
        }
        for (int i = 0; i < inventory.getSize(); i++) {
            Equipment equipment = inventory.getEquipmentAt(i);
            String status = equipment.isBorrowed() ? "Đang mượn" : "Sẵn sàng";
            System.out.println(equipment.getId() + " | " + equipment.getName() + " | " + status);
        }
    }

    private void showLatestReceipt() {
        LoanReceipt receipt = inventory.getLatestReceipt(readLine("Mã thiết bị: "));
        if (receipt == null) {
            System.out.println("Thiết bị chưa có biên nhận.");
            return;
        }
        System.out.println("Thiết bị: " + receipt.getEquipmentId());
        System.out.println("Người mượn: " + receipt.getBorrowerId());
        System.out.println("Thời điểm mượn: " + receipt.getBorrowedAt());
    }
}

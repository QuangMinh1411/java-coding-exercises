package month2_oop_errors.week5.monday.Lab;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class LabInventoryTest {
    @Test
    void duplicateAndFullInventoryDoNotCreateEquipmentOrChangeStoredItems() {
        int countBefore = Equipment.getCreatedCount();
        LabInventory inventory = new LabInventory(2);
        Equipment camera = inventory.addEquipment("CAM01", "Máy ảnh");
        assertThrows(IllegalArgumentException.class,
                () -> inventory.addEquipment(" CAM01 ", "Máy ảnh khác"));
        Equipment microphone = inventory.addEquipment("MIC01", "Micro");
        assertThrows(IllegalStateException.class,
                () -> inventory.addEquipment("TRI01", "Chân máy"));

        assertAll(
                () -> assertEquals(2, inventory.getSize()),
                () -> assertEquals(countBefore + 2, Equipment.getCreatedCount()),
                () -> assertSame(camera, inventory.getEquipmentAt(0)),
                () -> assertSame(microphone, inventory.getEquipmentAt(1)),
                () -> assertNull(inventory.findById("TRI01"))
        );
    }

    @Test
    void rejectsRepeatedBorrowAndReturnWhileKeepingLatestReceipt() {
        LabInventory inventory = new LabInventory(2);
        Equipment camera = inventory.addEquipment("CAM01", "Máy ảnh");
        assertNull(inventory.getLatestReceipt("CAM01"));
        LoanReceipt receipt = inventory.borrow("CAM01", "SV01", new Date(1_000L));
        assertTrue(camera.isBorrowed());

        assertThrows(IllegalStateException.class,
                () -> inventory.borrow("CAM01", "SV02", new Date(2_000L)));
        assertTrue(camera.isBorrowed());
        assertSame(receipt, inventory.getLatestReceipt("CAM01"));

        inventory.returnItem("CAM01");
        assertFalse(camera.isBorrowed());
        assertThrows(IllegalStateException.class, () -> inventory.returnItem("CAM01"));
        assertFalse(camera.isBorrowed());
        assertSame(receipt, inventory.getLatestReceipt("CAM01"));
        assertAll(
                () -> assertEquals("CAM01", receipt.getEquipmentId()),
                () -> assertEquals("SV01", receipt.getBorrowerId()),
                () -> assertEquals(1_000L, receipt.getBorrowedAt().getTime())
        );
    }

    @Test
    void unknownEquipmentDoesNotChangeInventoryOrOtherEquipment() {
        LabInventory inventory = new LabInventory(2);
        Equipment camera = inventory.addEquipment("CAM01", "Máy ảnh");
        int countBefore = Equipment.getCreatedCount();
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> inventory.borrow("UNKNOWN", "SV01", new Date(1_000L)));

        assertAll(
                () -> assertTrue(error.getMessage().contains("Không tìm thấy")),
                () -> assertEquals(1, inventory.getSize()),
                () -> assertEquals(countBefore, Equipment.getCreatedCount()),
                () -> assertFalse(camera.isBorrowed()),
                () -> assertNull(camera.getLatestReceipt()),
                () -> assertSame(camera, inventory.findById("CAM01"))
        );
    }

    @Test
    void receiptCopiesBothInputAndOutputDates() {
        LabInventory inventory = new LabInventory(2);
        inventory.addEquipment("CAM01", "Máy ảnh");
        Date inputDate = new Date(1_000L);
        LoanReceipt receipt = inventory.borrow("CAM01", "SV01", inputDate);

        inputDate.setTime(2_000L);
        Date outputDate = receipt.getBorrowedAt();
        outputDate.setTime(3_000L);

        assertAll(
                () -> assertEquals(1_000L, receipt.getBorrowedAt().getTime()),
                () -> assertNotSame(inputDate, receipt.getBorrowedAt()),
                () -> assertNotSame(outputDate, receipt.getBorrowedAt())
        );
    }

    @Test
    void invalidInputDoesNotCreateObjectsOrPartiallyChangeState() {
        int countBefore = Equipment.getCreatedCount();
        LabInventory inventory = new LabInventory();
        assertEquals(10, inventory.getCapacity());
        assertThrows(IllegalArgumentException.class, () -> new LabInventory(0));
        assertThrows(IllegalArgumentException.class, () -> new LabInventory(-1));
        for (String invalid : new String[]{null, "", " \t\n"}) {
            assertThrows(IllegalArgumentException.class,
                    () -> inventory.addEquipment(invalid, "Máy ảnh"));
            assertThrows(IllegalArgumentException.class,
                    () -> inventory.addEquipment("CAM01", invalid));
            assertThrows(IllegalArgumentException.class, () -> new Equipment(invalid, "Máy ảnh"));
            assertThrows(IllegalArgumentException.class, () -> new Equipment("CAM01", invalid));
        }
        assertEquals(0, inventory.getSize());
        assertEquals(countBefore, Equipment.getCreatedCount());
        assertNull(inventory.findById("CAM01"));
        assertThrows(IndexOutOfBoundsException.class, () -> inventory.getEquipmentAt(0));

        Equipment camera = inventory.addEquipment(" CAM01 ", " Máy ảnh ");
        assertEquals("CAM01", camera.getId());
        assertEquals("Máy ảnh", camera.getName());
        for (String invalid : new String[]{null, "", " \t\n"}) {
            assertThrows(IllegalArgumentException.class,
                    () -> inventory.borrow("CAM01", invalid, new Date(1_000L)));
        }
        assertThrows(IllegalArgumentException.class, () -> inventory.borrow("CAM01", "SV01", null));
        assertFalse(camera.isBorrowed());
        assertNull(camera.getLatestReceipt());
        assertEquals(countBefore + 1, Equipment.getCreatedCount());
    }

    @Test
    void borrowingAgainReplacesReceiptOnlyAfterSuccessfulValidation() {
        LabInventory inventory = new LabInventory(1);
        Equipment camera = inventory.addEquipment("CAM01", "Máy ảnh");
        LoanReceipt firstReceipt = inventory.borrow("CAM01", "SV01", new Date(1_000L));
        inventory.returnItem("CAM01");

        assertThrows(IllegalArgumentException.class,
                () -> inventory.borrow("CAM01", " ", new Date(2_000L)));
        assertSame(firstReceipt, inventory.getLatestReceipt("CAM01"));
        assertFalse(camera.isBorrowed());

        LoanReceipt secondReceipt = inventory.borrow(" CAM01 ", " SV02 ", new Date(2_000L));
        assertTrue(camera.isBorrowed());
        assertSame(secondReceipt, inventory.getLatestReceipt("CAM01"));
        assertNotSame(firstReceipt, secondReceipt);
        assertEquals("SV02", secondReceipt.getBorrowerId());
        assertEquals(2_000L, secondReceipt.getBorrowedAt().getTime());
        assertEquals("SV01", firstReceipt.getBorrowerId());
        assertEquals(1_000L, firstReceipt.getBorrowedAt().getTime());
    }
}

package month2_oop_errors.week5.review.A1;

/**
 * Kết quả kiểm chứng hợp đồng cho một ca kiểm thử đơn lẻ.
 *
 * <p>Hợp đồng: {@code scenario} không được {@code null} hoặc chỉ chứa khoảng trắng;
 * {@code detail} không được {@code null}; mọi trường được chuẩn hóa cắt khoảng trắng
 * hai đầu đối với {@code scenario}.</p>
 *
 * @param scenario tên kịch bản hoặc ca kiểm tra
 * @param passed {@code true} nếu ca kiểm tra thỏa hợp đồng
 * @param detail thông tin thực nhận hoặc lý do từ chối
 */
public record ContractCheckResult(String scenario, boolean passed, String detail) {
    public ContractCheckResult {
        if (scenario == null || scenario.trim().isBlank()) {
            throw new IllegalArgumentException("Tên kịch bản không được để trống.");
        }
        if (detail == null) {
            throw new IllegalArgumentException("Chi tiết kết quả không được là null.");
        }
        scenario = scenario.trim();
    }

    /** Định dạng một dòng kết quả dễ đọc theo trạng thái PASS/FAIL. */
    public String formatLine() {
        return (passed ? "PASS" : "FAIL") + ": " + scenario + " -> " + detail;
    }
}

package month1_syntax_brainstorm.week1;

import java.util.Random;

public class StartupPitchApp {
    public static void main(String[] args) {
        // 1. Ba tập danh sách từ vựng định hướng công nghệ
        String[] domainList = {
                "Trí tuệ nhân tạo (AI Agent)", "Nền tảng thanh toán vi mô (Micropayments)",
                "Thiết bị đeo y tế thông minh (Wearables)", "Nông nghiệp chính xác (Precision Agriculture)",
                "Hệ thống logistics xe tự hành (Autonomous Fleet)"
        };

        String[] architectureList = {
                "vận hành trên kiến trúc Microservices", "tối ưu hóa bởi công nghệ Serverless",
                "dựa trên cơ chế phản ứng luồng dữ liệu (Reactive Streaming)",
                "đồng thuận thông qua Distributed Ledger", "triển khai trên nền tảng Cloud-Native Container"
        };

        String[] impactList = {
                "nhằm tối ưu hóa năng suất chuỗi cung ứng toàn cầu.",
                "để giải quyết triệt để vấn đề biến đổi khí hậu.",
                "nhằm nâng cao chất lượng chẩn đoán bệnh viện tuyến cơ sở.",
                "để bảo vệ quyền riêng tư dữ liệu người dùng tuyệt đối."
        };

        // 2. Xác định độ dài các danh sách
        int domainLength = domainList.length;
        int archLength = architectureList.length;
        int impactLength = impactList.length;

        // 3. Khởi tạo đối tượng sinh số ngẫu nhiên
        Random random = new Random();

        System.out.println("===============================================================");
        System.out.println("  HỆ THỐNG GỢI Ý & ĐÁNH GIÁ DỰ ÁN KHỞI NGHIỆP CÔNG NGHỆ (PITCH)");
        System.out.println("===============================================================\n");

        int pitchCount = 1;

        // 4. Vòng lặp while sinh ra đúng 5 ý tưởng pitching độc lập
        while (pitchCount <= 5) {
            int randDomain = random.nextInt(domainLength);
            int randArch = random.nextInt(archLength);
            int randImpact = random.nextInt(impactLength);

            // Nối chuỗi bằng toán tử +
            String fullPitch = domainList[randDomain] + " " +
                    architectureList[randArch] + " " +
                    impactList[randImpact];

            System.out.println("Ý tưởng khởi nghiệp #" + pitchCount + ":");
            System.out.println(" -> Slogan: \"" + fullPitch + "\"");

            // 5. Rẽ nhánh điều kiện if/else if/else thẩm định mức độ tiềm năng
            int score = random.nextInt(10) + 1; // Điểm ngẫu nhiên từ 1 đến 10
            if (score >= 8) {
                System.out.println(" -> Đánh giá ban đầu: XẾP LOẠI A - Ý tưởng xuất sắc, đề xuất tài trợ hạt giống!");
            } else if (score >= 5) {
                System.out.println(" -> Đánh giá ban đầu: XẾP LOẠI B - Tiềm năng trung bình, cần thẩm định thị trường.");
            } else {
                System.out.println(" -> Đánh giá ban đầu: XẾP LOẠI C - Rủi ro công nghệ cao, cần nghiên cứu lại mô hình.");
            }

            System.out.println("---------------------------------------------------------------");
            pitchCount = pitchCount + 1; // Cập nhật biến đếm bước lặp
        }

        System.out.println("\n[JVM Status]: Quá trình thực thi hoàn tất. Phương thức main() kết thúc an toàn.");
    }
}

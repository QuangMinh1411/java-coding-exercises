package month1_syntax_brainstorm.week3;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

/**
 * Minh hoạ mini project ở mục 10 trong SIngleArray.md.
 * Nhận điểm từ Program arguments (ví dụ: 7.5 6.0 9.5 5.0 8.0)
 * hoặc nhập số sinh viên và điểm từ bàn phím khi không có đối số.
 * Ví dụ luôn bổ sung hai điểm 8.5, 9.0 rồi tìm điểm 8.5 theo tài liệu.
 */
public class ExamScoreProcessor {
    public static void main(String[] args) {
        double[] scores;

        // 1. Áp dụng Command-Line Arguments (§7.13): Nếu người dùng truyền điểm qua dòng lệnh
        if (args.length > 0) {
            scores = new double[args.length];
            for (int i = 0; i < args.length; i++) {
                scores[i] = Double.parseDouble(args[i]);
            }
            System.out.println("Da nap " + scores.length + " diem tu tham so dong lenh.");
        } else {
            // Nếu không có tham số dòng lệnh, nhập từ bàn phím
            Scanner input = new Scanner(System.in).useLocale(Locale.US);
            System.out.print("Nhap so luong sinh vien: ");
            int n = input.nextInt();
            scores = new double[n];
            System.out.print("Nhap " + n + " dau diem: ");
            for (int i = 0; i < n; i++) {
                scores[i] = input.nextDouble();
            }
        }

        // 2. Áp dụng Varargs (§7.9) và Sao chép mảng (§7.5) để bổ sung điểm thi vớt/phúc khảo
        scores = appendScores(scores, 8.5, 9.0);
        System.out.println("\nDanh sach diem sau khi bo sung (2 diem phuc khao): "
                + Arrays.toString(scores));

        // 3. Phân tích thống kê mảng bằng foreach (§7.2.7 & §7.3)
        analyzeScores(scores);

        // 4. Tạo bản sao mảng trước khi sắp xếp để giữ nguyên dữ liệu gốc (§7.5)
        double[] sortedScores = Arrays.copyOf(scores, scores.length);
        selectionSort(sortedScores); // Áp dụng Selection Sort (§7.11)
        System.out.println("Danh sach diem sau khi sap xep tang dan: "
                + Arrays.toString(sortedScores));

        // 5. Tìm kiếm nhị phân trên mảng đã sắp xếp (§7.10.2)
        double targetScore = 8.5;
        int foundIndex = binarySearch(sortedScores, targetScore);
        if (foundIndex >= 0) {
            System.out.println("Tim thay muc diem " + targetScore
                    + " tai chi so " + foundIndex + " trong mang da sap xep.");
        } else {
            System.out.println("Khong tim thay muc diem " + targetScore);
        }
    }

    /** Bổ sung số lượng điểm tùy ý vào cuối mảng bằng Varargs (§7.9) và Array Copying (§7.5) */
    public static double[] appendScores(double[] original, double... extraScores) {
        double[] extended = new double[original.length + extraScores.length];
        // Sao chép mảng gốc sang mảng mới
        System.arraycopy(original, 0, extended, 0, original.length);
        // Sao chép các điểm bổ sung vào phần đuôi
        for (int i = 0; i < extraScores.length; i++) {
            extended[original.length + i] = extraScores[i];
        }
        return extended;
    }

    /** Phân tích điểm trung bình, cao nhất, thấp nhất và số lượng trên trung bình (§7.3) */
    public static void analyzeScores(double[] list) {
        if (list.length == 0) return;

        double sum = 0;
        double max = list[0];
        double min = list[0];

        for (double val : list) {
            sum += val;
            if (val > max) max = val;
            if (val < min) min = val;
        }

        double avg = sum / list.length;
        int aboveAvgCount = 0;
        for (double val : list) {
            if (val > avg) {
                aboveAvgCount++;
            }
        }

        System.out.printf(Locale.US, "-> Diem cao nhat: %.2f | Thap nhat: %.2f | Trung binh: %.2f%n",
                max, min, avg);
        System.out.println("-> So sinh vien co diem tren trung binh: " + aboveAvgCount);
    }

    /** Thuật toán Selection Sort sắp xếp mảng tăng dần (§7.11, trang 296) */
    public static void selectionSort(double[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            double currentMin = list[i];
            int currentMinIndex = i;

            for (int j = i + 1; j < list.length; j++) {
                if (currentMin > list[j]) {
                    currentMin = list[j];
                    currentMinIndex = j;
                }
            }

            if (currentMinIndex != i) {
                list[currentMinIndex] = list[i];
                list[i] = currentMin;
            }
        }
    }

    /**
      * Binary Search trên mảng đã sắp xếp tăng dần (§7.10.2, trang 294).
      * Trả chỉ số tìm thấy; nếu không thấy, trả -insertionPoint - 1.
      */
    public static int binarySearch(double[] list, double key) {
        int low = 0;
        int high = list.length - 1;

        while (high >= low) {
            int mid = low + (high - low) / 2; // Tránh tràn khi cộng hai chỉ số.
            if (key < list[mid]) {
                high = mid - 1;
            } else if (key == list[mid]) {
                return mid;
            } else {
                low = mid + 1;
            }
        }
        return -low - 1;
    }
}

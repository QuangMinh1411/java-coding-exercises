package month1_syntax_brainstorm.week2.friday;

/** Bản lỗi được giữ lại để tái hiện test thất bại trước khi sửa. */
public class PrimeCheckBeforeFix {
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        // Lỗi cố ý: bỏ qua ước bằng căn bậc hai của số chính phương.
        for (int divisor = 2; divisor < n / divisor; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}

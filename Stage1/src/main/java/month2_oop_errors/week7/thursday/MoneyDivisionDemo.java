package month2_oop_errors.week7.thursday;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Minh họa làm tròn khi chia tiền và đối soát tổng các phần. */
public final class MoneyDivisionDemo {
    private MoneyDivisionDemo() {
    }

    public static void main(String[] args) {
        BigDecimal total = new BigDecimal("10.00");
        BigDecimal people = new BigDecimal("3");
        BigDecimal share = total.divide(people, 2, RoundingMode.HALF_UP);
        BigDecimal roundedTotal = share.multiply(people);
        BigDecimal remainder = total.subtract(roundedTotal);

        System.out.println("10.00 / 3 (scale 2, HALF_UP): " + share.toPlainString());
        System.out.println("Ba phần bằng nhau: " + roundedTotal.toPlainString());
        System.out.println("Còn thiếu: " + remainder.toPlainString());

        // 10 / 3 là số thập phân vô hạn. Làm tròn từng phần thành 3.33
        // nên tổng chỉ là 9.99. Quy ước cộng 0.01 còn dư vào phần cuối.
        BigDecimal lastShare = share.add(remainder);
        BigDecimal reconciledTotal = share.add(share).add(lastShare);
        System.out.println("Phân bổ phần dư vào phần cuối: "
                + share.toPlainString() + " + " + share.toPlainString()
                + " + " + lastShare.toPlainString() + " = " + reconciledTotal.toPlainString());
    }
}

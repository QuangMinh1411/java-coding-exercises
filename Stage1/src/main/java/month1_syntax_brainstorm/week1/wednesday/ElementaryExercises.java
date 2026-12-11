package month1_syntax_brainstorm.week1.wednesday;

/**
 * Minh hoa phep so sanh va re nhanh dieu kien trong bai Elementary Programming.
 */
public class ElementaryExercises {
    private static final int MIN_SCORE = 0;
    private static final int PASS_SCORE = 5;
    private static final int GOOD_SCORE = 8;
    private static final int MAX_SCORE = 10;

    /**
     * Tra ve gia tri lon nhat trong ba so nguyen bat ky, ke ca so am va dong hang.
     * Khong thay doi du lieu ngoai va khong in ra console.
     */
    public static int maxOfThree(int first, int second, int third) {
        return Math.max(first, Math.max(second, third));
    }

    /**
     * Xep loai diem trong khoang tu 0 den 10 (bao gom ca hai dau mut).
     *
     * @throws IllegalArgumentException neu diem nam ngoai khoang hop le
     */
    public static String classifyScore(int score) {
        if (score < MIN_SCORE || score > MAX_SCORE) {
            throw new IllegalArgumentException("Diem phai nam trong khoang 0-10: " + score);
        }

        if (score < PASS_SCORE) {
            return "chưa đạt";
        }
        if (score < GOOD_SCORE) {
            return "đạt";
        }
        return "tốt";
    }

    /**
     * Phan loai tam giac theo ba canh int hop le: deu, can hoac thuong.
     * Tong hai canh nho phai lon hon canh lon nhat; phep cong dung long de tranh tran int.
     *
     * @throws IllegalArgumentException neu canh khong duong hoac khong lap thanh tam giac
     */
    public static String classifyTriangle(int firstSide, int secondSide, int thirdSide) {
        if (firstSide <= 0 || secondSide <= 0 || thirdSide <= 0) {
            throw new IllegalArgumentException("Cac canh phai lon hon 0");
        }

        int longestSide = maxOfThree(firstSide, secondSide, thirdSide);
        long otherSidesSum = (long) firstSide + secondSide + thirdSide - longestSide;
        if (otherSidesSum <= longestSide) {
            throw new IllegalArgumentException("Ba canh khong lap thanh tam giac");
        }

        if (firstSide == secondSide && secondSide == thirdSide) {
            return "đều";
        }
        if (firstSide == secondSide || firstSide == thirdSide || secondSide == thirdSide) {
            return "cân";
        }
        return "thường";
    }

    public static void main(String[] args) {
        runDemo();
    }

    /** Chay cac vi du co dinh va in ket qua; khong nhap du lieu ban phim. */
    public static void runDemo() {
        verifyEquals(9, maxOfThree(2, 9, 9), "max(2, 9, 9)");
        verifyEquals(-2, maxOfThree(-5, -2, -8), "max(-5, -2, -8)");

        verifyEquals("chưa đạt", classifyScore(0), "điểm 0");
        verifyEquals("đạt", classifyScore(5), "điểm 5");
        verifyEquals("tốt", classifyScore(8), "điểm 8");
        verifyEquals("tốt", classifyScore(10), "điểm 10");

        verifyRejected(-1);
        verifyRejected(11);

        verifyEquals("thường", classifyTriangle(3, 4, 5), "tam giac 3, 4, 5");
        verifyEquals("đều", classifyTriangle(3, 3, 3), "tam giac 3, 3, 3");
        verifyEquals("cân", classifyTriangle(5, 5, 8), "tam giac 5, 5, 8");
        verifyTriangleRejected(0, 4, 5);
        verifyTriangleRejected(1, 2, 3);

        System.out.println("Tat ca kiem tra deu dat.");
    }

    private static void verifyEquals(Object expected, Object actual, String caseName) {
        if (!expected.equals(actual)) {
            throw new AssertionError(caseName + ": mong doi " + expected + ", nhan duoc " + actual);
        }
        System.out.println(caseName + " → " + actual);
    }

    private static void verifyRejected(int score) {
        try {
            classifyScore(score);
            throw new AssertionError("Diem " + score + " phai bi tu choi");
        } catch (IllegalArgumentException expected) {
            System.out.println("điểm " + score + " → lỗi: " + expected.getMessage());
        }
    }

    private static void verifyTriangleRejected(int firstSide, int secondSide, int thirdSide) {
        try {
            classifyTriangle(firstSide, secondSide, thirdSide);
            throw new AssertionError("Ba canh phai bi tu choi: "
                    + firstSide + ", " + secondSide + ", " + thirdSide);
        } catch (IllegalArgumentException expected) {
            System.out.println("tam giac " + firstSide + ", " + secondSide + ", " + thirdSide
                    + " → lỗi: " + expected.getMessage());
        }
    }
}

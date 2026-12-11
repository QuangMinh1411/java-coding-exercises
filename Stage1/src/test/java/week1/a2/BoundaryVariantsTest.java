package week1.a2;

import month1_syntax_brainstorm.week1.thursday.FebruaryDays;
import month1_syntax_brainstorm.week1.thursday.LeapYear;
import month1_syntax_brainstorm.week1.wednesday.ElementaryExercises;

/** Kiem tra ca bien va tai hien phan vi du; chay bang main, khong can JUnit. */
public class BoundaryVariantsTest {
    private static int passed;

    public static void main(String[] args) {
        equal("max o vi tri dau", 9, ElementaryExercises.maxOfThree(9, 2, 1));
        equal("max o vi tri giua", 9, ElementaryExercises.maxOfThree(2, 9, 1));
        equal("max o vi tri cuoi", 9, ElementaryExercises.maxOfThree(2, 1, 9));
        equal("max dong hang", 9, ElementaryExercises.maxOfThree(2, 9, 9));
        equal("ba so bang nhau", 0, ElementaryExercises.maxOfThree(0, 0, 0));
        equal("ba so am", -2, ElementaryExercises.maxOfThree(-5, -2, -8));
        equal("bien int", Integer.MAX_VALUE,
                ElementaryExercises.maxOfThree(Integer.MIN_VALUE, 0, Integer.MAX_VALUE));
        equal("ba gia tri MIN_VALUE", Integer.MIN_VALUE,
                ElementaryExercises.maxOfThree(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE));

        for (int score : new int[]{0, 4, 5, 7, 8, 10}) {
            String expected = switch (score) {
                case 0, 4 -> "chưa đạt";
                case 5, 7 -> "đạt";
                default -> "tốt";
            };
            equal("diem " + score, expected, ElementaryExercises.classifyScore(score));
        }
        for (int score : new int[]{-1, 11, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            rejects("diem ngoai mien " + score, () -> ElementaryExercises.classifyScore(score));
        }

        triangle("đều", 3, 3, 3);
        triangle("cân", 5, 5, 8);
        triangle("cân", 5, 8, 5);
        triangle("cân", 8, 5, 5);
        triangle("thường", 3, 4, 5);
        triangle("đều", Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        for (int[] sides : new int[][]{{0, 4, 5}, {4, 0, 5}, {4, 5, 0}, {-1, 4, 5},
                {1, 2, 3}, {3, 1, 2}, {2, 3, 1}, {1, 1, 3}}) {
            rejects("tam giac sai " + sides[0] + "," + sides[1] + "," + sides[2],
                    () -> ElementaryExercises.classifyTriangle(sides[0], sides[1], sides[2]));
        }

        int[] years = {1, 4, 100, 400, 1900, 2000, 2024, 2025, 2100, 2400, Integer.MAX_VALUE};
        boolean[] leap = {false, true, false, true, false, true, true, false, false, true, false};
        for (int i = 0; i < years.length; i++) {
            equal("nam nhuan " + years[i], leap[i], LeapYear.isLeapYear(years[i]));
            equal("ngay thang 2 nam " + years[i], leap[i] ? 29 : 28,
                    FebruaryDays.daysInFebruary(years[i]));
        }
        for (int year : new int[]{0, -1, Integer.MIN_VALUE}) {
            rejects("nam khong duong " + year, () -> LeapYear.isLeapYear(year));
            rejects("thang 2 nam khong duong " + year, () -> FebruaryDays.daysInFebruary(year));
        }

        // Giu rieng cac quy tac sai de tai hien phan vi du, khong dung trong code chinh.
        int wrongMax = Math.max(0, Math.max(-5, Math.max(-2, -8)));
        equal("phan vi du: khoi tao max bang 0 cho ket qua sai", 0, wrongMax);
        equal("phan vi du: ham dung cho ket qua -2", -2, ElementaryExercises.maxOfThree(-5, -2, -8));
        equal("phan vi du: chi xet chia het cho 4 nhan nham 1900", true, 1900 % 4 == 0);
        equal("phan vi du: quy tac dung loai nam 1900", false, LeapYear.isLeapYear(1900));
        System.out.println("Results: " + passed + " passed, 0 failed");
    }

    private static void triangle(String expected, int a, int b, int c) {
        equal("tam giac " + a + "," + b + "," + c, expected,
                ElementaryExercises.classifyTriangle(a, b, c));
    }

    private static void rejects(String name, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            passed++;
            System.out.println("PASS " + name + " -> IllegalArgumentException");
            return;
        }
        throw new AssertionError("FAIL " + name + ": khong tu choi input sai");
    }

    private static void equal(String name, Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("FAIL " + name + ": expected=" + expected + ", actual=" + actual);
        }
        passed++;
        System.out.println("PASS " + name + " -> " + actual);
    }
}

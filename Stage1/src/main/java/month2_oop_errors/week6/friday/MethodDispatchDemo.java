package month2_oop_errors.week6.friday;

import month2_oop_errors.week6.tuesday.FeePolicy;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;

import java.io.PrintStream;

public class MethodDispatchDemo {
    public static void main(String[] args) {
        run(System.out);
    }

    static void run(PrintStream out) {
        String text = "java";
        Object x = text;
        out.println(describe(x));
        out.println(describe(text));

        FeePolicy standard = new StandardFeePolicy();
        FeePolicy grace = new GraceFeePolicy();
        out.println(standard.calculateFee(5));
        out.println(grace.calculateFee(5));

        Child child = new Child();
        Parent parent = child;
        // Gọi qua hai biến cùng trỏ đến một đối tượng để minh họa static method hiding.
        out.println(parent.label());
        out.println(child.label());
    }

    private static String describe(Object value) {
        return "describe(Object)";
    }

    private static String describe(String value) {
        return "describe(String)";
    }

    private static class Parent {
        static String label() {
            return "Parent.label()";
        }
    }

    private static class Child extends Parent {
        static String label() {
            return "Child.label()";
        }
    }
}

package week2.mathmetical_problems;

import month1_syntax_brainstorm.week2.mathmetical_problems.MathProblemsDemo;
import month1_syntax_brainstorm.week2.mathmetical_problems.NumberAnalysisCli;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** Kiểm thử theo bảng dữ liệu; chạy main như các lớp test hiện có, không cần thư viện ngoài. */
public class NumberAnalysisCliTest {
    private record Case(String[] args, int status, String output, String errorContains) {
    }

    public static void main(String[] args) {
        List<Case> cases = List.of(
            ok("Chữ số: [2, 8]\nƯớc thực sự: [1, 2, 4, 7, 14]\n"
                + "Thừa số nguyên tố: [2, 2, 7]\nSố hoàn hảo: true\n", "profile", "28"),
            ok("Chữ số: [2]\nƯớc thực sự: [1]\nThừa số nguyên tố: [2]\n"
                + "Số hoàn hảo: false\n", "profile", "2"),
            ok("[(5,11), (7,13)]\n", "pairs", "10", "6"),
            ok("[(3,5), (5,7)]\n", "pairs", "10", "2"),
            ok("[(3,7), (7,11)]\n", "pairs", "10", "4"),
            ok("[(3,5)]\n", "pairs", "5", "2"),
            ok("[]\n", "pairs", "0", "6"),
            ok("[]\n", "pairs", "2", "2"),
            ok("true\n", "verify", "08159"),
            ok("false\n", "verify", "08158"),
            ok("true\n", "verify", "00"),
            ok("CDXLIV\n", "roman", "encode", "444"),
            ok("444\n", "roman", "decode", "CDXLIV"),
            ok("I\n", "roman", "encode", "1"),
            ok("MMMCMXCIX\n", "roman", "encode", "3999"),
            ok("3999\n", "roman", "decode", "MMMCMXCIX"),
            ok("6\n", "change", "8", "3", "1", "2"),
            ok("13\n", "change", "7", "1", "2", "3"),
            ok("2\n", "change", "1", "1", "4"),
            ok("8\n", "change", "4", "1", "1", "2"),
            ok("0\n", "change", "2"),
            bad("n >= 2", "profile", "1"),
            bad("n >= 2", "profile", "-28"),
            bad("n >= 2", "profile", "0"),
            bad("số nguyên int", "profile", "abc"),
            bad("số nguyên int", "profile", "2147483648"),
            bad("số nguyên int", "change", "1.5"),
            bad("N phải không âm", "pairs", "-1", "2"),
            bad("d phải thuộc", "pairs", "10", "3"),
            bad("ít nhất 2 ký tự", "verify", ""),
            bad("ít nhất 2 ký tự", "verify", "9"),
            bad("ASCII", "verify", "08a59"),
            bad("ASCII", "verify", "０９"),
            bad("1 <= n <= 3999", "roman", "encode", "0"),
            bad("1 <= n <= 3999", "roman", "encode", "4000"),
            bad("La Mã chuẩn", "roman", "decode", "IXD"),
            bad("La Mã chuẩn", "roman", "decode", "IIII"),
            bad("La Mã chuẩn", "roman", "decode", "iv"),
            bad("La Mã chuẩn", "roman", "decode", ""),
            bad("roman encode", "roman", "other", "444"),
            bad("lớn hơn 0", "change", "0"),
            bad("lớn hơn 0", "change", "1", "-2"),
            bad("ít nhất một xu", "change"),
            bad("Cú pháp", "profile"),
            bad("Cú pháp", "pairs", "10"),
            bad("Cú pháp", "verify"),
            bad("Cú pháp", "roman", "encode"),
            bad("Cú pháp", "profile", "28", "extra"),
            bad("Cú pháp", "--help", "extra"),
            bad("Không có lệnh", "unknown")
        );
        for (Case test : cases) {
            checkCommand(test);
        }
        for (String[] helpArgs : new String[][]{ {}, {"--help"}, {"-h"} }) {
            checkCommand(new Case(helpArgs, 0, null, ""));
        }

        // Căn bậc hai chỉ được cộng một lần; tổng ước dùng long khi n lớn.
        var square = NumberAnalysisCli.profile(36);
        require(square.properDivisors().equals(List.of(1, 2, 3, 4, 6, 9, 12, 18)), "Ước của 36");
        require(!square.perfect(), "36 không hoàn hảo");
        require(NumberAnalysisCli.profile(6).perfect(), "6 hoàn hảo");
        require(NumberAnalysisCli.profile(496).perfect(), "496 hoàn hảo");
        require(NumberAnalysisCli.profile(Integer.MAX_VALUE).primeFactors()
            .equals(List.of(Integer.MAX_VALUE)), "Số nguyên tố ở cận int");
        // Kiểm tra vòng kín trên toàn miền La Mã được hỗ trợ.
        for (int n = 1; n <= 3999; n++) {
            require(NumberAnalysisCli.decodeRoman(MathProblemsDemo.toRoman(n)) == n,
                "Vòng kín La Mã: " + n);
        }
        System.out.println("PASS: " + (cases.size() + 3)
            + " ca CLI, các ca profile biên và 3999 phép đổi La Mã vòng kín.");
    }

    private static Case ok(String output, String... args) {
        return new Case(args, 0, output, "");
    }

    private static Case bad(String errorContains, String... args) {
        return new Case(args, 2, "", errorContains);
    }

    private static void checkCommand(Case test) {
        var output = new ByteArrayOutputStream();
        var error = new ByteArrayOutputStream();
        int status;
        try (var out = new PrintStream(output, true, StandardCharsets.UTF_8);
             var err = new PrintStream(error, true, StandardCharsets.UTF_8)) {
            status = NumberAnalysisCli.run(test.args(), out, err);
        }
        String stdout = output.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        String stderr = error.toString(StandardCharsets.UTF_8);
        String command = String.join(" ", test.args());
        require(status == test.status(), command + ": mã trả về " + status);
        if (test.output() == null) {
            require(stdout.contains("profile <n>") && stdout.contains("change <coin>"), "Hướng dẫn");
        } else {
            require(stdout.equals(test.output()), command + ": kết quả " + stdout);
        }
        if (test.status() == 0) {
            require(stderr.isEmpty(), command + ": lỗi ngoài dự kiến " + stderr);
        } else {
            require(stderr.startsWith("Lỗi: ") && stderr.contains(test.errorContains())
                && !stderr.contains("Exception"), command + ": thông báo lỗi " + stderr);
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}

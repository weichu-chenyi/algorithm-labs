import java.math.BigDecimal;
import java.util.Random;

/** 不依赖第三方框架的功能测试与随机差分测试。 */
public final class SparsePolynomialTest {
    private static int checks;

    private static void expect(String expected, SparsePolynomial.Polynomial actual) {
        checks++;
        if (!expected.equals(actual.toString())) {
            throw new AssertionError("预期：" + expected + "；实际：" + actual);
        }
    }

    private static SparsePolynomial.Polynomial polynomial(String... pairs) {
        SparsePolynomial.Polynomial result = new SparsePolynomial.Polynomial();
        for (String pair : pairs) {
            String[] fields = pair.split(" ");
            result.addTerm(new BigDecimal(fields[0]), Integer.parseInt(fields[1]));
        }
        return result;
    }

    // 独立参照：使用稠密数组表示各指数对应的整数系数。
    private static String reference(long[] coefficients) {
        StringBuilder text = new StringBuilder();
        for (int i = coefficients.length - 1; i >= 0; i--) {
            long value = coefficients[i];
            if (value == 0) {
                continue;
            }
            if (text.length() > 0) {
                text.append(value < 0 ? " - " : " + ");
            } else if (value < 0) {
                text.append('-');
            }
            long absolute = Math.abs(value);
            if (i == 0 || absolute != 1) {
                text.append(absolute);
            }
            if (i > 0) {
                text.append('x');
                if (i > 1) {
                    text.append('^').append(i);
                }
            }
        }
        return text.length() == 0 ? "0" : text.toString();
    }

    public static void main(String[] args) {
        SparsePolynomial.Polynomial a = polynomial("5 0", "3 5", "-2 2");
        SparsePolynomial.Polynomial b = polynomial("-5 0", "-3 5", "4 3", "2 2");
        expect("3x^5 - 2x^2 + 5", a);
        expect("-3x^5 + 4x^3 + 2x^2 - 5", b);
        expect("4x^3", a.add(b));
        expect("6x^5 - 4x^3 - 4x^2 + 10", a.subtract(b));
        expect("3x^5 - 2x^2 + 5", a);
        expect("-3x^5 + 4x^3 + 2x^2 - 5", b);
        expect("0", a.subtract(a));
        expect("6x^5 - 4x^2 + 10", a.add(a));
        expect("0", polynomial("0 100", "2 7", "-2 7"));
        expect("-x^2 + x - 1", polynomial("-1 2", "1 1", "-1 0"));
        expect("0.3x", polynomial("0.1 1", "0.2 1"));
        expect("0", polynomial("0.1 1", "0.2 1", "-0.3 1"));
        expect("x^2147483647 + 2", polynomial("1 2147483647", "2 0"));
        SparsePolynomial.Polynomial zero = polynomial();
        expect("3x^5 - 2x^2 + 5", a.add(zero));
        expect("-3x^5 + 2x^2 - 5", zero.subtract(a));
        expect("0", zero.add(zero));
        SparsePolynomial.Polynomial independent = a.add(zero);
        independent.addTerm(new BigDecimal("7"), 1);
        expect("3x^5 - 2x^2 + 5", a);
        independent.destroy();
        independent.destroy();
        expect("0", independent);
        independent.addTerm(new BigDecimal("2"), 3);
        expect("2x^3", independent);
        try {
            a.addTerm(BigDecimal.ONE, -1);
            throw new AssertionError("负指数应被拒绝。");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
        try {
            a.addTerm(null, 1);
            throw new AssertionError("空系数应被拒绝。");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
        try {
            a.add(null);
            throw new AssertionError("空操作数应被拒绝。");
        } catch (IllegalArgumentException expected) {
            checks++;
        }

        Random random = new Random(41739L);
        for (int round = 0; round < 1000; round++) {
            long[] ca = new long[41];
            long[] cb = new long[41];
            SparsePolynomial.Polynomial pa = polynomial();
            SparsePolynomial.Polynomial pb = polynomial();
            for (int term = 0; term < 100; term++) {
                int exponent = random.nextInt(41);
                int coefficient = random.nextInt(21) - 10;
                pa.addTerm(BigDecimal.valueOf(coefficient), exponent);
                ca[exponent] += coefficient;
                exponent = random.nextInt(41);
                coefficient = random.nextInt(21) - 10;
                pb.addTerm(BigDecimal.valueOf(coefficient), exponent);
                cb[exponent] += coefficient;
            }
            long[] sum = new long[41];
            long[] difference = new long[41];
            for (int i = 0; i < 41; i++) {
                sum[i] = ca[i] + cb[i];
                difference[i] = ca[i] - cb[i];
            }
            expect(reference(ca), pa);
            expect(reference(cb), pb);
            expect(reference(sum), pa.add(pb));
            expect(reference(difference), pa.subtract(pb));
            expect(reference(ca), pa);
            expect(reference(cb), pb);
        }
        java.io.PrintWriter output = new java.io.PrintWriter(new java.io.OutputStreamWriter(
                System.out, java.nio.charset.StandardCharsets.UTF_8), true);
        output.println("测试通过：" + checks + " 项断言，含 1000 组随机差分测试。");
    }
}

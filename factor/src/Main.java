import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    // 有理数类（支持分数运算）
    static class Rational {
        long numerator;
        long denominator;

        Rational(long num, long denom) {
            if (denom == 0) throw new IllegalArgumentException("分母不能为0");
            long gcd = gcd(Math.abs(num), Math.abs(denom));
            this.numerator = num / gcd;
            this.denominator = denom / gcd;
            if (this.denominator < 0) { // 确保分母为正
                this.numerator *= -1;
                this.denominator *= -1;
            }
        }

        Rational(long num) {
            this(num, 1);
        }

        // 最大公约数
        private long gcd(long a, long b) {
            return b == 0 ? a : gcd(b, a % b);
        }

        // 加减乘除运算
        Rational add(Rational other) {
            long num = this.numerator * other.denominator + other.numerator * this.denominator;
            long denom = this.denominator * other.denominator;
            return new Rational(num, denom);
        }

        Rational multiply(Rational other) {
            return new Rational(this.numerator * other.numerator, this.denominator * other.denominator);
        }

        Rational negate() {
            return new Rational(-this.numerator, this.denominator);
        }

        @Override
        public String toString() {
            if (denominator == 1) return Long.toString(numerator);
            return numerator + "/" + denominator;
        }
    }

    // 解析二次多项式的系数（支持分数）
    public static Rational[] parseQuadratic(String expression) {
        Rational[] coefficients = new Rational[3];
        // 初始化为0，避免null
        coefficients[0] = new Rational(0);
        coefficients[1] = new Rational(0);
        coefficients[2] = new Rational(0);

        expression = expression.replaceAll("\\s+", "");

        // 增强正则表达式，匹配省略系数（如x^2, -x）
        Pattern pattern = Pattern.compile(
                "([+-]?\\d*/?\\d*)x\\^2|" +    // 匹配ax²（允许分数）
                        "([+-]?\\d*/?\\d*)x|" +       // 匹配bx（允许分数）
                        "([+-]?\\d+/\\d+|\\d+)"       // 匹配常数项
        );

        Matcher matcher = pattern.matcher(expression);

        while (matcher.find()) {
            String term = matcher.group(0);
            if (term.contains("x^2")) {
                String coeff = term.replace("x^2", "");
                coefficients[0] = parseRational(coeff.isEmpty() ? "1" : coeff);
            } else if (term.contains("x")) {
                String coeff = term.replace("x", "");
                coefficients[1] = parseRational(coeff.isEmpty() ? "1" : coeff);
            } else {
                coefficients[2] = parseRational(term);
            }
        }
        return coefficients;
    }


    // 解析分数或整数
    private static Rational parseRational(String str) {
        if (str.isEmpty() || str.equals("+")) return new Rational(1);
        if (str.equals("-")) return new Rational(-1);
        if (str.contains("/")) {
            String[] parts = str.split("/");
            return new Rational(Long.parseLong(parts[0]), Long.parseLong(parts[1]));
        } else {
            return new Rational(Long.parseLong(str));
        }
    }

    // 因式分解（支持复数）
    public static String factorQuadratic(String expression) {
        Rational[] coeffs = parseQuadratic(expression);
        Rational a = coeffs[0], b = coeffs[1], c = coeffs[2];

        // 计算判别式 D = b² - 4ac
        Rational D = b.multiply(b).add(a.multiply(c).multiply(new Rational(-4)));

        // 复数根分解
        String sqrtD = sqrtToString(D);
        Rational realPart = b.negate().multiply(new Rational(1, 2));
        Rational imagPart = new Rational(1, 2).multiply(new Rational(1, a.denominator));

        if (D.numerator == 0) { // 重根
            return String.format("%s*(x %s)^2", a, formatTerm(realPart));
        } else {
            return String.format("%s*(x %s %s%s)",
                    a,
                    formatTerm(realPart.negate()),
                    D.numerator > 0 ? "+ " : "- ",
                    sqrtD
            );
        }
    }

    // 将平方根部分转换为字符串（支持复数）
    private static String sqrtToString(Rational D) {
        if (D.numerator >= 0) {
            Rational sqrtD = sqrtRational(D);
            return (sqrtD.denominator == 1) ?
                    Long.toString(sqrtD.numerator) :
                    String.format("sqrt(%s)", D);
        } else {
            Rational absD = new Rational(-D.numerator, D.denominator);
            Rational sqrtAbsD = sqrtRational(absD);
            String sqrtStr = (sqrtAbsD.denominator == 1) ?
                    Long.toString(sqrtAbsD.numerator) :
                    String.format("sqrt(%s)", absD);
            return sqrtStr + "i";
        }
    }

    // 计算平方根（近似为有理数）
    private static Rational sqrtRational(Rational r) {
        double value = Math.sqrt(r.numerator / (double) r.denominator);
        return new Rational(Math.round(value * 1000), 1000); // 保留3位小数
    }

    // 格式化项（如 3/4 → + 3/4）
    private static String formatTerm(Rational r) {
        if (r.numerator == 0) return "";
        String sign = r.numerator > 0 ? "+ " : "- ";
        return sign + (r.numerator < 0 ? r.negate() : r);
    }

    public static void main(String[] args) {
        String[] testCases = {
                "x^2+5x+6",
                "1/2x^2 + 3/4x + 5/6",
                "x^2+4",       // 复数分解
                "x^2-2x+5",    // 复数分解
                ""
                "3x^2+6x+3"    // 重根
        };

        for (String expr : testCases) {
            System.out.println(expr + " -> " + factorQuadratic(expr));
        }
    }
}

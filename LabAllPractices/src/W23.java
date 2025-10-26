import java.math.BigDecimal;

public class W23 {
    public static void main(String[] args) {
        BigDecimal precise = new BigDecimal("0.1");//使用字符串构造，否则接下来的计算继承原数字的误差。（很重要！0）
        System.out.println(precise);
        System.out.println(precise.multiply(new BigDecimal("100")));
        /////////////////////////////////////////

        BigDecimal num1 = new BigDecimal("10.5");
        BigDecimal num2 = new BigDecimal("5.2");

        // 1. 加法：.add(BigDecimal augend)
        BigDecimal sum = num1.add(num2); // sum = num1 + num2
        System.out.println("//.add(BigDecimal augend) 是加法: " + sum); // 输出 15.7

        // 2. 减法：.subtract(BigDecimal subtrahend)
        BigDecimal difference = num1.subtract(num2); // difference = num1 - num2
        System.out.println("//.subtract(BigDecimal subtrahend) 是减法: " + difference); // 输出 5.3

        // 3. 乘法：.multiply(BigDecimal multiplicand)
        BigDecimal product = num1.multiply(num2); // product = num1 * num2
        System.out.println("//.multiply(BigDecimal multiplicand) 是乘法: " + product); // 输出 54.60

        // 4. 除法 (基本除法，可能抛出异常)：.divide(BigDecimal divisor)
        BigDecimal num3 = new BigDecimal("10");
        BigDecimal num4 = new BigDecimal("2");
        BigDecimal quotientBasic = num3.divide(num4); // quotientBasic = num3 / num4 (整数除法，如果结果是无限循环小数会报错)
        System.out.println("//.divide(BigDecimal divisor) 是除法 (基本): " + quotientBasic); // 输出 5

        // 6. 整除：.divideToIntegralValue(BigDecimal divisor)
        BigDecimal num7 = new BigDecimal("10.5");
        BigDecimal num8 = new BigDecimal("3");
        BigDecimal integerQuotient = num7.divideToIntegralValue(num8); // integerQuotient = num7 / num8 的整数部分
        System.out.println("//.divideToIntegralValue(BigDecimal divisor) 是整除: " + integerQuotient); // 输出 3

        // 7. 求余数 (取模)：.remainder(BigDecimal divisor)
        BigDecimal remainder = num7.remainder(num8); // remainder = num7 % num8
        System.out.println("//.remainder(BigDecimal divisor) 是求余数 (取模): " + remainder); // 输出 1.5

        // 8. 求幂：.pow(int n)
        BigDecimal power = num2.pow(3); // power = num2 的 3 次方
        System.out.println("//.pow(int n) 是求幂: " + power); // 输出 140.608

        // 9. 取负数：.negate()
        BigDecimal negativeNum = num1.negate(); // negativeNum = -num1
        System.out.println("//.negate() 是取负数: " + negativeNum); // 输出 -10.5

        // 10. 求绝对值：.abs()
        BigDecimal num9 = new BigDecimal("-7.8");
        BigDecimal absoluteNum = num9.abs(); // absoluteNum = |num9|
        System.out.println("//.abs() 是求绝对值: " + absoluteNum); // 输出 7.8

    }
}

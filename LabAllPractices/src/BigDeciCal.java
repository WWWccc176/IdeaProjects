import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * ===================== BigDecimal 核心运算方法 =====================
 *
 * // 1. 初始化 (推荐使用字符串构造器避免精度丢失)
 * BigDecimal a = new BigDecimal("10.5");       // 推荐
 * BigDecimal b = BigDecimal.valueOf(3.14);   // 注意：可能隐含精度问题
 *
 * // 2. 算术运算
 * BigDecimal add(BigDecimal augend)          // 加法
 * BigDecimal subtract(BigDecimal subtrahend) // 减法
 * BigDecimal multiply(BigDecimal multiplicand) // 乘法
 * BigDecimal divide(BigDecimal divisor)      // 除法（必须指定舍入模式）
 * BigDecimal remainder(BigDecimal divisor)   // 取余
 * BigDecimal pow(int exponent)               // 幂运算
 * BigDecimal abs()                           // 绝对值
 *
 * // 示例：
 * BigDecimal sum = a.add(b);                 // 10.5 + 3.14 = 13.64
 * BigDecimal product = a.multiply(b);        // 10.5 * 3.14 = 32.970
 *
 * // 3. 除法精度控制（必须处理除不尽的情况）
 * divide(BigDecimal divisor, int scale, RoundingMode roundingMode)
 *
 * // 示例（保留2位小数，四舍五入）：
 * BigDecimal quotient = a.divide(b, 2, RoundingMode.HALF_UP); // 10.5 / 3.14 ≈ 3.34
 *
 * // 4. 舍入模式 (RoundingMode 枚举)
 * - ROUND_UP       // 向远离零方向舍入
 * - ROUND_DOWN     // 直接截断
 * - ROUND_HALF_UP  // 四舍五入（常用）
 * - ROUND_CEILING  // 向正无穷方向舍入
 * - ROUND_FLOOR    // 向负无穷方向舍入
 *
 * // 5. 精度调整
 * BigDecimal setScale(int newScale, RoundingMode roundingMode) // 调整小数位数
 *
 * // 示例（保留3位小数）：
 * BigDecimal scaled = a.setScale(3, RoundingMode.HALF_UP); // 10.500
 *
 * // 6. 比较操作
 * int compareTo(BigDecimal val)  // 比较大小（推荐代替equals）
 * boolean equals(Object x)       // 注意：同时比较值和精度
 *
 * // 示例：
 * if (a.compareTo(b) > 0) { ... } // a > b
 *
 * // 7. 数值转换
 * int intValue()                  // 转为int（可能丢失精度）
 * double doubleValue()            // 转为double（慎用，可能丢失精度）
 * long longValueExact()           // 安全转换（数值超限会抛异常）
 *
 * // 8. 工具方法
 * BigDecimal negate()             // 取反
 * BigDecimal stripTrailingZeros() // 去除末尾多余的零
 * BigDecimal movePointRight(int n) // 小数点右移n位
 * BigDecimal movePointLeft(int n)  // 小数点左移n位
 *
 * // 示例（去除末尾零）：
 * BigDecimal num = new BigDecimal("100.5000");
 * num = num.stripTrailingZeros(); // 变为100.5
 *
 * // 9. 精度和标度获取
 * int precision()    // 总有效数字位数（如10.5的精度是3）
 * int scale()        // 小数位数（如10.5的标度是1）
 *
 * ===================== 注意事项 =====================
 * 1. 不要用 double 构造器：new BigDecimal(0.1) 会引入误差，必须用字符串！
 * 2. 除法必须指定舍入模式，否则除不尽时抛 ArithmeticException
 * 3. 比较用 compareTo() 而非 equals()，因为 2.0 ≠ 2.00（精度不同）
 * 4. 财务计算需明确设置精度（如 setScale(2, ROUND_HALF_UP)）
 *
 * ===================== 完整示例 =====================
 * BigDecimal price = new BigDecimal("99.99");
 * BigDecimal quantity = new BigDecimal("3");
 *
 * // 总金额 = 99.99 * 3 = 299.97
 * BigDecimal total = price.multiply(quantity);
 *
 * // 含税价（税率6%，保留2位小数）
 * BigDecimal taxRate = new BigDecimal("0.06");
 * BigDecimal tax = total.multiply(taxRate)
 *                       .setScale(2, RoundingMode.HALF_UP); // 299.97 * 0.06 = 17.9982 → 18.00
 *
 * // 最终金额 = 299.97 + 18.00 = 317.97
 * BigDecimal finalAmount = total.add(tax);
 */


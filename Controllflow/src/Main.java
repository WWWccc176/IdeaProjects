public class Main {
    public static void main(String[] args) {
        // 示例1：后缀与前缀自增/自减
        System.out.println("----- 示例1：后缀与前缀运算符 -----");
        int a = 5;
        int b = a++ * 2;  // a=a++; b=a*2
        System.out.println("a = " + a + ", b = " + b);  // a=6, b=10

        int c = 5;
        int d = ++c * 2;  // 前缀自增：先自增，再使用新值计算
        System.out.println("c = " + c + ", d = " + d);  // c=6, d=12

        // 示例2：乘除与加减的优先级
        System.out.println("\n----- 示例2：乘除与加减优先级 -----");
        int result1 = 10 + 2 * 5;      // 先计算 2*5=10 → 10+10=20
        int result2 = (10 + 2) * 5;    // 括号优先 → 12*5=60
        System.out.println("result1 = " + result1);  // 20
        System.out.println("result2 = " + result2);  // 60

        // 示例3：关系运算符与逻辑运算符
        System.out.println("\n----- 示例3：关系与逻辑运算符 -----");
        int x = 5, y = 10, z = 15;
        boolean condition1 = x < y && y == z;  // (true) && (false) → false
        boolean condition2 = x < y || y == z; // (true) || (false) → true
        System.out.println("condition1 = " + condition1);  // false
        System.out.println("condition2 = " + condition2);  // true

        // 示例4：赋值运算符的右结合性
        System.out.println("\n----- 示例4：赋值运算符右结合性 -----");
        int m, n, p;
        m = n = p = 10;  // 等价于 m = (n = (p = 10))
        System.out.println("m = " + m + ", n = " + n + ", p = " + p);  // 10,10,10

        int q = 5;
        q *= 2 + 3;  // 等价于 q = q * (2+3) → 5*5=25
        System.out.println("q = " + q);  // 25

        // 示例5：混合运算与括号优先级
        System.out.println("\n----- 示例5：混合运算与括号 -----");
        int num1 = 5, num2 = 3, num3 = 2;
        int result3 = num1 + num2 * num3 / num2 % num3;  // 5 + (3*2)/3%2 → 5 + 2%2 → 5+0=5
        int result4 = (num1 + num2) * (num3 / (num2 % num3));  // (8) * (2/1) → 8*2=16
        System.out.println("result3 = " + result3);  // 5
        System.out.println("result4 = " + result4);  // 16

        // 示例6：类型检查与短路逻辑
        System.out.println("\n----- 示例6：instanceof 与短路特性 -----");
        Object obj = "Hello";
        boolean isValid = obj instanceof String && ((String) obj).length() > 3;  // true && true → true
        System.out.println("isValid = " + isValid);  // true

        // 示例7：避免空指针的短路逻辑
        String input = null;
        boolean isSafe = input != null && !input.isEmpty();  // 左侧为 false，右侧不执行
        System.out.println("isSafe = " + isSafe);  // false
    }
}

import java.util.Scanner;

public class AreaOfAPentagon {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);
        // System.out.print(""); // 这行可以删掉

        double r = m.nextDouble();

        // 1. 严格使用题目给出的原始、分步计算公式
        double s = 2 * r * Math.sin(Math.PI / 5);
        double area = (5 * Math.pow(s, 2)) / (4 * Math.tan(Math.PI / 5));

        // 2. 使用能满足最长预期结果的精度来格式化输出
        //    (对于 Input 1.0，预期是15位小数)
        //    并且，在格式化字符串的末尾加上 %n (换行符)，这是一个好习惯
        System.out.println("Area = "+ area);
    }
}
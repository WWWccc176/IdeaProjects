public class W322 {
    public static void main(String[] args) {
        System.out.println("The answer is: " + getTriangularNumber(17));
    }

    public static long getTriangularNumber(int n) {//使用long数据类型防止大数溢出
        if (n <= 0) {
            return 0;
        }
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
            System.out.println(sum);
        }
        return sum;
    }
}

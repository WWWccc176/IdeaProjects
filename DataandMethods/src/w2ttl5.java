public class w2ttl5 {
    public static void main(String[] args) {
        showStatistics(1, 15, 5); // 使用示例测试数据
    }
    public static void showStatistics(int a, int b, int c) {
        int min = Math.min(Math.min(a, b), c);
        int max = Math.max(Math.max(a, b), c);
        int median = a + b + c - min - max;
        double mean = (a + b + c) / 3.0;
        System.out.println("min = " + min);
        System.out.println("max = " + max);
        System.out.println("median = " + median);
        System.out.println("mean = " + mean);
    }

}

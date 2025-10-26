public class w3lab {
    public static void main(String[] args) {
        System.out.println(trangular(234));
    }

    public static double trangular(int n) {
        double sum = 0;
        double d = 1;
        for (int i = 1; i <= n; i++) {
            sum += i * d;
        }
        return sum;
    }
}

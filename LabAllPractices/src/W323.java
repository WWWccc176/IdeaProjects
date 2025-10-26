public class W323 {
    public static void main(String[] args) {
        System.out.println(properFactorSum(9987));
        System.out.println(properFactorSum(6));
    }

    public static int properFactorSum(int n) {
        if (n <= 1) {
            return 0;
        }
        int sum = 0;
        for (int j = 1; j < n; j++) {
            if (n % j == 0) {
                sum += j;
            }
        }
        return sum;
    }
}

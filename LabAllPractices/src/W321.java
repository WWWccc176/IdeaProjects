public class W321 {
    public static void main(String[] args) {
        System.out.println("The answer is: " + getTriangularNumber(17));
    }

    public static int getTriangularNumber(int n) {
        if (n <= 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
            System.out.println(sum);
        }
        return sum;
    }
}

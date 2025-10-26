public class bo {
    public static void main(String[] args) {
        System.out.println("The triangle exists is " + isValidTriangle(1, 4, 5) + ".");
    }

    public static boolean isValidTriangle(int a, int b, int c) {
        return (a + b > c && a + c > b && b + c > a);
    }
}

public class w2ttl1 {
    public static void main(String[] args) {
        showMeans(0.5, 1.3, 1.2);
    }

    public static void showMeans(double num1, double num2, double num3) {
        double arithmeticMean = calar(num1, num2, num3);
        double geometricMean = calgr(num1, num2, num3);
        System.out.println(
                "AR(" + num1 + ", " + num2 + ", " + num3 + ") = " + arithmeticMean +
                        "\nGR(" + num1 + ", " + num2 + ", " + num3 + ") = " + geometricMean
        );
    }

    public static double calar(double num1, double num2, double num3) {
        return (num1 + num2 + num3) / 3;
    }

    public static double calgr(double num1, double num2, double num3) {
        return Math.cbrt(num1 * num2 * num3);
    }
}

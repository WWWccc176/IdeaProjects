public class Main {
    public static void main(String[] args) {
        System.out.println(hailstoneSequenceLength(3));
    }
    public static int hailstoneSequenceLength(int n) {
        int times = 1;          // Include initial value
        long num = n;       // Prevent overflow

        while (num != 1) {  // Loop until 1
            if (num % 2 == 0) {
                num = num / 2;    // Even case
            } else {
                num = 3 * num + 1; // Odd case
            }
            times++;             // Increment counter
        }
        return times;            // Total steps
    }
}
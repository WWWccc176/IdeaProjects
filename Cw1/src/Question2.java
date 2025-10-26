public class Question2 {
    public static void main(String[] args) {
        System.out.println(hailstoneSequenceLength(23456));
    }

    public static int hailstoneSequenceLength(int n) {
        int times = 1;
        long num = n;
        if (n <= 0) {
            throw new IllegalArgumentException("Input must be a positive integer");
        }

        //control flow part
        while (num != 1) {

            //even number
            if (num % 2 == 0) {
                num = num / 2;

            }
            //odd number
            else {
                num = 3 * num + 1;
            }
            times++;
        }
        return times;
    }
}
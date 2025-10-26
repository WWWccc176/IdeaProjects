public class Ttl51 {
    public static void main(String[] args) {
        int[] input = {4, 9, 7};
        System.out.println(isAverageInRange(input, 5, 10));
    }

    public static boolean isAverageInRange(int[] input, int lower, int upper) {
        if (input.length == 0) {
            return false;
        }

        long sum = 0;
        for (int num : input) {
            sum += num;
        }

        double average = (double) sum / input.length;
        return average >= lower && average <= upper;
    }
}

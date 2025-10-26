public class Ttl53 {
    public static void main(String[] args) {
        int[] input1 = {1, 2, 3, 5, 5};
        int[] input2 = {1, 2, 4, 4, 5};
        System.out.println(haveEqualSums(input1, input2));
    }
    public static boolean haveEqualSums(int[] input1, int[] input2) {
        long sum1 = 0;
        long sum2 = 0;

        for (int num :input1) {
            sum1+=num;
        }
        for (int num :input2) {
            sum2+=num;
        }
        return sum1==sum2;
    }
}

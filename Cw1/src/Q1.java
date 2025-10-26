public class Q1 {
    public static void main(String[] args) {
        System.out.println(calculateFactorial(9));
    }

    public static int calculateFactorial(int n) {
        int result = 1;
        int current = n;
        for (int i = 1; i <= current; i++) {
            result = result * i;
        }
        return result;
    }

}


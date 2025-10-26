public class Main {
    public static void main(String[] args) {
        System.out.println(Isprime(51));
    }

    public static boolean Isprime(int n) {
        if (n <= 1 || (n > 2 && n % 2 == 0)) {
            return false;
        }

        if (n == 2) {
            return true;
        }

        int sqrtN = (int) Math.sqrt(n);
        for (int i = 3; i <= sqrtN; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

}
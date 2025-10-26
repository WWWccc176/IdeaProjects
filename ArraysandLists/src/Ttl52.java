public class Ttl52 {
    public static void main(String[] args) {
        int num = 23473373;
        System.out.println(countPrimeFactors(num));
    }

    public static int countPrimeFactors(int num) {
        int count = 0;
        for (int i = 2; i * i <= num; i++) {
            if (isPrime(i) && num % i == 0) {
                count++;
                while (num % i == 0) {
                    num /= i;
                }
            }
        }
        // 处理剩余的大于1的质因数
        if (num > 1) {
            count++;
        }
        return count;

    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

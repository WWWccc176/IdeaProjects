public class Main {
    public static void main(String[] args) {
        System.out.println(simpleFib(50));
        System.out.println(simpleFib1(50));
        System.out.println(simpleFib2(50));
    }

    // 简单递归实现，时间复杂度O(2^n)
    public static long simpleFib(int n) {
        if (n <= 1) return 1;
        return simpleFib(n - 1) + simpleFib(n - 2);
    }

    // 简单递归实现，时间复杂度O(2^n)
    public static long simpleFib1(int n) {
        if (n <= 1) return 1;
        int[] cache = new int[n + 1];
        cache[0] = 1;
        cache[1] = 1;
        for (int i = 2; i <= n; i++) {
            cache[i] = cache[i - 1] + cache[i - 2];
        }
        return cache[n];
    }

    public static long simpleFib2(int n) {
        if (n <= 1 && n >= 0) {
            return 1;
        }
        int Fib1 = 1;
        int Fib2 = 1;
        for (int i = 2; i <= n; i++) {
            int Fib = Fib1 + Fib2;
            Fib1 = Fib2;
            Fib2 = Fib;
        }
        return Fib2;
    }

}
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class W612 {
     /**
     * (*) 递归计算斐波那契数列，只返回最后两项 [Fib(n-1), Fib(n)]。
     * 优化内存使用。
     * 对于 n=0，我们返回 [1, 1] 作为基础（尽管这不太符合数学定义，但为了启动递归）。
     * 一个更严谨的基础可能是 n=1 返回 [Fib(0), Fib(1)] = [1, 1]。
     *
     * @param n 目标索引
     * @return 包含 [Fib(n-1), Fib(n)] 的 long 类型数组。
     */
    public static long[] effectiveFibArray(int n) {
        // 基本情况
        if (n <= 0) {
            // 返回 [Fib(-1), Fib(0)] -> 用 [1, 1] 代替以启动计算 Fib(1)
            // 或者更严谨地定义 Fib(0)=1, Fib(1)=1
            return new long[]{1L, 1L}; // 返回 [Fib(0), Fib(1)] 作为 n=1 的基础更好
        } else if (n == 1) {
            return new long[]{1L, 1L}; // 返回 [Fib(0), Fib(1)]
        } else {
            // 递归步骤：获取 [Fib(n-2), Fib(n-1)]
            long[] previousPair = effectiveFibArray(n - 1);
            long fibNMinus2 = previousPair[0];
            long fibNMinus1 = previousPair[1];

            // 计算 Fib(n) = Fib(n-1) + Fib(n-2) (在此实现中 Fib(n-1) + Fib(n-2) 实际上是利用上一步的 [Fib(n-2), Fib(n-1)] 来计算)
            // 这里有点绕，我们从 effectiveFibArray(n-1) 得到了 [Fib(n-2), Fib(n-1)]
            // 我们需要返回 [Fib(n-1), Fib(n)]
            long fibN = fibNMinus1 + fibNMinus2; // 计算 Fib(n)

            // 返回新的对 [Fib(n-1), Fib(n)]
            return new long[]{fibNMinus1, fibN};
        }
    }

    /**
     * 使用 effectiveFibArray 辅助方法高效计算第 n 个斐波那契数。
     *
     * @param n 索引
     * @return 第 n 个斐波那契数
     */
    public static long fibEffective(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Index cannot be negative");
        }
        if (n == 0) return 1L; // 处理 n=0

        long[] resultPair = effectiveFibArray(n);
        // effectiveFibArray(n) 返回的是 [Fib(n-1), Fib(n)]
        return resultPair[1]; // 返回 Fib(n)
    }


    public static void main(String[] args) {
        // ... (保留之前的 main 内容)

        System.out.println("\nFibonacci using Effective Array (Optimized Memory):");
        int nEffective = 60;
        System.out.println("Calculating fibEffective(" + nEffective + ")...");
        long startTimeEffective = System.currentTimeMillis();
        long resultEffective = fibEffective(nEffective);
        long endTimeEffective = System.currentTimeMillis();
        System.out.println("fibEffective(" + nEffective + ") = " + resultEffective);
        System.out.println("Time taken: " + (endTimeEffective - startTimeEffective) + " ms"); // 应该也非常快
    }
}


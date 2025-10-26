import java.util.ArrayList;
import java.util.List;

public class W611 {// 继续在 Fibonacci.java 文件中添加

    /**
     * 使用 ArrayList 存储计算过的斐波那契数，以避免重复计算。
     * 这是对课件 slide 32 思路的实现。
     *
     * @param n 斐波那契数列的索引
     * @return 包含从 Fib(0) 到 Fib(n) 的列表
     */
    public static List<Long> fibList(int n) {
        if (n <= 0) {
            // 处理 n=0 的情况，返回包含 Fib(0) 的列表
            List<Long> baseList = new ArrayList<>();
            baseList.add(1L); // Fib(0) = 1
            return baseList;
        } else {
            // 递归计算 Fib(0) 到 Fib(n-1) 的列表
            List<Long> previousList = fibList(n - 1);
            // 从已计算的列表中获取 Fib(n-1) 和 Fib(n-2)
            // 注意索引：列表大小为 n 时，最后一个元素索引是 n-1 (对应 Fib(n-1))
            // 倒数第二个元素索引是 n-2 (对应 Fib(n-2))
            long fibNMinus1 = previousList.get(previousList.size() - 1);
            long fibNMinus2 = (previousList.size() >= 2) ? previousList.get(previousList.size() - 2) : 1L; // 处理 n=1 的特殊情况, Fib(-1) 不存在，但需要 Fib(1)=Fib(0)+Fib(-1?)，这里用 Fib(1)=1, Fib(0)=1 来推算，实际上Fib(1)=Fib(0)+Fib(-1)不成立，直接用定义 Fib(1)=1 最简单。 更好的方式是在n=1时单独处理或者调整基础情况。
            // 或者更简单：如果 n=1, 直接在基础情况返回 [1, 1]

            // 修正：让基础情况更清晰
            if (n == 1) {
                List<Long> baseList = new ArrayList<>();
                baseList.add(1L); // Fib(0)
                baseList.add(1L); // Fib(1)
                return baseList;
            }

            // 现在可以安全地获取 n>=2 的情况
            fibNMinus1 = previousList.get(n - 1); // 获取 Fib(n-1)
            fibNMinus2 = previousList.get(n - 2); // 获取 Fib(n-2)

            // 计算 Fib(n)
            long fibN = fibNMinus1 + fibNMinus2;
            // 将 Fib(n) 添加到列表中
            previousList.add(fibN);
            // 返回包含 Fib(0) 到 Fib(n) 的完整列表
            return previousList;
        }
    }

    /**
     * 使用 fibList 辅助方法来获取第 n 个斐波那契数。
     *
     * @param n 索引
     * @return 第 n 个斐波那契数
     */
    public static long fibUsingList(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Index cannot be negative");
        }
        if (n == 0) return 1L; // 单独处理 n=0

        List<Long> results = fibListRevised(n); // 使用修正后的 fibList
        return results.get(n); // 获取索引为 n 的元素，即 Fib(n)
    }


    // 修正后的 fibListRevised，更符合递归构建列表的思路
    public static List<Long> fibListRevised(int n) {
        List<Long> result = new ArrayList<>();
        if (n <= 0) {
            result.add(1L); // Fib(0) = 1
        } else if (n == 1) {
            result.add(1L); // Fib(0) = 1
            result.add(1L); // Fib(1) = 1
        } else {
            // 递归获取到 n-1 的列表
            result = fibListRevised(n - 1);
            // 计算 Fib(n) = Fib(n-1) + Fib(n-2)
            long fibN = result.get(n - 1) + result.get(n - 2);
            // 添加到结果列表
            result.add(fibN);
        }
        return result;
    }


    public static void main(String[] args) {
        // ... (保留之前的 main 内容)

        System.out.println("\nFibonacci using List (Memoization):");
        int nFast = 60; // 现在可以计算较大的 n
        System.out.println("Calculating fibUsingList(" + nFast + ")...");
        long startTimeFast = System.currentTimeMillis();
        // List<Long> fibSequence = fibListRevised(nFast); // 获取整个序列
        // long resultFast = fibSequence.get(nFast);       // 从序列中取值
        long resultFast = fibUsingList(nFast); // 或者直接调用包装方法
        long endTimeFast = System.currentTimeMillis();
        System.out.println("fibUsingList(" + nFast + ") = " + resultFast);
        System.out.println("Time taken: " + (endTimeFast - startTimeFast) + " ms"); // 应该非常快
    }

}



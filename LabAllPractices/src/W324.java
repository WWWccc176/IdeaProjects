public class W324 {
    public static void main(String[] args) {
        // 测试 isPerfect 方法
        System.out.println("Is 28 perfect? " + isPerfect(28)); // 输出: true
        System.out.println("Is 6 perfect? " + isPerfect(6));   // 输出: true
        System.out.println("Is 10 perfect? " + isPerfect(10)); // 输出: false (示例)

        // 调用 AllNumber 方法来查找并打印 400000 以内的完美数
        System.out.println("\nFinding perfect numbers up to 400000:");
        AllNumber(400000); // <--- 修改在这里：直接调用，不嵌套在 println 中
    }

    /**
     * 判断一个数是否是完美数。
     * 完美数是其所有真因子（不包括自身）之和等于其本身的数。
     * @param n 要检查的整数
     * @return 如果 n 是完美数则返回 true，否则返回 false
     */
    public static boolean isPerfect(int n) {
        if (n <= 1) { // 完美数必须是正数且大于1
            return false;
        }

        int sum = 1; // 1 总是 n 的因子 (对于 n > 1)

        // 优化：只需要检查到 sqrt(n)
        // 找到一个因子 j，则 n/j 也是一个因子
        for (int j = 2; j * j <= n; j++) {
            if (n % j == 0) {
                sum += j;
                if (j * j != n) { // 如果 j 不是 n 的平方根，则 n/j 是一个不同的因子
                    sum += n / j;
                }
            }
            // 可以在这里加一个提前退出的判断，如果 sum 已经超过 n，则肯定不是完美数
            // 但对于寻找完美数，这个优化效果不明显，因为完美数很少
            // if (sum > n) {
            //     return false;
            // }
        }

        // 最后比较 sum 和 n
        return sum == n;
    }

    /**
     * 查找并打印小于等于 n 的所有完美数。
     * @param n 上限（包含）
     */
    public static void AllNumber(int n) {
        System.out.println("Perfect numbers found:");
        boolean found = false; // 标记是否找到任何完美数
        for (int i = 1; i <= n; i++) {
            if (isPerfect(i)) {
                System.out.println(i);
                found = true;
            }
        }
        if (!found) {
            System.out.println("None found in this range.");
        }
        // 可以保留或修改这条结束信息
        System.out.println("Search complete.");
    }
}


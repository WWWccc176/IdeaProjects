public class W325 {
    public static void main(String[] args) {
        System.out.println(getNthPerfectNumber(4));
    }

    public static int getNthPerfectNumber(int n) {
        if (n <= 0) {
            return 0;
        }
        int count = 0;
        int num = 1;
        while (count <= n) {
            if (isPerfect1(num)) {
                count++; // 如果 num 是完全数，则增加计数
            }
            if (count == n) { // 如果我们找到了第 n 个完全数
                return num; // 返回它
            }
            num++; // 移动到要检查的下一个数字
        }
        return -1;
    }

    public static boolean isPerfect1(int n) {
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
}



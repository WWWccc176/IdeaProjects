public class Main {

    /**
     * 递归解决汉诺塔问题
     *
     * @param n          当前要移动的圆盘数量 (从顶部数起)
     * @param source     源柱子 (例如: "A")
     * @param auxiliary  辅助柱子 (例如: "B")
     * @param destination 目标柱子 (例如: "C")
     */
    public static void solveHanoi(int n, String source, String auxiliary, String destination) {
        // 基本情况: 如果只有一个圆盘，直接从源柱子移到目标柱子
        if (n == 1) {
            System.out.println("将圆盘 1 从 " + source + " 移到 " + destination);
            return; // 递归结束
        }

        // 递归步骤:

        // 1. 将前 n-1 个圆盘从源柱子 (source) 移到辅助柱子 (auxiliary)，
        //    此时目标柱子 (destination) 充当临时辅助
        solveHanoi(n - 1, source, destination, auxiliary); // 注意这里的柱子参数顺序

        // 2. 将第 n 个圆盘 (当前源柱子上最大的那个) 从源柱子 (source) 移到目标柱子 (destination)
        System.out.println("将圆盘 " + n + " 从 " + source + " 移到 " + destination);

        // 3. 将辅助柱子 (auxiliary) 上的 n-1 个圆盘移到目标柱子 (destination)，
        //    此时源柱子 (source) 充当临时辅助
        solveHanoi(n - 1, auxiliary, source, destination); // 注意这里的柱子参数顺序
    }

    public static void main(String[] args) {
        int numberOfDisks = 10; // 设置圆盘数量，可以尝试不同的值

        System.out.println("--- " + numberOfDisks + " 阶汉诺塔从 A 移到 C ---");
        // 调用递归函数，初始状态: n个圆盘在A，目标是C，B是辅助
        solveHanoi(numberOfDisks, "A", "B", "C");
        System.out.println("--- 移动完成 ---");
    }
}

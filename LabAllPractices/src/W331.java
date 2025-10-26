public class W331 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println("第 " + (i + 1) + " 次掷骰子: " + randomDie());
        }
        System.out.println(waitingForSix());
    }

    public static int randomDie() {
        return (int) (Math.random() * 6) + 1;
    }

    public static double waitingForSix() {
        int count = 0; // 记录投掷次数
        int roll;      // 存储每次投掷的结果
        int sum = 0;
        // 使用 while 循环，只要掷出的不是 6 就继续
        while (true) { // 无限循环，需要内部 break
            roll = randomDie(); // 掷骰子
            count++;// 增加计数器
            sum += roll;
            if (roll == 6) {   // 如果掷出了 6
                break;         // 退出循环
            }
        }
        return (double) sum/ (double) count;
    }
}

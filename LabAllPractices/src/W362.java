public class W362 {
    public static void complexCompoundInterest(double investment, double lowerRate, double higherRate, double threshold, int duration) {

        System.out.println("第 0 年：投资 = $" + String.format("%.2f", investment));
        for (int year = 1; year <= duration; year++) {
            // 三元运算符根据阈值选择利率
            double currentRate = investment < threshold ? higherRate : lowerRate;
            investment = investment * (1 + currentRate); // 应用选定的利率
            System.out.println("第 " + year + " 年：投资 = $" + String.format("%.2f", investment) + ", 使用利率: " + String.format("%.3f", currentRate * 100) + "%");
        }
    }

    public static void main(String[] args) {

        complexCompoundInterest(100, 0.025, 0.05, 120, 10); // 阈值和两种利率的示例
    }
}


public class W531 {
    public static double calculateIncomeTax(double[] thresholds, double earnings) {
        if (earnings <= 0 || thresholds == null || thresholds.length == 0) {
            return 0.0; // 收入为 0 或负数，或者阈值数组为空或 null，税收为 0
        }

        double tax = 0.0;
        double previousThreshold = 0.0; // 初始化上一个阈值为 0
        double currentRate = 0.0; // 初始税率为 0

        for (int i = 0; i < thresholds.length; i++) {
            double threshold = thresholds[i];
            double taxableAmountInBand;

            if (earnings <= previousThreshold) { // 收入已经低于上一个阈值，后续税率为 0
                break; // 提前退出循环，后续税率都为 0
            }

            if (earnings <= threshold) { // 收入在当前税级范围内
                taxableAmountInBand = earnings - previousThreshold; // 当前税级应税收入 = 总收入 - 上一个阈值
            } else { // 收入超过当前税级阈值
                taxableAmountInBand = threshold - previousThreshold; // 当前税级应税收入 = 当前阈值 - 上一个阈值
            }

            if (taxableAmountInBand > 0) { // 只有应税收入大于 0 时才计算税收
                tax += taxableAmountInBand * currentRate; // 累加当前税级的税收
            }

            previousThreshold = threshold; // 更新上一个阈值为当前阈值
            currentRate += 0.1; // 税率增加 10% (0.1)
            if (currentRate > 0.4) currentRate = 0.4; // 税率上限为 40% (0.4) 题目示例中最高税率为 40%
            if (earnings <= threshold) { // 收入已经低于当前阈值，后续税率不再增加
                break; // 提前退出循环，后续税率不再增加。这个退出的设计很重要
            }
        }

        if (earnings > previousThreshold) { // 如果收入仍然超过最后一个阈值，则对超出部分按最后一个税率征税
            tax += (earnings - previousThreshold) * currentRate; // 对超出最后一个阈值的部分按最后一个税率征税
        }

        return tax;
    }

    public static void main(String[] args) {
        // ... (之前的 main 方法) ...

        double[] taxThresholds = {10, 25, 50, 100}; // 单位：千
        double earnings1 = 8;
        double tax1 = calculateIncomeTax(taxThresholds, earnings1);
        System.out.println("收入 " + earnings1 + " 的所得税: " + tax1); // 0.0

        double earnings2 = 30;
        double tax2 = calculateIncomeTax(taxThresholds, earnings2);
        System.out.println("收入 " + earnings2 + " 的所得税: " + tax2); // 2.5

        double earnings3 = 150;
        double tax3 = calculateIncomeTax(taxThresholds, earnings3);
        System.out.println("收入 " + earnings3 + " 的所得税: " + tax3); // 41.5

        double earnings4 = 25;
        double tax4 = calculateIncomeTax(taxThresholds, earnings4);
        System.out.println("收入 " + earnings4 + " 的所得税: " + tax4); // 1.5

        double earnings5 = 50;
        double tax5 = calculateIncomeTax(taxThresholds, earnings5);
        System.out.println("收入 " + earnings5 + " 的所得税: " + tax5); // 6.5

        double earnings6 = 100;
        double tax6 = calculateIncomeTax(taxThresholds, earnings6);
        System.out.println("收入 " + earnings6 + " 的所得税: " + tax6); // 21.5

        double earnings7 = 0;
        double tax7 = calculateIncomeTax(taxThresholds, earnings7);
        System.out.println("收入 " + earnings7 + " 的所得税: " + tax7); // 0.0

        double earnings8 = 200;
        double tax8 = calculateIncomeTax(taxThresholds, earnings8);
        System.out.println("收入 " + earnings8 + " 的所得税: " + tax8); // 61.5
    }
}



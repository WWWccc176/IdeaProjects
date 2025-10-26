import java.util.Arrays;
import java.util.ArrayList;

public class Hb54 {
    public static void main(String[] args) {
        System.out.println("--- 问题 4.1 ---");
        double threshold1 = 10000;
        double rate1 = 0.20;
        double earnings1_1 = 8000;
        double earnings1_2 = 15000;
        System.out.println("收入 " + earnings1_1 + " 的税款（阈值 " + threshold1 + ", 税率 " + rate1 + "）: " + calculateIncomeTax(threshold1, rate1, earnings1_1)); // 0.0
        System.out.println("收入 " + earnings1_2 + " 的税款（阈值 " + threshold1 + ", 税率 " + rate1 + "）: " + calculateIncomeTax(threshold1, rate1, earnings1_2)); // 1000.0

        System.out.println("\n--- 问题 4.2 (*) ---");
        double[] thresholds2 = {10, 25, 50, 100}; // 单位：千
        double earnings2_1 = 8;
        double earnings2_2 = 30;
        double earnings2_3 = 150;
        System.out.println("收入 " + earnings2_1 + " 的税款（阈值 " + Arrays.toString(thresholds2) + "）: " + calculateIncomeTax(thresholds2, earnings2_1)); // 0.0
        System.out.println("收入 " + earnings2_2 + " 的税款（阈值 " + Arrays.toString(thresholds2) + "）: " + calculateIncomeTax(thresholds2, earnings2_2)); // 2.5
        System.out.println("收入 " + earnings2_3 + " 的税款（阈值 " + Arrays.toString(thresholds2) + "）: " + calculateIncomeTax(thresholds2, earnings2_3)); // 41.5
    }

    // 4.1 具有单一阈值的所得税计算器
    public static double calculateIncomeTax(double threshold, double rate, double earnings) {
        if (earnings <= threshold) {
            return 0; // 如果收入低于阈值，则不缴税
        } else {
            return (earnings - threshold) * rate; // 仅对超过阈值的收入征税
        }
    }

    // 4.2 (*) 具有多个阈值的所得税计算器
    public static double calculateIncomeTax(double[] thresholds, double earnings) {
        double tax = 0;
        double previousThreshold = 0; // 从 0 收入开始

        for (int i = 0; i < thresholds.length; i++) {
            double currentThreshold = thresholds[i] * 1000; // 阈值单位为千
            double currentRate = 0.10 * i; // 每个阈值税率增加 10%

            if (earnings <= currentThreshold) {
                tax += (earnings - previousThreshold) * currentRate; // 此税级收入的税款
                return tax; // 没有更多税级需要考虑
            } else {
                tax += (currentThreshold - previousThreshold) * currentRate; // 此税级收入的税款，直到阈值
                previousThreshold = currentThreshold; // 更新下一个税级的上一个阈值
            }
        }
        // 如果收入超过所有阈值，则剩余金额按最高税率征税
        tax += (earnings - previousThreshold) * (0.10 * thresholds.length); // 最后一个税级（或更高）的税率
        return tax;
    }
}

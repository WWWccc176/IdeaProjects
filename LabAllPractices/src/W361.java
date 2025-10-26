public class W361 {
    public static void main(String[] args) {
        simpleCompoundInterest(100,0.05,10);
    }
    public static double simpleCompoundInterest(double invest,double rate,int dura){
        System.out.println("第 0 年：投资 = $" + String.format("%.2f", invest));
        for (int year = 1; year <= dura; year++) {
            invest = invest * (1 + rate); // 计算复利
            System.out.println("第 " + year + " 年：投资 = $" + String.format("%.2f", invest)); // 打印每年的投资
        }
        return 0;
    }
}

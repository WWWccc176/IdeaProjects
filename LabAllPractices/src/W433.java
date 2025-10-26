import java.math.BigDecimal;

public class W433 {
    public static void main(String[] args) {
        BigDecimal b = new BigDecimal("1.0");
        System.out.println("数值上等于 ONE 吗？ " + (BigDecimal.ONE.compareTo(b) == 0)); // 使用 compareTo() 比较数值
        System.out.println("使用 equals() 等于 ONE 吗？ " + (BigDecimal.ONE).equals(b)); // 使用 equals() 比较数值和标度
    }
}



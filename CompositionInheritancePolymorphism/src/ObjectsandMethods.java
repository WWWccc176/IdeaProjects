import java.math.BigDecimal;
import java.util.ArrayList;

public class ObjectsandMethods {
    public static void main(String[] args) {
        // String 对象
        String message = new String("Hello, Java OOP!"); // 使用 new 关键字创建 String 对象
        System.out.println(message.length());       // 调用 String 对象的 length() 方法
        System.out.println(message.substring(0, 5)); // 调用 substring() 方法

        // ArrayList 对象 (存储 String)
        ArrayList<String> names = new ArrayList<>(); // 创建 ArrayList 对象
        names.add("Alice");                           // 调用 add() 方法
        names.add("Bob");
        names.add("Jasper");
        System.out.println(names.get(0));           // 调用 get() 方法
        System.out.println(names.size());

        // BigDecimal 对象 (处理精确的十进制数)
        BigDecimal price = new BigDecimal("99.99"); // 创建 BigDecimal 对象
        BigDecimal taxRate = new BigDecimal("0.08");
        BigDecimal tax = price.multiply(taxRate);     // 调用 multiply() 方法
        System.out.println(tax);
    }
}

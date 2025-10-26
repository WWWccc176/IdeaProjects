import java.util.Random;

public class W512 {
    public static void main(String[] args) {
        int size = 10;
        int range = 20;
        int[] randomIntArray = randomArray(size, range);

        System.out.println("\n随机整数数组 (大小: " + size + ", 范围: 0-" + range + "):");
        for (int str :randomIntArray) {
            System.out.print(str + " ");
        }
        System.out.println(); // 换行
    }

    public static int[] randomArray(int size, int range) {
        if (size <= 0 || range <= 0) {
            return new int[0];
        }
        int[] array = new int[size];
        Random random = new Random(); // 创建 Random 对象用于生成随机数

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(range); // 生成 0 (包括) 到 range (排除) 之间的随机整数
        }
        return array;
    }
}


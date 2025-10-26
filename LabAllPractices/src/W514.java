public class W514 {

    public static double calculateAverage(int[] input) {
        if (input == null || input.length == 0) {
            return 0.0; // 空数组或 null 数组的平均值定义为 0
        }
        int sum = 0;
        for (int value : input) { // 使用增强 for 循环遍历数组元素
            sum += value; // 累加数组元素之和
        }
        return (double) sum / input.length; // 计算平均值，注意将 sum 转换为 double 以进行浮点数除法
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        double average = calculateAverage(numbers);
        System.out.println("\n数组的平均值: " + average); // 3.0

        int[] emptyArray = {};
        double emptyAverage = calculateAverage(emptyArray);
        System.out.println("空数组的平均值: " + emptyAverage); // 0.0

        int[] nullArray = null;
        double nullAverage = calculateAverage(nullArray);
        System.out.println("null 数组的平均值: " + nullAverage); // 0.0
    }
}



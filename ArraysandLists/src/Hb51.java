public class Hb51 {


    public static void main(String[] args) {
        System.out.println("--- 问题 1.1 ---");
        question1_1();

        System.out.println("\n--- 问题 1.2 ---");
        int[] randomIntArray = randomArray(10, 20); // 创建大小为 10，数字范围为 0-19 的数组
        System.out.print("随机数组: ");
        printArray(randomIntArray); // 辅助方法，用于打印数组

        System.out.println("\n--- 问题 1.3 ---");
        System.out.print("原始数组: ");
        printArray(randomIntArray);
        changeSigns(randomIntArray);
        System.out.print("符号改变后的数组: ");
        printArray(randomIntArray);

        System.out.println("\n--- 问题 1.4 ---");
        int[] testArray = {1, 5, 2, 8, 3};
        System.out.print("测试数组: ");
        printArray(testArray);
        System.out.println("平均值: " + calculateAverage(testArray));
        System.out.println("最大值: " + findMaximum(testArray));
        System.out.println("最大值索引: " + findMaximumIndex(testArray));
    }

    // 辅助方法，用于打印数组（为了输出更清晰）
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // 1.1 尝试实例化一个整数数组，然后打印其内容而不初始化它。会发生什么？
    //     对字符串或双精度浮点数数组执行相同的操作。
    public static void question1_1() {
        int[] intArray = new int[5]; // 包含 5 个整数的数组
        System.out.print("整数数组（未初始化）: ");
        printArray(intArray); // 打印整数数组

        String[] stringArray = new String[3]; // 包含 3 个字符串的数组
        System.out.print("字符串数组（未初始化）: ");
        for (String str : stringArray) {
            System.out.print(str + " "); // 打印字符串数组
        }
        System.out.println();

        double[] doubleArray = new double[4]; // 包含 4 个双精度浮点数的数组
        System.out.print("双精度浮点数数组（未初始化）: ");
        for (double dbl : doubleArray) {
            System.out.print(dbl + ","); // 打印双精度浮点数数组
        }
        System.out.println();
    }

    // 1.2 编写一个方法 randomArray(int size, int range)，返回一个长度为 size 的数组，
    //     其条目是 0（包括）和 range（不包括）之间的随机整数。
    public static int[] randomArray(int size, int range) {
        int[] randomArray = new int[size]; // 创建给定大小的数组
        for (int i = 0; i < size; i++) {
            randomArray[i] = (int) (Math.random() * range); // 生成随机数并赋值
        }
        return randomArray; // 返回数组
    }

    // 1.3 编写一个方法 changeSigns(int[] input)，它接受一个整数数组作为参数，
    //     并通过更改所有元素的符号来修改数组。
    public static void changeSigns(int[] input) {
        for (int i = 0; i < input.length; i++) {
            input[i] = -input[i]; // 将每个元素乘以 -1 以更改符号
        }
        // 注意：数组 'input' 被直接修改（就地修改）
    }

    // 1.4 此问题中的每个方法都应接受一个整数数组作为参数。
    //     编写以下方法：
    //     (a) calculateAverage() : 计算数组条目的平均值；
    public static double calculateAverage(int[] array) {
        if (array.length == 0) { // 处理空数组以避免除以零
            return 0; // 或抛出异常，取决于期望的行为
        }
        int sum = 0;
        for (int num : array) {
            sum += num; // 将所有元素求和
        }
        return (double) sum / array.length; // 计算平均值，转换为 double 以获得精度
    }

    //     (b) findMaximum() : 查找并返回数组的最大值；
    public static int findMaximum(int[] array) {
        if (array.length == 0) { // 处理空数组
            return Integer.MIN_VALUE; // 或抛出异常
        }
        int maximum = array[0]; // 假设第一个元素最初是最大值
        for (int i = 1; i < array.length; i++) {
            if (array[i] > maximum) { // 如果我们找到更大的元素
                maximum = array[i]; // 更新最大值
            }
        }
        return maximum; // 返回找到的最大值
    }

    //     (c) findMaximumIndex() : 查找数组的最大值，并返回该最大值所在的索引
    public static int findMaximumIndex(int[] array) {
        if (array.length == 0) { // 处理空数组
            return -1; // 或抛出异常
        }
        int maximum = array[0]; // 假设第一个元素最初是最大值
        int maxIndex = 0; // 最大元素的索引
        for (int i = 1; i < array.length; i++) {
            if (array[i] > maximum) { // 如果我们找到更大的元素
                maximum = array[i]; // 更新最大值
                maxIndex = i;      // 更新最大值的索引
            }
        }
        return maxIndex; // 返回最大值的索引
    }

    // 1.5 使用问题 2 的方法在随机数组上测试问题 3 和 4 的方法。
    //     这些方法仅适用于整数数组。如果我们想对双精度浮点数数组执行相同的操作怎么办？
    //     （可以使用方法重载来创建双精度浮点数数组的方法 - 此问题中未明确要求，但值得注意）
    //    （测试示例已在 main 方法中使用 randomArray 和 testArray）
}



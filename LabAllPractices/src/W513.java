public class W513 {
    public static void main(String[] args) {
        int[] numbers = {1, -2, 3, -4, 5};//对于数字要使用花括号进行表示（数组使用双引号）。

        System.out.println("\n原始数组: ");
        printArray(numbers); // 使用辅助方法打印数组 (见下面)

        changeSigns(numbers); // 调用 changeSigns 方法修改数组

        System.out.println("\n符号取反后的数组: ");
        printArray(numbers); // 再次打印数组，查看修改结果
    }

    public static void changeSigns(int[] input) {
        if (input == null || input.length == 0) { // 处理 null 或空数组
            return; // 直接返回，不进行任何操作
        }
        for (int i = 0; i < input.length; i++) {
            input[i] = -input[i]; // 将数组元素取反 (乘以 -1)
        }
        // 注意：此方法直接修改了输入的数组，没有返回值 (void 方法)
    }

    public static void printArray(int[] arr) {
        if (arr == null) {
            System.out.println("null");
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(); // 换行
    }
}

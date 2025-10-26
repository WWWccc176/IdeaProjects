public class W541 {
    public static int[][] createTwoDimArray(int m, int n) {
        if (m <= 0 || n <= 0) {
            return new int[0][0]; // 或者抛出异常，处理无效的 m 或 n
        }
        int[][] twoDimArray = new int[m][n]; // 创建 m 行 n 列的二维数组

        for (int i = 0; i < m; i++) { // 遍历行 (i 从 0 到 m-1)
            for (int j = 0; j < n; j++) { // 遍历列 (j 从 0 到 n-1)
                twoDimArray[i][j] = i + j; // 设置第 i 行第 j 列的元素值为 i+j
            }
        }
        return twoDimArray; // 返回创建的二维数组
    }

    public static void main(String[] args) {
        // ... (之前的 main 方法) ...

        int rows = 3;
        int cols = 4;
        int[][] myArray = createTwoDimArray(rows, cols);

        System.out.println("\n创建的 " + rows + "x" + cols + " 二维数组:");
        printTwoDimArray(myArray); // 使用辅助方法打印二维数组 (见下面)
    }

    // 辅助方法：打印二维数组
    public static void printTwoDimArray(int[][] array) {
        if (array == null) {
            System.out.println("null");
            return;
        }
        for (int i = 0; i < array.length; i++) { // 遍历行
            for (int j = 0; j < array[i].length; j++) { // 遍历列
                System.out.print(array[i][j] + "\t"); // 打印元素，使用制表符 \t 分隔
            }
            System.out.println(); // 换行
        }
    }
}



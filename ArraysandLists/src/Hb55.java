import java.util.Arrays;
import java.util.ArrayList;

public class Hb55 {


    public static void main(String[] args) {
        System.out.println("--- 问题 5.1 ---");
        question5_1();

        System.out.println("\n--- 问题 5.2 ---");
        int[][] twoDimArray = createTwoDimArray(3, 4);
        System.out.println("二维数组 (3x4):");
        printTwoDimArray(twoDimArray);

        System.out.println("\n--- 问题 5.3 ---");
        System.out.println("使用增强型 for 循环打印:");
        printTwoDimArrayEnhancedFor(twoDimArray);
        System.out.println("\n使用 Arrays.toString 打印（每行）:");
        printTwoDimArrayToString(twoDimArray);
    }

    // 5.1 到目前为止，我们只创建了一维数组。我们也可以创建二维或多维数组，如下所示：
    //     int[][] matrix = new int[3][4];
    //     这将创建一个“矩阵” 3 × 4（即具有 3 “行”和 4 “列”）。第 i 行和第 j 列的条目由 matrix[i][j] 给出。
    //     这种数组的长度是多少？
    public static void question5_1() {
        int[][] matrix = new int[3][4];
        System.out.println("二维数组 matrix = new int[3][4];");
        System.out.println("matrix 的长度（行数）: " + matrix.length); // 长度是行数（第一维）
        System.out.println("matrix[0] 的长度（第一行的列数）: " + matrix[0].length); // 行的长度是列数（第二维）
    }

    // 5.2 编写一个方法 createTwoDimArray()，它接受两个 int 类型的参数 m 和 n，
    //     并返回一个 m × n 二维数组，使得第 i 行和第 j 列的条目等于 i+j。
    public static int[][] createTwoDimArray(int m, int n) {
        int[][] twoDimArray = new int[m][n]; // 创建 m x n 二维数组
        for (int i = 0; i < m; i++) { // 遍历行
            for (int j = 0; j < n; j++) { // 遍历每行中的列
                twoDimArray[i][j] = i + j; // 将 i+j 赋值给每个元素
            }
        }
        return twoDimArray; // 返回创建的二维数组
    }

    // 5.3 如何漂亮地打印二维数组的条目？您可以使用增强型“for”循环吗？
    //     Arrays.toString() 方法呢？
    public static void printTwoDimArray(int[][] array) {
        for (int i = 0; i < array.length; i++) { // 遍历行
            for (int j = 0; j < array[i].length; j++) { // 遍历列
                System.out.print(array[i][j] + " "); // 打印每个元素，后跟一个空格
            }
            System.out.println(); // 每行后换行
        }
    }

    public static void printTwoDimArrayEnhancedFor(int[][] array) {
        for (int[] row : array) { // 行的增强型 for 循环（每行都是一个 int[]）
            for (int element : row) { // 每行中元素的增强型 for 循环
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }

    public static void printTwoDimArrayToString(int[][] array) {
        for (int[] row : array) { // 遍历行
            System.out.println(Arrays.toString(row)); // 使用 Arrays.toString 将每行打印为数组字符串
        }
    }
}


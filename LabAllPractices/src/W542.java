import java.util.Arrays;
public class W542 {
        public static void main(String[] args) {

            int rows = 3;
            int cols = 4;
            int[][] myArray = W541.createTwoDimArray(rows, cols);

            System.out.println("\n使用嵌套 for 循环打印二维数组:");
            W541.printTwoDimArray(myArray); // 使用辅助方法 (嵌套 for 循环)

            System.out.println("\n使用增强型 for 循环打印二维数组 (行):");
            printTwoDimArrayEnhancedForRows(myArray); // 使用增强型 for 循环遍历行

            System.out.println("\n使用 Arrays.deepToString() 打印二维数组:");
            System.out.println(Arrays.deepToString(myArray)); // 使用 Arrays.deepToString()
        }

        // 使用增强型 for 循环打印二维数组 (只遍历行)
        public static void printTwoDimArrayEnhancedForRows(int[][] array) {
            if (array == null) {
                System.out.println("null");
                return;
            }
            for (int[] row : array) { // 增强型 for 循环遍历行 (row 是 int[] 类型，表示每一行)
                for (int value : row) { // 增强型 for 循环遍历当前行的元素
                    System.out.print(value + "\t");
                }
                System.out.println(); // 换行
            }
        }
    }



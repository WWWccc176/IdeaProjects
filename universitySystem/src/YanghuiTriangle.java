import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

public class YanghuiTriangle {
    public static void main(String[] args) {
        int rows = 27;
        int cols = 27;
        ArrayList<ArrayList<BigDecimal>> matrix = generateMatrix(rows, cols);
        printMatrix(matrix);
    }

    public static ArrayList<ArrayList<BigDecimal>> generateMatrix(int rows, int cols) {
        ArrayList<ArrayList<BigDecimal>> matrix = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            matrix.add(new ArrayList<>());
            for (int j = 0; j < cols; j++) {
                if (i == 0 || j == 0) {
                    matrix.get(i).add(BigDecimal.ONE);
                } else {
                    // 获取上方和左方的值
                    BigDecimal up = matrix.get(i - 1).get(j);
                    BigDecimal left = matrix.get(i).get(j - 1);

                    // 计算原始和
                    BigDecimal sum = up.add(left);

                    // 处理≥50的值（乘0.3后向下取整）
                    if (sum.compareTo(BigDecimal.valueOf(50)) >= 0) {
                        sum = sum.multiply(new BigDecimal("0.3"))
                                .setScale(0, RoundingMode.DOWN);
                    }

                    matrix.get(i).add(sum); // 只添加一次
                }
            }
        }
        return matrix;
    }

    public static void printMatrix(ArrayList<ArrayList<BigDecimal>> matrix) {
        for (ArrayList<BigDecimal> row : matrix) {
            StringBuilder sb = new StringBuilder("[");
            for (BigDecimal num : row) {
                sb.append(num.toBigIntegerExact()).append(", ");
            }
            if (!row.isEmpty()) {
                sb.setLength(sb.length() - 2);
            }
            sb.append("]");
            System.out.println(sb);
        }
    }
}


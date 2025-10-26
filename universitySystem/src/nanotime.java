import java.util.ArrayList;

public class nanotime {
    public static void main(String[] args) {
        long start = System.nanoTime();
        int Rows = 17;
        int Cols = 17;

        ArrayList<ArrayList<Integer>> Matrix = new ArrayList<>();
        for (int i = 0; i < Rows; i++) {
            Matrix.add(new ArrayList<>());

            for (int j = 0; j < Cols; j++) {
                if (i * j == 0) {
                    Matrix.get(i).add(1);
                } else {
                    Matrix.get(i).add(
                            Matrix.get(i - 1).get(j) + Matrix.get(i).get(j - 1)
                    );
                }
            }
        }


        for (ArrayList<Integer> row : Matrix) {
            System.out.println(row);
        }
        System.out.println(Matrix);

        long end = System.nanoTime();
        long duration = end - start; // 单位：纳秒
        System.out.println(duration);
    }
}

import java.util.Arrays;

public class calculate {
    public static void main(String[] args) {
        int length = 20;
        int[] squares = new int[length];
        for (int i = 0; i < length; i++) {
            squares[i] = (i + 1) * (i + 1);
        }
        System.out.println(Arrays.toString(squares));
        System.out.println("length=" + squares.length);

        for (int j = 0; j < squares.length; j++) {
            System.out.println("squares[" + j + "] = " + squares[j]);
        }

    }
}

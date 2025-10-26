import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] myArray = new String[3];
        myArray[0] = "Well";
        myArray[1] = "hello";
        myArray[2] = "there";
        String[] myArray1 = {"well", "Hello", "world"};
        System.out.println(Arrays.toString(myArray) + " " + Arrays.toString(myArray1));

    }
}
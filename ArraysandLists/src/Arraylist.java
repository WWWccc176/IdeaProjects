import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        System.out.println("largest int = " + Integer.MAX_VALUE);
        ArrayList<String> myList = new ArrayList<>(
                List.of("Hello", "World", "Java")
        );
        System.out.println(myList);
        myList.add("Hello");
        System.out.println(myList);
    }
}

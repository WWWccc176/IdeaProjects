import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class ControlFlow {
    public static void main(String[] args) {
        Set<List<String>> myset = new HashSet<>();
        System.out.println("myset = " + myset);

        List<String> myList1 = new ArrayList<>();
        List<String> myList2 = new ArrayList<>();
        myset.add(new ArrayList<>(myList1));
        System.out.println("myset = " + myset);
        System.out.println("Before: " + myList1.hashCode());

        myList2.add("占位符");
        myset.add(myList2);
        System.out.println("myset = " + myset);

        myList1.add("Hi!");
        myList1.add("Hello!");
        myList1.add("Nice to meet you!");
        myList2.add("How are you!");
        myList2.add("Long time no see!");
        myset.remove(myList1);
        myset.add(new ArrayList<>(myList1)); // 添加新副本
        myset.remove(myList2);
        myset.add(new ArrayList<>(myList2));
        System.out.println("After: " + myList1.hashCode());
        System.out.println("Finalmyset = " + myset);
    }
}

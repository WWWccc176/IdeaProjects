import java.lang.reflect.Array;
import java.util.Arrays;

public class W511 {
    public static void main(String[] args) {
        String[] Names=new String[3];
        String sentence="It's  a small world after all";
        String sentence1="It's,,a,small,world,after,all";
        String[] words=sentence.split(" ");
        String[] words1=sentence.split(",");
        Names[0]="A";
        Names[1]="B";
        Names[2]="C";
        for (String str : Names) {
            System.out.println(str);
        }
        System.out.println("Names = "+Arrays.toString(Names));
        System.out.println("words = "+Arrays.toString(words));
        System.out.println("words = "+Arrays.toString(words1));
    }
}

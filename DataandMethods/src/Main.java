public class Main {
    public static void main(String[] args) {
        int i = 2147483647 + 1;
        System.out.println("i = " + i);


        char c = 'a';
        System.out.println(c);
        c = 10000;
        System.out.println(c);

        int fstnum = 10;
        int secnum = 20;
        System.out.println(fstnum == secnum);

        int a = 1;
        int b = 2;
        int d = 3;
        int e = 4;
        System.out.println(a < b && d < e);
        System.out.println(a < b || d < e);

        double quotient = 10.0 / 3.0;

        int f = (int) quotient;
        System.out.println(quotient);
        System.out.println(f);


    }
}
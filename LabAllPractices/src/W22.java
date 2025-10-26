public class W22 {
    public static void main(String[] args) {
        int I = (int) Math.pow(2, 10);
        System.out.println(I);
        System.out.println(integerPower(3,6));
    }

    public static int integerPower(int a,int b){
        int result = (int) Math.pow(a,b);
        return result;
    }

}

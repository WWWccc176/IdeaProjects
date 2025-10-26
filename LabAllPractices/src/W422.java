public class W422 {
    public static void main(String[] args) {
        String SSS = "I have a blue Pen.";
        System.out.println(ContainString(SSS));
        System.out.println(ContainStringWo(SSS));
    }

    public static boolean ContainString(String str) {
        return str.contains("pen");
    }

    public static boolean ContainStringWo(String str) {
        String str1 = str.toLowerCase();
        return str1.contains("pen");
    }
}

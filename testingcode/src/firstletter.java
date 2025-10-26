public class firstletter {

    public static String getFirstNLetters(String string, int n) {
        if (n > string.length() || n < 0) {
            return "Invalid n"; // 简单错误处理，可据需求修改
        }
        return string.substring(0, n); // 提取前 n 个字母
    }

    public static void main(String[] args) {
        System.out.println("First 3 letters of 'HelloWorld': " + getFirstNLetters("HelloWorld", 3)); // Output: Hel
        System.out.println("First 5 letters of 'Example': " + getFirstNLetters("Example", 5)); // Output: Examp
        System.out.println("First 10 letters of 'Short': " + getFirstNLetters("Short", 10)); // Output: Invalid n (n > length case)
    }
}



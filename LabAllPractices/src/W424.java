public class W424 {
    public static void main(String[] args) {
        System.out.println("\"programming\" 的前 3 个字母: \"" + getFirstNLetters("programming", 3) + "\""); // "pro"
        System.out.println("\"hello\" 的前 5 个字母: \"" + getFirstNLetters("hello", 5) + "\""); // "hello"
        System.out.println("\"world\" 的前 0 个字母: \"" + getFirstNLetters("world", 0) + "\""); // "" (空字符串)
        System.out.println("\"test\" 的前 10 个字母: \"" + getFirstNLetters("test", 10) + "\""); // "Error: n 超出范围" (错误处理)
    }

    public static String getFirstNLetters(String text, int n) {
        if (n < 0 || n > text.length()) {
            return "Error: n 超出范围"; // 或者抛出异常，或者根据需求处理错误输入
        }
        return text.substring(0, n); // 提取从索引 0 到 n (不包含) 的子字符串
    }
}

public class W431 {
    public static void main(String[] args) {
        String SSTR = "Hello, World!";
        String SSTr = "HelloWorld";
        System.out.println(Ial(SSTR));
        System.out.println(Ial(SSTr));
    }

    public static boolean Ial(String str) {
        if (str == null || str.isEmpty()) { // 处理 null 或空字符串
            return false; // 空字符串或 null 字符串不算作 "所有字符都是字母"
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!Character.isLetter(c)) { // 使用 Character.isLetter() 检查字符是否是字母
                return false; // 只要有一个字符不是字母，就返回 false
            }
        }
        return true; // 循环结束，所有字符都是字母，返回 true
    }
}

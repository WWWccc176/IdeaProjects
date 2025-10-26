public class W432 {


    // 子方法：检查密码是否不包含空格
    public static boolean hasNoSpaces(String password) {
        return !password.contains(" "); // 使用 contains() 检查是否包含空格，然后取反
    }

    // 子方法：检查密码长度是否至少为 8 个字符
    public static boolean isLongEnough(String password) {
        return password.length() >= 8;
    }

    // 子方法：检查密码是否包含至少一个大写字母
    public static boolean hasUpperCase(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))){//这个判断条件写得很好
                return true; // 找到一个大写字母，返回 true
            }
        }
        return false; // 没有找到大写字母，返回 false
    }

    // 子方法：检查密码是否包含至少一个小写字母
    public static boolean hasLowerCase(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (Character.isLowerCase(password.charAt(i))) {
                return true; // 找到一个小写字母，返回 true
            }
        }
        return false; // 没有找到小写字母，返回 false
    }

    // 子方法：检查密码是否包含至少一个数字
    public static boolean hasDigit(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                return true; // 找到一个数字，返回 true
            }
        }
        return false; // 没有找到数字，返回 false
    }

    // 主方法：检查密码是否有效
    public static boolean isValidPassword(String password) {
        if (password == null) { // 处理 null 输入
            return false; // null 密码无效
        }
        return hasNoSpaces(password) && // 检查不包含空格
                isLongEnough(password) && // 检查长度至少为 8
                hasUpperCase(password) && // 检查包含大写字母
                hasLowerCase(password) && // 检查包含小写字母
                hasDigit(password);      // 检查包含数字
    }

    public static void main(String[] args) {
        // ... (之前的 main 方法) ...
        System.out.println("\"ValidPassword1\" 是否是有效密码? " + isValidPassword("ValidPassword1")); // true
        System.out.println("\"short\" 是否是有效密码? " + isValidPassword("short")); // false (太短)
        System.out.println("\"NoDigitsHere\" 是否是有效密码? " + isValidPassword("NoDigitsHere")); // false (缺少数字)
        System.out.println("\"NOLOWERCASE1\" 是否是有效密码? " + isValidPassword("NOLOWERCASE1")); // false (缺少小写字母)
        System.out.println("\"nouppercase1\" 是否是有效密码? " + isValidPassword("nouppercase1")); // false (缺少大写字母)
        System.out.println("\"Has space 1\" 是否是有效密码? " + isValidPassword("Has space 1")); // false (包含空格)
        System.out.println("null 是否是有效密码? " + isValidPassword(null)); // false (null 密码)
    }
}



public class W521 {
    public static void main(String[] args) {
        // ... (之前的 main 方法) ...
        System.out.println("\"MU43 BOMM 0101 1234 5678 9101 0000 MUR\" 是否是 IBAN? " + isIban("MU43 BOMM 0101 1234 5678 9101 0000 MUR")); // true
        System.out.println("\"Fr76 3000 6000 0112 3456 7890 189\" 是否是 IBAN? " + isIban("Fr76 3000 6000 0112 3456 7890 189")); // false (国家代码小写)
        System.out.println("\"FR76 3000 6000 0112 3456 7890 1891 9427 883\" 是否是 IBAN? " + isIban("FR76 3000 6000 0112 3456 7890 1891 9427 883")); // false (太长)
        System.out.println("\"GB79NWBK23987010000000\" 是否是 IBAN? " + isIban("GB79NWBK23987010000000")); // true (无空格)
        System.out.println("\"\" 是否是 IBAN? " + isIban("")); // false (太短)
        System.out.println("null 是否是 IBAN? " + isIban(null)); // false (null)
    }

    public static boolean isIban(String input) {
        if (input == null) {
            return false; // null 输入不是 IBAN
        }

        String ibanNoSpaces = input.replace(" ", ""); // 移除所有空格

        if (ibanNoSpaces.length() < 5 || ibanNoSpaces.length() > 34) { // 长度检查 (国家代码 2 + 校验位 2 + BBAN 至少 1, 最多 30)
            return false; // 长度不符合 IBAN 规范
        }

        // 检查国家代码 (前两个字符必须是大写字母)
        String countryCode = ibanNoSpaces.substring(0, 2);
        if (!isUpperCaseLetters(countryCode)) { // 使用辅助方法 isUpperCaseLetters (见下面)
            return false; // 国家代码无效
        }

        // 检查校验位 (接下来的两个字符必须是数字)
        String checkDigits = ibanNoSpaces.substring(2, 4);
        if (!isAllDigits(checkDigits)) { // 使用辅助方法 isAllDigits (见下面)
            return false; // 校验位无效
        }

        // 检查 BBAN (剩余部分必须是字母数字字符)
        String bban = ibanNoSpaces.substring(4);
        if (!isAlphaNumeric(bban)) { // 使用辅助方法 isAlphaNumeric (见下面)
            return false; // BBAN 无效
        }

        return true; // 所有条件都满足，是有效的 IBAN
    }

    // 辅助方法：检查字符串是否只包含大写字母
    private static boolean isUpperCaseLetters(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isUpperCase(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // 辅助方法：检查字符串是否只包含数字
    private static boolean isAllDigits(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // 辅助方法：检查字符串是否只包含字母数字字符
    private static boolean isAlphaNumeric(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isLetterOrDigit(text.charAt(i))) {//合并方法，用.isLetterOrDigit判断是否为数字或字母
                return false;
            }
        }
        return true;
    }
}



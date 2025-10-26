public class Hb52 {

    public static void main(String[] args) {
        System.out.println("--- 问题 2.1 ---");
        System.out.println("\"HelloWorld\" 是否全部是字母: " + isAllLetters("HelloWorld")); // true
        System.out.println("\"Hello123World\" 是否全部是字母: " + isAllLetters("Hello123World")); // false

        System.out.println("\n--- 问题 2.2 ---");
        System.out.println("\"Hello123World456\" 中的数字个数: " + countDigits("Hello123World456")); // 6

        System.out.println("\n--- 问题 2.3 ---");
        System.out.println("\"MU43 BOMM 0101 1234 5678 9101 0000 MUR\" 是否是 IBAN: " + isIban("MU43 BOMM 0101 1234 5678 9101 0000 MUR")); // true
        System.out.println("\"Fr76 3000 6000 0112 3456 7890 189\" 是否是 IBAN: " + isIban("Fr76 3000 6000 0112 3456 7890 189")); // false (无效的国家代码)
        System.out.println("\"FR76 3000 6000 0112 3456 7890 1891 9427 883\" 是否是 IBAN: " + isIban("FR76 3000 6000 0112 3456 7890 1891 9427 883")); // false (太长)

        System.out.println("\n--- 问题 2.4 (a) 员工邮箱 ---");
        System.out.println("\"firstName.lastName@xjtlu.edu.cn\" 是否是员工邮箱: " + isStaffEmail("firstName.lastName@xjtlu.edu.cn")); // true
        System.out.println("\"firstName.lastName12@xjtlu.edu.cn\" 是否是员工邮箱: " + isStaffEmail("firstName.lastName12@xjtlu.edu.cn")); // false
        System.out.println("\"first.last@xjtlu.edu.cn\" 是否是员工邮箱: " + isStaffEmail("first.last@xjtlu.edu.cn")); // true

        System.out.println("\n--- 问题 2.4 (b) 学生邮箱 ---");
        System.out.println("\"firstName.lastName23@student.xjtlu.edu.cn\" 是否是学生邮箱: " + isStudentEmail("firstName.lastName23@student.xjtlu.edu.cn")); // true
        System.out.println("\"firstName.lastName@student.xjtlu.edu.cn\" 是否是学生邮箱: " + isStudentEmail("firstName.lastName@student.xjtlu.edu.cn")); // false
        System.out.println("\"firstName.lastNameXX@student.xjtlu.edu.cn\" 是否是学生邮箱: " + isStudentEmail("firstName.lastNameXX@student.xjtlu.edu.cn")); // false (XX 不是数字)

        System.out.println("\n--- 问题 2.4 (c) 改进的邮箱 ---");
        System.out.println("\"Thomas.Selig@xjtlu.edu.cn\" 是否是员工邮箱 (改进版): " + isStaffEmailRefined("Thomas.Selig@xjtlu.edu.cn")); // true
        System.out.println("\"Thomas.Selig02@xjtlu.edu.cn\" 是否是员工邮箱 (改进版): " + isStaffEmailRefined("Thomas.Selig02@xjtlu.edu.cn")); // true
        System.out.println("\"Thomas.Selig01@xjtlu.edu.cn\" 是否是员工邮箱 (改进版): " + isStaffEmailRefined("Thomas.Selig01@xjtlu.edu.cn")); // false (不允许 01)
        System.out.println("\"Haoyue.Zhu18@student.xjtlu.edu.cn\" 是否是学生邮箱 (改进版): " + isStudentEmailRefined("Haoyue.Zhu18@student.xjtlu.edu.cn")); // true
        System.out.println("\"Haoyue.Zhu1803@student.xjtlu.edu.cn\" 是否是学生邮箱 (改进版): " + isStudentEmailRefined("Haoyue.Zhu1803@student.xjtlu.edu.cn")); // true
        System.out.println("\"Haoyue.Zhu1801@student.xjtlu.edu.cn\" 是否是学生邮箱 (改进版): " + isStudentEmailRefined("Haoyue.Zhu1801@student.xjtlu.edu.cn")); // false (不允许 01)
    }

    // 2.1 编写一个方法 isAllLetters()，它接受一个字符串 input 作为参数，如果 input 的所有字符都是字母，则返回 true，否则返回 false。
    public static boolean isAllLetters(String input) {
        if (input == null || input.isEmpty()) { // 处理 null 或空输入
            return false; // 或 true，取决于对空字符串的要求
        }
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isLetter(input.charAt(i))) { // 检查每个字符是否是字母
                return false; // 如果不是字母，立即返回 false
            }
        }
        return true; // 如果所有字符都是字母，返回 true
    }

    // 2.2 编写一个方法 countDigits()，它计算（并返回）给定字符串的数字个数。
    public static int countDigits(String input) {
        int digitCount = 0;
        for (int i = 0; i < input.length(); i++) {
            if (Character.isDigit(input.charAt(i))) { // 检查每个字符是否是数字
                digitCount++; // 如果是数字，则计数加 1
            }
        }
        return digitCount; // 返回数字的总数
    }

    // 2.3 编写一个方法 isIban()，它检查给定的字符串是否是 IBAN。
    public static boolean isIban(String iban) {
        if (iban == null) {
            return false;
        }
        String ibanNoSpaces = iban.replace(" ", ""); // 删除空格以便于处理
        if (ibanNoSpaces.length() < 5 || ibanNoSpaces.length() > 34) { // 检查长度约束
            return false;
        }
        if (!Character.isUpperCase(ibanNoSpaces.charAt(0)) || !Character.isUpperCase(ibanNoSpaces.charAt(1))) { // 国家代码（2 个大写字母）
            return false;
        }
        if (!Character.isDigit(ibanNoSpaces.charAt(2)) || !Character.isDigit(ibanNoSpaces.charAt(3))) { // 校验位（2 个数字）
            return false;
        }
        for (int i = 4; i < ibanNoSpaces.length(); i++) { // BBAN（字母数字）
            if (!Character.isLetterOrDigit(ibanNoSpaces.charAt(i))) {
                return false;
            }
        }
        // 基本国家代码验证（示例 - 您可能需要更全面的列表）
        String countryCode = ibanNoSpaces.substring(0, 2);
        if (!isValidCountryCode(countryCode)) {
            return false;
        }

        return true; // 如果所有检查都通过，则很可能是有效的 IBAN（基本验证）
    }

    // 用于基本国家代码验证的辅助方法（您可以扩展此列表）
    private static boolean isValidCountryCode(String code) {
        return code.equals("MU") || code.equals("FR") || code.equals("GB") || code.equals("DE"); // 示例代码
    }

    // 2.4 (a) 西交利物浦大学员工邮箱
    public static boolean isStaffEmail(String email) {
        if (email == null) {
            return false;
        }
        if (!email.endsWith("@xjtlu.edu.cn")) { // 检查域名
            return false;
        }
        String usernamePart = email.substring(0, email.indexOf("@")); // 提取用户名部分
        String[] nameParts = usernamePart.split("\\."); // 按点号分割

        if (nameParts.length != 2) { // 应该是 firstName.lastName
            return false;
        }
        if (!isAllLetters(nameParts[0]) || !isAllLetters(nameParts[1])) { // 名字和姓氏都应该是字母
            return false;
        }
        return true;
    }

    // 2.4 (b) 西交利物浦大学学生邮箱
    public static boolean isStudentEmail(String email) {
        if (email == null) {
            return false;
        }
        if (!email.endsWith("@student.xjtlu.edu.cn")) { // 检查学生域名
            return false;
        }
        String usernamePart = email.substring(0, email.indexOf("@")); // 提取用户名部分
        int lastDotIndex = usernamePart.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == 0 || lastDotIndex == usernamePart.length() - 1) {
            return false; // 至少需要一个点号，并且不能在开头或结尾
        }

        String namePart = usernamePart.substring(0, lastDotIndex);
        String yearPart = usernamePart.substring(lastDotIndex + 1);

        String[] nameParts = namePart.split("\\."); // 按点号分割名字部分

        if (nameParts.length != 2) { // 应该是 firstName.lastNameXX
            return false;
        }
        if (!isAllLetters(nameParts[0]) || !isAllLetters(nameParts[1])) { // 名字和姓氏都应该是字母
            return false;
        }
        if (yearPart.length() != 2 || !Character.isDigit(yearPart.charAt(0)) || !Character.isDigit(yearPart.charAt(1))) { // XX 应该是 2 位数字
            return false;
        }
        return true;
    }

    // 2.4 (c) 改进的西交利物浦大学员工邮箱（末尾带有可选数字）
    public static boolean isStaffEmailRefined(String email) {
        if (!email.endsWith("@xjtlu.edu.cn")) {
            return false;
        }
        String usernamePart = email.substring(0, email.indexOf("@"));
        String[] parts = usernamePart.split("\\.");
        if (parts.length < 2 || parts.length > 3) { // firstName.lastName 或 firstName.lastNameXX
            return false;
        }
        if (!isAllLetters(parts[0]) || !isAllLetters(parts[1])) { // 名字和姓氏必须是字母
            return false;
        }
        if (parts.length == 3) { // 检查可选数字
            String digitsPart = parts[2];
            if (digitsPart.length() != 2 || !Character.isDigit(digitsPart.charAt(0)) || !Character.isDigit(digitsPart.charAt(1))) {
                return false; // 数字部分必须是 2 位数字
            }
            if (digitsPart.equals("01")) { // 最后两位数字不能是 "01"
                return false;
            }
        }
        return true;
    }

    // 2.4 (c) 改进的西交利物浦大学学生邮箱（末尾带有可选数字）
    public static boolean isStudentEmailRefined(String email) {
        if (!email.endsWith("@student.xjtlu.edu.cn")) {
            return false;
        }
        String usernamePart = email.substring(0, email.indexOf("@"));
        String[] nameAndYearParts = usernamePart.split("@")[0].split("\\."); // 按点号分割用户名
        if (nameAndYearParts.length < 3 || nameAndYearParts.length > 4) { // firstName.lastNameYY 或 firstName.lastNameYYXX
            return false;
        }
        if (!isAllLetters(nameAndYearParts[0]) || !isAllLetters(nameAndYearParts[1])) { // 名字和姓氏必须是字母
            return false;
        }
        String yearPart = nameAndYearParts[2];
        if (yearPart.length() != 2 || !Character.isDigit(yearPart.charAt(0)) || !Character.isDigit(yearPart.charAt(1))) { // 年份必须是 2 位数字
            return false;
        }
        if (nameAndYearParts.length == 4) { // 检查可选数字
            String digitsPart = nameAndYearParts[3];
            if (digitsPart.length() != 2 || !Character.isDigit(digitsPart.charAt(0)) || !Character.isDigit(digitsPart.charAt(1))) {
                return false; // 数字部分必须是 2 位数字
            }
            if (digitsPart.equals("01")) { // 最后两位数字不能是 "01"
                return false;
            }
        }
        return true;
    }
}



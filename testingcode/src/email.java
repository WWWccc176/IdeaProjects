public class email {

    public static String getNameFromEmailAddress(String email) {
        if (!isXJTLUEmailAddress(email)) { // 使用上面的方法先验证邮箱格式
            return "Invalid XJTLU email";
        }
        String namePart = email.substring(0, email.indexOf("@")); // 提取 @ 之前的名字部分
        String[] names = namePart.split("\\."); // 使用 "." 分割 first and last name (需要转义 \\.)
        if (names.length == 2) {
            return names[0] + " " + names[1]; // 返回 "firstName lastName" 格式
        } else {
            return "Could not extract name"; // 处理名字部分格式不符合预期的情况
        }
    }

    // 复用上面的 isXJTLUEmailAddress 方法 (需要复制过来或者在同一个类中)
    public static boolean isXJTLUEmailAddress(String email) {
        return email.endsWith("@xjtlu.edu.cn") && email.contains(".") && email.indexOf(".") < email.indexOf("@");
    }


    public static void main(String[] args) {
        System.out.println("Name from 'firstname.lastname@xjtlu.edu.cn': " + getNameFromEmailAddress("firstname.lastname@xjtlu.edu.cn")); // Output: firstname lastname
        System.out.println("Name from 'invalid-email@xjtlu.edu.cn': " + getNameFromEmailAddress("invalid-email@xjtlu.edu.cn")); // Output: invalid-email lastname (still extracts, based on simple split)
        System.out.println("Name from 'not-xjtluemail': " + getNameFromEmailAddress("not-xjtluemail")); // Output: Invalid XJTLU email
    }
}



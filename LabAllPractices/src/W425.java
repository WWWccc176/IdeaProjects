public class W425 {
    public static void main(String[] args) {
        System.out.println("\"firstname.lastname@xjtlu.edu.cn\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("firstname.lastname@xjtlu.edu.cn")); // true
        System.out.println("\"invalid-email\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("invalid-email")); // false
        System.out.println("\"name@example.com\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("name@example.com")); // false
        System.out.println("\".name@xjtlu.edu.cn\" 是 XJTLU 邮箱吗? " + isXJTLUEmail(".name@xjtlu.edu.cn")); // false
        System.out.println("\"name.@xjtlu.edu.cn\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("name.@xjtlu.edu.cn")); // false
        System.out.println("\"name@xjtlu.edu.cn\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("name@xjtlu.edu.cn")); // false (缺少 .)
        System.out.println("null 是 XJTLU 邮箱吗? " + isXJTLUEmail(null)); // false (null 输入)
        System.out.println("\"test@xjtlu.edu.cn\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("test@xjtlu.edu.cn")); // false (缺少.)
        System.out.println("\"test.name@xjtlu.edu.cn.extra\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("test.name@xjtlu.edu.cn.extra")); // false (域名不对)
        System.out.println("\" test.name@xjtlu.edu.cn\" 是 XJTLU 邮箱吗? " + isXJTLUEmail(" test.name@xjtlu.edu.cn")); // false (包含空格)
        System.out.println("\"test.name@xjtlu.edu.cn\" 是 XJTLU 邮箱吗? " + isXJTLUEmail("test.name@xjtlu.edu.cn")); // true
    }

    public static boolean isXJTLUEmail(String email) {
        // 1. 检查 null (防御性编程，最先检查)
        if (email == null) {
            return false;
        }

        // 2. 检查是否包含空格 (可以在早期排除)
        if (email.contains(" ")) {
            return false;
        }

        // 3. 检查域名是否正确结尾
        String requiredDomain = "@xjtlu.edu.cn";
        if (!email.endsWith(requiredDomain)) {
            return false;
        }

        // 4. 查找 '@' 的位置
        int atIndex = email.indexOf('@');

        // 5. 检查 '@' 是否存在且不在开头 (用户名不能为空)
        // 同时，由于我们已经检查了 endsWith，这里的 atIndex 肯定小于 email.length() - requiredDomain.length()
        // 并且因为检查了域名，'@' 后面肯定有字符，所以 atIndex 不会是最后一个字符
        // 还需要检查是否只有一个 '@'
        if (atIndex <= 0 || email.lastIndexOf('@') != atIndex) {
            return false;
        }

        // 6. 只有在 '@' 位置有效后，才提取 namePart
        String namePart = email.substring(0, atIndex);

        // 7. 检查 namePart 是否包含 '.'
        int dotIndex = namePart.indexOf('.');

        // 8. 检查 '.' 是否存在，并且不在 namePart 的开头或结尾
        //    同时，要确保 namePart 中只有一个 '.' (可选但推荐)
        if (dotIndex <= 0 || dotIndex == namePart.length() - 1 /* || namePart.lastIndexOf('.') != dotIndex */) {
            return false;
        }

        // 如果所有检查都通过了
        return true;
        // 注意：这里所有的检查都是独立的且按顺序的，由前向后逐级筛查，有一项不合格直接返回 false。
    }
}


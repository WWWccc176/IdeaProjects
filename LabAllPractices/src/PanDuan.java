/**
 * ===================== 判断型方法 (.isX) =====================
 *
 * // String 类
 * boolean isEmpty()               // 检查字符串是否为空 (length == 0)
 * boolean isBlank()                // 检查是否为空或全为空白字符 (Java 11+)
 * boolean matches(String regex)    // 检查是否匹配正则表达式
 *
 * // Character 类（静态方法）
 * static boolean isDigit(char ch)   // 判断字符是否为数字
 * static boolean isLetter(char ch)  // 判断字符是否为字母
 * static boolean isWhitespace(char ch) // 判断是否为空白符（空格、\t、\n 等）
 * static boolean isLowerCase(char ch)  // 判断是否小写字母
 * static boolean isUpperCase(char ch)  // 判断是否大写字母
 *
 * // 集合框架（如 Collection）
 * boolean isEmpty()               // 检查集合是否为空（List/Set/Map 等通用）
 *
 * // Optional 类
 * boolean isEmpty()               // 检查 Optional 是否无值（Java 11+）
 * boolean isPresent()             // 检查 Optional 是否有值
 *
 * // 文件操作（NIO）
 * boolean isDirectory()           // 检查 Path 是否为目录
 * boolean isRegularFile()         // 检查 Path 是否为普通文件
 *
 * ===================== 转换型方法 (.toX) =====================
 *
 * // String 类
 * String toLowerCase()            // 转为小写字符串
 * String toUpperCase()            // 转为大写字符串
 * char[] toCharArray()            // 转为字符数组
 *
 * // 基本类型转换（静态方法）
 * static int Integer.parseInt(String s)       // 字符串转 int
 * static double Double.parseDouble(String s)  // 字符串转 double
 * static boolean Boolean.parseBoolean(String s) // 字符串转 boolean
 *
 * // 进制转换
 * static String Integer.toHexString(int i)    // 转十六进制字符串
 * static String Integer.toBinaryString(int i) // 转二进制字符串
 * static String Integer.toOctalString(int i)  // 转八进制字符串
 *
 * // 对象转换
 * String toString()                // 所有对象继承的方法（需重写）
 * static String String.valueOf(Object obj) // 对象转字符串（包括基本类型）
 *
 * // 集合转换
 * List<T> List.of(T... elements)   // 转为不可变列表（Java 9+）
 * Set<T> Set.of(T... elements)     // 转为不可变集合（Java 9+）
 *
 * // 日期时间（java.time）
 * LocalDate toLocalDate()          // 转换日期类型（如从 TemporalAccessor）
 * String toISOString()             // 转为 ISO 格式字符串（如 Instant）
 *
 * //String str = String.valueOf(Name);可以直接将各种值转化为String。
 */


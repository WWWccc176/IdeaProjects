import java.util.Arrays;
import java.util.ArrayList;

public class Hb53 {
    public static void main(String[] args) {
        System.out.println("--- 问题 3.1 ---");
        question3_1();

        System.out.println("\n--- 问题 3.2 ---");
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("the", "person", "did", "this", "there"));
        String prefix = "th";
        System.out.println("以 \"" + prefix + "\" 开头的单词计数: " + countByPrefix(wordList, prefix)); // 2

        System.out.println("\n--- 问题 3.3 (*) ---");
        System.out.println("列表中单词计数: " + countWords(wordList)); // 4 (假设 "the", "person", "did", "this" 是单词)
    }

    // 3.1 仔细阅读讲义（幻灯片 25-33）。特别注意幻灯片 27。
    //     尝试这些方法：remove() 做什么？参考此处 ArrayLists 的 Java 文档，
    //     尝试使用不同的方法。我们可以将 ArrayList 转换为数组吗？如何转换？这有什么用？
    public static void question3_1() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        System.out.println("初始 ArrayList: " + list);

        list.remove("Banana"); // 按值删除
        System.out.println("remove(\"Banana\") 之后: " + list);

        list.remove(0); // 按索引删除
        System.out.println("remove(0) 之后: " + list);

        list.add(0, "Date"); // 在索引处添加
        System.out.println("add(0, \"Date\") 之后: " + list);

        System.out.println("ArrayList 的大小: " + list.size());
        System.out.println("列表中是否包含 \"Cherry\"？" + list.contains("Cherry"));
        System.out.println("\"Cherry\" 的索引: " + list.indexOf("Cherry"));

        // 将 ArrayList 转换为数组
        String[] arrayFromList = list.toArray(new String[0]); // 推荐的转换方式
        System.out.print("来自 ArrayList 的数组: ");
        for (String str : arrayFromList) {
            System.out.print(str + " ");
        }
        System.out.println();

        // 为什么要转换为数组？
        // - 与仅接受数组的旧 API 兼容。
        // - 在某些基于数组的操作中可能略有性能优势。
        // - 当您在构建动态列表后需要固定大小的数据结构时。
    }

    // 3.2 编写一个方法 countByPrefix()，它接受两个参数：一个 String 对象 ArrayList list 和一个 String prefix。
    //     该方法应返回列表中以 prefix 开头的元素数量。
    public static int countByPrefix(ArrayList<String> list, String prefix) {
        int count = 0;
        for (String str : list) {
            if (str.startsWith(prefix)) { // 检查字符串是否以给定的前缀开头
                count++;
            }
        }
        return count;
    }

    // 3.3 (*) 编写一个方法 countWords()，它接受一个 String ArrayList list 作为参数，
    //     并返回列表中单词的数量，即列表中完全由字母组成的元素的数量。
    public static int countWords(ArrayList<String> list) {
        int wordCount = 0;
        for (String str : list) {
            if (isAllLetters(str)) { // 重用第 2 节的 isAllLetters 方法
                wordCount++;
            }
        }
        return wordCount;
    }

    // 来自 StringFiltering 的辅助方法（用于 3.3） - 如果需要，您可以将其移动到公共实用程序类
    public static boolean isAllLetters(String input) {
        if (input == null || input.isEmpty()) {
            return false; // 或 true，取决于对空字符串的要求
        }
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isLetter(input.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}



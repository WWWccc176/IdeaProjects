public class W426 {

    public static String getFilling(String input, String bound) {
        int firstIndex = input.indexOf(bound); // 查找第一次出现 bound 的索引
        if (firstIndex == -1) { // 如果第一次出现都找不到，说明出现次数少于两次
            return "none";
        }
        int lastIndex = input.lastIndexOf(bound); // 查找最后一次出现 bound 的索引
        if (lastIndex == -1 || lastIndex == firstIndex) { // 如果最后一次出现找不到，或者最后一次出现和第一次出现是同一个位置，说明出现次数少于两次
            return "none";
        }
        int startIndex = firstIndex + bound.length(); // 填充内容的起始索引，在第一次出现的 bound 之后
        int endIndex = lastIndex; // 填充内容的结束索引，在最后一次出现的 bound 之前
        return input.substring(startIndex, endIndex); // 提取填充内容子字符串
    }

    public static void main(String[] args) {
        // ... (之前的 main 方法) ...
        String input = "slice of bread, some ham, other slice of bread";
        String bound = "bread";
        System.out.println("input: \"" + input + "\", bound: \"" + bound + "\", filling: \"" + getFilling(input, bound) + "\""); // ", some ham, other slice of "

        input = "apple banana apple";
        bound = "apple";
        System.out.println("input: \"" + input + "\", bound: \"" + bound + "\", filling: \"" + getFilling(input, bound) + "\""); // " banana "

        input = "single bread";
        bound = "bread";
        System.out.println("input: \"" + input + "\", bound: \"" + bound + "\", filling: \"" + getFilling(input, bound) + "\""); // "none" (bound 只出现一次)

        input = "no bread here";
        bound = "bread";
        System.out.println("input: \"" + input + "\", bound: \"" + bound + "\", filling: \"" + getFilling(input, bound) + "\""); // "none" (bound 没有出现)
    }
}



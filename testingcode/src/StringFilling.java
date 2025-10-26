public class StringFilling {

    public static String getFilling(String input, String bound) {
        int firstIndex = input.indexOf(bound);
        int lastIndex = input.lastIndexOf(bound);

        if (firstIndex != -1 && firstIndex != lastIndex) { // 确保 bound 出现两次且位置不同
            return input.substring(firstIndex + bound.length(), lastIndex); // 提取两个 bound 之间的内容
        } else {
            return "none"; // bound 没有出现两次或只出现一次
        }
    }

    public static void main(String[] args) {
        String input = "slice of bread, some ham, other slice of bread";
        String bound = "bread";
        System.out.println("Filling between 'bread' in input: \"" + getFilling(input, bound) + "\""); // Output: , some ham, other slice of

        String input2 = "single bread slice";
        System.out.println("Filling between 'bread' in input2: \"" + getFilling(input2, "bread") + "\""); // Output: none (bound only appears once)
    }
}



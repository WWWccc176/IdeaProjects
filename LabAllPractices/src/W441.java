public class W441 {
    public static boolean containsAllCharsLoopCharAtOnly(String input, String subset) {
        if (subset.isEmpty()) {
            return true;
        }
        if (input.isEmpty() && !subset.isEmpty()) {
            return false;
        }

        String currentInput = input; // 使用 currentInput 来模拟 "移除" 已使用字符的效果

        for (int i = 0; i < subset.length(); i++) {
            char subsetChar = subset.charAt(i);
            boolean foundChar = false;
            for (int j = 0; j < currentInput.length(); j++) {
                if (currentInput.charAt(j) == subsetChar) {
                    foundChar = true;
                    // 模拟 "移除" 已使用的字符：
                    // 将 currentInput 更新为移除当前匹配字符后的新字符串
                    currentInput = currentInput.substring(0, j) + currentInput.substring(j + 1);
                    break; // 找到一个字符就跳出内循环
                }
            }
            if (!foundChar) {
                return false; // 如果 subset 的当前字符在 input 中找不到，则返回 false
            }
        }
        return true; // 循环结束后，如果 subset 的所有字符都在 input 中找到了，则返回 true
    }

    public static void main(String[] args) {
        // 测试用例 (与之前的版本可以使用相同的测试用例)
        System.out.println(containsAllCharsLoopCharAtOnly("programming", "gram"));   // true
        System.out.println(containsAllCharsLoopCharAtOnly("banana", "ban"));      // true
        System.out.println(containsAllCharsLoopCharAtOnly("apple", "ple"));      // true
        System.out.println(containsAllCharsLoopCharAtOnly("test", "set"));       // true
        System.out.println(containsAllCharsLoopCharAtOnly("algorithm", "grit"));  // true

        System.out.println(containsAllCharsLoopCharAtOnly("programming", "grmz"));  // false
        System.out.println(containsAllCharsLoopCharAtOnly("banana", "band"));     // false
        System.out.println(containsAllCharsLoopCharAtOnly("apple", "pale"));     // false
        System.out.println(containsAllCharsLoopCharAtOnly("test", "taste"));      // false
        System.out.println(containsAllCharsLoopCharAtOnly("algorithm", "rhythm")); // false

        System.out.println(containsAllCharsLoopCharAtOnly("", ""));             // true (空 subset)
        System.out.println(containsAllCharsLoopCharAtOnly("abc", ""));          // true (空 subset)
        System.out.println(containsAllCharsLoopCharAtOnly("", "abc"));          // false (空 input, 非空 subset)
        System.out.println(containsAllCharsLoopCharAtOnly("aabbcc", "abcabc")); // true (频率相同)
        System.out.println(containsAllCharsLoopCharAtOnly("aabbc", "abcabc"));  // false (input 'c' 频率不够)
        System.out.println(containsAllCharsLoopCharAtOnly("aabbcc", "abccabc")); // false (subset 'c' 频率超出 input)
    }
}



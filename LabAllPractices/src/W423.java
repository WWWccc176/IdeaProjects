public class W423 {
    public static void main(String[] args) {
        String SST = "computer";
        System.out.println(getMiddleThreeLetters(SST));
    }

    public static String getMiddleThreeLetters(String text) {
        int midIndex;
        int length = text.length();
        if (text.length() <= 3) {
            return text;
        } else {
            if (length % 2 == 0) { // 偶数长度
                midIndex = length / 2; // 中间位置偏右
            } else { // 奇数长度
                midIndex = length / 2 + 1; // 正中间位置
            }
        }
        int startIndex = midIndex - 1;
        return text.substring(startIndex, startIndex + 3);
    }
}

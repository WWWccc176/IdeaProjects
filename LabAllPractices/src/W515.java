public class W515 {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,3,4,5,7,9,8,8};
        System.out.println(findMinimumIndex(numbers));
    }
    public static int findMinimumIndex(int[] input) {
        if (input == null || input.length == 0) {
            return -1; // 空数组或 null 数组返回 -1，表示没有最小值
        }
        int minimum = input[0];
        int minIndex = 0;
        for (int i = 1; i < input.length; i++) {
            if (input[i] < minimum) { // 注意这里是 < 号，查找最小值
                minimum = input[i];
                minIndex = i;
            }
        }
        return minIndex;

    }
}




public class Main {
    public static void main(String[] args) {
        System.out.println(countOccurrences("aaaaaaaaaa", "aa"));//The result should be 4.
    }

    public static int countOccurrences(String input, String sub) {
        //First handle the boundary condition.
        if (sub == null || sub.isEmpty() || input.length() < sub.length()) {
            return 0;
        }

        //Using recursive techniques to count the times of repetition.
        int CountRepe = 0;
        if (input.startsWith(sub)) {
            CountRepe = 1;
        }
        return CountRepe + countOccurrences(input.substring(1), sub);
    }
}
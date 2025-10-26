public class w2ttl4 {
    public static void main(String[] args) {
        System.out.println(rangeCheck(5, 1, 10));
    }

    public static boolean rangeCheck(int toCheck, int lower, int upper) {
        return toCheck >= lower && toCheck <= upper;
    }

}


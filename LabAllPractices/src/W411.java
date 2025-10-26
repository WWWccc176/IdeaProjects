public class W411 {
    public static void main(String[] args) {
        String MyString = "Today is sunny.";
        String EmptyString = "";
        String LowerString = MyString.toLowerCase();
        char c2 = MyString.charAt(2);
        String c3 = MyString.substring(3, 5);
        String c4 = MyString.substring(4);
        int dayIndex = MyString.indexOf("day");
        int dayIndex1 = MyString.indexOf("day", 7);
        boolean starWithnny = MyString.startsWith("nny");
        boolean endsWithnyy = MyString.endsWith("nyy");

        System.out.println("MyString = " + MyString.isEmpty());
        System.out.println("EmptyString = " + EmptyString.isEmpty());
        System.out.println("MyString = " + MyString.length());
        System.out.println("EmptyString = " + EmptyString.length());
        System.out.println("c2 = " + c2);
        System.out.println("c3 = " + c3);
        System.out.println("c4 = " + c4);
        System.out.println("dayIndex = " + dayIndex);
        System.out.println("dayIndex1 = " + dayIndex1);
        System.out.println("starWithnny = " + starWithnny);
        System.out.println("endsWithnyy = " + endsWithnyy);
        System.out.println("MyString = " + MyString.replace('T', 't'));
        System.out.println("MyString = " + MyString.replace("Today", "Tomorrow"));
        System.out.println("MyString = " + MyString.toLowerCase());
        System.out.println("MyString = " + MyString.toUpperCase());
        System.out.println("M equals to L? " + MyString.equals(LowerString));
        System.out.println("M equalswo to L? " + MyString.equalsIgnoreCase(LowerString));
    }
}

public class string {
    public static void main(String[] args) {
        String myString = "Today is Monday";
        String emptyString = "";
        System.out.println("myString empty? " + myString.isEmpty());//是否为空？
        System.out.println("myString length = " + myString.length());//字符串长度
        System.out.println("emptyString empty? " + emptyString.isEmpty());
        System.out.println("emptyString length = " + emptyString.length());

        char c2 = myString.charAt(2);
        String sub37 = myString.substring(3, 7);//含头不含尾
        String sub4 = myString.substring(4);//由字符串编号4到字符串最后（此处编号从0开始）
        System.out.println("c2 = " + c2);
        System.out.println("sub37 = " + sub37);
        System.out.println("sub4 = " + sub4);

        boolean containsDay = myString.contains("day");//是否包含该字符串
        int oIndex = myString.indexOf('o');//o的索引
        int dayIndex = myString.indexOf("day");//day的索引
        int dayIndex7 = myString.indexOf("day", 7);//从字符串第7号开始的day的索引
        boolean startsWithDay = myString.startsWith("day");//字符串以day开头？
        boolean endsWithDay = myString.endsWith("day");//字符串以day结尾？
        System.out.println("Contains \"day\"? " + containsDay);
        System.out.println("Index of 'o' = " + oIndex);
        System.out.println("Index of \"day\" = " + dayIndex);
        System.out.println("Index of \"day\" in substring(7) = " + dayIndex7);
        System.out.println("Starts with \"day\"? " + startsWithDay);
        System.out.println("Ends with \"day\"? " + endsWithDay);

        String otherString = "today is Monday";
        System.out.println("myString equals otherString? "
                + myString.equals(otherString));//严格比较字符串
        System.out.println("otherString equals myString? "
                + otherString.equals(myString));//和上一个相同
        System.out.println("same strings up to casing differences? "
                + myString.equalsIgnoreCase(otherString));//忽略大小写比较
    }
}

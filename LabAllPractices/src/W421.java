public class W421 {
    public static void main(String[] args) {
        String textWithSpaces = "  This  is  a  string  with  spaces.  ";
        String textWithoutSpaces = RemoveAllSpaces(textWithSpaces);
        System.out.println("Initial: \"" + textWithSpaces + "\"");
        System.out.println("Deleted: \"" + textWithoutSpaces + "\"");
    }

    public static String RemoveAllSpaces(String str) {
        return str.replaceAll(" ", "");

    }
}

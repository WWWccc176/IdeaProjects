public class if2 {
    public static void main(String[] args) {
        boolean usernameExists = true;
        boolean passwordmatchesUsername = false;
        if (!usernameExists) {
            System.out.println("Username is not found.");
        } else if (!passwordmatchesUsername) {
            System.out.println("Incorrect password.");
        } else {
            System.out.println("Login successful!");
        }
    }
}

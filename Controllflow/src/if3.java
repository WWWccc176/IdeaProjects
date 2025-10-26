public class if3 {
    public static void main(String[] args) {
        boolean usernameExists = true;
        boolean passwordmatchesUsername = false;
        if (usernameExists) {
            if (passwordmatchesUsername) {
                System.out.println("Login successful!");
            } else {
                System.out.println("Incorrect password.");
            }
        } else {
            System.out.println("Username is not found.");
        }
    }
}

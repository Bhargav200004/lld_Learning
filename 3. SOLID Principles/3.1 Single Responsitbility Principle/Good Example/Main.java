public class Main {
    public static void main(String[] args) {
        User user = new User("John Doe", 25, "john@example.com");
        UserRepository userRepo = new UserRepository("mydb", user, "mypassword");

        user.getUserInfo();
        userRepo.saveToDatabase();
    }
}


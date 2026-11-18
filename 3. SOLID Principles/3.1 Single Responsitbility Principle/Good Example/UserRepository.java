// Good Example - UserRepository handles only database operations

public class UserRepository {
    private String db;
    private User user;
    private String password;

    public UserRepository(String db, User user, String password) {
        this.db = db;
        this.user = user;
        this.password = password;
    }

    public void saveToDatabase() {
        System.out.println("Saving user " + user.getName() + " to the database...");
    }

    public void deleteUserFromDatabase() {
        System.out.println("Deleting user " + user.getName() + " from the database...");
    }
}


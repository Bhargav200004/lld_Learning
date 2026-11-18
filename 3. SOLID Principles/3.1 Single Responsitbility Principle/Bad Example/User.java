// Bad Example - User class has too many responsibilities
// It handles user data AND database operations

public class User {
    private String name;
    private int age;
    private String email;

    public User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public void getUserInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Email: " + email);
    }

    public boolean isAdult() {
        return age >= 18;
    }

    public void saveToDatabase() {
        System.out.println("Saving user " + name + " to the database...");
    }

    public void deleteUserFromDatabase() {
        System.out.println("Deleting user " + name + " from the database...");
    }
}


// Good Example - User class only handles user data

public class User {
    private String name;
    private int age;
    private String email;

    public User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void getUserInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Email: " + email);
    }

    public boolean isAdult() {
        return age >= 18;
    }
}


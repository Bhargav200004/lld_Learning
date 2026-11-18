// Association Example - Teacher and Student have a "uses" relationship

class Teacher {
    private String name;

    public Teacher(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void teach(Student s) {
        System.out.println(name + " is teaching " + s.getName());
    }
}

class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class Association {
    public static void main(String[] args) {
        Teacher teacher1 = new Teacher("Anil Sir");
        Student student1 = new Student("Rahul");

        teacher1.teach(student1);
    }
}


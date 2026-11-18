// Aggregation Example - Department "has" Students (weak ownership)

import java.util.ArrayList;
import java.util.List;

class AggStudent {
    private String name;
    private int rollNo;

    public AggStudent(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }
}

class Department {
    private String name;
    private List<AggStudent> students;

    public Department(String name) {
        this.name = name;
        this.students = new ArrayList<>();
    }

    public void addStudent(AggStudent student) {
        students.add(student);
    }

    public void showStudents() {
        System.out.println("\nDepartment: " + name);
        System.out.println("Students:");
        for (AggStudent student : students) {
            System.out.println("Name: " + student.getName() + ", Roll No: " + student.getRollNo());
        }
    }
}

public class Aggregation {
    public static void main(String[] args) {
        AggStudent student1 = new AggStudent("Rahul", 101);
        AggStudent student2 = new AggStudent("Priya", 102);
        AggStudent student3 = new AggStudent("Amit", 103);

        Department csDepartment = new Department("Computer Science");

        csDepartment.addStudent(student1);
        csDepartment.addStudent(student2);
        csDepartment.addStudent(student3);

        csDepartment.showStudents();
    }
}


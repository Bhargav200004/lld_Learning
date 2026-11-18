// Good Example - Interfaces are segregated into Workable and Eatable

public class GoodExample {

    interface Workable {
        void work();
    }

    interface Eatable {
        void eat();
    }

    static class Robot implements Workable {
        @Override
        public void work() {
            System.out.println("Robot is working...");
        }
    }

    static class Employee implements Workable, Eatable {
        @Override
        public void work() {
            System.out.println("Employee is working....");
        }

        @Override
        public void eat() {
            System.out.println("Employee is eating....");
        }
    }

    public static void main(String[] args) {
        Employee em = new Employee();
        em.work();
        em.eat();

        Robot robot = new Robot();
        robot.work();
    }
}


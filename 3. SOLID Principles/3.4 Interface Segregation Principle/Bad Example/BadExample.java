// Bad Example - Robot is forced to implement eat() which it can't do

public class BadExample {

    interface Employee {
        void eat();
        void work();
    }

    static class Worker implements Employee {
        @Override
        public void eat() {
            System.out.println("Worker is Eating...");
        }

        @Override
        public void work() {
            System.out.println("Worker is working...");
        }
    }

    static class Robot implements Employee {
        @Override
        public void work() {
            System.out.println("Robot is working...");
        }

        @Override
        public void eat() {
            throw new UnsupportedOperationException("Robot can't eat");
        }
    }

    public static void main(String[] args) {
        Worker worker = new Worker();
        worker.eat();
        worker.work();

        Robot robot = new Robot();
        robot.work();
        // robot.eat(); // Would throw exception
    }
}


class DataBaseConnection {
    private static volatile DataBaseConnection dBaseConnection;

    private DataBaseConnection() {
    }

    public static DataBaseConnection getInstance() {

        if (dBaseConnection == null) {
            synchronized (DataBaseConnection.class) {
                if (dBaseConnection == null) {
                    dBaseConnection = new DataBaseConnection();
                }
            }
        }

        return dBaseConnection;
    }

}

public class MultithreadSingleton {
    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            DataBaseConnection connection = DataBaseConnection.getInstance();
            System.out.println("Thread 1:" + connection);
        });

        Thread thread2 = new Thread(() -> {
            DataBaseConnection connection = DataBaseConnection.getInstance();
            System.out.println("Thread 2:" + connection);
        });

        Thread thread3 = new Thread(() -> {
            DataBaseConnection connection = DataBaseConnection.getInstance();
            System.out.println("Thread 3:" + connection);
        });

        thread1.start();
        thread2.start();
        thread3.start();
    }
}

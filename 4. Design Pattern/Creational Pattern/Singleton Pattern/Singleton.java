class DataBaseConnection {
  private static DataBaseConnection dbBaseConnection;

  private DataBaseConnection() {
  }

  public static DataBaseConnection getInstance() {
    if (dbBaseConnection == null) {
      dbBaseConnection = new DataBaseConnection();
    }

    return dbBaseConnection;
  }
}

public class Singleton {
  public static void main(String[] args) {
    DataBaseConnection db1 = DataBaseConnection.getInstance();
    DataBaseConnection db2 = DataBaseConnection.getInstance();

    System.out.println(db1 + " " + db2);
  }
}

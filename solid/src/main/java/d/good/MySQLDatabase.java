package d.good;

public class MySQLDatabase implements Database {
    @Override
    public void connect() {
        System.out.println("MySQL Database connecting");
    }
}

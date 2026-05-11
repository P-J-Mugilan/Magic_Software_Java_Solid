package d.good;

public class PostgreSQLDatabase implements Database {
    @Override
    public void connect() {
        System.out.println("PostgreSQL Database connecting");
    }
}

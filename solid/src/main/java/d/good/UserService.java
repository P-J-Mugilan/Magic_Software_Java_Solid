package d.good;

public class UserService {

    private Database database;

    public UserService(Database database) {
        this.database = database;
    }

    void save () {
        database.connect();
    }
}

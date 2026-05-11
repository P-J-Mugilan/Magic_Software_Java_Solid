package d.bad;

public class UserService {

    private MySQLDatabase database =  new MySQLDatabase();

    void save () {
        database.connect();
    }
}

/**
 * Problem
 *  - cannot switch DB easily
 */

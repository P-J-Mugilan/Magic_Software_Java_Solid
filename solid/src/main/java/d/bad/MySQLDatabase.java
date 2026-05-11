package d.bad;


/**
 * D - Dependency Inversion Principles
 * Purpose
 *      - depend on abstractions, not concrete classes
 *
 *  Why
 *      - without DIP
 *      - tight coupling
 *      - difficult testing
 *      - no mocking
 *      - poor scalability
 */
public class MySQLDatabase {

    void connect () {
        System.out.println("Connecting to MySQL database...");
    }
}

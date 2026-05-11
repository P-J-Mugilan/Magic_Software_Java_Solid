package i.bad;


/**
 * I - Interface Segregation Principle
 *
 * Purpose
 *      - Clients should not depend on methods they don't use
 */
public interface Worker {
    void work();
    void eat();
}

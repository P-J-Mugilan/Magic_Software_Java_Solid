package l.bad;


/**
 * L - Liskov Substitution Principle
 *
 * Purpose :
 *      - Child classes should properly replace parent classes
 *
 * Why :
 *      - Inheritance misuse creates runtimes bugs
 */
public class Bird {

    void fly () {
        System.out.println("I am flying");
    }
}

package o.bad;


/**
 * O - Open Closed Principles
 * Purpose :
 *  - OPEN for extension
 *  - CLOSED for modification
 *
 *  Why?
 *      - Without
 *      Every new features modifies existing code
 *  Danger
 *      - bugs
 *      - regression
 *      - production issues
 */

public class PaymentService {

    public void pay (String type) {
        if (type.equals("CASH")) {
            System.out.println("cash payment");
        }
        if (type.equals("CARD")) {
            System.out.println("card payment");
        }
        if (type.equals("UPI")) {
            System.out.println("upi payment");
        }
    }
}

/**
 * Problem
 *  - Adding bank?
 *  - need to modify class
 */

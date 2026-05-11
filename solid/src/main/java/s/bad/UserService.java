package s.bad;


/**
 * S - Single Responsibility Principles
 * Purpose :
 *      A class should have only ONE reason to change
 *
 *
 *      Why?
 *      before single responsibility principle
 *      - giant classes
 *      - difficult debugging
 *      - merge conflicts
 *      - hard testing
 *      - tightly couple code
 */



public class UserService {

    public void saveUser (String name){
        System.out.println("save user");
    }

    public void generateReport() {
        System.out.println("generate report");
    }

    public void sendEmail(String email){
        System.out.println("sending email");
    }
}

/**
 * Problem
 *  - If:
 *      - report changes
 *      - email logic changes
 *      - DB changes
 *      This class changes for multiple reasons
 */

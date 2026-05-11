package l.bad;

public class Ostrich extends Bird{

    void fly () {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}

/**
 * Problem
 *  - Ostrich is NOT a flying bird
 *  here broken inheritance
 */
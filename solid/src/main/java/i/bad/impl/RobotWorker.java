package i.bad.impl;

import i.bad.Worker;

public class RobotWorker implements Worker {


    @Override
    public void work() {
        System.out.println("RobotWorker working");
    }

    @Override
    public void eat() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}

/**
 * Problem
 * robot doesn't eat
 */

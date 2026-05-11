package i.good.impl;

import i.good.Workable;

public class RobotWorker implements Workable {
    @Override
    public void work() {
        System.out.println("RobotWorker work");
    }
}

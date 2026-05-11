package i.good.impl;

import i.bad.Worker;
import i.good.Eatable;
import i.good.Workable;

public class HumanWorker implements Workable, Eatable {
    @Override
    public void eat() {
        System.out.println("HumanWorker eating");
    }
    @Override
    public void work() {
        System.out.println("HumanWorker working");
    }
}

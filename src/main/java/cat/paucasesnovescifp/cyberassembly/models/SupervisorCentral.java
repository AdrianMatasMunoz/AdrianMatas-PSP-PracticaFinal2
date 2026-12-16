package cat.paucasesnovescifp.cyberassembly.models;

import cat.paucasesnovescifp.cyberassembly.tasks.AGVTask;
import cat.paucasesnovescifp.cyberassembly.ui.ConsoleView;
import java.util.Random;

public class SupervisorCentral {
    public static final SupervisorCentral singleton = new SupervisorCentral();
    
    private SupervisorCentral() {
    }
    
    public void waitAndPutCinta(AGVTask task, double value) throws InterruptedException {
        synchronized(task) {
            CintaTransportadora.singleton.waitAndPut(value);
        }
    }
    
    public synchronized Double retrieveNextCinta() throws InterruptedException {
        return CintaTransportadora.singleton.retrieveNext();
    }
}

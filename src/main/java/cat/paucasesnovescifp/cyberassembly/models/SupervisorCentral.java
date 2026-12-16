package cat.paucasesnovescifp.cyberassembly.models;

import cat.paucasesnovescifp.cyberassembly.tasks.AGVTask;
import cat.paucasesnovescifp.cyberassembly.ui.ConsoleView;
import java.util.Random;

public class SupervisorCentral {
    public static final SupervisorCentral singleton = new SupervisorCentral();
    private final Random random;
    private boolean emergencyStop;
    
    private SupervisorCentral() {
        random = new Random();
        emergencyStop = false;
    }
    
    public void waitForEmergencyAlert() throws InterruptedException {
        while(emergencyStop) {}
    }
    
    public void waitAndPutCinta(AGVTask task, double value) throws InterruptedException {
        synchronized(task) {
            if(random.nextDouble() < 0.05 && !emergencyStop) {
                activarAlerta();
                Thread.sleep(3000);
                desactivarAlerta(task);
            }
            CintaTransportadora.singleton.waitAndPut(value);
        }
    }
    
    public synchronized Double retrieveNextCinta() throws InterruptedException {
        return CintaTransportadora.singleton.retrieveNext();
    }
    
    public void activarAlerta() {
        emergencyStop = true;
        ConsoleView.alertEmergency();
    }
    
    public void desactivarAlerta(AGVTask task) {
        emergencyStop = false;
        ConsoleView.alertEmergencyStop();
    }
    
    public boolean emergencyStopOngoing() {
        return emergencyStop;
    }
}

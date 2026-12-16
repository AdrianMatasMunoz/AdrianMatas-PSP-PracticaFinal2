package cat.paucasesnovescifp.cyberassembly.tasks;

import cat.paucasesnovescifp.cyberassembly.models.SupervisorCentral;
import cat.paucasesnovescifp.cyberassembly.ui.ConsoleView;
import java.util.Random;

public class AGVTask implements Runnable {
    private static int nextId = 0;
    private final int id;
    private final Random random;
    
    public AGVTask() {
        random = new Random();
        id = nextId++;
    }
    
    @Override
    public void run() {
        try {
            while(true) {
                SupervisorCentral.singleton.waitForEmergencyAlert();
                
                double battery = random.nextDouble(0, 100);
                SupervisorCentral.singleton.waitAndPutCinta(this, battery);
                ConsoleView.alertNewItemCinta(this, battery);
                Thread.sleep(1000);
            }
        } catch(InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public int getId() {
        return id;
    }
}

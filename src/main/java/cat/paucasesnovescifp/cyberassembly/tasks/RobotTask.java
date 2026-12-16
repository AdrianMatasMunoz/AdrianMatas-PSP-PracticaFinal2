package cat.paucasesnovescifp.cyberassembly.tasks;

import cat.paucasesnovescifp.cyberassembly.models.CentralSoldadura;
import cat.paucasesnovescifp.cyberassembly.models.SupervisorCentral;
import cat.paucasesnovescifp.cyberassembly.ui.ConsoleView;

public class RobotTask implements Runnable {
    private static int nextId = 0;
    private final int id;
    
    public RobotTask() {
        id = nextId++;
    }
    
    @Override
    public void run() {
        try {
            while(true) {
                SupervisorCentral.singleton.waitForEmergencyAlert();
                
                Double battery = SupervisorCentral.singleton.retrieveNextCinta();
                ConsoleView.alertNewObtainedItemCinta(this, battery);
                CentralSoldadura.singleton.waitToAcquire(this, battery);
                ConsoleView.alertNewProcessedItem(this, battery);
                Thread.sleep(1000);
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public int getId() {
        return id;
    }
}

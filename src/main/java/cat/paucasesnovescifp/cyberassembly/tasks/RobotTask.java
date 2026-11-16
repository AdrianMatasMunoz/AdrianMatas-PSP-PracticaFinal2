package cat.paucasesnovescifp.cyberassembly.tasks;

import cat.paucasesnovescifp.cyberassembly.models.CentralSoldadura;
import cat.paucasesnovescifp.cyberassembly.models.CintaTransportadora;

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
                CentralSoldadura.singleton.centrals.acquire();
                Double battery = CintaTransportadora.singleton.retrieveNext();
                
                CentralSoldadura.singleton.centrals.release();
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public int getId() {
        return id;
    }
}

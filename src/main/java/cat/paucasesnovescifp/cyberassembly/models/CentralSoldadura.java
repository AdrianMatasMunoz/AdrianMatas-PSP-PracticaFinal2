package cat.paucasesnovescifp.cyberassembly.models;

import cat.paucasesnovescifp.cyberassembly.tasks.RobotTask;
import cat.paucasesnovescifp.cyberassembly.utils.GlobalSettings;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class CentralSoldadura {
    public static final CentralSoldadura singleton = new CentralSoldadura();
    
    public final Semaphore centrals;
    public final ArrayList<RobotTask> line;
    
    public void waitToAcquire(RobotTask task, double battery) throws InterruptedException {
        if(battery < 10) {
            line.addFirst(task);
        } else {
            line.addLast(task);
        }
        
        synchronized(task) {
            while(!line.isEmpty() && line.getFirst() != task) {
                task.wait();
            }
            line.remove(task);
            centrals.acquire();
            Thread.sleep(1000);
            centrals.release();
            task.notifyAll();
        }
    }
    
    private CentralSoldadura() {
        line = new ArrayList<>();
        centrals = new Semaphore(GlobalSettings.ESTACIONS_SOLDADURA);
    }
}

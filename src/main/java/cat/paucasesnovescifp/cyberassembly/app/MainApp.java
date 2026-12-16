package cat.paucasesnovescifp.cyberassembly.app;

import cat.paucasesnovescifp.cyberassembly.tasks.AGVTask;
import cat.paucasesnovescifp.cyberassembly.tasks.RobotTask;
import java.util.ArrayList;

public class MainApp {
    public static final ArrayList<Thread> allTasks = new ArrayList<>();
    
    public static void main() throws InterruptedException {
        for(int i = 0; i < 5; i++) {
            Thread curThread = new Thread(new RobotTask());
            allTasks.add(curThread);
            curThread.start();
        }
        
        for(int i = 0; i < 5; i++) {
            Thread curThread = new Thread(new AGVTask());
            allTasks.add(curThread);
            curThread.start();
        }
        
        for(Thread t : allTasks) {
            t.join();
        }
    }
}

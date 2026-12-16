package cat.paucasesnovescifp.cyberassembly.ui;

import cat.paucasesnovescifp.cyberassembly.tasks.AGVTask;
import cat.paucasesnovescifp.cyberassembly.tasks.RobotTask;

public class ConsoleView {
    public static void alertNewItemCinta(AGVTask task, double battery) {
        System.out.println("Bateria ("+battery+"%) posada a la cinta per AGV ID "+task.getId());
    }
    
    public static void alertNewObtainedItemCinta(RobotTask task, double battery) {
        System.out.println("Bateria ("+battery+"%) obtinguda per Robot ID "+task.getId());
    }
    
    public static void alertNewProcessedItem(RobotTask task, double battery) {
        System.out.println("Bateria ("+battery+"%) procesada per Robot ID "+task.getId());
    }
}

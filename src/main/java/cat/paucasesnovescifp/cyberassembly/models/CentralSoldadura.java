package cat.paucasesnovescifp.cyberassembly.models;

import cat.paucasesnovescifp.cyberassembly.utils.GlobalSettings;
import java.util.concurrent.Semaphore;

public class CentralSoldadura {
    public static final CentralSoldadura singleton = new CentralSoldadura();
    
    private Semaphore semaphore;
    
    private CentralSoldadura() {
        semaphore = new Semaphore(GlobalSettings.ESTACIONS_SOLDADURA);
    }
}

package cat.paucasesnovescifp.cyberassembly.models;

import cat.paucasesnovescifp.cyberassembly.utils.GlobalSettings;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class CentralSoldadura {
    public static final CentralSoldadura singleton = new CentralSoldadura();
    
    public final Semaphore centrals;
    private static int nextCentral = 0;
    
    private CentralSoldadura() {
        centrals = new Semaphore(GlobalSettings.ESTACIONS_SOLDADURA);
    }
}

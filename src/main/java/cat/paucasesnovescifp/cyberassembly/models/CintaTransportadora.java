package cat.paucasesnovescifp.cyberassembly.models;

import cat.paucasesnovescifp.cyberassembly.utils.GlobalSettings;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class CintaTransportadora {
    public static final CintaTransportadora singleton = new CintaTransportadora();
    private final Queue<Double> cinta;
    
    private final ReentrantLock lock;
    private final Condition isNotFull, isNotEmpty;
    
    private CintaTransportadora() {
        cinta = new LinkedList<>();
        
        lock = new ReentrantLock();
        isNotFull = lock.newCondition();
        isNotEmpty = lock.newCondition();
    }
    
    public void updateSignals() {
        if(!cinta.isEmpty())
            isNotEmpty.signalAll();
        if(cinta.size() < GlobalSettings.CAPACITAT_CINTA)
            isNotFull.signalAll();
    }
    
    public Double retrieveNext() throws InterruptedException {
        isNotEmpty.await();
        Double value = cinta.poll();
        return value;
    }
    
    public void waitAndPut(double value) throws InterruptedException {
        isNotFull.await();
        cinta.add(value);
    }
}

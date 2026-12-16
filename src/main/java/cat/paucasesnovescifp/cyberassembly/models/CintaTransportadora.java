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
    
    public Double retrieveNext() throws InterruptedException {
        lock.lock();
        Double value;
        try {
            if(cinta.isEmpty()) {
                isNotEmpty.await();
            }
            value = cinta.poll();
            isNotFull.signal();
        } finally {
            lock.unlock();
        }
        return value;
    }
    
    public synchronized void waitAndPut(double value) throws InterruptedException {
        lock.lock();
        try {
            if(cinta.size() >= GlobalSettings.CAPACITAT_CINTA) {
                isNotFull.await();
            }
            cinta.add(value);
            isNotEmpty.signal();
        } finally {
            lock.unlock();
        }
    }
}

package cat.paucasesnovescifp.cyberassembly.models;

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
    
    public Double retrieveNext() {
        Double value = cinta.poll();
        isNotFull.signalAll();
        return value;
    }
    
    public void waitAndPut(double value) throws InterruptedException {
        isNotFull.await();
        cinta.add(value);
        isNotEmpty.signalAll();
    }
}

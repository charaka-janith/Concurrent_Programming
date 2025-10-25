import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Singleton Plate class - shared resource between Mother and Child
public class Plate {

    public static final String NO_MORE_FOOD = "NO_MORE_FOOD"; // Sentinel value for completion
    private BlockingQueue<String> serving = new ArrayBlockingQueue<String>(1);
    private static Plate instance;
    private String food;
    private boolean hasFood = false;

    private final Lock lock = new ReentrantLock(true);
    private volatile Condition not_empty = lock.newCondition(); // for producer
    private volatile Condition not_full = lock.newCondition(); // for consumer

    // Private constructor for Singleton
    private Plate() {
    }

    // Thread-safe Singleton getInstance
    public static Plate getInstance() {
        if (instance == null) {
            synchronized (Plate.class) {
                if (instance == null) {
                    instance = new Plate();
                }
            }
        }
        return instance;
    }

    // Producer method - Mother puts food on plate
    public void putFood(String food) {
        try {
            serving.put(food);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Consumer method - Child takes food from plate
    public synchronized String takeFood() {
        try {
            String take = serving.take();
            return take;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    private boolean hasFood() {
        return food != null;
    }
}

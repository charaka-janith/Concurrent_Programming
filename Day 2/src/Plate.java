import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Singleton Plate class - shared resource between Mother and Child
public class Plate {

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
//        try {
//            lock.lock(); // acquire lock
//            while (hasFood) {
//                System.out.println("Mother waiting... plate still has food");
//                not_empty.await(); // Wait until child consumes food
//            }
//            this.food = food;
//            not_full.signalAll();
//            System.out.println("Mother put: " + food);
//            hasFood = true;
////        notify(); // Notify child that food is available
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } finally {
//            lock.unlock();
//        }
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
//        try {
//            lock.lock();
//            while (hasFood == false) {
//                System.out.println("Child waiting... plate is empty");
//                not_full.await();
//            }
//            String what_eaten = food;
//            System.out.println("Child took: " + what_eaten);
//            food = null;
//            not_empty.signalAll();
//            hasFood = false;
//            return what_eaten;
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } finally {
//            lock.unlock();
//        }
//        return "";
    }

    private boolean hasFood() {
        return food != null;
    }
}

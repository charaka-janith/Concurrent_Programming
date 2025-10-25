// Consumer - Child eats food from plate
public class Child extends Thread {
    private final Plate plate;
    private int mealsToEat;

    public Child(int mealsToEat) {
        this.plate = Plate.getInstance();
        this.mealsToEat = mealsToEat;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < mealsToEat; i++) {
                plate.takeFood();
                Thread.sleep(1500); // Simulate time to eat food
            }
            System.out.println("Child finished eating all meals");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Child interrupted");
        }
    }
}

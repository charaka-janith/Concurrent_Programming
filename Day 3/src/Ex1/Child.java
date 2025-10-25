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
            while (true) {
                String food = plate.takeFood();
                System.out.println("Child ate: " + food);

                if ((food == null || Plate.NO_MORE_FOOD.equals(food))) {
                    break;
                }

                mealsToEat--;
                Thread.sleep(1500); // Simulate time to eat food
            }

            System.out.println("Child finished eating all meals");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Child interrupted");
        }
    }
}

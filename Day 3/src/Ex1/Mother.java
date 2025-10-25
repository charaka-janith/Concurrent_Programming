// Producer - Mother gives food to child
public class Mother extends Thread {
    private final Plate plate;
    private final String[] foods = {"Rice", "Bread", "Pasta", "Sandwich", "Fruit"};

    public Mother() {
        this.plate = Plate.getInstance();
    }

    @Override
    public void run() {
        try {
            for (String food : foods) {
                plate.putFood(food);
                System.out.println("Mother put: " + food);
                Thread.sleep(1000); // Simulate time to prepare food
            }

            plate.putFood(Plate.NO_MORE_FOOD); // Indicate no more food will be provided (poison pill)
            System.out.println("Mother put: Poison Pill (NO_MORE_FOOD)");
            System.out.println("Mother finished giving all food");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Mother interrupted");
        }
    }
}

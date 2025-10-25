// Producer-Consumer Example: Mother feeding Child via Plate
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Producer-Consumer: Mother-Child-Plate ===\n");

        // Create producer and consumer threads
        Mother mother = new Mother();
        Child child = new Child(5); // Child will eat 5 meals

        // Start both threads
        mother.start();
        child.start();

        // Wait for both threads to complete
        try {
            mother.join();
            child.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted");
        }

        System.out.println("\n=== All done! ===");
    }
}
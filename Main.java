public class Main {
    public static void main(String[] args) {
        // Create a heap where x = 2 (meaning 2^2 = 4 children per parent)
        int childCountExponent = 2;
        PowerOfTwoMaxHeap shippingQueue = new PowerOfTwoMaxHeap(childCountExponent);

        System.out.println("--- Walmart Shipping Priority Queue ---");
        System.out.println("Implementing a " + (1 << childCountExponent) + "-ary Heap\n");

        // Insert some priority values
        int[] packages = {10, 50, 20, 90, 30, 100, 1};
        for (int p : packages) {
            System.out.println("Inserting package with priority: " + p);
            shippingQueue.insert(p);
        }

        System.out.println("\nProcessing packages (Pop Max):");
        // Pop them all out to see if they come out in descending order
        while (true) {
            try {
                System.out.println("Shipping priority: " + shippingQueue.popMax());
            } catch (Exception e) {
                System.out.println("Queue empty. All packages shipped.");
                break;
            }
        }
    }
}
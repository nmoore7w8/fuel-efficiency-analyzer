import java.util.Scanner;

public class TestMain4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CompareEfficiency1 analyzer = new CompareEfficiency1();

        System.out.print("How many cars do you want to compare? ");
        int numCars = sc.nextInt();

        if (numCars <= 0) {
            System.out.println("Number of cars must be greater than 0.");
            return;
        }

        double bestEfficiency = 0;
        String bestCar = "";

        for (int i = 1; i <= numCars; i++) {

            System.out.println("\n--- Car " + i + " ---");

            double distance;
            double fuel;

            // Input validation loop
            while (true) {
                System.out.print("Enter distance traveled (miles): ");
                distance = sc.nextDouble();

                System.out.print("Enter fuel used (gallons): ");
                fuel = sc.nextDouble();

                if (distance > 0 && fuel > 0) {
                    break;
                } else {
                    System.out.println("Distance and fuel must be positive numbers. Try again.");
                }
            }

            double efficiency = analyzer.calculateEfficiency(distance, fuel);
            analyzer.displayResult("Car " + i, efficiency);

            if (efficiency > bestEfficiency) {
                bestEfficiency = efficiency;
                bestCar = "Car " + i;
            }
        }

        System.out.println("\n==============================");
        System.out.printf("Most Fuel Efficient: %s (%.2f MPG)\n", bestCar, bestEfficiency);
        System.out.println("==============================");
    }
}
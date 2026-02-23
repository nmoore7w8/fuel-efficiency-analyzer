public class CompareEfficiency1 {

    // Calculates miles per gallon
    public double calculateEfficiency(double distance, double fuel) {
        return distance / fuel;
    }

    // Displays formatted results
    public void displayResult(String carName, double efficiency) {
        System.out.printf("%s Efficiency: %.2f miles per gallon\n", carName, efficiency);
    }
}
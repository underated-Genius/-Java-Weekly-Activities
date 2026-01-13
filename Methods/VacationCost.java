public class VacationCost {
    public static double calculateTotalCost(double accommodation, double meals, double activities) {
        return accommodation + meals + activities;
    }
    
    public static void main(String[] args) {
        double total = calculateTotalCost(800.50, 350.25, 300.00);
        System.out.println("Total Vacation Cost: $" + total);
    }
}

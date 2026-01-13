import java.util.Scanner;

public class FitnessApp {
    public static String getFitnessLevel(int steps) {
        if (steps >= 10000) {
            return "Excellent";
        } else if (steps >= 7000) {
            return "Good";
        } else if (steps >= 4000) {
            return "Average";
        } else {
            return "Poor";
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter steps: ");
        int steps = sc.nextInt();
        System.out.println("Fitness level: " + getFitnessLevel(steps));
        sc.close();
    }
}

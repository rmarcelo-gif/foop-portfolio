import java.util.Scanner;

public class Marcelo_StepTracker {
    public static void main(String[] args) {
        final int goal = 10000;
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        int total = 0;
        int goaldays = 0;
        for (int day = 1; day <= days; day++) {
            int steps = input.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
            if (steps >= goal) {
                goaldays++;
            }
        }
        
        double average = (double) total / days;
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goaldays);
    }
}

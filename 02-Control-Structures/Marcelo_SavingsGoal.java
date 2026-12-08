import java.util.Scanner;

public class Marcelo_SavingsGoal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String item = input.nextLine();
        double itemprice = input.nextDouble();
        double weeklysavings = input.nextDouble();
        
        double totalsave = 0.0;
        int weeks = 0;
        
        while (totalsave < itemprice){
            weeks++;
            totalsave += weeklysavings;
            System.out.printf("Week %d:P%.2f%n", weeks, totalsave);
        }
        
        double extramoney = totalsave - itemprice;
        
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extramoney);
    }
}
